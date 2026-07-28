package com.yuejun.springboot.lj.delegationIssuance.sql;

import com.yuejun.springboot.fgmjk.util.LoginPersonInfo;
import com.yuejun.springboot.fgmjk.util.StringUtils;
import com.yuejun.springboot.lj.delegationIssuance.entity.dto.DelegationIssuanceDto;
import lombok.extern.slf4j.Slf4j;

/**
 * @author LJ
 * @DESC
 * @date 2025/12/18$
 * @see
 */
@Slf4j
public class DelegationIssuanceSql {


    public static final String queryPdfIssueRecordSql="SELECT DISTINCT " +
            "  ENTRUSTID, " +
            "  ENTRUSTNO " +
            "FROM " +
            "  DGMOMPTWELDQCTASK " +
            "  WHERE  " +
            "  JOBNUMBER=? " +
            "  AND PARTDRAWINGNUMBER=? " +
            "  AND ENTRUSTID IS NOT NULL";


    //查询委托下发首页sql
    public static String queryDelegationIssuanceIndexData(DelegationIssuanceDto dto) {
        StringBuilder sql = new StringBuilder(queryDelegationIssuanceIndexSql);
        if (StringUtils.isNotEmpty(dto.getJobNumber()))
            sql.append(" and JOBNUMBER like '%").append(dto.getJobNumber()).append("%'");
        if (StringUtils.isNotEmpty(dto.getPartDrawingNumber()))
            sql.append(" and PARTDRAWINGNUMBER like '%").append(dto.getPartDrawingNumber()).append("%'");
        sql.append(" and MOMWORKSHOPID in (" + LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId() + ")");
        sql.append("GROUP BY JOBNUMBER, PARTDRAWINGNUMBER,PARTDRAWINGNAME,PARTORDERID");

        sql.append(" order by JOBNUMBER,PARTDRAWINGNUMBER ");
        if (dto.getPageSize() != null && dto.getCurrentPage() != null)
            sql.insert(0, "select JOBNUMBER,PARTDRAWINGNUMBER,DELEGATEISSUE,PARTDRAWINGNAME,PARTORDERID,total from ( select JOBNUMBER,PARTDRAWINGNUMBER,PARTDRAWINGNAME,PARTORDERID,DELEGATEISSUE, COUNT(*) OVER ( ) AS total, " +
                    " ROW_NUMBER ( ) OVER ( ORDER BY JOBNUMBER,PARTDRAWINGNUMBER DESC ) AS rn  from ( ").append(" )");
        if (StringUtils.isNotEmpty(dto.getDelegateIssue())) {
            sql.append(" where DELEGATEISSUE = '" + dto.getDelegateIssue() + "'  ");
        }
        sql.append(") WHERE " +
                " rn BETWEEN " + ((dto.getCurrentPage() - 1) * dto.getPageSize() + 1) +
                " AND " + dto.getCurrentPage() * dto.getPageSize() +
                " ORDER BY " +
                " rn");
        log.info("查询委托下发首页sql:{}", sql);
        return sql.toString();
    }

