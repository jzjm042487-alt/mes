package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.FixedWelding2;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.StringUtils;

import java.math.BigDecimal;

public class FixedWelding2Sql {



    public static StringBuilder queryPartNumber(DgMomDispatchorder dgMomDispatchorder) {

        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   scgl.ID as PARTORDERPLANID,   " +
                "   scgl.MOMPARTSDRAWINGNUMBER as PARTSDRAWINGNUMBER,   " +
                "   scgl.MOMPARTSDRAWINGNAME as PARTSDRAWINGNAME,   " +
                "   scgl.SSBJID," +
                "   scgl.MOMPROJECTNAME," +
                "   scgl.MOMPROJECTPLAN    " +
                " FROM   " +
                "   DGMOMPTDGMOMGLCLFSCGL scgl    " +
                " WHERE   " +
//              "   scgl.SSBJID IS NOT NULL    " +
                "    scgl.HASDELETED = 0    " +
                "   AND MOMJOBNUMBER = '" + dgMomDispatchorder.getJOBNUMBER() + "'  ");
        sql.append("  ORDER BY scgl.MOMPARTSDRAWINGNUMBER ");
        return sql;
    }

    public static StringBuilder queryComponentInfo(DgMomDispatchorder dgMomDispatchorder) {
        StringBuilder sql = new StringBuilder(" SELECT com.ID, " +
                "  com.SEQNO, " +
                "  com.DRAWING AS COMPONENTDRAWINGNUMBER, " +
                "  com.COMPNAME AS COMPONENTDRAWINGNAME, " +
                "  com.MRL, " +
                "  com.WALLTHICK, " +
                "  com.DIAMETER  " +
                " FROM " +
                "  DGMOMPTDGFGMCOMPONENT com  " +
                " WHERE " +
                "  com.SSBJGUID = '" + dgMomDispatchorder.getSSBJID() + "' " +
                "  AND com.ISDELETE = 0 " +
                "  AND com.DRAWING = '" + dgMomDispatchorder.getCOMPONENTDRAWINGNUMBER() + "'  " +
                "  AND ( com.COMPNAME LIKE '%管子%' OR com.COMPNAME LIKE '%钢管%' OR com.COMPNAME LIKE '%内螺纹管%' )  " +
                "  ORDER BY ZJLXH ");
        return sql;
    }

    public static StringBuilder queryComponentInfo22(DgMomDispatchorder dgMomDispatchorder) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "    bom.MOMLEVELCODE    " +
                " FROM   " +
                "    DGMOMPTDGFGMCOMPONENT com   " +
                "    LEFT JOIN DGMOMPTDGFGMBOM bom ON bom.MOMCOMPONENTGID = com.ID    " +
                " WHERE   " +
                "    com.ISDELETE = '0'    " +
                "    AND bom.MOMDATASTATE = '0'    " +
                "    AND com.DRAWING = '" + dgMomDispatchorder.getCOMPONENTDRAWINGNUMBER() + "'    " +
                "    AND com.SSBJGUID = '" + dgMomDispatchorder.getSSBJID() + "'    " +
                "    AND com.COMPNAME LIKE '%管屏%'   " +
