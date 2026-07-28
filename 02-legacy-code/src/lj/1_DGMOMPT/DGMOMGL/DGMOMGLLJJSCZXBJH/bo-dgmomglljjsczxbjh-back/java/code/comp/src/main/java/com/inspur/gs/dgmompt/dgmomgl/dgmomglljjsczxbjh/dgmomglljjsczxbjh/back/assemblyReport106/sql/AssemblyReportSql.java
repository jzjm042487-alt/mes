package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyReport106.sql;

import cn.hutool.core.util.ObjectUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyReport106.entity.dto.AssemblyReportDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.entity.Process;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;


/**
 * @author LJ
 * @date 2025/3/19$
 * @see
 */
public class AssemblyReportSql {

    public static final String updateBatchOrderStatusSql2 =
            "UPDATE DGMOMPTCOMPONENTBATCHORDER T1 " +
                    "SET T1.ORDERSTATUS = '2' " +
                    "WHERE T1.QTY = T1.FINISHQTY " +
                    "  AND T1.PARTORDERPLANID = ( " +
                    "      SELECT PARTORDERPLANID " +
                    "      FROM DGMOMPTCOMPONENTBATCHORDER " +
                    "      WHERE id = ? " +
                    "  ) " +
                    "  AND T1.SEQNUMBER = CASE " +
                    "      WHEN EXISTS ( " +
                    "          SELECT 1 FROM DGMOMPTCOMPONENTBATCHORDER T2 " +
                    "          WHERE T2.PARTORDERPLANID = ( " +
                    "              SELECT PARTORDERPLANID " +
                    "              FROM DGMOMPTCOMPONENTBATCHORDER " +
                    "              WHERE id = ? " +
                    "          ) " +
                    "          AND T2.SEQNUMBER = '0' " +
                    "      ) THEN '0' " +
                    "      ELSE '1' " +
                    "  END";