    public static String queryDelegationIssuanceDetailData(DelegationIssuanceDto dto) {
        StringBuilder sql = new StringBuilder(queryDelegationIssuanceDetailSql);
        if (StringUtils.isNotEmpty(dto.getJobNumber()))
            sql.append(" and a.JOBNUMBER = '").append(dto.getJobNumber()).append("'");
        if (StringUtils.isNotEmpty(dto.getPartDrawingNumber()))
            sql.append(" and a.PARTDRAWINGNUMBER = '").append(dto.getPartDrawingNumber()).append("'");
        if (StringUtils.isNotEmpty(dto.getAssemblyBatchNo()))
            if(dto.getAssemblyBatchNo().contains(","))
                sql.append(" and a.ASSEMBLYBATCHNO in (" + StringUtils.conversionDataForIn(dto.getAssemblyBatchNo()) + ")");
            else
            sql.append(" and a.ASSEMBLYBATCHNO like '%").append(dto.getAssemblyBatchNo()).append("%'");
        if (StringUtils.isNotEmpty(dto.getWeldTypeName())) {
            sql.append(" and a.WELDTYPENAME like '%" + dto.getWeldTypeName() + "%'");
        }
        if (StringUtils.isNotEmpty(dto.getEntrustId()))
            sql.append(" and a.ENTRUSTID = '" + dto.getEntrustId() + "'");
        if (StringUtils.isNotEmpty(dto.getPDrawingNumber()))
            sql.append(" and a.PDRAWINGNUMBER like '%").append(dto.getPDrawingNumber()).append("%'");
        if(StringUtils.isNotEmpty(dto.getDelegateIssue()))
            if(dto.getDelegateIssue().equals("0"))
                sql.append(" and (a.DELEGATEISSUE = '0' or a.DELEGATEISSUE is null )");
            else
                sql.append(" and a.DELEGATEISSUE = '" + dto.getDelegateIssue() + "'");

        sql.append( " ORDER BY TO_NUMBER(SUBSTR(a.ASSEMBLYBATCHNO, 0, instr(a.ASSEMBLYBATCHNO, '#') - 1)) ASC, " +
                "  CASE " +
                "    WHEN a.WELDTYPENAME = '筒节环缝' THEN " +
                "      0 " +
                "    ELSE " +
                "      1 " +
                "  END ASC, " +
                "  a.WELDTYPENAME ASC, " +
                "  a.WELDCODE, " +
                "  CASE " +
                "    WHEN a.FLAWNODE = '热处理前' THEN " +
                "      0 " +
                "    WHEN a.FLAWNODE = '热处理后' THEN " +
                "      1 " +
                "    WHEN a.FLAWNODE = '水压前' THEN " +
                "      2 " +
                "    WHEN a.FLAWNODE = '水压后' THEN " +
                "      3 " +
                "    ELSE " +
                "      1 " +
                "  END ASC," +
                " a.SONMETALDIAMETER ASC, " +
                " a.SONMETALTHICKNESS ASC ");
        if(dto.getPageSize() != null && dto.getCurrentPage() != null)
            sql.insert(0, "select * from ( select t.*, COUNT(*) OVER ( ) AS total, " +
                    " ROW_NUMBER ( ) OVER (" +
                            " ORDER BY TO_NUMBER(SUBSTR(ASSEMBLYBATCHNO, 0, instr(ASSEMBLYBATCHNO, '#') - 1)) ASC, " +
                            "  CASE " +
                            "    WHEN WELDTYPENAME = '筒节环缝' THEN " +
                            "      0 " +
                            "    ELSE " +
                            "      1 " +
                            "  END ASC, " +
                            "  WELDTYPENAME ASC, " +
                            "  WELDCODE, " +
                            "  CASE " +
                            "    WHEN FLAWNODE = '热处理前' THEN " +
                            "      0 " +
                            "    WHEN FLAWNODE = '热处理后' THEN " +
                            "      1 " +
                            "    WHEN FLAWNODE = '水压前' THEN " +
                            "      2 " +
                            "    WHEN FLAWNODE = '水压后' THEN " +
                            "      3 " +
                            "    ELSE " +
                            "      1 " +
                            "  END ASC, "+
                            " SONMETALDIAMETER ASC, " +
                            " SONMETALTHICKNESS ASC " +
                    ") AS rn  from ( ").append(" ) t ) WHERE " +
                    " rn BETWEEN " + ((dto.getCurrentPage() - 1) * dto.getPageSize() + 1) +
                    " AND " + dto.getCurrentPage() * dto.getPageSize());
        log.info("查询委托下发详情sql:{}", sql);
        return sql.toString();
    }

    public static String queryProcessNoData(DelegationIssuanceDto dto) {
        StringBuilder sql = new StringBuilder(queryProcessNo);
        if (StringUtils.isNotEmpty(dto.getJobNumber()))
            sql.append(" and a.JOBNUMBER = '").append(dto.getJobNumber()).append("'");
        if (StringUtils.isNotEmpty(dto.getPartDrawingNumber()))
            sql.append(" and a.PARTDRAWINGNUMBER = '").append(dto.getPartDrawingNumber()).append("'");
        if (StringUtils.isNotEmpty(dto.getAssemblyBatchNo()))
            sql.append(" and a.ASSEMBLYBATCHNO like '%").append(dto.getAssemblyBatchNo()).append("%'");
        if (StringUtils.isNotEmpty(dto.getWeldTypeName())) {
            sql.append(" and a.WELDTYPENAME like '%" + dto.getWeldTypeName() + "%'");
        }
        if (StringUtils.isNotEmpty(dto.getEntrustId()))
            sql.append(" and a.ENTRUSTID = '" + dto.getEntrustId() + "'");
        if (StringUtils.isNotEmpty(dto.getPDrawingNumber()))
            sql.append(" and a.PDRAWINGNUMBER like '%").append(dto.getPDrawingNumber()).append("%'");
        if(StringUtils.isNotEmpty(dto.getDelegateIssue()))
            if(dto.getDelegateIssue().equals("0"))
                sql.append(" and (a.DELEGATEISSUE = '0' or a.DELEGATEISSUE is null )");
            else
                sql.append(" and a.DELEGATEISSUE = '" + dto.getDelegateIssue() + "'");

        sql.append( " ORDER BY TO_NUMBER(SUBSTR(a.ASSEMBLYBATCHNO, 0, instr(a.ASSEMBLYBATCHNO, '#') - 1)) ASC ");
        log.info("查询委托下发详情sql:{}", sql);
        return sql.toString();
    }

