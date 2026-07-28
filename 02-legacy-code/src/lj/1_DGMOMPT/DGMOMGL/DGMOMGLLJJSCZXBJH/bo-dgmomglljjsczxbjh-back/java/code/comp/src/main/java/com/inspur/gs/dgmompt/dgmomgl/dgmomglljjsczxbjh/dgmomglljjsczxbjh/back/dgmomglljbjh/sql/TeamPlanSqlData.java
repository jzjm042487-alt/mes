package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.sql;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.LoginPersonInfo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;

/**
 * 油包、水压计划sql
 * @author LJ
 * @date 2023/12/14$
 * @see
 */
public class TeamPlanSqlData {
    public String getTeamPlanDetailSql() {
        StringBuilder sql = new StringBuilder("SELECT  " +
                "  er.id,  " +
                "  er.COMPONENTDRAWINGNUMBER COMPONENTNO,nvl(er.isShipped,0)  isShipped,  " +
                "  SUBSTR( er.COMPONENTDRAWINGNAME, INSTR( er.COMPONENTDRAWINGNAME, ']', 1 ) + 1 ) COMPONENTNAME,  " +
                "  SUM( xbk.MOMNUMBER ) MOMINVENTORYQUANTITY ,  " +
                "  bat.BATCHNO," +
                "  bat.YBSYSTATUS," +
                " nt.GYBZ " +
//                " xbk.MOMMATERIALFORM   " +
                "FROM  " +
                "  DGMOMPTCOMPONENTORDER er  " +
                "  LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl ON gl.id = er.PARTORDERPLANID   " +
                "  AND gl.HASDELETED = '0'  " +
                "  LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat ON bat.COMPONENTORDERID=er.id  " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJEJKGLXBK xbk ON xbk.MOMDATASTATE = '0'   " +
                "  AND xbk.MOMJOBNUMBER = er.JOBNUMBER   " +
                "  AND xbk.MOMCOMPONENTDRAWINGNO = er.PARTSDRAWINGNUMBER   " +
                "  AND xbk.MOMPARTDRAWINGNUMBER = er.COMPONENTDRAWINGNUMBER   " +
                "  AND xbk.MOMMATERIALFORM IN ( '2', '3', '4', '5' )   " +
                "  AND bat.BATCHNO=xbk.MomBatchNo " +
                "  AND xbk.MOMNUMBER>0" +
                "  LEFT JOIN DGMOMPTDGFGMCOMPONENT nt on nt.id=er.COMPONENTGID " +
                "WHERE  " +
                "  er.HASDELETED = '0'   " +
                "  AND er.COMPONENTDRAWINGNAME LIKE '%管屏%'   " +
                "  AND gl.id =?   " +
                " AND (er.LJLB not in('次大屏','小屏','管段','管圈','弯管','孔组件') or er.LJLB IS NULL) " +
//                "  AND er.LJLB IS NULL " +
                "GROUP BY  " +
                "  er.id,  " +
                "  er.COMPONENTDRAWINGNUMBER,  " +
                "  er.COMPONENTDRAWINGNAME,  " +
                "  er.isShipped,  " +
                "  bat.BATCHNO," +
                "  bat.YBSYSTATUS," +
                "  nt.GYBZ," +
                "  xbk.MOMMATERIALFORM   " +
                "ORDER BY  " +
                "  to_number(  " +
                "    SUBSTR(  " +
                "      er.COMPONENTDRAWINGNUMBER,  " +
                "      INSTR( er.COMPONENTDRAWINGNUMBER, '-', 1, 1 ) + 1,  " +
                "      INSTR( er.COMPONENTDRAWINGNUMBER, '-', 1, 2 ) - INSTR( er.COMPONENTDRAWINGNUMBER, '-', 1, 1 ) - 1   " +
                "    )   " +
                "  ) ,TO_NUMBER(regexp_replace(bat.BATCHNO,'#','')) ASC" +
                "");
        return sql.toString();
    }
    public String getQCTaskIdSql() {
        StringBuilder sql = new StringBuilder("select QCFORMTEMPLATEID from DGMOMPTWELDQCTASK where  QCFORMTEMPLATENAME like '%103分厂管子水压和通球记录%' ");
        return sql.toString();
    }
    public String getQCTaskIdSql101() {
        StringBuilder sql = new StringBuilder("select QCFORMTEMPLATEID from DGMOMPTWELDQCTASK where  QCTASKTYPE = '2'");
        return sql.toString();
    }
    public String getTeamPlanProcessSql() {
//        StringBuilder sql=new StringBuilder("SELECT DISTINCT " +
//                " er.id, " +
//                " bz.MOMPROCESSTEMPLATENAME PROCESSNAME, " +
//                " er.PRODUCTIONSTATUS planstatus, " +
//                " to_char( jh.momendtime, 'yyyy-mm-dd' ) momendtime," +
//                " jh.MOMCOMPHEADCOUNT MOMHEADCOMPLETEDQUANTITY  " +
//                "FROM " +
//                " DGMOMPTDISPATCHORDER er " +
//                " LEFT JOIN DGMOMPTDGMOMGLLJJSCZXBJH jh ON jh.MOMDISPATCHLISTID = er.id " +
//                " LEFT JOIN DGMOMPTDGMOMGLLJBZGXMB bz ON bz.MOMDATASTATE = '0' " +
//                " LEFT JOIN DGMOMPTDGMOMGLLJBZGXMXB mx ON mx.parentid = bz.id  " +
//                "WHERE " +
//                " er.BATCHCOMPONENTORDERID = ( SELECT id FROM DGMOMPTCOMPONENTBATCHORDER WHERE COMPONENTORDERID = ? AND BATCHNO LIKE '%' || ? || '%' )  " +
//                " AND ( " +
//                "  bz.MOMPROCESSTEMPLATENAME = '气割'  " +
//                "  OR bz.MOMPROCESSTEMPLATENAME = '加工坡口'  " +
//                "  OR bz.MOMPROCESSTEMPLATENAME = '水压试验'  " +
//                "  OR bz.MOMPROCESSTEMPLATENAME = '油包'  " +
//                "  OR bz.MOMPROCESSTEMPLATENAME = '发运'  " +
//                " )  " +
//                " AND mx.momprocesscode = er.PROCESSNO");
        StringBuilder sql = new StringBuilder("SELECT * from (SELECT DISTINCT " +
                " er.id, " +
                " er.BATCHCOMPONENTORDERID momCompBatchOrderId, " +
                " er.PRODUCTIONSTATUS planstatus, " +
                " to_char( jh.momendtime, 'yyyy-mm-dd' ) momendtime," +
                " jh.MOMCOMPHEADCOUNT MOMHEADCOMPLETEDQUANTITY,  " +
                " CASE  " +
                "  er.PROCESSNO   " +
                "  WHEN 'M672151300' THEN  " +
                "  '油漆'   " +
                "  WHEN 'M821101300' THEN  " +
                "  '水压试验'   " +
                "  WHEN 'M238051303' THEN  " +
                "  '气割'   " +
                "  WHEN 'M315201302' THEN  " +
                "  '加工坡口'   " +
                "  WHEN 'M852151300' THEN  " +
                "  '包装'   " +
                "  END AS PROCESSNAME, " +
                " ROW_NUMBER() OVER (PARTITION BY er.PROCESSNO ORDER BY er.MOMCREATEEDIT_CREATEDON DESC) as rn " +
                "FROM " +
                " DGMOMPTDISPATCHORDER er " +
                " LEFT JOIN DGMOMPTDGMOMGLLJJSCZXBJH jh ON jh.MOMDISPATCHLISTID = er.id and jh.momdatastate='0' " +
                " LEFT JOIN DGMOMPTDGMOMGLSYMZZPPZ pz ON pz.MOMDATASTATE = '0'  " +
                " LEFT JOIN DGMOMPTDGYJYSTANDARDPROCESS gx ON pz.MOMSTANDARDPROCESSID=gx.id  " +
                "WHERE " +
                " er.BATCHCOMPONENTORDERID = ( SELECT id FROM DGMOMPTCOMPONENTBATCHORDER WHERE COMPONENTORDERID = ? AND BATCHNO =  ?||'#' and hasdeleted='0')  " +
                "  AND PZ.MOMFACTORYID in ( " + LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId() + ")" +
                " and  gx.MOMPROCESSCODE=er.PROCESSNO and er.MOMWORKSHOPLD=pz.momfactoryid and er.hasdeleted='0' ) t where t.PROCESSNAME is not null and t.rn = 1" +
                " order by decode  " +
                "  (PROCESSNAME,  " +
                " '气割', 1,  " +
                " '加工坡口', 2,  " +
                " '水压试验', 3,  " +
                " '油漆', 4,  " +
                " '包装', 5 " +
                " ) " );
        return sql.toString();

    }

