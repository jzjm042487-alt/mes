package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.machiningReport106.sql;

/**
 * @author LJ
 * @date 2025/3/19$
 * @see
 */
public class MachiningReportSql {
    public static final String getMainDataSql = "SELECT DISTINCT " +
            " jh.id jid, " +
            " gl.MOMJOBNUMBER , " +
            " gl.MOMPARTSDRAWINGNUMBER, " +
            " SUM( to_number( nvl( mx.MomPlannedQuantity, 0 ) ) ) MomPlannedQuantity, " +
            " SUM( to_number( nvl( mx.MomCompleteQuantity, 0 ) ) ) MomCompleteQuantity  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJSCZXBLJHB jh " +
            " LEFT JOIN DGMOMPTDGMOMGLBLJHMXB mx ON mx.PARENTID = jh.ID " +
            " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl ON gl.id = jh.MOMPARTORDERID  " +
            " AND gl.hasdeleted = 0  " +
            "WHERE " +
            " jh.MOMDATASTATE = 0  " +
            " AND jh.momtype = ? ";
    public static final String getCompDataSql = "SELECT DISTINCT " +
            " MomBatchOrderId, " +
            " MomComponentNo, " +
            " MomComponentDrawNo, " +
            " MomComponentName," +
            " gl.MOMJOBNUMBER , " +
            " gl.MOMPARTSDRAWINGNUMBER, " +
            " mx.momMaterial," +
            " concat(mx.momOutsideDiameter,concat('x',mx.momWallThickness)) momSpecification," +
            " to_char(MOMPlanTime,'YYYY-MM-DD') MOMPlanTime, " +
            " to_number( nvl( MomPlannedQuantity, 0 ) ) MomPlannedQuantity, " +
            " to_number( nvl( MomCompleteQuantity, 0 ) ) MomCompleteQuantity  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJSCZXBLJHB jh " +
            " LEFT JOIN DGMOMPTDGMOMGLBLJHMXB mx ON mx.PARENTID = jh.ID  " +
            " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl ON gl.id = jh.MOMPARTORDERID  " +
            "WHERE " +
            " jh.id = ?" +
            " and nvl(MomPlannedQuantity,0)>0 ";
    public static final String getProcessListSql = "SELECT " +
            " ID," +
            " PROCESSNO PROCESSCODE, " +
            " PROCESSCONTENT PROCESSCONTENT, " +
            " PROCESSNAME PROCESSNAME," +
            " SINGLEMANHOUR PROCESSHOUR," +
            " PROCESSSERIALNUMBER PROCESSSERIALNUMBER " +
            "FROM " +
            " DGMOMPTDISPATCHORDER  " +
            "WHERE " +
            " BATCHCOMPONENTORDERID =? " +
            " and HASDELETED=0" +
            " and SINGLEMANHOUR>0 ";
    public static final String selectDispatchOrderSql = "SELECT id,nvl(FINISHEDNUM,0) FINISHEDNUM,TEAMPLANFINISHQTY FROM DGMOMPTDISPATCHORDER WHERE HASDELETED=0 ";
    public static final String updateDispatchOrderSql = "UPDATE DGMOMPTDISPATCHORDER SET FINISHEDNUM=NVL(FINISHEDNUM, 0)+? ,PRODUCTIONSTATUS=? WHERE ID=? and TEAMPLANFINISHQTY>FINISHEDNUM ";
    public static final String selectDispatchDetailOrderSql = "SELECT  " +
            "ID, " +
            "DISPATCHNUMBER TEAMPLANFINISHQTY " +
            "FROM " +
            " DGMOMPTDISPATCHORDERDETAIL  " +
            "WHERE " +
            " DISPATCHORDERID =?  " +
            " AND HASDELETED = 0  " +
            " AND DISPATCHNUMBER>REPORTQTY";
    public static final String updateDispatchDetailOrderSql = "UPDATE DGMOMPTDISPATCHORDERDETAIL SET REPORTQTY=NVL(REPORTQTY, 0)+? WHERE ID=? and DISPATCHNUMBER>REPORTQTY ";
    public static final String updateJHMXSql = "UPDATE DGMOMPTDGMOMGLBLJHMXB SET MOMCOMPLETEQUANTITY=NVL(MOMCOMPLETEQUANTITY, 0)+? WHERE MOMBATCHORDERID=? ";
    public static final String updateBGMainSql = "INSERT INTO  DGMOMPTDGMOMGLSCZXBZBG(" +
            "ID," +
            "MOMDISPATCHORDER," +
            "MOMDISPATCHORDERDETAIL," +
            "MOMCOMPLETEDQUANTNO," +
            "MOMCREATEEDIT_CREATEDBY," +
            "MOMCREATEEDIT_CREATEDON," +
            "MOMDATASTATE," +
            "MOMENDTIME," +
            "MOMPARTORDER" +
            ")  VALUES (?,?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?) ";
    public static final String updateBGDetailSql = "INSERT INTO DGMOMPTDGMOMHQYBZBGDMX(ID," +
            "PARENTID," +
            "MOMCOMPLETEDQUANTNO," +
            "MOMCREATEEDIT_CREATEDBY," +
            "MOMCREATEEDIT_CREATEDON," +
            "MOMDATASTATE," +
            "MOMEMPLOYEEID" +
            ") " +
            "VALUES (?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?)";
    public static final String insertZZP = "INSERT INTO DGMOMPTDGMOMGLLJEJKGLXBK(" +
            "ID, " +
            "MOMCREATEEDIT_CREATEDBY," +
            " MOMCREATEEDIT_CREATEDON," +
            " MOMCREATEEDIT_LASTCHANGEDBY," +
            " MOMCREATEEDIT_LASTCHANGEDON," +
            " MOMDATASTATE," +
            " MOMJOBNUMBER," +
            " MOMLENGTH," +
            " MOMNUMBER," +
            " MOMRELATEDPROCESSES," +
            " MOMMATERIALTYPE," +
            " MOMMATERIALQUALITY," +
            " MOMCOMPONENTDRAWINGNO,  " +
            " MOMPARTDRAWINGNUMBER," +
            " MOMSPECIFICATIONS," +
            "Workshopld," +
            "MomBatchProductionOrderId)" +
            "values(?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),'0',?,?,?,?,?,?,?,?,?,?,?)";
    public static final String updateZZPData="update DGMOMPTDGMOMGLLJEJKGLXBK set MOMNUMBER=MOMNUMBER+?,MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF') where id=? ";
    public static final String selectZZPIdSql="select id from DGMOMPTDGMOMGLLJEJKGLXBK where MomBatchProductionOrderId=? and momdatastate=0";
    public static final String selectProcessQtySql="select min(FINISHEDNUM) from DGMOMPTDISPATCHORDER where BATCHCOMPONENTORDERID=? and hasdeleted=0";
}
