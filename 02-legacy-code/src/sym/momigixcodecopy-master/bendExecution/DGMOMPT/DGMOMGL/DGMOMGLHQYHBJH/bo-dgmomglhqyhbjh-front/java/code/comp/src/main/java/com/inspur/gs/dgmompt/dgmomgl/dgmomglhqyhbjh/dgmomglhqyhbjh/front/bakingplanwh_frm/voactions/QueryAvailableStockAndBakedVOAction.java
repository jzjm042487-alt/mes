package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhbjh.dgmomglhqyhbjh.front.bakingplanwh_frm.voactions;

import ch.qos.logback.core.joran.util.beans.BeanUtil;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import lombok.SneakyThrows;

import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.util.*;

public class QueryAvailableStockAndBakedVOAction extends AbstractFSAction<ArrayList<String>> {

    private Object[] data;

    public QueryAvailableStockAndBakedVOAction(Object[] data) {

        this.data = data;
    }

    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }

    @SneakyThrows
    @Override
    public void execute() {
        List<String> refIds = Arrays.asList("90cd86d6-dcc5-4907-b058-4cd940443de7", "e64dc412-7970-4a23-9b98-f7f30e63c036", "676f8edb-79d4-4d36-add8-b86fc9efa454");
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp inventoryLcp = iLcpFactory.createLcpByBEId("90cd86d6-dcc5-4907-b058-4cd940443de7");
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        ArrayList<String> list = new ArrayList<>();
        for (Object o : data) {
            String ckId = (String) ((LinkedHashMap) o).get("ckid");
            String lineId = (String) ((LinkedHashMap) o).get("linid");
            String wlId = (String) ((LinkedHashMap) o).get("wlid");
            String jobNumber = (String) ((LinkedHashMap) o).get("gh");
            String partNumber = (String) ((LinkedHashMap) o).get("bjth");
            String orderid = (String) ((LinkedHashMap) o).get("orderid");
            if (wlId == null || "".equals(wlId)) {
                return;
            }
            //库区类型为普通存储区的总实物库存
            String physicalInventorySql = getSql(ckId, wlId, "0", jobNumber, partNumber);
            //通用料实物库存
            Object physicalInventory = getBqlExecuter().executeScalar(physicalInventorySql, refIds);
            String zylPhysicalInventorySql = getSql(ckId, wlId, "1", jobNumber, partNumber);
            //专用料实物库存
            Object zylPhysicalInventory = getBqlExecuter().executeScalar(zylPhysicalInventorySql, refIds);
            String getMomnetRequirementSql = getMomnetRequirementSql(ckId, wlId, orderid, "0");
            //通用料净需求量
            Object momnetRequirement = getBqlExecuter().executeScalar(getMomnetRequirementSql, refIds);
            String getZylNetRequirementSql = getMomnetRequirementSql(ckId, wlId, orderid, "1");
            //专用料净需求量
            Object zylRequirement = getBqlExecuter().executeScalar(getZylNetRequirementSql, refIds);
            String bakedInventorySql = getSql(ckId, wlId, "2", jobNumber, partNumber);
            //专用的已烘焙库存
            Object bakedInventory = getBqlExecuter().executeScalar(bakedInventorySql, refIds);
            //已烘焙库存
            String BakedInventory = "0";
            if (bakedInventory != null) {
                BakedInventory = bakedInventory.toString();
            }
            //净需求量
            BigDecimal jxql = (momnetRequirement == null ? BigDecimal.ZERO : new BigDecimal(momnetRequirement.toString()));
            String resString = lineId + "/" +
                    ((physicalInventory == null || "".equals(physicalInventory)) ? BigDecimal.ZERO : new BigDecimal(physicalInventory.toString())).subtract(jxql) + "/" +
                    BakedInventory + "/" +
                    (zylPhysicalInventory == null ? BigDecimal.ZERO : new BigDecimal(zylPhysicalInventory.toString()))
                            .subtract(zylRequirement == null ? BigDecimal.ZERO : new BigDecimal(zylRequirement.toString()));
            list.add(resString);
        }
        setResult(list);
    }

    private String getMomnetRequirementSql(String ckId, String wlId, String orderid, String flag) {
        StringBuilder sb = new StringBuilder();
        //通用料
        if (flag.equals("0")) {
            sb.append(" SELECT " +
                    "     NVL(SUM(m.MOMNUMBER) - SUM(m.MOMWAITBAKINGVOLUME),0) TOTAL " +
                    " FROM DGMOMPTDGMOMGLYKRW h " +
                    "  LEFT JOIN DGMOMPTDGMOMGLYKRWMX m ON h.ID = m.PARENTID " +
                    " WHERE h.MOMDATASTATE = 0 " +
                    "  AND m.MOMDATASTATE = 0 " +
                    "  AND h.MOMTASKTIME >= TRUNC(SYSDATE) " +
                    "  AND m.MOMPRODUCTIONORDERID IS NULL " +
                    "  AND h.MOMWAREHOUSEID = '" + ckId + "' " +
                    "  AND m.MOMBASICDATA = '" + wlId + "'");
        }
        //查专用料
        if (flag.equals("1")) {
            sb.append("SELECT  " +
                    "     NVL(SUM(m.MOMNUMBER) - SUM(m.MOMWAITBAKINGVOLUME),0) TOTAL  " +
                    " FROM DGMOMPTDGMOMGLYKRW h  " +
                    "  LEFT JOIN DGMOMPTDGMOMGLYKRWMX m ON h.ID = m.PARENTID  " +
                    " WHERE h.MOMDATASTATE = 0  " +
                    "  AND m.MOMDATASTATE = 0  " +
                    "  AND h.MOMTASKTIME >= TRUNC(SYSDATE)  " +
                    "  AND h.MOMWAREHOUSEID = '" + ckId + "' " +
                    "  AND m.MOMBASICDATA = '" + wlId + "'");
            if (orderid != null && !"".equals(orderid)) {
                sb.append(" AND m.MOMPRODUCTIONORDERID = '" + orderid + "' ");
            } else {
                sb.append(" AND m.MOMPRODUCTIONORDERID IS NOT NULL");
            }
        }
        return sb.toString();
    }

    private String getZYLSql(String ckId, String wlId, String jobNumber, String partNumber) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " SUM( k.MOMPHYSICALLNVENTORY ) MOMPHYSICALLNVENTORY " +
                " FROM " +
                " DGMOMPTDGMOMGLLJJCKGLKCMX k  " +
                " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLJCSJWH j ON k.MOMMATERIALID = j.ID " +
                " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX q ON k.MOMRESERVOIRAREAID = q.ID  " +
                " WHERE " +
                " k.MOMDATASTATE = 0  " +
                " AND k.MOMISSPECIALUSE = 1 AND q.MOMRESERVOIRAREATYPE = 0 " +
                " AND k.MOMWAREHOUSEID = '" + ckId + "'  " +
                " AND k.MOMMATERIALID = '" + wlId + "' ");
        if (jobNumber != null && !"".equals(jobNumber)) {
            sb.append(" AND k.MOMJOBNUMBER = '" + jobNumber + "' AND k.MOMPARTNO = '" + partNumber + "' ");
        }
        return sb.toString();
    }

    private String getSql(String ckId, String wlId, String flag, String jobNumber, String partNumber) {
        StringBuilder sb = new StringBuilder();
        if ("0".equals(flag)) {
            String str = " select NVL(sum(res.MOMPHYSICALLNVENTORY),0) count\n" +
                    "from (SELECT\n" +
                    "k.MOMPHYSICALLNVENTORY,\n" +
                    "k.MOMBAKINGCOUNT,\n" +
                    "j.MomRegularMaximumBakingTimes,\n" +
                    "-- 1:不处理 2：不展示\n" +
                    "(case\n" +
                    "     when\n" +
                    "         k.MOMBAKINGCOUNT < j.MomRegularMaximumBakingTimes then 1\n" +
                    "     when\n" +
                    "         k.MOMBAKINGCOUNT > j.MomRegularMaximumBakingTimes then 2\n" +
                    "     else 1 end) state\n" +
                    "      FROM DGMOMPTDGMOMGLLJJCKGLKCMX k\n" +
                    "               LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX q ON k.MOMRESERVOIRAREAID = q.ID\n" +
                    "               left join DGMOMPTDGMOMGLLJJCKGLJCSJWH j on j.ID = k.MOMMATERIALID\n" +
                    "      WHERE k.MOMDATASTATE = 0\n" +
                    "        and k.MOMPHYSICALLNVENTORY > 0\n" +
                    "        AND q.MOMRESERVOIRAREATYPE = 0  AND k.MOMISSPECIALUSE = 0\n" +
                    "        AND k.MOMWAREHOUSEID = '" + ckId + "'\n" +
                    "        AND k.MOMMATERIALID = '" + wlId + "') res\n" +
                    "where res.state = 1 ";
            return str;
//            sb.append(" AND q.MOMRESERVOIRAREATYPE = 0  AND k.MOMISSPECIALUSE = 0 ");
        }
        sb.append(" SELECT " +
                " NVL(sum(k.MOMPHYSICALLNVENTORY),0) count " +
                " FROM " +
                " DGMOMPTDGMOMGLLJJCKGLKCMX k " +
                " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX q ON k.MOMRESERVOIRAREAID = q.ID  " +
                " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLJCSJWH j ON k.MOMMATERIALID = j.ID  " +
                " WHERE " +
                " k.MOMDATASTATE = 0  " +
                "  ");
        if ("1".equals(flag)) {
            sb.append(" AND q.MOMRESERVOIRAREATYPE = 0  AND k.MOMISSPECIALUSE = 1 ");
            if (jobNumber != null && !"".equals(jobNumber)) {
                sb.append(" AND k.MOMJOBNUMBER LIKE '%" + jobNumber + "%' " +
//                        "AND k.MOMPARTNO = '" + partNumber + "' " +
                        "");
            }
        }
        if ("2".equals(flag)) {
            if (jobNumber != null && !"".equals(jobNumber)) {
                sb.append(" AND q.MOMRESERVOIRAREATYPE = 1 AND k.MOMISSPECIALUSE = '1'  AND k.MOMJOBNUMBER LIKE '%" + jobNumber + "%' " +
//                        "AND k.MOMPARTNO = '" + partNumber + "'" +
                        " ");
            } else {
                sb.append(" AND q.MOMRESERVOIRAREATYPE = 1  AND k.MOMISSPECIALUSE = '0' ");
            }
        }
        if (ckId != null && !"".equals(ckId)) {
            sb.append(" AND k.MOMWAREHOUSEID = '" + ckId + "' ");
        }
        if (wlId != null && !"".equals(wlId)) {
            sb.append(" AND k.MOMMATERIALID = '" + wlId + "' ");
        }
        return sb.toString();
    }
}