    public static final String queryDelegationIssuanceIndexSql = "select DISTINCT " +
            "JOBNUMBER," +
            "PARTDRAWINGNUMBER," +
            "PARTDRAWINGNAME," +
            "PARTORDERID," +
            " CASE  " +
            "        WHEN COUNT(DISTINCT NVL(DELEGATEISSUE, '0')) > 1  " +
            "        THEN '3' " +
            "        ELSE NVL(MAX(DELEGATEISSUE), '0') " +
            "    END AS DELEGATEISSUE "+
            "from " +
            " DGMOMPTWELDQCTASK" +
            " where 1=1 " ;
//            " QCTASKTYPE in ( '1','7','8','9')";
    public static final String queryDelegationIssuanceDetailSql = "select " +
            "a.id," +
            "a.JOBNUMBER, " +
            "a.PARTDRAWINGNUMBER," +
            "a.PARTDRAWINGNAME, " +
            "a.ASSEMBLYBATCHNO, " +
            "a.WELDTYPENAME, " +
            "a.PDRAWINGNUMBER, " +
            "a.PDRAWINGNAME, " +
            "a.BASEMETAL, " +
            "a.BASEMETALDIAMETER, " +
            "a.BASEMETALTHICKNESS, " +
            "a.SDRAWINGLNUMBER, " +
            "a.SDRAWINGNAME, " +
            "a.SONMETAL, " +
            "a.SONMETALDIAMETER, " +
            "a.SONMETALTHICKNESS, " +
            "a.WELDCODE, " +
            "a.WELDINGMETHOD, " +
            "a.WELDTOTALNUM, " +
            "a.taskStatus, " +
            "a.qualified, " +
            "a.SAMPLINGPROPORTION, " +
            "a.FLAWTYPE, " +
            "a.FLAWNODE, " +
            "a.QCTASKTYPE, " +
            "a.DELEGATEISSUE, " +
            "b.MOMLLEVELCODE, " +
            "c.MOMDIAGRAMNAME, " +
            "c1.MOMDIAGRAMNAME  MOMDIAGRAMNAMEC," +
            "to_char(a.MOMCREATEEDIT_CREATEDON,'yyyy-mm-dd HH24:MI:SS') createTime  " +
            " from  " +
            " DGMOMPTWELDQCTASK a " +
            "LEFT JOIN DGMOMPTDGMOMGLYJYZZJY b on a.QCSTANDARDID=b.id " +
            "LEFT JOIN DGMOMPTDGMOMGLLJTSJT c on a.GROOVEPICID=c.id " +
            "LEFT JOIN DGMOMPTDGMOMGLLJTSJT c1 on a.WELDPICID=c1.id " +
            "where  " +
            " QCTASKTYPE in ( '1','7','8','9') ";

