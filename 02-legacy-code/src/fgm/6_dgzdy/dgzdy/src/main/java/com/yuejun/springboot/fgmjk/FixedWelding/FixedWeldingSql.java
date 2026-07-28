package com.yuejun.springboot.fgmjk.FixedWelding;

import com.yuejun.springboot.fgmjk.util.StringUtils;

public class FixedWeldingSql {
    public static StringBuilder queryJobNumber(DgMomDispatchorder dgMomDispatchorder) {

        StringBuilder sql = new StringBuilder("  SELECT DISTINCT  " +
                "   scgl.MOMJOBNUMBER  AS JOBNUMBER,  " +
                "   scgl.MOMPROJECTNAME AS PROJECTNAME   " +
                " FROM  " +
                "   DGMOMPTDGMOMGLCLFSCGL scgl   " +
                " WHERE  " +
              "  scgl.SSBJID IS NOT NULL   " +
                "  and scgl.HASDELETED = 0  ");
        sql.append("  ORDER BY scgl.MOMJOBNUMBER ");
        return sql;
    }

    public static StringBuilder queryPartNumber(DgMomDispatchorder dgMomDispatchorder) {

        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   scgl.ID,   " +
                "   scgl.MOMPARTSDRAWINGNUMBER as PARTSDRAWINGNUMBER,   " +
                "   scgl.MOMPARTSDRAWINGNAME as PARTSDRAWINGNAME,   " +
                "   scgl.SSBJID    " +
                "FROM   " +
                "   DGMOMPTDGMOMGLCLFSCGL scgl    " +
                "WHERE   " +
                "   scgl.SSBJID IS NOT NULL    " +
                "   AND scgl.HASDELETED = 0    " +
                "   AND MOMJOBNUMBER = '"+dgMomDispatchorder.getJOBNUMBER()+"'  ");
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
                "  com.SSBJGUID = '"+dgMomDispatchorder.getSSBJID()+"' " +
                "  AND com.ISDELETE = 0 " +
                "  AND com.DRAWING = '"+dgMomDispatchorder.getCOMPONENTDRAWINGNUMBER()+"'  " +
                "  AND ( com.COMPNAME LIKE '%管子%' OR com.COMPNAME LIKE '%钢管%' OR com.COMPNAME LIKE '%内螺纹管%' )  "+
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
                "  com.SSBJGUID = '"+dgMomDispatchorder.getSSBJID()+"' " +
                "  AND com.ISDELETE = 0 " +
                "  AND com.COMPNAME like '%管屏%' " +
                "  ORDER BY ZJLXH ");
        return sql;
    }

    public static StringBuilder queryWeldingProcedure(DgMomDispatchorder dgMomDispatchorder) {
        StringBuilder sql = new StringBuilder("  SELECT   " +
                "   gjgx.ID,   " +
                "   gjgx.MOMPROCESSNAME    " +
                " FROM   " +
                "   DGMOMPTDGMOMGLLJJCSJGXGL gjgx    " +
                " WHERE   " +
                "   gjgx.MOMDATASTATE = 0    " +
                "   AND gjgx.MOMPROCESSNAME LIKE '%固定焊%' ");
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
                "DIAMETER" +
                ") " +
                " values " +
                "(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ");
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

            if(!StringUtils.isNull(dgMomDispatchorder.getJOBNUMBER())){
               sql.append(" AND dis.JOBNUMBER like '%"+dgMomDispatchorder.getJOBNUMBER()+"%' ");
            }
            if(!StringUtils.isNull(dgMomDispatchorder.getPARTSDRAWINGNUMBER())){
                sql.append(" AND dis.PARTSDRAWINGNUMBER like '%"+dgMomDispatchorder.getPARTSDRAWINGNUMBER()+"%' ");
            }
            if(!StringUtils.isNull(dgMomDispatchorder.getCOMPONENTDRAWINGNUMBER())){
                sql.append(" AND dis.COMPONENTDRAWINGNUMBER like '%"+dgMomDispatchorder.getCOMPONENTDRAWINGNUMBER()+"%' ");
            }
            if(!StringUtils.isNull(dgMomDispatchorder.getCHECKSTATUS())){
                sql.append(" AND dis.CHECKSTATUS in ("+StringUtils.conversionDataForIn(dgMomDispatchorder.getCHECKSTATUS())+") ");
            }
            //日期搜索
            if(!StringUtils.isNull(dgMomDispatchorder.getSCROLLPLANDATESTR1())){
                sql.append(" and TO_CHAR(scgl.SCROLLPLANDATE, 'yyyy-MM' ) in ("+StringUtils.conversionDataForIn(dgMomDispatchorder.getSCROLLPLANDATESTR1())+") ");
            }
            sql.append(" order by dis.MOMCREATEEDIT_CREATEDON desc ");
           return sql;
    }

    public static StringBuilder updateDgMomDispatchorder() {
        StringBuilder sql = new StringBuilder(" update  dgmomptdispatchorder set checkstatus = ?,reason = ? where id = ? ");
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
                 "   AND gxmx.PARENTID = '"+routingdetailid+"'   " +
                 "   AND process.MOMDATASTATE = 0  ORDER BY gxmx.MOMBY1 ");
         return sql;
    }

    public static StringBuilder findWeldingWorkStep1(String routingdetailid,String id) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   gxmx.ID,   " +
                "   process.MOMPROCESSNAME   " +
                " FROM   " +
                "   DGMOMPTDGMOMGLLJJCSJGXMX gxmx    " +
                "   LEFT JOIN DGMOMPTDGYJYSTANDARDPROCESS process ON process.id = gxmx.MOMPROCESSID   " +
                " WHERE   " +
                "   gxmx.MOMDATASTATE = 0    " +
                "   AND gxmx.PARENTID = '"+routingdetailid+"'   " +
                "   AND process.MOMDATASTATE = 0 " +
                "   and gxmx.ID = '"+id+"' ");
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
                "MOMDISPATCHORDERDETAIL,MOMWELDINGNUMBER) VALUES (?,?,?,?,?,?,?,?) ");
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
                "  process.MOMPROCESSNAME,bzbg.MOMBY1   " +
                " FROM  " +
                "  DGMOMPTDGMOMGLSCZXBZBG bzbg  " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJJCSJGXMX gxmx ON gxmx.ID = bzbg.MOMDISPATCHORDERDETAIL  " +
                "  LEFT JOIN DGMOMPTDGYJYSTANDARDPROCESS process ON process.id = gxmx.MOMPROCESSID   " +
                " WHERE  " +
                "  bzbg.MOMDISPATCHORDER = '"+dgMomDispatchorder.getID()+"'   " +
                "  AND bzbg.MOMDATASTATE = 0  " +
                "  AND process.MOMDATASTATE = 0  " +
                "  AND gxmx.MOMDATASTATE = 0  ");
        return sql;
    }


    public static StringBuilder weldingTaskReportRecordsMX(String id,String gbid) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  sum( bzbg.MOMCOMPLETEDQUANTNO ) AS FINISHEDNUM  " +
                " FROM  " +
                "  DGMOMPTDGMOMGLSCZXBZBG bzbg  " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJJCSJGXMX gxmx ON gxmx.ID = bzbg.MOMDISPATCHORDERDETAIL  " +
                "  LEFT JOIN DGMOMPTDGYJYSTANDARDPROCESS process ON process.id = gxmx.MOMPROCESSID   " +
                " WHERE  " +
                "  bzbg.MOMDISPATCHORDER = '"+id+"'   " +
                "  AND bzbg.MOMDISPATCHORDERDETAIL = '"+gbid+"'   " +
                "  AND bzbg.MOMDATASTATE = 0  " +
                "  AND process.MOMDATASTATE = 0  " +
                "  AND gxmx.MOMDATASTATE = 0  ");
        return sql;
    }


    public static StringBuilder weldingTaskReportRecordsMXI(String id,String gbid) {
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
                "  bzbg.MOMDISPATCHORDER = '"+id+"'   " +
                "  AND bzbg.MOMDISPATCHORDERDETAIL = '"+gbid+"'   " +
                "  AND bzbg.MOMDATASTATE = 0  " +
                "  AND process.MOMDATASTATE = 0  " +
                "  AND gxmx.MOMDATASTATE = 0  ");
        return sql;
    }

    public static StringBuilder insertDgMomBgRecordsMx() {
        StringBuilder sql = new StringBuilder(" insert into dgmomptdgmomhqybzbgdmx (" +
                "ID," +
                "MOMEMPLOYEEID," +
                "PARENTID," +
                "MOMCOMPLETEDQUANTNO,MOMBY1,MOMCREATEEDIT_CREATEDON) values (?,?,?,?,?,?)  ");
        return sql;

    }

    public static StringBuilder findRepairReportRecordsList(String id) {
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
                " and PARENTID = '"+id+"' ");
        return sql;
    }

    public static StringBuilder findDgMomDispatchorderList(String id) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   count(1)   " +
                " FROM   " +
                "   DGMOMPTDISPATCHORDER dis    " +
                " WHERE   " +
                "   dis.HASDELETED = 0    " +
                "   AND dis.COMPONENTTYPE = 8   " +
                "   AND dis.ID IN ("+StringUtils.conversionDataForIn(id)+")   " +
                "   AND dis.CHECKSTATUS IN (0,1,2)  ");
        return sql;
    }

    public static StringBuilder updateDgMomDispatchorderList(String id) {
        StringBuilder sql = new StringBuilder(" update  dgmomptdispatchorder " +
                "  set checkstatus = 1  " +
                "  where id in ("+StringUtils.conversionDataForIn(id)+") ");
        return sql;
    }

    public static StringBuilder updateDgMomBgRecords(DgMomBgRecords dgMomBgRecords) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLSCZXBZBG " +
                " set " +
                " MOMBY1 = '"+dgMomBgRecords.getMOMBY1()+"' " +
                " where id = '"+dgMomBgRecords.getID()+"'  ");
        return sql;
    }

    public static StringBuilder findDgMomDispatchorderInfo(String id) {
        StringBuilder sql = new StringBuilder(" select id,wasteqty from dgmomptdispatchorder where id = '"+id+"' ");
        return sql;
    }

    public static StringBuilder updateSqlMomDispatchOrder() {
        StringBuilder sql = new StringBuilder(" update  dgmomptdispatchorder " +
                "  set wasteqty = ?  " +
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
                " PROCESSNAME = ? " +
                "  WHERE ID = ?");
        return sql;
    }

    public static StringBuilder findDispatchorderInfo(String id) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  finishednum   " +
                " FROM  " +
                "  dgmomptdispatchorder   " +
                " WHERE  " +
                "  id = '"+id+"' ");
        return sql;
    }

    public static StringBuilder updateDispatchorderStatue111() {
        StringBuilder sql = new StringBuilder(" update dgmomptdispatchorder " +
                " set " +
                " productionstatus = ? , checkstatus = ?  " +
                " where id = ?   ");
        return sql;
    }
}


