package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialreceiving103.sql;

import cn.hutool.core.util.ObjectUtil;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialreceiving103.entity.dto.MaterialOrderDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;
import lombok.extern.slf4j.Slf4j;

/**
 * @author LJ
 * @date 2025/10/11$
 * @see
 */
@Slf4j
public class MaterialReceivingSql {
    /**
     * 查询生产管理工号部件图号sql
     *
     * @param oldSql
     * @param dto
     * @return
     */
    public static String getPartOrderData(String oldSql, MaterialOrderDto dto) {
        StringBuilder sql = new StringBuilder(oldSql);
        if (StringUtils.isEmpty(dto.getStatus()))
            throw new IllegalArgumentException("状态字段status不能为空！！！");
        if (StringUtils.isNotEmpty(dto.getMomJobNumber()))
            sql.append("AND MOMJOBNUMBER = '" + dto.getMomJobNumber() + "'");
        if (StringUtils.isNotEmpty(dto.getStatus()))
            if ("0".equals(dto.getStatus())) {
                sql.insert(0, "SELECT DISTINCT MOMJOBNUMBER ");
                sql.append(" ORDER BY MOMJOBNUMBER ");
            }
        if ("1".equals(dto.getStatus())) {
            sql.insert(0, "SELECT DISTINCT MOMPARTSDRAWINGNUMBER MOMPARTDRAWNO ");
            sql.append(" ORDER BY MOMPARTSDRAWINGNUMBER ");
        }
        log.error(">>>>>>>>>>>>>>>>>>>>>>sql:" + sql.toString());
        return sql.toString();
    }

    /**
     * 查询零件清单零件图号sql
     *
     * @param oldSql
     * @param dto
     * @return
     */
    public static String getCompOrderData(String oldSql, MaterialOrderDto dto) {
        if (ObjectUtil.isEmpty(dto) || StringUtils.isEmpty(dto.getMomPartDrawNo()))
            throw new IllegalArgumentException("请选择部件图号");
        oldSql = oldSql.replace("#{momPartDrawNo}", StringUtils.conversionDataForIn(dto.getMomPartDrawNo()));
        log.error(">>>>>>>>>>>>>>>>>>>>>>sql:" + oldSql);
        return oldSql;
    }

    /**
     * 查询拼法表接长形式sql
     *
     * @param oldSql
     * @param dto
     * @return
     */
    public static String getMomFormData(String oldSql, MaterialOrderDto dto) {
        if (ObjectUtil.isEmpty(dto))
            throw new IllegalArgumentException("请选择数据！！！");
        if (StringUtils.isEmpty(dto.getMomPartDrawNo()))
            throw new IllegalArgumentException("请选择部件图号");
//        if (StringUtils.isEmpty(dto.getMomCompDrawNo()))
//            throw new IllegalArgumentException("请选择零件图号");
        if (StringUtils.isEmpty(dto.getMomJobNumber()))
            throw new IllegalArgumentException("请选择工单号");

        if (StringUtils.isNotEmpty(dto.getMomCompDrawNo()))
            oldSql = oldSql.replace("#{momCompDrawNo}", StringUtils.conversionDataForIn(dto.getMomCompDrawNo()));
        else
            oldSql = oldSql.replace("AND pf.MOMCOMPONENTDRAWINGNO in(#{momCompDrawNo})", "");
        oldSql = oldSql.replace("#{momJobNumber}", "'" + dto.getMomJobNumber() + "'")
//                .replace("#{momCompDrawNo}", StringUtils.conversionDataForIn(dto.getMomCompDrawNo()))
                .replace("#{momPartDrawNo}", StringUtils.conversionDataForIn(dto.getMomPartDrawNo()))
        ;
        log.error(">>>>>>>>>>>>>>>>>>>>>>sql:" + oldSql);
        return oldSql;
    }