    public static String  getProcessListDataSql(Process process, StringBuilder sql){
        if (StringUtils.isNotEmpty(process.getProcessName()))
            sql.append(" AND PROCESSNAME LIKE '%" + process.getProcessName() + "%'");
        if (StringUtils.isNotEmpty(process.getProcessCode()))
            sql.append(" AND PROCESSNO LIKE '%" + process.getProcessCode() + "%'");
        sql.append(" order by to_number(PROCESSSERIALNUMBER) ");
        return sql.toString();
    }
    public static String getAssemblyReportData(AssemblyReportDto dto, String reSql) {
        StringBuilder sql = new StringBuilder(reSql);
        if (ObjectUtil.isNotEmpty(dto)) {
            if (StringUtils.isNotEmpty(dto.getMomJobNumber())) {

                sql.append(" AND MOMJOBNUMBER LIKE '%" + dto.getMomJobNumber() + "%'");
            }
            if (StringUtils.isNotEmpty(dto.getMomPartDrawNo())) {
                sql.append(" AND momPartDrawNo LIKE '%" + dto.getMomPartDrawNo() + "%'");
            }
            if (StringUtils.isNotEmpty(dto.getMomCompDrawNo())) {
                sql.append(" and momCompDrawNo LIKE '%" + dto.getMomCompDrawNo() + "%'");
            }
            if(StringUtils.isNotEmpty(dto.getStatus())){
                if (dto.getStatus().equals("0"))
                    sql.append(" and MOMPLANQTY>MOMCOMPLETEQTY");
                else
                    sql.append(" and MOMPLANQTY=MOMCOMPLETEQTY");
            }
//            if (StringUtils.isNotEmpty(dto.getMomCompName())) {
//                if (status == 0)
//                    sql.append("and er.COMPONENTDRAWINGNAME LIKE '%" + dto.getMomCompName() + "%'");
//                else
//                    sql.append("and momCompName LIKE '%" + dto.getMomCompName() + "%'");
//            }
            if (StringUtils.isNotEmpty(dto.getStartTime()) )
                sql.append(" and to_char(MOMPLANTIME,'YYYY-MM-DD HH24:MI:SS')>='" + dto.getStartTime() + "'");
            if (StringUtils.isNotEmpty(dto.getEndTime()) )
                sql.append(" and  to_char(MOMPLANTIME,'YYYY-MM-DD HH24:MI:SS')<='" + dto.getEndTime() + "'");
        }
        return sql.toString();
    }
    public static final String hasJHSql="SELECT\n" +
            "\tcount( 1 ) \n" +
            "FROM\n" +
            "\tDGMOMPTDGMOMGLLJJSCZXBLB106 bl \n" +
            "WHERE\n" +
            "\tbl.MOMDATASTATE = '0' \n" +
            "\tAND bl.MOMTYPE = ? \n" +
            "\tAND bl.MOMJOBNUMBER = ? \n" +
            "\tAND bl.MOMCOMPDRAWNO IN (\n" +
            "\tSELECT DISTINCT\n" +
            "\t\tDRAWING \n" +
            "\tFROM\n" +
            "\t\tDGMOMPTDGFGMCOMPONENT \n" +
            "\tWHERE\n" +
            "\t\tSEQNO LIKE ?||'-%' \n" +
            "\t\tAND SSBJGUID = ( SELECT SSBJGUID FROM DGMOMPTCOMPONENTORDER WHERE id = ? ) \n" +
            "\t\tAND ROUTELINE NOT LIKE '%外购%' \n" +
            "\t\tAND ROUTELINE NOT LIKE '%外委%' \n" +
            "\t\tAND ROUTELINE NOT LIKE '%外协%' \n" +
            "\t) \n" +
            "\tAND bl.MOMCOMPONENTNO LIKE ?||'-%' " ;
    public static final String selectStockSql="SELECT DISTINCT " +
            " SUM( xbk.MOMQTY )  MOMQTY  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJSCZXBLB106 bl " +
            " LEFT JOIN DGMOMPTDGMOMGLLJJSCZXXBK106 xbk ON xbk.momblid = bl.id  " +
            " AND xbk.momqty > 0  " +
            " AND xbk.MOMDATASTATE = '0'  " +
            "WHERE " +
            " bl.MOMDATASTATE = '0'  " +
            " AND bl.MOMTYPE=? " +
            " AND bl.MOMJOBNUMBER =?  " +
            " AND bl.MOMCOMPDRAWNO in (\tSELECT DISTINCT\n" +
            "\t\tDRAWING \n" +
            "\tFROM\n" +
            "\t\tDGMOMPTDGFGMCOMPONENT \n" +
            "\tWHERE\n" +
            "\t\tSEQNO LIKE ?||'-%' \n" +
            "\t\tAND SSBJGUID = ( SELECT SSBJGUID FROM DGMOMPTCOMPONENTORDER WHERE id = ? ) \n" +
            "\t\tAND ROUTELINE NOT LIKE '%外购%' \n" +
            "\t\tAND ROUTELINE NOT LIKE '%外委%' \n" +
            "\t\tAND ROUTELINE NOT LIKE '%外协%' )  " +
            " AND bl.MOMCOMPONENTNO like ?||'-%'" ;
    public static final String selectStockListSql="SELECT DISTINCT " +
            "  xbk.id," +
            "  xbk.MOMQTY   MOMQTY,xbk.MOMCOMPDRAWNO  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJSCZXBLB106 bl " +
            " LEFT JOIN DGMOMPTDGMOMGLLJJSCZXXBK106 xbk ON xbk.momblid = bl.id  " +
            " AND xbk.momqty > 0  " +
            " AND xbk.MOMDATASTATE = '0'  " +
            "WHERE " +
            " bl.MOMDATASTATE = '0'  " +
            " AND bl.MOMTYPE=? " +
            " AND bl.MOMJOBNUMBER =?  " +
            " AND bl.MOMCOMPDRAWNO in (\tSELECT DISTINCT\n" +
            "\t\tDRAWING \n" +
            "\tFROM\n" +
            "\t\tDGMOMPTDGFGMCOMPONENT \n" +
            "\tWHERE\n" +
            "\t\tSEQNO LIKE ?||'-%' \n" +
            "\t\tAND SSBJGUID = ( SELECT SSBJGUID FROM DGMOMPTCOMPONENTORDER WHERE id = ? ) \n" +
            "\t\tAND ROUTELINE NOT LIKE '%外购%' \n" +
            "\t\tAND ROUTELINE NOT LIKE '%外委%' \n" +
            "\t\tAND ROUTELINE NOT LIKE '%外协%' )  " +
            " AND bl.MOMCOMPONENTNO like ?||'-%'" +
            " AND xbk.id is not null ";
    public static final String updateXBKQtySql="update DGMOMPTDGMOMGLLJJSCZXXBK106 set MOMQTY=MOMQTY-? where id=?";
    public static final String queryAssemblyReportSql = "select  bz.ID, " +
            " bz.MOMBATCHORDERID, " +
            " bz.MOMCOMPDRAWNO, " +
            " nvl(bz.MOMCOMPLETEQTY,0) MOMCOMPLETEQTY, " +
            " bz.MOMCOMPNAME, " +
            " bz.MOMCOMPORDERID, " +
            " bz.MOMCOMPSERIALNUMBER, " +
            " bz.MOMCREATEEDIT_CREATEDBY, " +
            " bz.MOMCREATEEDIT_CREATEDON, " +
            " bz.MOMCREATEEDIT_LASTCHANGEDBY, " +
            " bz.MOMCREATEEDIT_LASTCHANGEDON, " +
            " bz.MOMDATASTATE, " +
            " bz.MOMJOBNUMBER, " +
            " bz.MOMLSABANDON, " +
            " bz.MOMPARTDRAWNO, " +
            " bz.MOMPARTNAME, " +
            " bz.MOMPLANQTY," +
            " bz.MOMCOMPSERIALNUMBER, " +
            " er.QTY momDesignQty, " +
            " bz.MomClasses," +
            " to_char(bz.MOMPLANTIME,'yyyy-mm-dd') MOMPLANTIME, " +
            " to_char(bz.momAssemblyPlanTime,'yyyy-mm-dd') momAssemblyPlanTime," +
            " bz.MomAssemblyPlanTeam," +
            " gl.MOMTEAMNAME " +
            "from DGMOMPTDGMOMGLLJJSCZXZJHBZ bz" +
            " LEFT JOIN DGMOMPTDGMOMGLHQYBZGL gl ON bz.MomAssemblyPlanTeam = gl.ID and gl.momdatastate=0 " +
            " LEFT JOIN DGMOMPTCOMPONENTORDER er ON er.id = MOMCOMPORDERID " +
            " where bz.MOMDATASTATE=0 and bz.momAssemblyPlanStatus=1 " ;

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
            " and HASDELETED=0"+
//            " and SINGLEMANHOUR>0 "
            " AND processno IN ( " +
            "  SELECT DISTINCT pr.MOMPROCESSCODE  " +
            "    FROM DGMOMPTDGMOMGLLJJCSJGXGL gxgl " +
            "     JOIN DGMOMPTDGMOMGLLJJCSJGXMX gxmx ON gxmx.PARENTID = gxgl.id AND gxmx.MOMDATASTATE = '0' " +
            "     JOIN DGMOMPTDGYJYSTANDARDPROCESS pr ON pr.id = gxmx.MOMPROCESSID AND pr.MOMDATASTATE = '0'  " +
            "  WHERE gxgl.MOMEFFECTIVEWORKSHOP = '3192aa47-9441-44ad-b494-87a3d17d3c9a'  " +
            "    AND (gxgl.MOMPROCESSNAME = '装配')) "
            ;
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
    public static final String updateDispatchDetailOrderSql = "UPDATE DGMOMPTDISPATCHORDERDETAIL SET REPORTQTY=NVL(REPORTQTY, 0)+?,REPORTSTATUS=? WHERE ID=? and DISPATCHNUMBER>REPORTQTY ";
    public static final String updateZPJHSql = "UPDATE DGMOMPTDGMOMGLLJJSCZXZJHBZ SET MOMCOMPLETEQTY=NVL(MOMCOMPLETEQTY, 0)+? WHERE id=? ";
    public static final String updateBGMainSql = "INSERT INTO  DGMOMPTDGMOMGLSCZXBZBG(" +
            "ID," +
            "MOMDISPATCHORDER," +
            "MOMDISPATCHORDERDETAIL," +
            "MOMCOMPLETEDQUANTNO," +
            "MOMCREATEEDIT_CREATEDBY," +
            "MOMCREATEEDIT_CREATEDON," +
            "MOMDATASTATE," +
            "MOMENDTIME," +
            "MOMPARTORDER,UUID" +
            ")  VALUES (?,?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?) ";
    public static final String deleteBGMainSql ="update DGMOMPTDGMOMGLSCZXBZBG set MOMDATASTATE='1' where MOMDISPATCHORDER=?";
    public static final String deleteBGDetailSql ="update DGMOMPTDGMOMHQYBZBGDMX  set MOMDATASTATE='1'where PARENTID in (select id from DGMOMPTDGMOMGLSCZXBZBG  where MOMDISPATCHORDER=?)";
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
            "MomBatchProductionOrderId,MOMMATERIALFORM)" +
            "values(?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),'0',?,?,?,?,?,?,?,?,?,?,?,?)";
    public static final String updateZZPData="update DGMOMPTDGMOMGLLJEJKGLXBK set MOMNUMBER=MOMNUMBER+?,MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF') where id=? ";
    public static final String selectZZPIdSql="select id from DGMOMPTDGMOMGLLJEJKGLXBK where MomBatchProductionOrderId=? and momdatastate=0";
    public static final String selectProcessQtySql="select min(FINISHEDNUM) from DGMOMPTDISPATCHORDER where BATCHCOMPONENTORDERID=? and hasdeleted=0 "+
            " AND processno IN ( " +
            "  SELECT DISTINCT pr.MOMPROCESSCODE  " +
            "    FROM DGMOMPTDGMOMGLLJJCSJGXGL gxgl " +
            "     JOIN DGMOMPTDGMOMGLLJJCSJGXMX gxmx ON gxmx.PARENTID = gxgl.id AND gxmx.MOMDATASTATE = '0' " +
            "     JOIN DGMOMPTDGYJYSTANDARDPROCESS pr ON pr.id = gxmx.MOMPROCESSID AND pr.MOMDATASTATE = '0'  " +
            "  WHERE gxgl.MOMEFFECTIVEWORKSHOP = '3192aa47-9441-44ad-b494-87a3d17d3c9a'  " +
            "    AND (gxgl.MOMPROCESSNAME = '装配')) ";
    public static final String getReportDataSql="SELECT " +
            " bg.id," +
            " regexp_replace( LISTAGG ( to_char( ger.NAME_CHS ), ',' ) WITHIN GROUP ( ORDER BY bg.id ), '([^,]+)(,\\1)*(,|$)', '\\1\\3' ) REPORTWORKER, " +
            " bg.MOMCOMPLETEDQUANTNO momCompletedQty, " +
            " TO_CHAR(bg.MOMCREATEEDIT_CREATEDON,'YYYY-MM-DD HH24:MI:SS') REPORTTIME, " +
            " dis.SINGLEMANHOUR " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJSCZXZJHBZ BZ " +
            " LEFT JOIN DGMOMPTDGMOMGLSCZXBZBG bg ON bz.id = bg.UUID " +
            " LEFT JOIN DGMOMPTDGMOMHQYBZBGDMX mx ON mx.PARENTID = bg.id " +
            " LEFT JOIN GSPUSER ger ON ger.id = mx.MOMEMPLOYEEID " +
            " LEFT JOIN DGMOMPTDISPATCHORDER dis ON bg.MOMDISPATCHORDER = dis.id " +
            " WHERE " +
            " bg.MOMDATASTATE=0 and bz.id=? " +
            " GROUP BY " +
            " bg.id," +
            " bg.MOMCOMPLETEDQUANTNO, " +
            " TO_CHAR(bg.MOMCREATEEDIT_CREATEDON,'YYYY-MM-DD HH24:MI:SS'), " +
            " dis.SINGLEMANHOUR";