//                "    AND LENGTH(bom.MOMLEVELCODE) = '10'" +
                " ");
        return sql;
    }


    public static StringBuilder queryComponentInfo33(DgMomDispatchorder dgMomDispatchorder) {
        StringBuilder sql = new StringBuilder(" SELECT     " +
                "     com.ID,     " +
                "     com.SEQNO,     " +
                "     com.DRAWING AS COMPONENTDRAWINGNUMBER,     " +
                "     com.COMPNAME AS COMPONENTDRAWINGNAME,     " +
                "     com.MRL,     " +
                "     com.WALLTHICK,     " +
                "     com.DIAMETER      " +
                " FROM     " +
                "     DGMOMPTDGFGMCOMPONENT com     " +
                "     LEFT JOIN DGMOMPTDGFGMBOM bom ON bom.MOMCOMPONENTGID = com.ID      " +
                " WHERE     " +
                "     com.ISDELETE = '0'      " +
                "     AND bom.MOMDATASTATE = '0'      " +
                "     AND bom.MOMLEVELCODE LIKE '" + dgMomDispatchorder.getMOMLEVELCODE() + "____%'      " +
                "     AND com.SSBJGUID = '" + dgMomDispatchorder.getSSBJID() + "'      " +
                "     AND ( com.COMPNAME LIKE '%管子%' OR com.COMPNAME LIKE '%钢管%' OR com.COMPNAME LIKE '%内螺纹管%' ) " +
                "     and rownum = 1 ");
        return sql;
    }

    public static StringBuilder queryJobNumber(DgMomDispatchorder dgMomDispatchorder) {

        StringBuilder sql = new StringBuilder("  SELECT DISTINCT  " +
                "   scgl.MOMJOBNUMBER  AS JOBNUMBER" +
//                ",  " +
//                "   scgl.MOMPROJECTNAME AS PROJECTNAME   " +
                " FROM  " +
                "   DGMOMPTDGMOMGLCLFSCGL scgl   " +
                " WHERE  " +
                "   scgl.HASDELETED = 0  ");
        if (StringUtils.isNotEmpty(dgMomDispatchorder.getJOBNUMBER())) {
            sql.append(" and scgl.MOMJOBNUMBER like '%" + dgMomDispatchorder.getJOBNUMBER() + "%' ");
            sql.append(" AND ROWNUM <= 500 ");
        } else {
            sql.append(" AND ROWNUM <= 100 ");
        }
        sql.append("  ORDER BY scgl.MOMJOBNUMBER ");
        return sql;
    }


    public static StringBuilder queryComponentInfo2(DgMomDispatchorder dgMomDispatchorder) {
        StringBuilder sql = new StringBuilder(" SELECT com.ID, " +
                "  com.SEQNO, " +
                "  com.DRAWING AS COMPONENTDRAWINGNUMBER, " +
                "  com.COMPNAME AS COMPONENTDRAWINGNAME, " +
                "  com.MRL, " +
                "  com.WALLTHICK, " +
                "  com.DIAMETER  " +
                " FROM " +
                "  DGMOMPTDGFGMCOMPONENT com  " +
                " WHERE " +
                "  com.SSBJGUID = '" + dgMomDispatchorder.getSSBJID() + "' " +
                "  AND com.ISDELETE = 0 " +
                "  AND com.DRAWING = '" + dgMomDispatchorder.getCOMPONENTDRAWINGNUMBER() + "'  " +
                "  AND ( com.COMPNAME LIKE '%管子%' OR com.COMPNAME LIKE '%钢管%' OR com.COMPNAME LIKE '%内螺纹管%' )  " +
                "  ORDER BY ZJLXH ");
        return sql;
    }


    public static StringBuilder queryComponentNumber(DgMomDispatchorder dgMomDispatchorder) {
        StringBuilder sql = new StringBuilder(" SELECT com.ID, " +
                "  com.SEQNO, " +
                "  com.DRAWING AS COMPONENTDRAWINGNUMBER, " +
                "  com.COMPNAME AS COMPONENTDRAWINGNAME, " +
                "  com.MRL, " +
                "  com.WALLTHICK, " +
                "  com.DIAMETER  " +
                " FROM " +
                "  DGMOMPTDGFGMCOMPONENT com  " +
                " WHERE " +
                "  com.SSBJGUID = '" + dgMomDispatchorder.getSSBJID() + "' " +
                "  AND com.ISDELETE = 0 " +
                "  and com.COMPNAME LIKE '%管屏%' " +
                "  ORDER BY ZJLXH " +
                "");
        return sql;
    }

    public static StringBuilder queryGqComponentNumber(DgMomDispatchorder dgMomDispatchorder) {
        StringBuilder sql = new StringBuilder(" SELECT com.ID, " +
                "  com.SEQNO, " +
                "  com.DRAWING AS COMPONENTDRAWINGNUMBER, " +
                "  com.COMPNAME AS COMPONENTDRAWINGNAME, " +
                "  com.MRL, " +
                "  com.WALLTHICK, " +
                "  com.DIAMETER,com.uda8  " +
                " FROM " +
                "  DGMOMPTDGFGMCOMPONENT com  " +
                " WHERE " +
                "  com.SSBJGUID = '" + dgMomDispatchorder.getSSBJID() + "' " +
                "  AND com.ISDELETE = 0 " +
                "  and com.ljlb = '管圈' " +
                "  ORDER BY ZJLXH " +
                "");
        return sql;
    }

    public static StringBuilder queryWeldingProcedure(DgMomDispatchorder dgMomDispatchorder) {
        StringBuilder sql = new StringBuilder("  SELECT " +
                "  gjgx.ID, " +
                "  gjgx.MOMPROCESSNAME  " +
                " FROM " +
                "  DGMOMPTDGMOMGLLJJCSJGXGL gjgx  " +
                " WHERE " +
                "  gjgx.MOMDATASTATE = 0  " +
                "  AND gjgx.MOMPROCESSNAME LIKE '%固定焊%'  " +
                "  AND gjgx.MOMEFFECTIVEWORKSHOP = " +
                "  ( SELECT ID FROM DGMOMPTGCJMSYMGCGL WHERE MOMFACTORYNAME_CHS LIKE '%103%' )  ");
        return sql;
    }

    public static StringBuilder insertDgMomDispatchorderSql(DgMomDispatchorder dgMomDispatchorder) {
        StringBuilder sql = new StringBuilder(" insert into dgmomptdispatchorder " +
                "(ID,  " +
                "COMPONENTDRAWINGNUMBER,  " +
                "COMPONENTGID,  " +
                "HASDELETED,  " +
                "JOBNUMBER,  " +
                "MOMCREATEEDIT_CREATEDBY,  " +
                "MOMCREATEEDIT_CREATEDON,  " +
                "MOMWORKSHOPLD,  " +
                "PARTORDERPLANID,  " +
                "PARTSDRAWINGNAME,  " +
                "PARTSDRAWINGNUMBER,  " +
                "PROCESSNAME,  " +
                "PROJECTNAME,  " +
                "QTY,  " +
                "ROUTINGDETAILID,  " +
                "REMARK,  " +
                "COMPONENTTYPE,  " +
                "MRL,  " +
                "WALLTHICK,  " +
                "DIAMETER," +
                "MOMTASKGROUP," +
                "APSCURRENTNUM," +
                "DISPATCHTYPE," +
                "CHECKSTATUS,MOMLONG,MOMWIDTH,MOMHEIGHT,PRODUCTIONSTATUS) " +
                " values " +
                "(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ");
        return sql;
    }


    public static StringBuilder findWeldingTaskList(DgMomDispatchorder dgMomDispatchorder) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   dis.ID,   " +
                "   dis.COMPONENTDRAWINGNUMBER,   " +
                "   dis.COMPONENTGID,   " +
                "   dis.HASDELETED,   " +
                "   dis.JOBNUMBER,   " +
                "   dis.MOMCREATEEDIT_CREATEDBY,   " +
                "   TO_CHAR(dis.MOMCREATEEDIT_CREATEDON, 'yyyy-mm-dd hh24:mi:ss' )  as MOMCREATEEDITCREATED,   " +
                "   dis.MOMWORKSHOPLD,   " +
                "   dis.PARTORDERPLANID,   " +
                "   dis.PARTSDRAWINGNAME,   " +
                "   dis.PARTSDRAWINGNUMBER,   " +
                "   dis.PROCESSNAME,   " +
                "   dis.PROJECTNAME,   " +
                "   dis.QTY,   " +
                "   dis.ROUTINGDETAILID,   " +
                "   dis.REMARK,   " +
                "   dis.COMPONENTTYPE,   " +
                "   dis.MRL,   " +
                "   dis.WALLTHICK,   " +
                "   dis.DIAMETER,NVL(dis.FINISHEDNUM,0) as FINISHEDNUM," +
                "   dis.CHECKSTATUS," +
                "   dis.REASON," +
                "   dis.WASTEQTY, " +
                "   TO_CHAR(scgl.SCROLLPLANDATE, 'yyyy-mm-dd hh24:mi:ss' )  as SCROLLPLANDATESTR   " +
                " FROM   " +
                "   DGMOMPTDISPATCHORDER dis " +
                "   LEFT JOIN DGMOMPTDGMOMGLCLFSCGL scgl ON dis.PARTORDERPLANID = scgl.id     " +
                " WHERE   " +
                "   dis.COMPONENTTYPE = 8    " +
                "   AND dis.HASDELETED = 0  " +
                "   AND scgl.HASDELETED = 0   ");

        if (!StringUtils.isNull(dgMomDispatchorder.getJOBNUMBER())) {
            sql.append(" AND dis.JOBNUMBER like '%" + dgMomDispatchorder.getJOBNUMBER() + "%' ");
        }
        if (!StringUtils.isNull(dgMomDispatchorder.getPARTSDRAWINGNUMBER())) {
            sql.append(" AND dis.PARTSDRAWINGNUMBER like '%" + dgMomDispatchorder.getPARTSDRAWINGNUMBER() + "%' ");
        }
        if (!StringUtils.isNull(dgMomDispatchorder.getCOMPONENTDRAWINGNUMBER())) {
            sql.append(" AND dis.COMPONENTDRAWINGNUMBER like '%" + dgMomDispatchorder.getCOMPONENTDRAWINGNUMBER() + "%' ");
        }
        if (!StringUtils.isNull(dgMomDispatchorder.getCHECKSTATUS())) {
            sql.append(" AND dis.CHECKSTATUS in (" + StringUtils.conversionDataForIn(dgMomDispatchorder.getCHECKSTATUS()) + ") ");
        }
        //日期搜索
        if (!StringUtils.isNull(dgMomDispatchorder.getSCROLLPLANDATESTR1())) {
            sql.append(" and TO_CHAR(scgl.SCROLLPLANDATE, 'yyyy-MM' ) in (" + StringUtils.conversionDataForIn(dgMomDispatchorder.getSCROLLPLANDATESTR1()) + ") ");
        }
        sql.append(" order by dis.MOMCREATEEDIT_CREATEDON desc ");
        return sql;
    }

    public static StringBuilder updateDgMomDispatchorder() {
        StringBuilder sql = new StringBuilder(" update  dgmomptdispatchorder set checkstatus = ?,reason = ? where momtaskgroup = ? ");
        return sql;
    }

    public static StringBuilder findWeldingWorkStep(String routingdetailid) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   gxmx.ID,   " +
                "   process.MOMPROCESSNAME   " +
                " FROM   " +
                "   DGMOMPTDGMOMGLLJJCSJGXMX gxmx    " +
                "   LEFT JOIN DGMOMPTDGYJYSTANDARDPROCESS process ON process.id = gxmx.MOMPROCESSID   " +
                " WHERE   " +
                "   gxmx.MOMDATASTATE = 0    " +
                "   AND gxmx.PARENTID = '" + routingdetailid + "'   " +
                "   AND process.MOMDATASTATE = 0  ORDER BY process.MOMPROCESSCODE ");
        return sql;
    }

    public static StringBuilder findWeldingWorkStep1(String routingdetailid, String id) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   gxmx.ID,   " +
                "   process.MOMPROCESSNAME   " +
                " FROM   " +
                "   DGMOMPTDGMOMGLLJJCSJGXMX gxmx    " +
                "   LEFT JOIN DGMOMPTDGYJYSTANDARDPROCESS process ON process.id = gxmx.MOMPROCESSID   " +
                " WHERE   " +
                "   gxmx.MOMDATASTATE = 0    " +
                "   AND gxmx.PARENTID = '" + routingdetailid + "'   " +
                "   AND process.MOMDATASTATE = 0 " +
                "   and gxmx.ID = '" + id + "' ");
        return sql;
    }


    public static StringBuilder insertDgMomBgRecordsSql(DgMomBgRecords dgMomBgRecords) {
        StringBuilder sql = new StringBuilder(" insert into dgmomptdgmomglsczxbzbg (" +
                "ID," +
                "MOMPEPORTINGWORKER," +
                "MOMENDTIME," +
                "MOMDISPATCHORDER," +
                "MOMPARTID," +
                "MOMCOMPLETEDQUANTNO," +
                "MOMDISPATCHORDERDETAIL," +
                "MOMWELDINGNUMBER,MOMCOMPONENTORDERID,MOMBY2,MOMBY3,MOMBY4," +
                "MOMGDHMRL,MOMGDHDIAMETER,MOMGDHWALLTHICK,MOMBY5) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ");
        //dgMomBgRecords.getMOMGDHMRL(),dgMomBgRecords.getMOMGDHDIAMETER(),dgMomBgRecords.getMOMGDHWALLTHICK()
        return sql;
    }

    public static StringBuilder updateDispatchorderStatue() {
        StringBuilder sql = new StringBuilder(" update dgmomptdispatchorder " +
                " set finishednum = ? ," +
                " productionstatus = ? , checkstatus = ?  " +
                " where id = ?   ");
        return sql;
    }

    public static StringBuilder weldingTaskReportRecords(DgMomDispatchorder dgMomDispatchorder) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  bzbg.ID,  " +
                "  bzbg.MOMPEPORTINGWORKER,  " +
                "  TO_CHAR(bzbg.MOMENDTIME, 'yyyy-mm-dd hh24:mi:ss' ) as MOMENDTIMEWG,  " +
                "  bzbg.MOMDISPATCHORDER,  " +
                "  bzbg.MOMPARTID,  " +
                "  bzbg.MOMCOMPLETEDQUANTNO,  " +
                "  bzbg.MOMDISPATCHORDERDETAIL,  " +
                "  bzbg.MOMWELDINGNUMBER,  " +
                "  process.MOMPROCESSNAME,bzbg.MOMBY1,com.DRAWING as  COMPONENTDRAWINGNUMBER,bzbg.MOMBY5," +
                " bzbg.momby2, " +
                " bzbg.momby3, " +
                " bzbg.momby4   " +
                " FROM  " +
                "  DGMOMPTDGMOMGLSCZXBZBG bzbg  " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJJCSJGXMX gxmx ON gxmx.ID = bzbg.MOMDISPATCHORDERDETAIL  " +
                "  LEFT JOIN DGMOMPTDGYJYSTANDARDPROCESS process ON process.id = gxmx.MOMPROCESSID   " +
                "  LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON bzbg.MOMCOMPONENTORDERID = com.id " +
                " WHERE  " +
                "  bzbg.MOMDISPATCHORDER = '" + dgMomDispatchorder.getID() + "'   " +
                "  AND bzbg.MOMDATASTATE = 0  " +
                "  AND process.MOMDATASTATE = 0  " +
                "  AND gxmx.MOMDATASTATE = 0  ");
        if (dgMomDispatchorder != null) {
            if (StringUtils.isNotEmpty(dgMomDispatchorder.getCOMPONENTDRAWINGNUMBER())) {
                sql.append(" and com.DRAWING like '%" + dgMomDispatchorder.getCOMPONENTDRAWINGNUMBER() + "%' ");
            }
            if (StringUtils.isNotEmpty(dgMomDispatchorder.getMOMPEPORTINGWORKER())) {
                sql.append(" and bzbg.MOMPEPORTINGWORKER like '%" + dgMomDispatchorder.getMOMPEPORTINGWORKER() + "%' ");
            }
            //工序名称
            if (StringUtils.isNotEmpty(dgMomDispatchorder.getMOMPROCESSNAME())) {
                sql.append(" and process.MOMPROCESSNAME like '%" + dgMomDispatchorder.getMOMPROCESSNAME() + "%' ");
            }
        }
        sql.append("  order by bzbg.MOMENDTIME desc ");
        return sql;
    }


    public static StringBuilder weldingTaskReportRecordsMX(String id, String gbid) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  sum( bzbg.MOMCOMPLETEDQUANTNO ) AS FINISHEDNUM  " +
                " FROM  " +
                "  DGMOMPTDGMOMGLSCZXBZBG bzbg  " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJJCSJGXMX gxmx ON gxmx.ID = bzbg.MOMDISPATCHORDERDETAIL  " +
                "  LEFT JOIN DGMOMPTDGYJYSTANDARDPROCESS process ON process.id = gxmx.MOMPROCESSID   " +
                " WHERE  " +
                "  bzbg.MOMDISPATCHORDER = '" + id + "'   " +
                "  AND bzbg.MOMDISPATCHORDERDETAIL = '" + gbid + "'   " +
                "  AND bzbg.MOMDATASTATE = 0  " +
                "  AND process.MOMDATASTATE = 0  " +
                "  AND gxmx.MOMDATASTATE = 0  ");
        return sql;
    }


    public static StringBuilder weldingTaskReportRecordsMXI(String id, String gbid, String momcomponentorderid) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  bzbg.ID,  " +
                "  bzbg.MOMPEPORTINGWORKER,  " +
                "  TO_CHAR(bzbg.MOMENDTIME, 'yyyy-mm-dd hh24:mi:ss' ) as MOMENDTIMEWG,  " +
                "  bzbg.MOMDISPATCHORDER,  " +
                "  bzbg.MOMPARTID,  " +
                "  bzbg.MOMCOMPLETEDQUANTNO,  " +
                "  bzbg.MOMDISPATCHORDERDETAIL,  " +
                "  bzbg.MOMWELDINGNUMBER,  " +
                "  process.MOMPROCESSNAME   " +
                " FROM  " +
                "  DGMOMPTDGMOMGLSCZXBZBG bzbg  " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJJCSJGXMX gxmx ON gxmx.ID = bzbg.MOMDISPATCHORDERDETAIL  " +
                "  LEFT JOIN DGMOMPTDGYJYSTANDARDPROCESS process ON process.id = gxmx.MOMPROCESSID   " +
                " WHERE  " +
                "  bzbg.MOMDISPATCHORDER = '" + id + "'   " +
                "  AND bzbg.MOMDISPATCHORDERDETAIL = '" + gbid + "'   " +
                "  AND bzbg.MOMDATASTATE = 0  " +
                "  AND process.MOMDATASTATE = 0  " +
                "  AND gxmx.MOMDATASTATE = 0 " +
                "  and bzbg.momcomponentorderid = '" + momcomponentorderid + "' ");
        return sql;
    }

    public static StringBuilder insertDgMomBgRecordsMx() {
        StringBuilder sql = new StringBuilder(" insert into dgmomptdgmomhqybzbgdmx (" +
                "ID," +
                "MOMEMPLOYEEID," +
                "PARENTID," +
                "MOMCOMPLETEDQUANTNO,MOMBY1,MOMCREATEEDIT_CREATEDON,BGTYPE) values (?,?,?,?,?,?,?)  ");
        return sql;

    }

    public static StringBuilder findRepairReportRecordsList(String id, Integer cztype) {
        StringBuilder sql = new StringBuilder(" select  " +
                " ID," +
                " MOMEMPLOYEEID," +
                " PARENTID," +
                " MOMCOMPLETEDQUANTNO," +
                " MOMBY1,TO_CHAR(MOMCREATEEDIT_CREATEDON, 'yyyy-mm-dd hh24:mi:ss' ) as MOMCREATEEDITCREATED" +
                " from " +
                " dgmomptdgmomhqybzbgdmx " +
                " where " +
                " MOMDATASTATE = 0 " +
                " and PARENTID = '" + id + "' ");
        sql.append("and bgtype = '" + cztype + "' ");
        return sql;
    }

    public static StringBuilder findDgMomDispatchorderList(String id) {
        StringBuilder sql = new StringBuilder("  SELECT    " +
                "    count( 1 )     " +
                " FROM    " +
                "    (    " +
                "    SELECT    " +
                "        dis.momtaskgroup     " +
                "    FROM    " +
                "        DGMOMPTDISPATCHORDER dis     " +
                "    WHERE    " +
                "        dis.HASDELETED = 0     " +
                "        AND dis.momtaskgroup IN (" + StringUtils.conversionDataForIn(id) + ")     " +
                "        AND dis.CHECKSTATUS IN ( 0, 1, 2 )     " +
                "    GROUP BY    " +
                "    dis.momtaskgroup     " +
                "    )  ");
        return sql;
    }

    public static StringBuilder updateDgMomDispatchorderList(String id) {
        StringBuilder sql = new StringBuilder(" update  dgmomptdispatchorder " +
                "  set checkstatus = 1  " +
                "  where momtaskgroup in (" + StringUtils.conversionDataForIn(id) + ") ");
        return sql;
    }

    public static StringBuilder updateDgMomBgRecords(DgMomBgRecords dgMomBgRecords) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLSCZXBZBG " +
                " set " +
                " MOMBY1 = '" + dgMomBgRecords.getMOMBY1() + "'," +
                " MOMBY5 = '" + dgMomBgRecords.getMOMBY5() + "'   " +
                " where id = '" + dgMomBgRecords.getID() + "'  ");
        return sql;
    }

    public static StringBuilder findDgMomDispatchorderInfo(String id) {
        StringBuilder sql = new StringBuilder(" select " +
                " id,wasteqty,chnumber " +
                " from dgmomptdispatchorder " +
                " where id = '" + id + "' ");
        return sql;
    }

    public static StringBuilder updateSqlMomDispatchOrder() {
        StringBuilder sql = new StringBuilder(" update  dgmomptdispatchorder " +
                "  set wasteqty = ?  " +
                "  where id = ? ");
        return sql;
    }

    public static StringBuilder updateSqlMomDispatchOrder111() {
        StringBuilder sql = new StringBuilder(" update  dgmomptdispatchorder " +
                "  set chnumber = ?  " +
                "  where id = ? ");
        return sql;
    }

    public static StringBuilder editDgMomDispatchorderSql() {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDISPATCHORDER SET " +
                " QTY = ? ," +
                " ROUTINGDETAILID = ? ," +
                " REMARK = ?," +
                " MRL = ?," +
                " WALLTHICK = ?," +
                " DIAMETER  = ?," +
                " PROCESSNAME = ?," +
                " APSCURRENTNUM = ?," +
                " MOMLONG = ?," +
                " MOMWIDTH=?," +
                " MOMHEIGHT=?,COMPONENTGID=?  " +
                "  WHERE momtaskgroup = ? and componenttype = ? ");
        return sql;
    }

    public static StringBuilder findDispatchorderInfo(String id) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  finishednum   " +
                " FROM  " +
                "  dgmomptdispatchorder   " +
                " WHERE  " +
                "  id = '" + id + "' ");
        return sql;
    }

    public static StringBuilder updateDispatchorderStatue111() {
        StringBuilder sql = new StringBuilder(" update dgmomptdispatchorder " +
                " set " +
                " productionstatus = ? , checkstatus = ?  " +
                " where id = ?   ");
        return sql;
    }

    public static StringBuilder findGdPlanListSql(DgMomGdPlan dgMomGdPlan) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  scgl.ID AS PARTORDERPLANID,  " +
                "  scgl.MOMPARTSDRAWINGNUMBER AS PARTSDRAWINGNUMBER,  " +
                "  scgl.MOMPARTSDRAWINGNAME AS PARTSDRAWINGNAME,  " +
                "  scgl.SSBJID,  " +
                "  scgl.MOMPROJECTNAME,  " +
                "  scgl.MOMPROJECTPLAN,  " +
                "  scgl.MOMJOBNUMBER AS JOBNUMBER,  " +
                "  ( NVL( gdjh.BUTTJOINTNUM, 0 ) + NVL( gdjh.HOLEDIGGINGNUM, 0 ) ) AS MOMDJHNUMBER,  " +
                "  '6' AS DISPATCHTYPE," +
                "  nvl( gdjh.redeliverystatus, '0' ) redeliverystatus," +
                "  nvl( gdjh.addweldsnumber, 0 ) addweldsnumbe    " +
                " FROM  " +
                "  DGMOMPTWORKSHOPSECTION gdjh  " +
                "  LEFT JOIN DGMOMPTDGMOMGLCLFSCGL scgl ON gdjh.PARTORDERPLANID = scgl.ID   " +
                " WHERE  " +
                "  gdjh.HASDELETED = 0   " +
                "  AND scgl.HASDELETED = 0   " +
                "  AND gdjh.WELDINGJOINTTOTALNUM > 0 ");
        sql.append(" AND gdjh.ISSUEDSTATUS IN (1,2)   ");
        sql.append(" AND ( gdjh.GDHXF IS NULL OR gdjh.GDHXF = 0 )  ");
        //数据过滤;
        if (StringUtils.isNotEmpty(dgMomGdPlan.getJOBNUMBER())) {
            //工号
            sql.append(" and scgl.MOMJOBNUMBER = '" + dgMomGdPlan.getJOBNUMBER() + "' ");
        }
        if (StringUtils.isNotEmpty(dgMomGdPlan.getPARTSDRAWINGNUMBER())) {
            //部件号
            sql.append(" and scgl.MOMPARTSDRAWINGNUMBER = '" + dgMomGdPlan.getPARTSDRAWINGNUMBER() + "' ");
        }


        //年度
        if (!StringUtils.isNull(dgMomGdPlan.getSEARCHYEAR())) {
            sql.append(" AND to_number(substr(scgl.MOMPROJECTPLAN,1,4),'9999') = '" + dgMomGdPlan.getSEARCHYEAR() + "' ");
        }
        //月度
        if (!StringUtils.isNull(dgMomGdPlan.getSEARCHMONTH())) {
            sql.append(" AND to_number(substr(scgl.MOMPROJECTPLAN,6,2),'9999') = '" + dgMomGdPlan.getSEARCHMONTH() + "' ");
        }


        return sql;
    }

    public static StringBuilder findGdhDispatchorder(DgMomGdPlan dgMomGdPlan) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   dis.MOMTASKGROUP   " +
                " FROM   " +
                "   DGMOMPTDISPATCHORDER dis   " +
                "   LEFT JOIN DGMOMPTDGMOMGLCLFSCGL scgl ON dis.PARTORDERPLANID = scgl.ID    " +
                " WHERE   " +
                "   dis.HASDELETED = 0    " +
                "   AND scgl.HASDELETED = 0    " +
                "   AND dis.MOMTASKGROUP IS NOT NULL   " +
                "    ");

        //年度
        if (!StringUtils.isNull(dgMomGdPlan.getSEARCHYEAR())) {
            sql.append(" AND to_number(substr(scgl.MOMPROJECTPLAN,1,4),'9999') = '" + dgMomGdPlan.getSEARCHYEAR() + "' ");
        }
        //月度
        if (!StringUtils.isNull(dgMomGdPlan.getSEARCHMONTH())) {
            sql.append(" AND to_number(substr(scgl.MOMPROJECTPLAN,6,2),'9999') = '" + dgMomGdPlan.getSEARCHMONTH() + "' ");
        }


        if (!StringUtils.isNull(dgMomGdPlan.getJOBNUMBER())) {
            sql.append(" AND dis.JOBNUMBER like '%" + dgMomGdPlan.getJOBNUMBER() + "%' ");
        }
        if (!StringUtils.isNull(dgMomGdPlan.getPARTSDRAWINGNUMBER())) {
            sql.append(" AND dis.PARTSDRAWINGNUMBER like '%" + dgMomGdPlan.getPARTSDRAWINGNUMBER() + "%' ");
        }
        if (!StringUtils.isNull(dgMomGdPlan.getCHECKSTATUS())) {
            sql.append(" AND dis.CHECKSTATUS in (" + StringUtils.conversionDataForIn(dgMomGdPlan.getCHECKSTATUS()) + ") ");
        }
        //项目计划时间搜索（月度搜索）
        if (!StringUtils.isNull(dgMomGdPlan.getMOMPROJECTPLAN())) {
            sql.append(" and TO_CHAR(scgl.MOMPROJECTPLAN, 'yyyy-MM' ) in (" + StringUtils.conversionDataForIn(dgMomGdPlan.getMOMPROJECTPLAN()) + ") ");
        }
        sql.append(" GROUP BY dis.MOMTASKGROUP ");

        return sql;
    }


    public static StringBuilder findGdhDispatchorder222(DgMomDispatchorder dgMomDispatchorder) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    dis.MOMTASKGROUP,    " +
                "    dis.QTY,    " +
                "    dis.COMPONENTTYPE,    " +
                "    scgl.ID AS PARTORDERPLANID,    " +
                "    scgl.MOMPARTSDRAWINGNUMBER AS PARTSDRAWINGNUMBER,    " +
                "    scgl.MOMPARTSDRAWINGNAME AS PARTSDRAWINGNAME,    " +
                "    scgl.SSBJID,    " +
                "    scgl.MOMPROJECTNAME,    " +
                "    scgl.MOMPROJECTPLAN,    " +
                "    scgl.MOMJOBNUMBER AS JOBNUMBER,    " +
                "    dis.DISPATCHTYPE,dis.APSCURRENTNUM,dis.REMARK,dis.CHECKSTATUS,dis.REASON," +
                "    TO_CHAR(dis.MOMCREATEEDIT_CREATEDON, 'yyyy-mm-dd hh24:mi:ss' ) as MOMCREATEEDITCREATED,dis.mrl,dis.diameter,dis.wallthick," +
                "    dis.momlong,dis.momwidth,dis.momheight,dis.componentgid " +
                "        " +
                " FROM    " +
                "    DGMOMPTDISPATCHORDER dis    " +
                "    LEFT JOIN DGMOMPTDGMOMGLCLFSCGL scgl ON dis.PARTORDERPLANID = scgl.ID     " +
                " WHERE    " +
                "    dis.HASDELETED = 0     " +
                "    AND scgl.HASDELETED = 0     " +
                "    AND dis.MOMTASKGROUP = '" + dgMomDispatchorder.getMOMTASKGROUP() + "' " +
                "    order by dis.MOMCREATEEDIT_CREATEDON ");
        return sql;
    }


    public static StringBuilder findGdhRwDispatchorder(DgMomGdPlan dgMomGdPlan) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   dis.MOMTASKGROUP,  " +
                "   dis.QTY,  " +
                "   dis.COMPONENTTYPE,  " +
                "   dis.PRODUCTIONSTATUS,  " +
                "   dis.FINISHEDNUM,  " +
                "   scgl.ID AS PARTORDERPLANID,  " +
                "   scgl.MOMPARTSDRAWINGNUMBER AS PARTSDRAWINGNUMBER,  " +
                "   scgl.MOMPARTSDRAWINGNAME AS PARTSDRAWINGNAME,  " +
                "   scgl.SSBJID,  " +
                "   scgl.MOMPROJECTNAME,  " +
                "   scgl.MOMPROJECTPLAN,  " +
                "   scgl.MOMJOBNUMBER AS JOBNUMBER,  " +
                "   dis.DISPATCHTYPE,  " +
                "   dis.APSCURRENTNUM,TO_CHAR(dis.MOMCREATEEDIT_CREATEDON, 'yyyy-mm-dd hh24:mi:ss' ) as MOMCREATEEDITCREATED,dis.processname," +
                " dis.CHECKSTATUS," +
                " dis.ROUTINGDETAILID,dis.id,dis.chnumber,dis.wasteqty,dis.remark," +
                " dis.momlong," +
                " dis.momwidth," +
                " dis.momheight,dis.DIAMETER, dis.MRL,dis.WALLTHICK,dis.componentgid  " +
                " FROM  " +
                "   DGMOMPTDISPATCHORDER dis  " +
                "   LEFT JOIN DGMOMPTDGMOMGLCLFSCGL scgl ON dis.PARTORDERPLANID = scgl.ID   " +
                " WHERE  " +
                "   dis.HASDELETED = 0   " +
                "   AND scgl.HASDELETED = 0   " +
                "   AND dis.MOMTASKGROUP IS NOT NULL  " +
                "   AND dis.COMPONENTTYPE = '" + dgMomGdPlan.getCOMPONENTTYPE() + "'   ");


        if (!StringUtils.isNull(dgMomGdPlan.getJOBNUMBER())) {
            sql.append(" AND dis.JOBNUMBER like '%" + dgMomGdPlan.getJOBNUMBER() + "%' ");
        }
        if (!StringUtils.isNull(dgMomGdPlan.getPARTSDRAWINGNUMBER())) {
            sql.append(" AND dis.PARTSDRAWINGNUMBER like '%" + dgMomGdPlan.getPARTSDRAWINGNUMBER() + "%' ");
        }
        if (!StringUtils.isNull(dgMomGdPlan.getCHECKSTATUS())) {
            sql.append(" AND (dis.CHECKSTATUS in (" + StringUtils.conversionDataForIn(dgMomGdPlan.getCHECKSTATUS()) + ") ");
            if (StringUtils.conversionDataForIn(dgMomGdPlan.getCHECKSTATUS()).contains("3") && StringUtils.conversionDataForIn(dgMomGdPlan.getCHECKSTATUS()).contains("4")) {
                //生产中，已完成
                sql.append(" or dis.PRODUCTIONSTATUS in (1,2) )");
            } else if (StringUtils.conversionDataForIn(dgMomGdPlan.getCHECKSTATUS()).contains("3")) {
                //生产中
                sql.append(" or dis.PRODUCTIONSTATUS in (1) )");
            } else if (StringUtils.conversionDataForIn(dgMomGdPlan.getCHECKSTATUS()).contains("4")) {
                //已完成
                sql.append(" or dis.PRODUCTIONSTATUS in (2))");
            } else if (StringUtils.conversionDataForIn(dgMomGdPlan.getCHECKSTATUS()).contains("5")) {
                //已完成
                sql.append(" or dis.PRODUCTIONSTATUS in (0))");
            }
        } else {
            sql.append(" AND dis.CHECKSTATUS in ('3','4','5')  ");
        }
        //项目计划时间搜索（月度搜索）
        if (!StringUtils.isNull(dgMomGdPlan.getMOMPROJECTPLAN())) {
            sql.append(" and TO_CHAR(scgl.MOMPROJECTPLAN, 'yyyy-MM' ) in (" + StringUtils.conversionDataForIn(dgMomGdPlan.getMOMPROJECTPLAN()) + ") ");
        }

        sql.append(" order by dis.MOMCREATEEDIT_CREATEDON ");

        return sql;
    }

    public static StringBuilder updateGdJhSql(String partorderplanid) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTWORKSHOPSECTION " +
                " set gdhxf = 1,redeliverystatus='0',addweldsnumber=0  " +
                " where PARTORDERPLANID = '" + partorderplanid + "'  ");
        return sql;
    }

    public static StringBuilder delDispatchOrder(String id) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLSCZXBZBG " +
                " set MOMDATASTATE = 1   " +
                " where ID = '" + id + "'  ");
        return sql;
    }

    public static StringBuilder delDispatchOrder222(String id) {

        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMHQYBZBGDMX " +
                " set MOMDATASTATE = 1   " +
                " where PARENTID = '" + id + "'  ");
        return sql;

    }


    public static StringBuilder updateDgMomDispatchorderDataSql(Integer fxs, String id, Integer fxnumber) {

        if (fxnumber == 0) {
            StringBuilder sql = new StringBuilder(" update DGMOMPTDISPATCHORDER " +
                    " set FINISHEDNUM = FINISHEDNUM - " + fxs + ",CHNUMBER = 0,productionstatus = 1,CHECKSTATUS=3  " +
                    " where id = '" + id + "'  ");
            return sql;
        } else {
            StringBuilder sql = new StringBuilder(" update DGMOMPTDISPATCHORDER " +
                    " set productionstatus = 1,CHECKSTATUS=3,FINISHEDNUM = FINISHEDNUM - " + fxs + ",CHNUMBER = 0,WASTEQTY = WASTEQTY - " + fxnumber + "  " +
                    " where id = '" + id + "'  ");
            return sql;
        }

    }

    public static StringBuilder updateDgMomDispatchorderDataSql111(Integer fxs, String id, Integer fxnumber) {
        if (fxnumber == 0) {
            StringBuilder sql = new StringBuilder(" update DGMOMPTDISPATCHORDER " +
                    " set CHNUMBER = 0  " +
                    " where id = '" + id + "'  ");
            return sql;
        } else {
            StringBuilder sql = new StringBuilder(" update DGMOMPTDISPATCHORDER " +
                    " set CHNUMBER = 0,WASTEQTY = WASTEQTY - " + fxnumber + "  " +
                    " where id = '" + id + "'  ");
            return sql;
        }
    }

    public static StringBuilder findDispatchorderBgInfo(String id) {
        StringBuilder sql = new StringBuilder(" select momby1 from DGMOMPTDGMOMGLSCZXBZBG where id = '" + id + "' ");
        return sql;
    }

    public static StringBuilder findDgMomDispatchorderInfo111(String id) {
        StringBuilder sql = new StringBuilder("SELECT  " +
                "   ord.WALLTHICK,  " +
                "   ord.MRL,  " +
                "   ord.DIAMETER   " +
                " FROM  " +
                "   DGMOMPTDISPATCHORDER ord   " +
                " WHERE  " +
                "   ord.ID = '" + id + "'");
        return sql;
    }

    public static StringBuilder findAllMomJobnumber(DgMomGdPlan dgMomGdPlan) {
        StringBuilder sql = new StringBuilder(" SELECT " +
                "  DISTINCT   " +
                "  scgl.MOMJOBNUMBER," +
                "  scgl.MOMPARTSDRAWINGNUMBER    " +
                " FROM   " +
                "   DGMOMPTDISPATCHORDER dis   " +
                "   LEFT JOIN DGMOMPTDGMOMGLCLFSCGL scgl ON dis.PARTORDERPLANID = scgl.ID    " +
                " WHERE   " +
                "  dis.HASDELETED = 0    " +
                "  AND scgl.HASDELETED = 0    " +
                "  AND dis.MOMTASKGROUP IS NOT NULL   " +
                "  ");
        if (!StringUtils.isEmpty(dgMomGdPlan.getMOMJOBNUMBER())) {
            sql.append(" and scgl.MOMJOBNUMBER like '%" + dgMomGdPlan.getMOMJOBNUMBER() + "%' ");
        }
        if (!StringUtils.isEmpty(dgMomGdPlan.getMOMPARTSDRAWINGNUMBER())) {
            sql.append(" and scgl.MOMPARTSDRAWINGNUMBER like '%" + dgMomGdPlan.getMOMPARTSDRAWINGNUMBER() + "%' ");
        }
        sql.append(" ORDER BY scgl.MOMJOBNUMBER,scgl.MOMPARTSDRAWINGNUMBER    ");
        return sql;
    }

    public static StringBuilder findGdhStatue(DgMomGdPlan momGdPlan) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   dis.PRODUCTIONSTATUS    " +
                " FROM   " +
                "   DGMOMPTDISPATCHORDER dis   " +
                "   LEFT JOIN DGMOMPTDGMOMGLCLFSCGL scgl ON dis.PARTORDERPLANID = scgl.ID    " +
                " WHERE   " +
                "   dis.HASDELETED = 0    " +
                "   AND scgl.HASDELETED = 0    " +
                "   AND dis.MOMTASKGROUP IS NOT NULL    " +
                "   AND scgl.MOMJOBNUMBER = '" + momGdPlan.getMOMJOBNUMBER() + "'   " +
                "   and scgl.MOMPARTSDRAWINGNUMBER =  '" + momGdPlan.getMOMPARTSDRAWINGNUMBER() + "' " +
                "   GROUP BY dis.PRODUCTIONSTATUS ");
        return sql;
    }

    public static StringBuilder findGdPlanListByIdSql(String id) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    dis.ID,    " +
                "    dis.qty     " +
                "FROM    " +
                "    dgmomptdispatchorder dis     " +
                "WHERE    " +
                "    dis.MOMTASKGROUP IS NOT NULL     " +
                "    AND dis.COMPONENTTYPE = 9     " +
                "    AND dis.dispatchtype = 6     " +
                "    AND dis.PARTORDERPLANID = ( " +
                " SELECT gdjh.PARTORDERPLANID FROM " +
                " DGMOMPTWORKSHOPSECTION gdjh " +
                "WHERE gdjh.ID = '" + id + "' AND gdjh.HASDELETED = 0 ) ");
        return sql;
    }


    public static StringBuilder findGdPlanNumberByIdSql(String id) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    gdjh.WELDINGJOINTTOTALNUM     " +
                " FROM    " +
                "    DGMOMPTWORKSHOPSECTION gdjh     " +
                " WHERE    " +
                "    gdjh.ID = '" + id + "' ");
        return sql;

    }

    public static StringBuilder updateGDJHSql(String id) {
        StringBuilder sql = new StringBuilder(" update dgmomptworkshopsection " +
                " set addweldsnumber=?,redeliverystatus=?,gdhxf=? " +
                " where id='" + id + "' ");
        return sql;
    }

    public static StringBuilder findDispathorderSql(String partorderplanid) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    dis.ID,    " +
                "    dis.QTY,    " +
                "    dis.PRODUCTIONSTATUS,    " +
                "    dis.CHECKSTATUS     " +
                " FROM    " +
                "    dgmomptdispatchorder dis     " +
                " WHERE    " +
                "    dis.MOMTASKGROUP IS NOT NULL     " +
                "    AND dis.COMPONENTTYPE = 9     " +
                "    AND dis.dispatchtype = 6     " +
                "    AND dis.PARTORDERPLANID = '" + partorderplanid + "' ");
        return sql;
    }

    public static StringBuilder updateDgMomDispatchorderJHS(String id, BigDecimal momdjhnumber, BigDecimal apscurrentnum) {
        StringBuilder sql = new StringBuilder(" update dgmomptdispatchorder " +
                " set qty=" + momdjhnumber + ",apscurrentnum=" + apscurrentnum + " " +
                " where id = '" + id + "'  ");
        return sql;
    }

    public static StringBuilder updateDgMomDispatchorderJHSZT(String id, BigDecimal momdjhnumber, String productionstatus, String checkstatus) {

        StringBuilder sql = new StringBuilder(" update dgmomptdispatchorder " +
                " set qty=" + momdjhnumber + ",productionstatus='" + productionstatus + "',checkstatus='" + checkstatus + "' " +
                " where id = '" + id + "'  ");
        return sql;

    }

    public static StringBuilder updateSqlComList(DgMomDispatchorder dgMomDispatchorder) {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDGFGMCOMPONENT SET " +
                " UDA8 = '" + dgMomDispatchorder.getUDA8() + "' " +
                " WHERE ID = '" + dgMomDispatchorder.getID() + "'    ");
        return sql;
    }


    public static StringBuilder queryGPComponentNumber(String seqno, String ssbjid) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   com.ID,  " +
                "   com.SEQNO,  " +
                "   com.DRAWING AS COMPONENTDRAWINGNUMBER,  " +
                "   com.COMPNAME AS COMPONENTDRAWINGNAME,  " +
                "   com.MRL,  " +
                "   com.WALLTHICK,  " +
                "   com.DIAMETER   " +
                "FROM  " +
                "   DGMOMPTDGFGMCOMPONENT com   " +
                "WHERE  " +
                "   com.SSBJGUID = '" + ssbjid + "'   " +
                "   AND com.ISDELETE = 0   " +
                "   AND com.ljlb = '管屏'   " +
                "   AND com.SEQNO = '" + seqno + "'  ");
        return sql;
    }

    public static StringBuilder queryTotalButtWeldsSql(DgMomDispatchorder dgMomDispatchorder) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   TOTALBUTTWELDS  " +
                "FROM  " +
                "   DGMOMPTDGMOMGLLXGPZPHFJL   " +
                "WHERE  " +
                "   MOMDATASTATE = '0'   " +
                "   AND MOMCOMPONENTDRAWINGNO = '" + dgMomDispatchorder.getCOMPONENTDRAWINGNUMBER() + "'   " +
                "   AND MOMJOBNUMBER = '" + dgMomDispatchorder.getJOBNUMBER() + "'   " +
                "   AND MOMPARTDRAWINGNO = '" + dgMomDispatchorder.getPARTSDRAWINGNUMBER() + "'   " +
                "   AND ROWNUM = 1 ");
        return sql;
    }

    public static StringBuilder queryComponentDrawingByGid(String componentGid) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   com.DRAWING AS COMPONENTDRAWINGNUMBER  " +
                "FROM  " +
                "   DGMOMPTDGFGMCOMPONENT com   " +
                "WHERE  " +
                "   com.ID = '" + componentGid + "'   " +
                "   AND com.ISDELETE = 0   " +
                "   AND ROWNUM = 1 ");
        return sql;
    }

    public static StringBuilder queryHfbByPartOrderPlanIdAndDrawing(String partOrderPlanId, String componentDrawingNumber) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   hfb.ID  " +
                "FROM  " +
                "   DGMOMPTDGMOMGLLXHFB hfb   " +
                "WHERE  " +
                "   hfb.MOMBY1 = '" + componentDrawingNumber + "'   " +
                "   AND hfb.MOMPARTORDERPLANID = '" + partOrderPlanId + "'   " +
                "   AND hfb.MOMDATASTATE = '0'   " +
                "   AND ROWNUM = 1 ");
        return sql;
    }

    public static StringBuilder queryHfmxbByHfbId(String hfbId) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   mxb.MOMWELDCODE,mxb.id  " +
                "FROM  " +
                "   DGMOMPTDGMOMGLLXHFMXB mxb   " +
                "WHERE  " +
                "   mxb.PARENTID = '" + hfbId + "'   " +
                "   AND mxb.MOMDATASTATE = '0'   " +
                "   AND mxb.MOMISOCCUPY = '0'   " +
                "ORDER BY  " +
                "   TO_NUMBER(SUBSTR(mxb.MOMWELDCODE, INSTR(mxb.MOMWELDCODE, '-') + 1)) ASC ");
        return sql;
    }

    public static StringBuilder updateWeldOccupyStatus() {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDGMOMGLLXHFMXB SET " +
                "   MOMISOCCUPY = '1'  " +
                "WHERE  " +
                "   ID = ? ");
        return sql;
    }

    public static StringBuilder queryNextWeldingStartNumber(DgMomDispatchorder dgMomDispatchorder) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  bzbg.ID,  " +
                "  bzbg.MOMPEPORTINGWORKER,  " +
                "  TO_CHAR(bzbg.MOMENDTIME, 'yyyy-mm-dd hh24:mi:ss' ) as MOMENDTIMEWG,  " +
                "  bzbg.MOMDISPATCHORDER,  " +
                "  bzbg.MOMPARTID,  " +
                "  bzbg.MOMCOMPLETEDQUANTNO,  " +
                "  bzbg.MOMDISPATCHORDERDETAIL,  " +
                "  bzbg.MOMWELDINGNUMBER,  " +
                "  process.MOMPROCESSNAME,bzbg.MOMBY1,com.DRAWING as  COMPONENTDRAWINGNUMBER,bzbg.MOMBY5," +
                " bzbg.momby2, " +
                " bzbg.momby3, " +
                " bzbg.momby4   " +
                " FROM  " +
                "  DGMOMPTDGMOMGLSCZXBZBG bzbg  " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJJCSJGXMX gxmx ON gxmx.ID = bzbg.MOMDISPATCHORDERDETAIL  " +
                "  LEFT JOIN DGMOMPTDGYJYSTANDARDPROCESS process ON process.id = gxmx.MOMPROCESSID   " +
                "  LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON bzbg.MOMCOMPONENTORDERID = com.id " +
                " WHERE  " +
                "  bzbg.MOMDISPATCHORDER = '" + dgMomDispatchorder.getID() + "'   " +
                "  AND bzbg.MOMDATASTATE = 0  " +
                "  AND process.MOMDATASTATE = 0  " +
                "  AND gxmx.MOMDATASTATE = 0  ");
        if (dgMomDispatchorder != null) {
            if (StringUtils.isNotEmpty(dgMomDispatchorder.getCOMPONENTDRAWINGNUMBER())) {
                sql.append(" and com.DRAWING like '%" + dgMomDispatchorder.getCOMPONENTDRAWINGNUMBER() + "%' ");
            }
//            if (StringUtils.isNotEmpty(dgMomDispatchorder.getMOMPEPORTINGWORKER())) {
//                sql.append(" and bzbg.MOMPEPORTINGWORKER like '%" + dgMomDispatchorder.getMOMPEPORTINGWORKER() + "%' ");
//            }
            //工序名称
            if (StringUtils.isNotEmpty(dgMomDispatchorder.getMOMPROCESSNAME())) {
                sql.append(" and process.MOMPROCESSNAME in ("+StringUtils.conversionDataForIn(dgMomDispatchorder.getMOMPROCESSNAME())+")");
            }
        }
        sql.append("  order by bzbg.MOMENDTIME desc ");
        return sql;
    }


}







