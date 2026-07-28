package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcingApi;

import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.base.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.enums.NameSpaceEnum;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.mappingHandle.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.dto.LjqtQo;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.vo.LjqtVo;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.vo.ZcqtVo;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * @author guozy
 * @title: OutSourcingServiceImpl
 * @projectName code
 * @Description TODO
 * @date 2025年04月25日 10:47
 */
public class OutSourcingOtherServiceImpl extends BaseService implements OutSourcingOtherService {


    @Override
    public List<LjqtVo> queryLjqt(LjqtQo ljqtQo) {
        return beginBefSession(new CallBackReturn<List<LjqtVo>>() {
            @Override
            public List<LjqtVo> execute() {
                String jobNumber = ljqtQo.getJobNumber();
                String partsDrawingNumber = ljqtQo.getPartsDrawingNumber();
                if (StringUtils.isAnyBlank(jobNumber, partsDrawingNumber)) {
                    return new ArrayList<>();
                }
                IEntityData oneByEntityFilter = getOneByEntityFilter(NameSpaceEnum.DGMOMGLCLFSCGL, getEntityFilter(Arrays.asList("momJobNumber", "momPartsDrawingNumber", "hasDeleted"), Arrays.asList(jobNumber, partsDrawingNumber, "0")));
                if (oneByEntityFilter == null) {
                    return new ArrayList<>();
                }
                String partsOrderPlanId = oneByEntityFilter.getID();
                String sql = "WITH base_data AS (SELECT q.ID, q.SEQNO, q.DRAWING, q.COMPNAME, q.COMPCODE, q.ROUTELINE, q.PLMGUIGE, q.MRL, q.JLXH, q.SINGLEWEIGHT, q.SSBJGUID, q.GYSL                  AS QTY, s.MOMJOBNUMBER, s.MOMPARTSDRAWINGNUMBER AS MOMPARTDRAWINGNO, s.ID                    AS MOMPRODUCTIONPLAN FROM DGMOMPTDGFGMCOMPONENT q LEFT JOIN DGMOMPTDGMOMGLCLFSCGL s ON s.SSBJID = q.SSBJGUID AND s.HASDELETED = '0' WHERE 1 = 1 AND NOT REGEXP_LIKE(q.MRL, '装配件') AND NOT REGEXP_LIKE(q.COMPNAME, '管子|钢管|内螺纹管|扁钢') AND q.GYSL IS NOT NULL and s.id = '" + partsOrderPlanId + "'), inventory_data AS (SELECT b.ID                 AS BBID, b.MOMPARTLIST, b.MOMJOBNUMBER, b.MOMPARTDRAWINGNO, b.CURRENTINVENTORY, b.MOMMATERIALID, b.MOMPRODUCTIONPLAN, b.MomManufacturers, b.MomBorrowInfo, b.MomUserInfo, b.MomCKUserInfo, k.ID                 AS KQID, k.MOMRESERVOIRAREANAME, c.ID                 AS CKID, c.MOMWAREHOUSENAME, h.ID                 AS MOMGOODSALLOCATION, h.MOMGOODSALLOCATION AS GOODSALLOCATIONNAME FROM DGMOMPTDGMOMGLSYMLJCRKBB b LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX k ON k.ID = b.MOMRESERVOIRAREA LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX c ON c.ID = b.MOMWAREHOUSEID LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX h ON h.ID = b.MOMGOODSALLOCATION WHERE b.MOMPRODUCTIONPLAN = '" + partsOrderPlanId + "'), jy_number_data AS (SELECT MOMJCPRODUCTIONPLANID AS MOMPRODUCTIONPLAN, MOMPARTLIST, SUM(MOMJCNUMBER)      AS JYNUMBER FROM DGMOMPTLJJYHHJL WHERE MOMJLSTATUS = '0' GROUP BY MOMJCPRODUCTIONPLANID, MOMPARTLIST), total_data AS (SELECT m.MOMPARTLIST, l.MOMPRODUCTIONPLAN, SUM(m.MOMNUMBER) AS TOTAL FROM DGMOMPTDGMOMLJCRKMXSYM m LEFT JOIN DGMOMPTDGMOMLJCRKSYM l ON m.PARENTID = l.ID WHERE m.MOMDATASTATE = 0 AND m.MOMREDRUSH = 0 AND l.MOMDATASTATE = 0 AND l.MOMDOCUMENTTYPE = '0' GROUP BY m.MOMPARTLIST, l.MOMPRODUCTIONPLAN), combined_data AS (SELECT a.ID, a.SEQNO, a.DRAWING, a.COMPNAME, a.COMPCODE, a.ROUTELINE, a.PLMGUIGE, a.MRL, a.SINGLEWEIGHT, a.SSBJGUID, a.QTY, a.JLXH, a.MOMJOBNUMBER, a.MOMPARTDRAWINGNO, a.MOMPRODUCTIONPLAN, inv.BBID, inv.CURRENTINVENTORY, inv.MOMMATERIALID, inv.MomManufacturers, inv.MomBorrowInfo, inv.MomUserInfo, inv.MomCKUserInfo, inv.KQID, inv.MOMRESERVOIRAREANAME, inv.CKID, inv.MOMWAREHOUSENAME, inv.MOMGOODSALLOCATION, inv.GOODSALLOCATIONNAME, NVL(jy.JYNUMBER, 0) AS JYNUMBER FROM base_data a LEFT JOIN inventory_data inv ON inv.MOMPRODUCTIONPLAN = a.MOMPRODUCTIONPLAN AND inv.MOMPARTLIST = a.ID LEFT JOIN jy_number_data jy ON jy.MOMPRODUCTIONPLAN = a.MOMPRODUCTIONPLAN AND jy.MOMPARTLIST = a.ID) select id,xh,ljth,ljmc,gg,cz,xqsl,kcsl from (SELECT cd.ID as id, cd.SEQNO  as xh, cd.DRAWING as ljth,cd.COMPNAME ljmc, cd.PLMGUIGE as gg, cd.MRL as cz, to_char(cd.QTY) as xqsl, to_char(NVL(td.TOTAL, 0)) as kcsl, sum(cd.CURRENTINVENTORY) over (partition by cd.ID) CURRENTINVENTORY, row_number() over (partition by cd.ID order by cd.CURRENTINVENTORY ) as rn FROM combined_data cd LEFT JOIN total_data td ON td.MOMPRODUCTIONPLAN = cd.MOMPRODUCTIONPLAN AND td.MOMPARTLIST = cd.ID WHERE 1 = 1 ORDER BY cd.MOMJOBNUMBER, cd.MOMPARTDRAWINGNO, TO_NUMBER(cd.JLXH) ASC) where rn = 1";
                List<LjqtVo> ljqtVos = sqlQuery(sql, new BaseConvertToList<LjqtVo>() {
                });
                ljqtVos.forEach(x -> {
                    x.setBjth(partsDrawingNumber);
                    x.setGh(jobNumber);
                });
                return ljqtVos;
            }
        });
    }