    /**
     * 查询零件清单材质规格sql
     *
     * @param oldSql
     * @param dto
     * @return
     */
    public static String getMaterOrSpeData(String oldSql, MaterialOrderDto dto) {
        oldSql = oldSql.replace("#{momPartDrawNo}", StringUtils.conversionDataForIn(dto.getMomPartDrawNo()));
        StringBuilder sql = new StringBuilder(oldSql);
        if (StringUtils.isEmpty(dto.getStatus()))
            throw new IllegalArgumentException("状态字段status不能为空！！！");
        if (StringUtils.isNotEmpty(dto.getMomMaterial()))
            sql.append("AND MRL in (" + StringUtils.conversionDataForIn(dto.getMomMaterial()) + ")");
        if (StringUtils.isNotEmpty(dto.getStatus()))
            if ("0".equals(dto.getStatus())) {
                sql.insert(0, "SELECT DISTINCT MRL MomMaterial ");
                sql.append(" ORDER BY MRL ");
            }
        if ("1".equals(dto.getStatus())) {
            sql.insert(0, "SELECT DISTINCT " +
                    " REGEXP_SUBSTR( REGEXP_SUBSTR( PLMGUIGE, '^[^;]+' ), -- 先处理分号\n " +
                    " '(φ|Φ)[0-9.]+×[0-9.]+' -- 再提取规格\n " +
                    ") AS momSpecifications ");
            sql.append(" AND REGEXP_LIKE ( PLMGUIGE, '(φ|Φ)[0-9.]+×[0-9.]+' ) ORDER BY momSpecifications ");
        }
        log.error(">>>>>>>>>>>>>>>>>>>>>>sql:" + sql.toString());
        return sql.toString();
    }

    /**
     * 查询收料记录数据
     *
     * @return
     */
    public static String queryData(String sql, MaterialOrderDto dto) {
        return sql;
    }