    public String getHeadCountSql() {
        StringBuilder sql = new StringBuilder("SELECT " +
                " SUM(HEADCOUNT) HEADCOUNT  " +
                "FROM " +
                " ( " +
                " SELECT " +
                "  MOMREQUIREDNUMBER*2/MOMSCREENNUMBER  HEADCOUNT" +
                " FROM " +
                "  DGMOMPTCOMPONENTORDER er, " +
                "  DGMOMPTDGMOMGLLXLLDZDH dh  " +
                " WHERE " +
                "  er.id = ?  " +
                "  AND er.JOBNUMBER = dh.MOMJOBNUMBER  " +
                "  AND er.PARTSDRAWINGNUMBER = dh.MOMPARTDRAWINGNO  " +
                "   AND er.COMPONENTDRAWINGNUMBER = dh.MOMCOMPONENTDRAWINGNO  " +
                "  AND dh.MOMDATASTATE='0' " +
                " AND dh.momholeassemblyno IS NULL and dh.MomRootId IS NULL  and (dh.IsAssemblyPipe IS NULL or dh.IsAssemblyPipe = '0') "+
                "  AND er.HASDELETED='0' " +
                " ) er");
        return sql.toString();
    }

    public String getTubeQty() {
        return "select count(*) from DGMOMPTDISPATCHORDER where jobnumber=? and partsdrawingnumber=? and processno=? and hasdeleted='0'";
    }