    @Override
    public List<ZcqtVo> queryZcqt(LjqtQo ljqtQo) {
        return beginBefSession(new CallBackReturn<List<ZcqtVo>>() {
            @Override
            public List<ZcqtVo> execute() {
                String jobNumber = ljqtQo.getJobNumber();
                String partsDrawingNumber = ljqtQo.getPartsDrawingNumber();
                if (StringUtils.isAnyBlank(jobNumber, partsDrawingNumber)) {
                    return new ArrayList<>();
                }
                IEntityData oneByEntityFilter = getOneByEntityFilter(NameSpaceEnum.DGMOMGLCLFSCGL, getEntityFilter(Arrays.asList("momJobNumber", "momPartsDrawingNumber", "hasDeleted"), Arrays.asList(jobNumber, partsDrawingNumber, "0")));
                if (oneByEntityFilter == null) {
                    return new ArrayList<>();
                }
                String momJobNumberParam = jobNumber.chars()
                        .filter(Character::isDigit)
                        .mapToObj(c -> String.valueOf((char) c))
                        .collect(Collectors.joining());
                String sql = "SELECT CONSUMEBRANCH cjxx,QCNO jybb,WEIGHT zz,SKUDESCR wlmc FROM DGMOMPTDGMOMGLHQYSCZXCCGLMX WHERE JOBNUMBER like '%" + momJobNumberParam + "%' AND FIGURENO like '%" + partsDrawingNumber + "%' ";
                List<ZcqtVo> zcqtVos = sqlQuery(sql, new BaseConvertToList<ZcqtVo>() {
                });
                zcqtVos.forEach(x -> {
                    x.setId(UUID.randomUUID().toString());
                    String wlmc = x.getWlmc();
                    if (StringUtils.isNotBlank(wlmc)) {
                        //焊丝\ER55-B2\φ1.2
                        String[] split = wlmc.split("\\\\");
                        int length = split.length;
                        x.setWlmc(length >= 1 ? split[0] : "");
                        x.setCz(length >= 2 ? split[1] : "");
                        x.setGg(length >= 3 ? split[2] : "");
                    }
                    x.setBjth(partsDrawingNumber);
                    x.setGh(jobNumber);
                });
                return zcqtVos;
            }
        });
    }
}