    public static final String queryDelegationIssuanceDetailSql102 = "select " +
            "a.id," +
            "a.JOBNUMBER, " +
            "a.PARTDRAWINGNUMBER, " +
            "a.PARTDRAWINGNAME partDrawingName," +
            "a.ASSEMBLYBATCHNO, " +
            "a.WELDTYPENAME, " +
            "a.PDRAWINGNUMBER, " +
            "a.PDRAWINGNAME, " +
            "a.BASEMETAL, " +
            "a.BASEMETALDIAMETER, " +
            "a.BASEMETALTHICKNESS, " +
            "a.SDRAWINGLNUMBER, " +
            "a.SDRAWINGNAME, " +
            "a.SONMETAL, " +
            "a.SONMETALDIAMETER, " +
            "a.SONMETALTHICKNESS, " +
            "a.WELDCODE, " +
            "a.WELDINGMETHOD, " +
            "a.WELDTOTALNUM, " +
            "a.taskStatus, " +
            "a.qualified, " +
            "a.SAMPLINGPROPORTION, " +
            "a.FLAWTYPE, " +
            "a.FLAWNODE, " +
            "a.QCTASKTYPE, " +
            "a.DELEGATEISSUE, " +
            "b.MOMLLEVELCODE, " +
            "c.MOMDIAGRAMNAME, " +
            "c1.MOMDIAGRAMNAME  MOMDIAGRAMNAMEC," +
            "gc.MOMFACTORYSHORTNAME " +
            " from  " +
            " DGMOMPTWELDQCTASK a " +
            "LEFT JOIN DGMOMPTDGMOMGLYJYZZJY b on a.QCSTANDARDID=b.id " +
            "LEFT JOIN DGMOMPTDGMOMGLLJTSJT c on a.GROOVEPICID=c.id " +
            "LEFT JOIN DGMOMPTDGMOMGLLJTSJT c1 on a.WELDPICID=c1.id " +
            "LEFT JOIN DGMOMPTGCJMSYMGCGL gc on a.MOMWORKSHOPID=gc.id " +
            "where  " +
            " QCTASKTYPE in ( '7','9')  and a.JOBNUMBER=? and a.PARTDRAWINGNUMBER=?"+
            " ORDER BY TO_NUMBER(SUBSTR(a.ASSEMBLYBATCHNO, 0, instr(a.ASSEMBLYBATCHNO, '#') - 1)) ASC, " +
            "  CASE " +
            "    WHEN a.WELDTYPENAME = '筒节环缝' THEN " +
            "      0 " +
            "    ELSE " +
            "      1 " +
            "  END ASC, " +
            "  a.WELDTYPENAME ASC, " +
            "  a.WELDCODE, " +
            "  CASE " +
            "    WHEN a.FLAWNODE = '热处理前' THEN " +
            "      0 " +
            "    WHEN a.FLAWNODE = '热处理后' THEN " +
            "      1 " +
            "    WHEN a.FLAWNODE = '水压前' THEN " +
            "      2 " +
            "    WHEN a.FLAWNODE = '水压后' THEN " +
            "      3 " +
            "    ELSE " +
            "      1 " +
            "  END ASC ";