    public String getSYDetailSql(String type) {
        StringBuilder sql = new StringBuilder("SELECT DISTINCT " +
                " bat.BATCHNO, " +
                " er.COMPONENTDRAWINGNUMBER, " +
                " er.qty, " +
                " er.FINISHEDNUM " +
                "FROM DGMOMPTDISPATCHORDER er " +
                "         left join DGMOMPTCOMPONENTBATCHORDER BAT on er.BATCHCOMPONENTORDERID = bat.id " +
                "         LEFT JOIN DGMOMPTDGMOMGLLJEJKGLXBK XBK ON XBK.MOMBATCHPRODUCTIONORDERID = BAT.ID " +
                "         LEFT JOIN DGMOMPTDGMOMGLSYMZZPPZ PZ ON PZ.MOMFACTORYID = BAT.MOMWORKSHOPLD " +
                "         left join DGMOMPTDGYJYSTANDARDPROCESS es on es.id = pz.MOMSTANDARDPROCESSID " +
                "WHERE BAT.HASDELETED = '0' " +
                "  AND PZ.MOMPROCESSTYPE = '2' " +
                "  AND XBK.MOMNUMBER > 0 " +
                "  and er.PROCESSNO = es.MOMPROCESSCODE " +
                "  AND PZ.MOMFACTORYID in ( " + LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId() + ")" +
                "  AND XBK.MOMMATERIALFORM IN " +
                "      (SELECT DISTINCT (MOMZZPFORM) FROM DGMOMPTDGMOMGLSYMZZPPZ WHERE MOMDATASTATE = 0 AND MOMPROCESSTYPE = '2') " +
                "  AND pz.MOMDATASTATE = '0' " +
                "  AND er.HASDELETED = '0'");
        return "";
    }