    public static final String updateBatchOrderSql="UPDATE DGMOMPTCOMPONENTBATCHORDER SET FINISHQTY=NVL(FINISHQTY, 0)+? WHERE id=? ";
    public static final String updateBatchOrderStatusSql="UPDATE DGMOMPTCOMPONENTBATCHORDER SET ORDERSTATUS='2' where id=? and FINISHQTY=QTY";
    public static final String updateBJOrderStatusSql="UPDATE DGMOMPTDGMOMGLCLFSCGL set orderstatus='2' where id=( SELECT MOMPARTORDERID " +
            "                FROM DGMOMPTDGMOMGLLJJSCZXZJHBZ " +
            "                WHERE id = ? )";
    public static final String queryOrderStatusSql="SELECT " +
            "    CASE  " +
            "        WHEN COUNT(*) > 0 AND COUNT(*) = SUM(CASE WHEN ORDERSTATUS = '2' THEN 1 ELSE 0 END) " +
            "        THEN 1 " +
            "        ELSE 0 " +
            "    END AS status_check " +
            "FROM " +
            "    DGMOMPTCOMPONENTBATCHORDER  " +
            "WHERE " +
            "    COMPONENTORDERID IN (" +
            "        SELECT" +
            "            id " +
            "        FROM " +
            "            DGMOMPTCOMPONENTORDER " +
            "        WHERE" +
            "            PARTORDERPLANID = ( " +
            "                SELECT MOMPARTORDERID " +
            "                FROM DGMOMPTDGMOMGLLJJSCZXZJHBZ " +
            "                WHERE id = ?  " +
            "            ) " +
            "            AND MOMBY3 = '装配件' AND HASDELETED='0' " +
            "    ) AND HASDELETED='0'";