    public static final String queryDelegationIssuanceXfSql = "select " +
            " id " +
            " from  " +
            " DGMOMPTWELDQCTASK " +
            "where  " +
            " QCTASKTYPE in ( '1','7','8','9') " +
            " and JOBNUMBER=? and PARTDRAWINGNUMBER=? and (DELEGATEISSUE='0' or DELEGATEISSUE is null)";
    public static final String updateWeldPdfFileidSql="update DGMOMPTWELDQCTASK set weldpdffileid=?,TASKSTATUS='0' where id in(#{ids})";
    public static final String updateWeldPdfFileidByEntrustIdSql="update DGMOMPTWELDQCTASK set weldpdffileid=? where entrustId = ?";
    public static final String queryDelegationIssuancePdfSql =
            "select " +
                    "a.id," +
                    "a.JOBNUMBER, " +
                    "a.PARTDRAWINGNUMBER," +
                    "a.PARTDRAWINGNAME, " +
                    "a.ASSEMBLYBATCHNO, " +
                    "a.WELDTYPENAME, " +
                    "a.PDRAWINGNUMBER, " +
                    "a.PDRAWINGNAME, " +
                    "a.BASEMETAL, " +
                    "a.BASEMETALDIAMETER, " +
                    "a.BASEMETALTHICKNESS, " +
                    "a.SDRAWINGLNUMBER, " +
                    "a.SDRAWINGNAME, " +
                    "a.SONMETAL, " +
                    "a.SONMETALDIAMETER, " +
                    "a.SONMETALTHICKNESS, " +
                    "a.WELDCODE, " +
                    "a.WELDINGMETHOD, " +
                    "a.WELDTOTALNUM, " +
                    "a.taskStatus, " +
                    "a.qualified, " +
                    "a.SAMPLINGPROPORTION, " +
                    "a.FLAWTYPE, " +
                    "a.FLAWNODE, " +
                    "a.QCTASKTYPE, " +
                    "a.DELEGATEISSUE, " +
                    "b.MOMLLEVELCODE, " +
                    "c.MOMDIAGRAMNAME, " +
                    "c1.MOMDIAGRAMNAME  MOMDIAGRAMNAMEC," +
                    "to_char(a.MOMCREATEEDIT_CREATEDON,'yyyy-mm-dd HH24:MI:SS') createTime  " +
                    " from  " +
                    " DGMOMPTWELDQCTASK a " +
                    "LEFT JOIN DGMOMPTDGMOMGLYJYZZJY b on a.QCSTANDARDID=b.id " +
                    "LEFT JOIN DGMOMPTDGMOMGLLJTSJT c on a.GROOVEPICID=c.id " +
                    "LEFT JOIN DGMOMPTDGMOMGLLJTSJT c1 on a.WELDPICID=c1.id " +
                    "where  " +
                    " QCTASKTYPE in ( '1','7','8','9') "+
                    " and a.JOBNUMBER=? and a.PARTDRAWINGNUMBER=? and a.weldpdffileid is null " +
                    " ORDER BY TO_NUMBER( SUBSTR( a.ASSEMBLYBATCHNO, 0, instr( a.ASSEMBLYBATCHNO, '#' ) - 1 ) ) ASC," +
                    " CASE WHEN a.WELDTYPENAME = '筒节环缝' THEN 0 ELSE 1 END ASC,a.WELDTYPENAME ASC,a.FLAWNODE ASC";
    // ... existing code ...
    public static final String queryDiagramData="WITH task AS ( " +
            "SELECT DISTINCT " +
            "    WELDPICID, " +
            "    JOBNUMBER, " +
            "    PARTDRAWINGNUMBER, " +
            "    ASSEMBLYBATCHNO, " +
            "    FIRST_VALUE(REMARK) OVER ( " +
            "        PARTITION BY WELDPICID, JOBNUMBER, PARTDRAWINGNUMBER, ASSEMBLYBATCHNO " +
            "        ORDER BY CASE WHEN REMARK IS NOT NULL AND REMARK != '' THEN 1 ELSE 2 END " +
            "    ) AS REMARK " +
            "FROM " +
            "    DGMOMPTWELDQCTASK  " +
            "WHERE " +
            "    QCTASKTYPE IN ( '1', '7', '8', '9' )  " +
            "    AND JOBNUMBER = ?  " +
            "    AND PARTDRAWINGNUMBER = ?  " +
            " ) SELECT " +
            " t.WELDPICID, " +
            " t.JOBNUMBER, " +
            " t.PARTDRAWINGNUMBER, " +
            " t.ASSEMBLYBATCHNO, " +
            " t.REMARK, " +
            " c1.MOMDIAGRAM  " +
            "FROM " +
            " task t " +
            " LEFT JOIN DGMOMPTDGMOMGLLJTSJT c1 ON t.WELDPICID = c1.id " +
            " WHERE c1.MOMDIAGRAM is not null " +
            " UNION ALL " +
            " SELECT " +
            " NULL AS WELDPICID, " +
            " sc.MOMJOBNUMBER AS JOBNUMBER, " +
            " sc.MOMPARTSDRAWINGNUMBER AS PARTDRAWINGNUMBER, " +
            " NULL AS ASSEMBLYBATCHNO, " +
            " NULL AS REMARK, " +
            " c2.MOMDIAGRAM  " +
            " FROM " +
            " DGMOMPTDGMOMGLCLFSCGL sc " +
            " INNER JOIN DGMOMPTDGMOMGLLJTSJT c2 ON c2.MOMPARTORDERID = sc.id " +
            " WHERE " +
            " sc.MOMJOBNUMBER = ? " +
            " AND sc.MOMPARTSDRAWINGNUMBER = ? " +
            " AND sc.HASDELETED = '0' " +
            " AND c2.MOMDIAGRAM IS NOT NULL " +
            " ORDER BY JOBNUMBER, " +
            "    PARTDRAWINGNUMBER, " +
            "    ASSEMBLYBATCHNO";
// ... existing code ...



    public static final String queryFactoryDataSql="SELECT DISTINCT " +
            "  gc.MOMFACTORYSHORTNAME mom_factory_short_name " +
            "FROM " +
            "  DGMOMPTDGMOMGLCLFSCGL sc " +
            "  LEFT JOIN DGMOMPTGCJMSYMGCGL gc ON gc.id = sc.MOMWORKSHOPLD " +
            "  AND gc.MOMDATASTATE = '0' " +
            "WHERE " +
            "  sc.MOMJOBNUMBER =? " +
            "  AND sc.MOMPARTSDRAWINGNUMBER =? " +
            "  AND sc.HASDELETED = '0'";

    public static final String queryProcessNo="select DISTINCT " +
            "a.ASSEMBLYBATCHNO  assembly_batch_no " +
            " from  " +
            " DGMOMPTWELDQCTASK a " +
            "LEFT JOIN DGMOMPTDGMOMGLYJYZZJY b on a.QCSTANDARDID=b.id " +
            "LEFT JOIN DGMOMPTDGMOMGLLJTSJT c on a.GROOVEPICID=c.id " +
            "LEFT JOIN DGMOMPTDGMOMGLLJTSJT c1 on a.WELDPICID=c1.id " +
            "where  " +
            " QCTASKTYPE in ( '1','7','8','9') " +
            " and a.ASSEMBLYBATCHNO is not null ";
}