    public String getSYFirstSql(String momType, String jobNumber, String partDrawNo,String batNo,String compDrawNo,String type,String status) {
        StringBuilder sql = new StringBuilder(
                " FROM " +
                        " DGMOMPTDGMOMGLSYMZZPPZ pz " +
                        " LEFT JOIN DGMOMPTDGYJYSTANDARDPROCESS es ON pz.MOMSTANDARDPROCESSID = es.ID " +
                        " LEFT JOIN DGMOMPTDISPATCHORDER er ON es.MOMPROCESSCODE = er.PROCESSNO " +
                        " LEFT JOIN DGMOMPTDGMOMGLLJEJKGLXBK xbk ON er.BATCHCOMPONENTORDERID = xbk.MOMBATCHPRODUCTIONORDERID"+
                        " WHERE" +
                        "   PZ.MOMPROCESSTYPE = '" + momType + "'" +
                        "  AND XBK.MOMMATERIALFORM IN ( SELECT DISTINCT ( MOMZZPFORM ) FROM DGMOMPTDGMOMGLSYMZZPPZ WHERE MOMDATASTATE = 0 AND MOMPROCESSTYPE = '" + momType + "' " +
                        "  AND MOMFACTORYID IN( " + LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId() + ") )" +
//                        "  and er.PRODUCTIONSTATUS=0 " +
                        "  AND XBK.MOMDATASTATE='0' " +
                        "  AND PZ.MOMDATASTATE='0'" +
                        "  AND ER.PROCESSNO=ES.MOMPROCESSCODE" +
                        "  AND PZ.MOMFACTORYID IN( " + LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId() + ")" +
                        "  ");
        if (StringUtils.isNotEmpty(jobNumber)) {
            sql.append(" AND xbk.MOMJOBNUMBER like'%" + jobNumber + "%'");
        }
        if (StringUtils.isNotEmpty(partDrawNo)) {
            sql.append(" AND xbk.MOMCOMPONENTDRAWINGNO like'%" + partDrawNo + "%'");
        }
        if (StringUtils.isNotEmpty(batNo)) {
            sql.append(" AND xbk.MOMBATCHNO like'%" + batNo + "%'");
        }
        if (StringUtils.isNotEmpty(compDrawNo)) {
            sql.append(" AND er.COMPONENTDRAWINGNUMBER like'%" + compDrawNo + "%'");
        }
        if("0".equals(status)){
            sql.append("  and er.PRODUCTIONSTATUS=0 AND xbk.MOMNUMBER>0 ");
        }else {
            sql.append(" and er.PRODUCTIONSTATUS=2 ");
        }
        if ("0".equals(type)) {

            sql.insert(0, "SELECT  " +
                    " XBK.MOMJOBNUMBER JOBNUMBER," +
                    " XBK.MOMCOMPONENTDRAWINGNO PARTNO," +
                    " er.PROCESSNO, " +
                    " ER.QTY  MOMPLANQUANTITY," +
                    " ER.FINISHEDNUM MOMCOMPLETEDQUANTITY," +
                    " row_number ( ) over ( PARTITION BY xbk.MOMBATCHPRODUCTIONORDERID ORDER BY xbk.MOMJOBNUMBER ) rn  ");
            sql.insert(0,"select " +
                    "JOBNUMBER, " +
                    " PARTNO, " +
                    " PROCESSNO, " +
                    " SUM( MOMPLANQUANTITY ) MOMPLANQUANTITY, " +
                    " SUM( MOMCOMPLETEDQUANTITY ) MOMCOMPLETEDQUANTITY, " +
                    " (select count(*) from DGMOMPTDISPATCHORDER where jobnumber=t.JOBNUMBER and partsdrawingnumber=t.PARTNO and processno=t.PROCESSNO and hasdeleted='0') TubeQty " +
                    " from ( ");

            sql.append(" )t where t.rn = 1 GROUP BY " +
                    " JOBNUMBER, " +
                    " PARTNO, " +
                    " PROCESSNO");
            sql.insert(0,"select " +
                    " * " +
                    " from ( ");
            if("0".equals(status)){
                sql.append(" )n where MOMPLANQUANTITY>MOMCOMPLETEDQUANTITY   ");
            }else {
                sql.append(" )n where  MOMCOMPLETEDQUANTITY >0");
            }
        } else if ("1".equals(type)) {
            sql.insert(0, "SELECT " +
                    " er.id did," +
//                    " bat.id," +
                    " xbk.id xid," +
                    " xbk.MOMBATCHNO BATCHNO, " +
                    " er.COMPONENTDRAWINGNUMBER COMPONENTNO, " +
                    " er.qty MOMPLANQUANTITY, " +
                    " er.FINISHEDNUM MOMCOMPLETEDQUANTITY," +
                    " nvl(xbk.QUALIFIED,'1') eligibility," +
                    " row_number ( ) over ( PARTITION BY xbk.MOMBATCHPRODUCTIONORDERID ORDER BY xbk.MOMJOBNUMBER ) rn  ");
            sql.insert(0, "SELECT " +
                    " did," +
//                    " bat.id," +
                    " xid," +
                    " BATCHNO, " +
                    " COMPONENTNO, " +
                    " MOMPLANQUANTITY, " +
                    "  MOMCOMPLETEDQUANTITY,ELIGIBILITY from (");
            sql.append(" )t where t.rn = 1 ");
            if("0".equals(status)){
                sql.append("and MOMPLANQUANTITY>MOMCOMPLETEDQUANTITY ");
            }
            else {
                sql.append(" and  MOMCOMPLETEDQUANTITY>0");
            }
            sql.append(" order by to_number(regexp_replace(BATCHNO,'#','')) ");
        }
        return sql.toString();
    }