    public static final String partOrderDataSql = " FROM " +
            " DGMOMPTDGMOMGLCLFSCGL " +
            " WHERE " +
            " HASDELETED='0' " +
            " AND MOMWORKSHOPLD='ba78a506-8f9f-49d3-8632-e548746c7b56' ";
    public static final String compOrderDataSql = " SELECT DISTINCT " +
            " DRAWING momCompDrawNo  " +
            "FROM " +
            " DGMOMPTDGFGMCOMPONENT  " +
            "WHERE " +
            " SSBJGUID IN ( " +
            " SELECT " +
            " SSBJGUID  " +
            " FROM " +
            " ( " +
            " SELECT " +
            " SSBJGUID, " +
            " SSBJBB, " +
            " DRAWING, " +
            " ROW_NUMBER ( ) OVER ( PARTITION BY DRAWING ORDER BY SSBJBB DESC ) AS rn  " +
            " FROM " +
            " DGMOMPTDGFGMCOMPONENT  " +
            " WHERE " +
            " DRAWING IN ( #{momPartDrawNo} )  " +
            " )  " +
            " WHERE " +
            " rn = 1  " +
            " )  " +
            " AND ( INSTR( COMPNAME, '管子' ) > 0 OR INSTR( COMPNAME, '钢管' ) > 0 OR INSTR( COMPNAME, '内螺纹管' ) > 0 )  " +
            "ORDER BY " +
            " DRAWING ";
    public static final String getMomFormSql = "SELECT DISTINCT " +
            " t.MOMBLANKINGLENGTH momLength," +
            " LISTAGG ( to_char( t.FORM ), '+' ) WITHIN GROUP ( ORDER BY t.MOMSERIALNUMBER ) MOMFORM  " +
            "FROM " +
            " ( " +
            " SELECT " +
            " pf.id, " +
            " CASE " +
            "  " +
            " WHEN ( mx.MOMISSTANDARDEND = '1' AND REGEXP_LIKE ( mx.MOMORIENTATION, '上|左' ) ) THEN " +
            " concat( mx.MOMORIENTATION, mx.MOMLENGTH )  " +
            " WHEN ( mx.MOMISSTANDARDEND = '1' AND NOT REGEXP_LIKE ( mx.MOMORIENTATION, '上|左' ) ) THEN " +
            " concat( mx.MOMLENGTH, mx.MOMORIENTATION ) ELSE to_char( mx.MOMLENGTH )  " +
            " END AS FORM, " +
            " mx.MOMSERIALNUMBER," +
            " pf.MOMBLANKINGLENGTH  " +
            " FROM " +
            " DGMOMPTDGMOMGLLXWLGLLJPFB pf " +
            " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX mx ON pf.id = mx.parentid  " +
            " AND mx.MOMDATASTATE = '0'  " +
            " WHERE " +
            " pf.MOMJOBNUMBER = #{momJobNumber}  " +
            " AND pf.MOMPARTDRAWINGNO in( #{momPartDrawNo})  " +
            " AND pf.MOMCOMPONENTDRAWINGNO in(#{momCompDrawNo})  " +
            " AND pf.MOMDATASTATE = '0'  " +
            " ) t  " +
            "GROUP BY " +
            " t.id,t.MOMBLANKINGLENGTH";
    public static final String getMaterOrSpeSql = " FROM " +
            " DGMOMPTDGFGMCOMPONENT  " +
            "WHERE " +
            " SSBJGUID IN ( " +
            " SELECT " +
            " SSBJGUID  " +
            " FROM " +
            " ( " +
            " SELECT " +
            " SSBJGUID, " +
            " SSBJBB, " +
            " DRAWING, " +
            " ROW_NUMBER ( ) OVER ( PARTITION BY DRAWING ORDER BY SSBJBB DESC ) AS rn  " +
            " FROM " +
            " DGMOMPTDGFGMCOMPONENT  " +
            " WHERE " +
            " DRAWING IN ( #{momPartDrawNo})  " +
            " )  " +
            " WHERE " +
            " rn = 1  " +
            " )  " +
            " AND ( INSTR( COMPNAME, '管子' ) > 0 OR INSTR( COMPNAME, '钢管' ) > 0 OR INSTR( COMPNAME, '内螺纹管' ) > 0 ) ";
    public static final String insertDataSql = "INSERT INTO DGMOMPTDGMOMGLLJSLJLB103 (ID, MOMCOMPDRAWNO, MOMCREATEEDIT_CREATEDBY, " +
            "MOMCREATEEDIT_CREATEDBYID, MOMCREATEEDIT_CREATEDON, " +
            "MOMCREATEEDIT_LASTCHANGEDBY, MOMCREATEEDIT_LASTCHANGEDBYID, MOMCREATEEDIT_LASTCHANGEDON, " +
            "MOMDATASTATE, MOMFORM, MOMISPIP, MOMJOBNUMBER, MOMLEFT, MOMLENGTH, MOMLSABANDON, " +
            "MOMMATERIAL, MOMPARTDRAWNO, MOMQTY, MOMRIGHT, MOMSPECIFICATIONS, MOMSTOCK, VERSION, WORKSHOPLD,momWorkCenterCode,momTransferWarehouseID,momDestinationWarehouseID,MomLineId) VALUES " +
            "(? , ?, ?, ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), ?, ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), ?, ?, ?, ?,?)";
    public static final String queryDataSql = "SELECT " +
            " sl.*, " +
            " to_char(sl.MOMCREATEEDIT_CREATEDON,'YYYY-MM-DD HH24:MI:SS.FF') momExecuteTime " +
            "FROM " +
            " DGMOMPTDGMOMGLLJSLJLB103 sl " +
            "WHERE " +
            "MOMDATASTATE='0'" +
            " order by" +
            " momExecuteTime DESC ";
    public static final String queryPartSql = "SELECT DISTINCT\n" +
            "\tlb.MOMCOMPONENTDRAWINGNO momPartDrawNo \n" +
            "FROM\n" +
            "\tDGMOMPTDGMOMGLLXWLGLLJPFB pf\n" +
            "\tLEFT JOIN DGMOMPTMOMGLLJWLGLPLJLB lb ON lb.id = pf.MOMPLJLBID \n" +
            "WHERE\n" +
            "\tpf.MOMDATASTATE = '0' \n" +
            "\tAND lb.MOMDATASTATE = '0'\n" +
            "\tAND pf.MOMJOBNUMBER=?\n" +
            "\tAND pf.MOMPARTDRAWINGNO=?";

}