    public static final String selectIsRouteSql="SELECT\n" +
            "CASE\n" +
            "\t\t\n" +
            "\tWHEN\n" +
            "\t\tROUTELINE LIKE '%外购%' \n" +
            "\t\tOR ROUTELINE LIKE '%外委%' \n" +
            "\t\tOR ROUTELINE  LIKE '%外协%' THEN\n" +
            "\t\t\t1 ELSE 0 \n" +
            "\t\tEND AS qty \n" +
            "\tFROM\n" +
            "\t\tDGMOMPTDGFGMCOMPONENT \n" +
            "\tWHERE\n" +
            "\tSEQNO =? \n" +
            "\tAND SSBJGUID = ( SELECT SSBJGUID FROM DGMOMPTCOMPONENTORDER WHERE id = ? )";
    public static final String updateAssemblyPlanSql="update DGMOMPTDGMOMGLLJJSCZXZJHBZ set MOMCOMPLETEQTY=0 where id=?";
    public static final String updateSubDispatchOrderSql = "UPDATE DGMOMPTDISPATCHORDER SET FINISHEDNUM=nvl(FINISHQTY,0)-?  WHERE BATCHCOMPONENTORDERID=? and FINISHQTY>0 "+
            " AND processno IN ( " +
            "  SELECT DISTINCT pr.MOMPROCESSCODE  " +
            "    FROM DGMOMPTDGMOMGLLJJCSJGXGL gxgl " +
            "     JOIN DGMOMPTDGMOMGLLJJCSJGXMX gxmx ON gxmx.PARENTID = gxgl.id AND gxmx.MOMDATASTATE = '0' " +
            "     JOIN DGMOMPTDGYJYSTANDARDPROCESS pr ON pr.id = gxmx.MOMPROCESSID AND pr.MOMDATASTATE = '0'  " +
            "  WHERE gxgl.MOMEFFECTIVEWORKSHOP = '3192aa47-9441-44ad-b494-87a3d17d3c9a'  " +
            "    AND (gxgl.MOMPROCESSNAME = '装配')) ";
    public static final String updateSubDispatchOrderDetailSql = "UPDATE DGMOMPTDISPATCHORDERDETAIL SET REPORTQTY=0 WHERE MomWeeklyPlanId=?  ";
    public static final String updateInProcessSql= "update DGMOMPTDGMOMGLLJEJKGLXBK set MOMNUMBER=MOMNUMBER-?  where MomBatchProductionOrderId=? and MOMRELATEDPROCESSES='装配' and MOMNUMBER>0";
    public static final String updateInProcessZEROSql= "update DGMOMPTDGMOMGLLJEJKGLXBK set momdatastate='1'  where MomBatchProductionOrderId=? and MOMRELATEDPROCESSES='装配'";

    public static final String updateReportDataSql=" update DGMOMPTDGMOMGLSCZXBZBG set momdatastate='1' where uuid=?";
    public static final String updateReportDataDetailSql="update DGMOMPTDGMOMHQYBZBGDMX set momdatastate='1'  where PARENTID in(select id from DGMOMPTDGMOMGLSCZXBZBG where uuid=?)";
    public static final String updateSubBatchOrderSql="UPDATE DGMOMPTCOMPONENTBATCHORDER SET FINISHQTY=nvl(FINISHQTY,0)-? WHERE id=? and FINISHQTY>0";
}