    public String getSYFirstSql101(String momType, String jobNumber, String partDrawNo,String batNo,String compDrawNo,String type,String status) {
        StringBuilder sql = new StringBuilder(
                " FROM " +
                        " DGMOMPTDGMOMGLSYMZZPPZ pz " +
                        " LEFT JOIN DGMOMPTDGYJYSTANDARDPROCESS es ON pz.MOMSTANDARDPROCESSID = es.ID " +
                        " LEFT JOIN DGMOMPTDISPATCHORDER er ON es.MOMPROCESSCODE = er.PROCESSNO " +
                        " LEFT JOIN DGMOMPTDGMOMGLLJEJKGLXBK xbk ON er.BATCHCOMPONENTORDERID = xbk.MOMBATCHPRODUCTIONORDERID"+
                        " WHERE" +
                        "   PZ.MOMPROCESSTYPE = '" + momType + "'" +
                        "  AND XBK.MOMMATERIALFORM IN ( SELECT DISTINCT ( MOMZZPFORM ) FROM DGMOMPTDGMOMGLSYMZZPPZ WHERE MOMDATASTATE = 0 AND MOMPROCESSTYPE = '" + momType + "' " +
                        "  AND MOMFACTORYID ='27c506db-db09-4e6d-a44e-02eaa9eb41e6' )" +
//                        "  and er.PRODUCTIONSTATUS=0 " +
                        "  AND XBK.MOMDATASTATE='0' " +
                        "  AND PZ.MOMDATASTATE='0'" +
                        "  AND ER.PROCESSNO=ES.MOMPROCESSCODE" +
                        "  AND PZ.MOMFACTORYID ='27c506db-db09-4e6d-a44e-02eaa9eb41e6'" +
                        "  AND xbk.MOMNUMBER>0");

        if (StringUtils.isNotEmpty(jobNumber)) {
            sql.append(" AND xbk.MOMJOBNUMBER like'%" + jobNumber + "%'");
        }
        if (StringUtils.isNotEmpty(partDrawNo)) {
            sql.append(" AND xbk.MOMCOMPONENTDRAWINGNO like'%" + partDrawNo + "%'");
        }
        if (StringUtils.isNotEmpty(batNo)) {
            sql.append(" AND xbk.MOMBATCHNO like'%" + batNo + "%'");
        }
        if (StringUtils.isNotEmpty(compDrawNo)) {
            sql.append(" AND er.COMPONENTDRAWINGNUMBER like'%" + compDrawNo + "%'");
        }
        if("0".equals(status)){
            sql.append("  and er.PRODUCTIONSTATUS=0 ");
        }else {
            sql.append(" and er.PRODUCTIONSTATUS=2 ");
        }
        if ("0".equals(type)) {

            sql.insert(0, "SELECT  " +
                    " XBK.MOMJOBNUMBER JOBNUMBER," +
                    " XBK.MOMCOMPONENTDRAWINGNO PARTNO," +
                    " er.PROCESSNO, " +
                    " ER.QTY  MOMPLANQUANTITY," +
                    " ER.FINISHEDNUM MOMCOMPLETEDQUANTITY," +
                    " row_number ( ) over ( PARTITION BY xbk.MOMBATCHPRODUCTIONORDERID ORDER BY xbk.MOMJOBNUMBER ) rn  ");
            sql.insert(0,"select " +
                    "JOBNUMBER, " +
                    " PARTNO, " +
                    " PROCESSNO, " +
                    " SUM( MOMPLANQUANTITY ) MOMPLANQUANTITY, " +
                    " SUM( MOMCOMPLETEDQUANTITY ) MOMCOMPLETEDQUANTITY " +
                    " from ( ");

            sql.append(" )t where t.rn = 1 GROUP BY " +
                    " JOBNUMBER, " +
                    " PARTNO, " +
                    " PROCESSNO");
            sql.insert(0,"select " +
                    " * " +
                    " from ( ");
            if("0".equals(status)){
                sql.append(" )n where MOMPLANQUANTITY>MOMCOMPLETEDQUANTITY   ");
            }else {
                sql.append(" )n where  MOMCOMPLETEDQUANTITY >0");
            }
        } else if ("1".equals(type)) {
            sql.insert(0, "SELECT " +
                    " er.id did," +
//                    " bat.id," +
                    " xbk.id xid," +
                    " xbk.MOMBATCHNO BATCHNO, " +
                    " er.COMPONENTDRAWINGNUMBER COMPONENTNO, " +
                    " er.qty MOMPLANQUANTITY, " +
                    " er.FINISHEDNUM MOMCOMPLETEDQUANTITY," +
                    " nvl(xbk.QUALIFIED,'1') eligibility," +
                    " row_number ( ) over ( PARTITION BY xbk.MOMBATCHPRODUCTIONORDERID ORDER BY xbk.MOMJOBNUMBER ) rn  ");
            sql.insert(0, "SELECT " +
                    " did," +
//                    " bat.id," +
                    " xid," +
                    " BATCHNO, " +
                    " COMPONENTNO, " +
                    " MOMPLANQUANTITY, " +
                    " MOMCOMPLETEDQUANTITY," +
                    " ELIGIBILITY from (");
            sql.append(" )t where t.rn = 1 ");
            if("0".equals(status)){
                sql.append("and MOMPLANQUANTITY>MOMCOMPLETEDQUANTITY ");
            }
            else {
                sql.append(" and  MOMCOMPLETEDQUANTITY>0");
            }
            sql.append(" order by to_number(regexp_replace(BATCHNO,'#','')) ");
        }
        return sql.toString();
    }


    public String getStartTimeSql() {
        StringBuilder sql = new StringBuilder("SELECT" +
                " TO_CHAR(MOMCREATEEDIT_CREATEDON,'yyyy-mm-dd') MOMSTARTTIME " +
                "FROM" +
                " ( SELECT * FROM DGMOMPTDGMOMGLLJJSCZXBJH WHERE MOMPARTORDERID = ? ORDER BY MOMCREATEEDIT_CREATEDON ASC ) " +
                "WHERE" +
                " ROWNUM =1 ");
        return sql.toString();
    }

    public String getEndTimeSql() {
        StringBuilder sql = new StringBuilder("SELECT" +
                " TO_CHAR(MOMENDTIME,'yyyy-mm-dd') MOMENDTIME " +
                "FROM" +
                " ( SELECT * FROM DGMOMPTDGMOMGLLJJSCZXBJH WHERE MOMPARTORDERID = ? ORDER BY MOMENDTIME DESC ) " +
                "WHERE" +
                " ROWNUM =1 ");
        return sql.toString();
    }

    public String getInventoryQuantitySql() {
        StringBuilder sql = new StringBuilder("SELECT " +
                " SUM(qty) " +
                "FROM " +
                " DGMOMPTCOMPONENTBATCHORDER " +
                " WHERE  " +
                " COMPONENTORDERID in (select id from DGMOMPTCOMPONENTORDER where PARTORDERPLANID=? " +
//                " AND LJLB IS NULL " +
                " AND (LJLB not in('次大屏','小屏','管段','管圈','弯管','孔组件') or LJLB IS NULL) " +
                " and COMPONENTDRAWINGNAME LIKE '%管屏%' ) " +
                " AND HASDELETED='0' ");
        return sql.toString();
    }

    public String getCompQtySql() {
        StringBuilder sql = new StringBuilder("SELECT " +
                " SUM(MOMCOMPLETEDQUANTITY)  " +
                "FROM " +
                " DGMOMPTDGMOMGLLJJSCZXBJH  " +
                "WHERE " +
                " MOMPARTORDERID = ? " +
                " AND MOMDATASTATE='0' and MOMTYPE='5' ");
        return sql.toString();
    }

}
