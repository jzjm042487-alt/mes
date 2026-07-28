package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmscadatomom.dgmomglfgmscadatomom.back.fgmjk.DispatchOrderSettleAccounts;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmscadatomom.dgmomglfgmscadatomom.back.fgmjk.util.*;
import org.springframework.stereotype.Service;
import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.sql.Connection;
import java.text.MessageFormat;
import java.util.List;
import java.util.UUID;


/**
 * 派工单结算信息接口实现类
 */
@Service
public class DispatchOrderSettleAccountsServiceImpl implements  DispatchOrderSettleAccountsService{

    StringBuilder findDispatchOrderSql_tj = new StringBuilder("");

   StringBuilder findDispatchOrderSql = new StringBuilder(" SELECT    " +
           "    DIS.ID,    " +
           "    DIS.BATCHNO,    " +
           "    DIS.JOBNUMBER,    " +
           "    DIS.PARTSDRAWINGNUMBER,    " +
           "    DIS.PARTSDRAWINGNAME,    " +
           "    DIS.PRODUCTIONSTATUS,    " +
           "    DIS.PROCESSSERIALNUMBER,    " +
           "    DIS.PROCESSNO,    " +
           "    DIS.PROCESSNAME,    " +
           "    DIS.PROCESSCONTENT,    " +
           "    DIS.PROJECTNAME,    " +
           "    DIS.COMPONENTDRAWINGNAME,    " +
           "    DIS.COMPONENTDRAWINGNUMBER,    " +
           "    DIS.QTY,    " +
           "    DIS.FINISHEDNUM,    " +
           "    DIS.MATERIALID,    " +
           "    DIS.SINGLEMANHOUR,    " +
           "    DIS.QUASIMANHOUR,    " +
           "    DIS.BASETOTALMANHOUR,    " +
           "    DIS.PARTORDERPLANID,    " +
           "    DETAIL.REPORTSTATUS,    " +
           "    DETAIL.DISPATCHNUMBER,    " +
           "    DETAIL.ID AS DETAILID,    " +
           "    DETAIL.TEAMID,BZGL.MOMTEAMNAME,DETAIL.SETTLEACCOUNTSTATUS    " +
           " FROM    " +
           "    DGMOMPTDISPATCHORDER DIS    " +
           "    LEFT JOIN DGMOMPTDISPATCHORDERDETAIL DETAIL ON DIS.ID = DETAIL.DISPATCHORDERID     " +
           "    LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = DETAIL.TEAMID " +
           " WHERE    " +
           "    DIS.HASDELETED = 0     " +
           "    AND DETAIL.HASDELETED = 0     " +
           "    AND DETAIL.REPORTSTATUS = 2 {0} "  +
           "    AND DETAIL.TEAMID = ?    " +
           "    AND DETAIL.ID IN (    " +
           "    SELECT    " +
           "    max( DETAIL.ID ) AS DETAILID     " +
           " FROM    " +
           "    DGMOMPTDISPATCHORDER DIS    " +
           "    LEFT JOIN DGMOMPTDISPATCHORDERDETAIL DETAIL ON DIS.ID = DETAIL.DISPATCHORDERID     " +
           " WHERE    " +
           "    DIS.HASDELETED = 0     " +
           "    AND DETAIL.HASDELETED = 0     " +
           "    AND DETAIL.REPORTSTATUS = 2     " +
           "    AND DETAIL.TEAMID = ?     " +
           " GROUP BY    " +
           "    DIS.ID,    " +
           "    DETAIL.TEAMID    " +
           "    ) ");

    StringBuilder findDispatchOrderSql_ys = new StringBuilder(" SELECT    " +
            "    DIS.ID,    " +
            "    DIS.BATCHNO,    " +
            "    DIS.JOBNUMBER,    " +
            "    DIS.PARTSDRAWINGNUMBER,    " +
            "    DIS.PARTSDRAWINGNAME,    " +
            "    DIS.PRODUCTIONSTATUS,    " +
            "    DIS.PROCESSSERIALNUMBER,    " +
            "    DIS.PROCESSNO,    " +
            "    DIS.PROCESSNAME,    " +
            "    DIS.PROCESSCONTENT,    " +
            "    DIS.PROJECTNAME,    " +
            "    DIS.COMPONENTDRAWINGNAME,    " +
            "    DIS.COMPONENTDRAWINGNUMBER,    " +
            "    DIS.QTY,    " +
            "    DIS.FINISHEDNUM,    " +
            "    DIS.MATERIALID,    " +
            "    DIS.SINGLEMANHOUR,    " +
            "    DIS.QUASIMANHOUR,    " +
            "    DIS.BASETOTALMANHOUR,    " +
            "    DIS.PARTORDERPLANID,    " +
            "    DETAIL.REPORTSTATUS,    " +
            "    DETAIL.DISPATCHNUMBER,    " +
            "    DETAIL.ID AS DETAILID,    " +
            "    DETAIL.TEAMID,BZGL.MOMTEAMNAME,DETAIL.SETTLEACCOUNTSTATUS    " +
            " FROM    " +
            "    DGMOMPTDISPATCHORDER DIS    " +
            "    LEFT JOIN DGMOMPTDISPATCHORDERDETAIL DETAIL ON DIS.ID = DETAIL.DISPATCHORDERID     " +
            "    LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = DETAIL.TEAMID " +
            " WHERE    " +
            "    DIS.HASDELETED = 0     " +
            "    AND DETAIL.HASDELETED = 0     " +
            "    AND DETAIL.REPORTSTATUS = 2 {0} "  +
            "    AND DETAIL.TEAMID = ?    " +
            "    AND DETAIL.ID IN (    " +
            "    SELECT    " +
            "    max( DETAIL.ID ) AS DETAILID     " +
            " FROM    " +
            "    DGMOMPTDISPATCHORDER DIS    " +
            "    LEFT JOIN DGMOMPTDISPATCHORDERDETAIL DETAIL ON DIS.ID = DETAIL.DISPATCHORDERID     " +
            " WHERE    " +
            "    DIS.HASDELETED = 0     " +
            "    AND DETAIL.HASDELETED = 0     " +
            "    AND DETAIL.REPORTSTATUS = 2     " +
            "    AND DETAIL.TEAMID = ?     " +
            " GROUP BY    " +
            "    DIS.ID,    " +
            "    DETAIL.TEAMID    " +
            "    ) ");










    StringBuilder findDispatchOrderDetailSql = new StringBuilder(" SELECT   " +
            "   DIS.ID,   " +
            "   DIS.BATCHNO,   " +
            "   DIS.JOBNUMBER,   " +
            "   DIS.PARTSDRAWINGNUMBER,   " +
            "   DIS.PARTSDRAWINGNAME,   " +
            "   DIS.PRODUCTIONSTATUS,   " +
            "   DIS.PROCESSSERIALNUMBER,   " +
            "   DIS.PROCESSNO,   " +
            "   DIS.PROCESSNAME,   " +
            "   DIS.PROCESSCONTENT,   " +
            "   DIS.PROJECTNAME,   " +
            "   DIS.COMPONENTDRAWINGNAME,   " +
            "   DIS.COMPONENTDRAWINGNUMBER,   " +
            "   DIS.QTY,   " +
            "   DIS.FINISHEDNUM,   " +
            "   DIS.MATERIALID,   " +
            "   DIS.SINGLEMANHOUR,   " +
            "   DIS.QUASIMANHOUR,   " +
            "   DIS.BASETOTALMANHOUR,   " +
            "   DIS.PARTORDERPLANID,   " +
            "   TO_CHAR(DETAIL.PLANDATE,{0}) as DISPATCHDATE,   " +
            "   DETAIL.REPORTSTATUS,   " +
            "   DETAIL.DISPATCHNUMBER,DETAIL.ID AS DETAILID,DETAIL.SETTLEACCOUNTSTATUS   " +
            " FROM   " +
            "   DGMOMPTDISPATCHORDER DIS   " +
            "   LEFT JOIN DGMOMPTDISPATCHORDERDETAIL DETAIL ON DIS.ID = DETAIL.DISPATCHORDERID    " +
            "WHERE   " +
            "   DIS.HASDELETED = 0    " +
            "   AND DIS.PRODUCTIONSTATUS != 0    "+
            "   AND DETAIL.HASDELETED = 0    " +
            "   AND DETAIL.REPORTSTATUS = 2    " +
            "   and DETAIL.SETTLEACCOUNTSTATUS IN ({1}) "+
            "   AND DETAIL.TEAMID = ? " +
            "   AND DIS.ID = ?  ORDER BY DETAIL.DISPATCHDATE  "
            );

    StringBuilder findBzComponentInfoSql = new StringBuilder("  SELECT " +
            " bzc.MOMSPECIFICATION, " +
            " bzc.MOMMATERIAL " +
            "FROM " +
            " DGMOMPTDGFGMBZCOMPONENT bzc  " +
            "WHERE " +
            " bzc.ID = ?  " +
            " AND bzc.MOMDATASTATE = 0 ");

    StringBuilder findDispatchOrderComponentBgPersonSql = new StringBuilder(" SELECT " +
            "  bzgl.MOMTEAMNAME, " +
            "  gsp.NAME_CHS AS MOMUSERNAME, " +
            "  sum( bzbgjl.MOMCOMPLETEDQUANTNO ) AS MOMCOMPLETEDQUANTNO, " +
            "  bzbgjl.MOMEMPLOYEEID, " +
            "  bzbgjl.MOMTEAMGROUP, " +
            "  max( bzbg.MOMDISPATCHORDERDETAIL ) AS MOMDISPATCHORDERDETAIL, " +
            "  disdetail.DISPATCHORDERID  " +
            " FROM " +
            "  DGMOMPTDGMOMHQYBZBGDMX bzbgjl " +
            "  LEFT JOIN GSPUSER gsp ON gsp.id = bzbgjl.MOMEMPLOYEEID " +
            "  LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = bzbgjl.MOMTEAMGROUP " +
            "  LEFT JOIN DGMOMPTDGMOMGLSCZXBZBG bzbg ON bzbgjl.PARENTID = bzbg.ID " +
            "  LEFT JOIN DGMOMPTDISPATCHORDERDETAIL disdetail ON disdetail.ID = bzbg.MOMDISPATCHORDERDETAIL  " +
            " WHERE " +
            "  BZBGJL.MOMEMPLOYEEID IS NOT NULL  " +
            "  AND BZBGJL.MOMTEAMGROUP IS NOT NULL  " +
            "  AND DISDETAIL.HASDELETED = 0  " +
            "  AND BZGL.MOMDATASTATE = 0  " +
            "  AND DISDETAIL.TEAMID = ? "+
            "  AND DISDETAIL.DISPATCHORDERID = ? "+
            "  AND DISDETAIL.ID IN ( {0} ) "+
            " GROUP BY " +
            "  disdetail.DISPATCHORDERID, " +
            "  bzbgjl.MOMTEAMGROUP, " +
            "  bzgl.MOMTEAMNAME, " +
            "  bzbgjl.MOMEMPLOYEEID, " +
            "  gsp.NAME_CHS ORDER BY bzbgjl.MOMTEAMGROUP,bzgl.MOMTEAMNAME ");

    StringBuilder findDispatchOrderBgJlDetail = new StringBuilder(" SELECT " +
            " bzgl.MOMTEAMNAME, " +
            " gsp.NAME_CHS AS MOMUSERNAME, " +
            " bzbgjl.MOMCOMPLETEDQUANTNO AS MOMCOMPLETEDQUANTNOSTR, " +
            " bzbgjl.MOMEMPLOYEEID, " +
            " bzbgjl.MOMTEAMGROUP, " +
            " bzbg.MOMDISPATCHORDERDETAIL, " +
            " disdetail.DISPATCHORDERID, " +
            " TO_CHAR( bzbg.MOMENDTIME, 'yyyy-mm-dd hh24:mi:ss' ) AS MOMENDTIME  " +
            " FROM " +
            " DGMOMPTDGMOMHQYBZBGDMX bzbgjl " +
            " LEFT JOIN GSPUSER gsp ON gsp.id = bzbgjl.MOMEMPLOYEEID " +
            " LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = bzbgjl.MOMTEAMGROUP " +
            " LEFT JOIN DGMOMPTDGMOMGLSCZXBZBG bzbg ON bzbgjl.PARENTID = bzbg.ID " +
            " LEFT JOIN DGMOMPTDISPATCHORDERDETAIL disdetail ON disdetail.ID = bzbg.MOMDISPATCHORDERDETAIL  " +
            " WHERE " +
            " bzbgjl.MOMEMPLOYEEID IS NOT NULL  " +
            " AND bzbgjl.MOMTEAMGROUP IS NOT NULL  " +
            " AND disdetail.HASDELETED = 0  " +
            " AND bzgl.MOMDATASTATE = 0  " +
            " AND disdetail.ID = ? " +
            " ORDER BY TO_CHAR( bzbg.MOMENDTIME, 'yyyy-mm-dd hh24:mi:ss' )  desc ");


    StringBuilder saveDispatchOrderComponentJSpersonSql = new StringBuilder(" insert into DGMOMPTDGMOMFGMJS (" +
            " ID,   " +
            " MOMCREATEEDIT_CREATEDBY,   " +
            " MOMCREATEEDIT_CREATEDON,   " +
            " MOMDATASTATE,   " +
            " MOMDISPATCHORDERID,   " +
            " MOMLSABANDON,   " +
            " MOMPARTID,   " +
            " MOMTEAMGROUPID,   " +
            " VERSION,MOMREMARK,MOMBY1 ) values (?,?,?,?,?,?,?,?,?,?,?) ");


    StringBuilder saveDispatchOrderComponentJSBHSql = new StringBuilder(" insert into DGMOMPTDGMOMFGMJS (" +
            " ID,   " +
            " MOMCREATEEDIT_CREATEDBY,   " +
            " MOMCREATEEDIT_CREATEDON,   " +
            " MOMDATASTATE,   " +
            " MOMDISPATCHORDERID,   " +
            " MOMLSABANDON,   " +
            " MOMPARTID,   " +
            " MOMTEAMGROUPID,   " +
            " VERSION," +
            " MOMREMARK," +
            " MOMBY1 ) values (?,?,?,?,?,?,?,?,?,?,?)  ");



    StringBuilder updateDispatchOrderSettleaCcountStatusSql = new StringBuilder(" update DGMOMPTDISPATCHORDERDETAIL " +
            " set SETTLEACCOUNTSTATUS = ? " +
            " where ID IN ({0})   ");



    StringBuilder saveDispatchOrderComponentJSpersonMXSql = new StringBuilder(" insert into DGMOMPTDGMOMFGMJSMX (" +
            " ID,   " +
            " MOMALLOTTEDTIME,   " +
            " MOMCOMPLETEDQUANTNO,   " +
            " MOMCREATEEDIT_CREATEDBY,   " +
            " MOMCREATEEDIT_CREATEDON,   " +
            " MOMDATASTATE,   " +
            " MOMDISPATCHORDERID,   " +
            " MOMEMPLOYEEID,   " +
            " MOMLSABANDON,   " +
            " MOMPARTID,   " +
            " MOMTEAMGROUPID,   " +
            " PARENTID "+
            " ) values (?,?,?,?,?,?,?,?,?,?,?,?) ");


    StringBuilder findDispatchOrderSettleAccountRecordsSql = new StringBuilder(" SELECT " +
            "  JS.ID, " +
            "  JS.MOMCREATEEDIT_CREATEDBY AS AUDITOR, " +
            "  TO_CHAR(JS.MOMCREATEEDIT_CREATEDON, 'YYYY-MM-DD HH24:MI:SS') AS AUDITORTIME, " +
            "  JS.MOMLSABANDON, " +
            "  BZGL.MOMTEAMNAME,JS.MOMREMARK  " +
            " FROM " +
            "  DGMOMPTDGMOMFGMJS JS " +
            "  LEFT JOIN DGMOMPTDGMOMGLHQYBZGL BZGL ON BZGL.ID = JS.MOMTEAMGROUPID  " +
            " WHERE " +
            "  JS.MOMDATASTATE = 0 " +
            "  AND JS.MOMDISPATCHORDERID = ? " +
            "  AND JS.MOMTEAMGROUPID  = ?  order by TO_CHAR(JS.MOMCREATEEDIT_CREATEDON, 'YYYY-MM-DD HH24:MI:SS')  ");


    StringBuilder findDispatchOrderSettleAccountRecordsMX = new StringBuilder(" SELECT   " +
            "   JLMX.MOMALLOTTEDTIME,   " +
            "   JLMX.MOMCOMPLETEDQUANTNO,   " +
            "   BZGL.MOMTEAMNAME,   " +
            "   GSP.NAME_CHS AS MOMUSERNAME    " +
            " FROM   " +
            "   DGMOMPTDGMOMFGMJSMX JLMX   " +
            "   LEFT JOIN DGMOMPTDGMOMGLHQYBZGL BZGL ON BZGL.ID = JLMX.MOMTEAMGROUPID   " +
            "   LEFT JOIN GSPUSER GSP ON GSP.ID = JLMX.MOMEMPLOYEEID    " +
            " WHERE   " +
            "   JLMX.MOMDATASTATE = 0    " +
            "   AND JLMX.PARENTID = ?    " +
            " ORDER BY   " +
            "   BZGL.MOMTEAMNAME,   " +
            "   GSP.NAME_CHS ");

    StringBuilder findDispatchOrderComponentJS = new StringBuilder(" SELECT " +
            "  js.ID, " +
            "  js.MOMLSABANDON  " +
            " FROM " +
            "  DGMOMPTDGMOMFGMJS js  " +
            " WHERE " +
            "  js.MOMDISPATCHORDERID = ?  " +
            "  AND js.MOMTEAMGROUPID = ?  " +
            "  AND js.MOMDATASTATE = 0 ");

    StringBuilder findDispatchOrderComponentYxJs = new StringBuilder(" SELECT " +
            "  js.ID, " +
            "  js.MOMLSABANDON," +
            "  js.MOMBY1  " +
            " FROM " +
            "  DGMOMPTDGMOMFGMJS js  " +
            " WHERE " +
            "  js.MOMDISPATCHORDERID = ?  " +
            "  AND js.MOMTEAMGROUPID = ?  " +
            "  AND js.MOMLSABANDON = 1 "+
            "  AND js.MOMDATASTATE = 0 ");


    StringBuilder findDispatchOrderComponentJsStaue = new StringBuilder(" SELECT  " +
            "  dis.ID,  " +
            "  dis.SETTLEACCOUNTSTATUS,  " +
            "  dis.TEAMID  " +
            "FROM  " +
            "  DGMOMPTDISPATCHORDERDETAIL dis   " +
            "WHERE  " +
            "  dis.DISPATCHORDERID = ?   " +
            "  AND dis.TEAMID = ?   " +
            "  AND dis.HASDELETED = 0   " +
            "ORDER BY  " +
            "  dis.DISPATCHDATE desc ");


    StringBuilder findDispatchOrderComponentCount = new StringBuilder(" SELECT   " +
            "   dis.ID    " +
            " FROM   " +
            "   DGMOMPTDISPATCHORDERDETAIL dis    " +
            " WHERE   " +
            "   dis.DISPATCHORDERID = ?    " +
            "   AND dis.TEAMID = ?   " +
            "   AND dis.HASDELETED = 0    " +
            "   AND dis.SETTLEACCOUNTSTATUS != 2 ");

    StringBuilder findDispatchOrderComponentJHCount = new StringBuilder(" SELECT   " +
            "   dis.ID,dis.DISPATCHNUMBER     " +
            " FROM   " +
            "   DGMOMPTDISPATCHORDERDETAIL dis    " +
            " WHERE   " +
            "   dis.ID IN ({0})    " +
            "   AND dis.HASDELETED = 0    " +
            "    ");

    StringBuilder updateDispatchOrderXfStaue = new StringBuilder(" UPDATE DGMOMPTDISPATCHORDER    " +
            " SET PLANSTATUS = ?,   " +
            " TEAMPLANFINISHQTY = TEAMPLANFINISHQTY - ?    " +
            " WHERE   " +
            " ID = ? ");


    public AjaxResult findDispatchOrderNotSettleAccounts(DispatchOrderSettleAccount dispatchOrderSettleAccount, HttpServletRequest request) {
        Connection conn = null;
        findDispatchOrderSql_tj = new StringBuilder("");
        try {
            Integer totality = 0;
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //每页有多少条
            Integer limitLength = Integer.parseInt(request.getParameter("limitlength"));
            //当前第多少页
            Integer startPage = Integer.parseInt(request.getParameter("startpage"));
            //获取当前人员所在班组
            dispatchOrderSettleAccount.setTEAMID("d51dda19-c47e-4fe1-8c2c-d79d430be067");
            findDispatchOrderSql = findDispatchOrderSql_ys;
            if(dispatchOrderSettleAccount.getJOBNUMBER() != null && !dispatchOrderSettleAccount.getJOBNUMBER().equals("")){
                findDispatchOrderSql_tj.append("  AND DIS.JOBNUMBER like '%"+dispatchOrderSettleAccount.getJOBNUMBER()+"%' ");
            }
            if(dispatchOrderSettleAccount.getPARTSDRAWINGNUMBER() != null && !dispatchOrderSettleAccount.getPARTSDRAWINGNUMBER().equals("")){
                findDispatchOrderSql_tj.append("  AND DIS.PARTSDRAWINGNUMBER like '%"+dispatchOrderSettleAccount.getPARTSDRAWINGNUMBER()+"%' ");
            }

            if(dispatchOrderSettleAccount.getCOMPONENTDRAWINGNUMBER() != null && !dispatchOrderSettleAccount.getCOMPONENTDRAWINGNUMBER().equals("")){
                findDispatchOrderSql_tj.append("  AND DIS.COMPONENTDRAWINGNUMBER like '%"+dispatchOrderSettleAccount.getCOMPONENTDRAWINGNUMBER()+"%' ");
            }

            if(dispatchOrderSettleAccount.getPROCESSNO() != null && !dispatchOrderSettleAccount.getPROCESSNO().equals("")){
                findDispatchOrderSql_tj.append("  AND DIS.PROCESSNO like '%"+dispatchOrderSettleAccount.getPROCESSNO()+"%' ");
            }
            if(dispatchOrderSettleAccount.getPROCESSNAME() != null && !dispatchOrderSettleAccount.getPROCESSNAME().equals("")){
                findDispatchOrderSql_tj.append("  AND DIS.PROCESSNAME like '%"+dispatchOrderSettleAccount.getPROCESSNAME()+"%' ");
            }
            if(dispatchOrderSettleAccount.getPROCESSCONTENT() != null && !dispatchOrderSettleAccount.getPROCESSCONTENT().equals("")){
                findDispatchOrderSql_tj.append("  AND DIS.PROCESSCONTENT like '%"+dispatchOrderSettleAccount.getPROCESSCONTENT()+"%' ");
            }
            List<DispatchOrderSettleAccount> dispatchOrderSettleAccountList = JDBCUtils.getForList(conn,DispatchOrderSettleAccount.class, StringUtils.getPageSqlByOracle(StringPJ(findDispatchOrderSql.toString(),findDispatchOrderSql_tj.toString()), limitLength, startPage).toString(),dispatchOrderSettleAccount.getTEAMID(),dispatchOrderSettleAccount.getTEAMID());
            if(dispatchOrderSettleAccountList != null && dispatchOrderSettleAccountList.size() > 0 ){
                List<DispatchOrderSettleAccount> dispatchOrderSettleAccountListCount = JDBCUtils.getForList(conn,DispatchOrderSettleAccount.class, StringPJ(findDispatchOrderSql.toString(),findDispatchOrderSql_tj.toString()),dispatchOrderSettleAccount.getTEAMID(),dispatchOrderSettleAccount.getTEAMID());
                totality = dispatchOrderSettleAccountListCount.size();
            }
            //合计工时转化;
            if(dispatchOrderSettleAccountList != null && dispatchOrderSettleAccountList.size() > 0){
                for (DispatchOrderSettleAccount orderSettleAccount : dispatchOrderSettleAccountList) {
                    BigDecimal basetotalmanhour = orderSettleAccount.getBASETOTALMANHOUR();
                    if(basetotalmanhour!=null){
                        int basetotalmanhourz = basetotalmanhour.intValue();
                        if(basetotalmanhourz > 0){
                            //分钟转--小时:分钟
                            String basetotalmanhourf = minConvertMinHour(basetotalmanhourz);
                            orderSettleAccount.setBASETOTALMANHOURSTR(basetotalmanhourf);
                        }
                    }
                    //===============================================================================判断是否结算了;
                    //如果不存在结算记录；就是未结算；
                    List<DgMomFgmJs> dgMomFgmJsmxList = JDBCUtils.getForList(conn,DgMomFgmJs.class,findDispatchOrderComponentJS.toString(),orderSettleAccount.getID(),orderSettleAccount.getTEAMID());
                    if(dgMomFgmJsmxList == null || dgMomFgmJsmxList.size() == 0){
                        orderSettleAccount.setSETTLEACCOUNTSTATUS("0");
                    }else{
                       //已结算
                       //查询所有的班计划
                        List<DispatchOrderSettleAccount> dispatchOrderSettleAccountList1 = JDBCUtils.getForList(conn,DispatchOrderSettleAccount.class,findDispatchOrderComponentJsStaue.toString(),orderSettleAccount.getID(),orderSettleAccount.getTEAMID());
                        for (DispatchOrderSettleAccount settleAccount : dispatchOrderSettleAccountList1) {
                            if(settleAccount.getSETTLEACCOUNTSTATUS().equals("0") ){
                                    //结算中
                                    orderSettleAccount.setSETTLEACCOUNTSTATUS("1");
                                    break;
                            }
                            if(settleAccount.getSETTLEACCOUNTSTATUS().equals("2") ){
                               //曾经做过驳回操作；
                               // 结算中
                               orderSettleAccount.setSETTLEACCOUNTSTATUS("1");
                               //查询有效的班计划
                                 List<DispatchOrderSettleAccount> dispatchOrderSettleAccountList2 = JDBCUtils.getForList(conn,DispatchOrderSettleAccount.class,findDispatchOrderComponentCount.toString(),orderSettleAccount.getID(),orderSettleAccount.getTEAMID());
                                 if(dispatchOrderSettleAccountList2 != null && dispatchOrderSettleAccountList2.size() > 0){
                                     int yxCount = dispatchOrderSettleAccountList2.size();
                                     int jxCount = 0;
                                     //查询有效的结算记录；
                                     List<DgMomFgmJs> dgMomFgmJsmxList1 = JDBCUtils.getForList(conn,DgMomFgmJs.class,findDispatchOrderComponentYxJs.toString(),orderSettleAccount.getID(),orderSettleAccount.getTEAMID());
                                     if(dgMomFgmJsmxList1 != null && dgMomFgmJsmxList1.size() > 0){
                                         for (DgMomFgmJs dgMomFgmJs : dgMomFgmJsmxList1) {
                                             jxCount += dgMomFgmJs.getMOMBY1().split(",").length;
                                         }
                                         if(yxCount >  jxCount){
                                             //结算中
                                             orderSettleAccount.setSETTLEACCOUNTSTATUS("1");
                                             break;
                                         }
                                         if(yxCount ==  jxCount){
                                             //已结算
                                             orderSettleAccount.setSETTLEACCOUNTSTATUS("2");
                                             break;
                                         }
                                     }
                                 }
                            }
                            orderSettleAccount.setSETTLEACCOUNTSTATUS("2");
                        }
                    }
                }
            }
            conn.commit();
            return AjaxResult.success("查询成功",dispatchOrderSettleAccountList,totality);
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }



    /**
     * 查询派工单对应的零件信息
     * @param dispatchOrderSettleAccount
     * @return
     */
    public AjaxResult findDispatchOrderComponentInfo(DispatchOrderSettleAccount dispatchOrderSettleAccount) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            DgMomFgmBzComponent dgMomFgmBzComponentInfo = JDBCUtils.getInstance(conn, DgMomFgmBzComponent.class, findBzComponentInfoSql.toString(),dispatchOrderSettleAccount.getMATERIALID());
            conn.commit();
            return AjaxResult.success(dgMomFgmBzComponentInfo);
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    /**
     * 查询报工人员信息
     */
    public AjaxResult findDispatchOrderComponentBgPerson(DispatchOrderSettleAccount dispatchOrderSettleAccount) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);


            List<TeamGroupBg> teamGroupBgList = JDBCUtils.getForList(conn,TeamGroupBg.class,StringPJ(findDispatchOrderComponentBgPersonSql.toString(), StringUtils.conversionDataForIn(dispatchOrderSettleAccount.getDETAILID())),dispatchOrderSettleAccount.getTEAMID(),dispatchOrderSettleAccount.getID());
            //总工时
            BigDecimal basetotalmanhour = dispatchOrderSettleAccount.getBASETOTALMANHOUR();
            //总工时(Double)
            Double basetotalmanhourz = basetotalmanhour.doubleValue();
            //计划数量
            BigDecimal qty = dispatchOrderSettleAccount.getQTY();
            //计划数量(Double)
            Double jhs = qty.doubleValue();
            if(basetotalmanhour != null){
                if(teamGroupBgList != null && teamGroupBgList.size() > 0){
                    for (TeamGroupBg teamGroupBg : teamGroupBgList) {
                        //处理工时问题;
                        BigDecimal momcompletedquantno = teamGroupBg.getMOMCOMPLETEDQUANTNO();
                        Double momcompleted = momcompletedquantno.doubleValue();
                        Double divide = MathUtil.divide(momcompleted, jhs, 4);  //百分比(个人完工数量/总计划数量)
                        Double fz = MathUtil.multiply_2(divide, basetotalmanhourz, 4);
                        Double floor = Math.floor(fz);
                        int i = floor.intValue();                                    //个人工时(分钟)
                        teamGroupBg.setGrbasetotalmanhour(minConvertMinHour(i));     //分钟转--小时:分钟
                    }
                }
            }
            conn.commit();
            return AjaxResult.success(teamGroupBgList);
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }


    }

    /**
     * 保存审核记录
     */
    public AjaxResult saveDispatchOrderComponentJSperson(List<DgMomFgmJsmx> dgMomFgmJsmxList, HttpServletRequest request) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //路径参数校验
            String momDispatchOrderId = request.getParameter("momdispatchorderid");
            String momPartid = request.getParameter("mompartid");
            String momTeamGroupId = request.getParameter("momteamgroupid");
            String momlsAbandon = request.getParameter("momlsabandon");
            String momRemark = request.getParameter("momremark");
            if(StringUtils.isEmpty(momlsAbandon)){
                throwException("操作业务标识不能为空!", -1);
            }
            if(StringUtils.isEmpty(momDispatchOrderId)){
                throwException("派工单ID不能为空!", -1);
            }
            if(StringUtils.isEmpty(momPartid)){
                throwException("部件计划ID不能为空!", -1);
            }
            if(StringUtils.isEmpty(momTeamGroupId)){
                throwException("执行班组ID不能为空!", -1);
            }
            if(StringUtils.isEmpty(momTeamGroupId)){
                throwException("执行班组ID不能为空!", -1);
            }
            if(momlsAbandon.equals("1")){
                //审核通过===============================================================================================
                //报工人员工时参数校验
                if(dgMomFgmJsmxList == null || dgMomFgmJsmxList.size() == 0){
                    throwException("人员工时参数不能为空!", -1);
                }
                //数据封装;
                //主表；
                DgMomFgmJs dgMomFgmJs = new DgMomFgmJs();
                dgMomFgmJs.setID(UUID.randomUUID().toString());
                dgMomFgmJs.setVERSION(new java.sql.Date(new java.util.Date().getTime()));
                dgMomFgmJs.setMOMDISPATCHORDERID(momDispatchOrderId);
                dgMomFgmJs.setMOMPARTID(momPartid);
                dgMomFgmJs.setMOMTEAMGROUPID(momTeamGroupId);
                dgMomFgmJs.setMOMLSABANDON(momlsAbandon);
                dgMomFgmJs.setMOMCREATEEDIT_CREATEDBY("admin");
                dgMomFgmJs.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new java.util.Date().getTime()));
                dgMomFgmJs.setMOMDATASTATE("0");
                dgMomFgmJs.setMOMREMARK(momRemark.split("#")[0]);
                dgMomFgmJs.setMOMBY1(momRemark.split("#")[1]);
                //封装明细;
                for (DgMomFgmJsmx dgMomFgmJsmx : dgMomFgmJsmxList) {
                    dgMomFgmJsmx.setID(UUID.randomUUID().toString());
                    dgMomFgmJsmx.setPARENTID(dgMomFgmJs.getID());
                    dgMomFgmJsmx.setMOMDISPATCHORDERID(momDispatchOrderId);
                    dgMomFgmJsmx.setMOMPARTID(momPartid);
                    dgMomFgmJsmx.setMOMLSABANDON(momlsAbandon);
                    dgMomFgmJsmx.setMOMCREATEEDIT_CREATEDBY("admin");
                    dgMomFgmJsmx.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new java.util.Date().getTime()));
                    dgMomFgmJsmx.setMOMDATASTATE("0");
                    dgMomFgmJsmx.setMOMTEAMGROUPID(dgMomFgmJsmx.getMOMTEAMGROUP());
                    dgMomFgmJsmx.setMOMALLOTTEDTIME(dgMomFgmJsmx.getGrbasetotalmanhour());
                    //工时转化;小时:分钟-->分钟；
                    String momallottedtime = dgMomFgmJsmx.getMOMALLOTTEDTIME();
                    dgMomFgmJsmx.setMOMALLOTTEDTIME(minHourConvertMin(momallottedtime));
                }
                //数据保存;
                //保存主表;
                int insertCount = JDBCUtils.update(conn, saveDispatchOrderComponentJSpersonSql.toString(),
                        dgMomFgmJs.getID(), dgMomFgmJs.getMOMCREATEEDIT_CREATEDBY(), dgMomFgmJs.getMOMCREATEEDIT_CREATEDON(), dgMomFgmJs.getMOMDATASTATE(), dgMomFgmJs.getMOMDISPATCHORDERID(),
                        dgMomFgmJs.getMOMLSABANDON(), dgMomFgmJs.getMOMPARTID(), dgMomFgmJs.getMOMTEAMGROUPID(), dgMomFgmJs.getVERSION(),dgMomFgmJs.getMOMREMARK(),dgMomFgmJs.getMOMBY1());
                if(insertCount == 0){
                    throwException("保存结算审核主表时发生了SQL异常!!!", -1);
                }
                //保存明细;
                for (DgMomFgmJsmx dgMomFgmJsmx : dgMomFgmJsmxList) {
                    int insertCountMX = JDBCUtils.update(conn, saveDispatchOrderComponentJSpersonMXSql.toString(),
                            dgMomFgmJsmx.getID(),dgMomFgmJsmx.getMOMALLOTTEDTIME(),dgMomFgmJsmx.getMOMCOMPLETEDQUANTNO(),dgMomFgmJsmx.getMOMCREATEEDIT_CREATEDBY(),
                            dgMomFgmJsmx.getMOMCREATEEDIT_CREATEDON(),dgMomFgmJsmx.getMOMDATASTATE(),dgMomFgmJsmx.getMOMDISPATCHORDERID(),dgMomFgmJsmx.getMOMEMPLOYEEID(),
                            dgMomFgmJsmx.getMOMLSABANDON(),dgMomFgmJsmx.getMOMPARTID(),dgMomFgmJsmx.getMOMTEAMGROUPID(),dgMomFgmJsmx.getPARENTID());
                    if(insertCountMX == 0){
                        throwException("保存结算审核明细表时发生了SQL异常!!!", -1);
                    }
                }
            }else{
                //审核不通过(驳回)===============================================================================================
                if(StringUtils.isEmpty(momRemark)){
                    throwException("驳回原因不能为空!", -1);
                }
                //数据封装;
                //主表;
                DgMomFgmJs dgMomFgmJs = new DgMomFgmJs();
                dgMomFgmJs.setID(UUID.randomUUID().toString());
                dgMomFgmJs.setVERSION(new java.sql.Date(new java.util.Date().getTime()));
                dgMomFgmJs.setMOMDISPATCHORDERID(momDispatchOrderId);
                dgMomFgmJs.setMOMPARTID(momPartid);
                dgMomFgmJs.setMOMTEAMGROUPID(momTeamGroupId);
                dgMomFgmJs.setMOMLSABANDON(momlsAbandon);
                dgMomFgmJs.setMOMCREATEEDIT_CREATEDBY("admin");
                dgMomFgmJs.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new java.util.Date().getTime()));
                dgMomFgmJs.setMOMDATASTATE("0");
                dgMomFgmJs.setMOMREMARK(momRemark.split("#")[0]);
                dgMomFgmJs.setMOMBY1(momRemark.split("#")[1]);
                //保存主表;
                int insertCount = JDBCUtils.update(conn, saveDispatchOrderComponentJSBHSql.toString(),
                        dgMomFgmJs.getID(), dgMomFgmJs.getMOMCREATEEDIT_CREATEDBY(), dgMomFgmJs.getMOMCREATEEDIT_CREATEDON(), dgMomFgmJs.getMOMDATASTATE(), dgMomFgmJs.getMOMDISPATCHORDERID(),
                        dgMomFgmJs.getMOMLSABANDON(), dgMomFgmJs.getMOMPARTID(), dgMomFgmJs.getMOMTEAMGROUPID(), dgMomFgmJs.getVERSION(),dgMomFgmJs.getMOMREMARK(),dgMomFgmJs.getMOMBY1());
                if(insertCount == 0){
                    throwException("保存结算审核主表时发生了SQL异常!!!", -1);
                }
                //驳回后，更新派工单的制定班计划数量和状态；
                String momDispatchOrderDetailIds =  momRemark.split("#")[1];
                //查询这几个派工单明细的生产数量;
                Integer dispatchnumber = 0;
                List<DispatchOrderSettleAccount> dispatchOrderSettleAccountList2 = JDBCUtils.getForList(conn,DispatchOrderSettleAccount.class,StringPJ(findDispatchOrderComponentJHCount.toString(),StringUtils.conversionDataForIn(momDispatchOrderDetailIds)));
                for (DispatchOrderSettleAccount dispatchOrderSettleAccount : dispatchOrderSettleAccountList2) {
                    dispatchnumber += dispatchOrderSettleAccount.getDISPATCHNUMBER().intValue();
                }
                int updatetCount1 = JDBCUtils.update(conn,updateDispatchOrderXfStaue.toString(), 1,dispatchnumber,momDispatchOrderId);
                if(updatetCount1 == 0){
                    throwException("更新派工单的下发数量和下发状态时发生了SQL异常!!!", -1);
                }
            }
            //更新派工单明细状态;
            int updatetCount = JDBCUtils.update(conn, StringPJ(updateDispatchOrderSettleaCcountStatusSql.toString(),StringUtils.conversionDataForIn(momRemark.split("#")[1])),momlsAbandon);
            if(updatetCount == 0){
                throwException("更新工单结算状态时发生了SQL异常!!!", -1);
            }
            conn.commit();
            return AjaxResult.success();
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }


    /**
     * 抛出错误
     * @param argErrMessage 异常信息
     */
    private void throwException(String argErrMessage, int errorCode) throws BaseException {
        BaseRuntimeException baseEx = new BaseRuntimeException();
        baseEx.setAlterErrMessage(argErrMessage);
        baseEx.setErrorCode(errorCode);
        // 抛出异常
        throw baseEx;
    }



    //分钟--转--小时:分钟
    private String minConvertMinHour(int basetotalmanhourz) {
        Double floor = Math.floor(basetotalmanhourz / 60);
        int i = floor.intValue();
        if(i > 0){
            int fz =  basetotalmanhourz - (i * 60);
            return i+":"+fz;
        }else{
            return "00:"+basetotalmanhourz;
        }
    }


    //小时:分钟--转--分钟
    private String minHourConvertMin(String momallottedtime) {
        String fz = "0";
       if(momallottedtime!=null && !momallottedtime.equals("")){
           String xs_t = momallottedtime.split(":")[0];
           String fz_t = momallottedtime.split(":")[1];
           int xs_t_z = Integer.parseInt(xs_t) * 60;
           int fz_t_z = Integer.parseInt(fz_t);
           fz = (xs_t_z + fz_t_z)+"";
       }
       return fz;
    }


    /**
     * 查询派工单明细,即完工的班计划工单
     * @param
     * @return
     */
    public AjaxResult findWgDispatchOrderDetail(DispatchOrderSettleAccount dispatchOrderSettleAccount) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<DispatchOrderSettleAccount> dispatchOrderSettleAccountList = JDBCUtils.getForList(conn, DispatchOrderSettleAccount.class, StringPJ(findDispatchOrderDetailSql.toString(),"'YYYY-MM-DD'",StringUtils.conversionDataForIn(dispatchOrderSettleAccount.getSETTLEACCOUNTSTATUS())),dispatchOrderSettleAccount.getTEAMID(),dispatchOrderSettleAccount.getID());
            conn.commit();
            return AjaxResult.success(dispatchOrderSettleAccountList);
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }


    /**
     * 查询派工单的报工记录明细
     * @param dispatchOrderSettleAccount
     * @return
     */
    public AjaxResult findDispatchOrderBgJlDetail(DispatchOrderSettleAccount dispatchOrderSettleAccount) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<TeamGroupBg> teamGroupBgList = JDBCUtils.getForList(conn,TeamGroupBg.class,findDispatchOrderBgJlDetail.toString(),dispatchOrderSettleAccount.getDETAILID());
            conn.commit();
            return AjaxResult.success(teamGroupBgList);
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }


    /**
     * 查询结算记录;
     */
    public AjaxResult findDispatchOrderSettleAccountRecords(DispatchOrderSettleAccount dispatchOrderSettleAccount) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<DgMomFgmJs> dgMomFgmJsList = JDBCUtils.getForList(conn,DgMomFgmJs.class,findDispatchOrderSettleAccountRecordsSql.toString(),dispatchOrderSettleAccount.getID(),dispatchOrderSettleAccount.getTEAMID());
            conn.commit();
            return AjaxResult.success(dgMomFgmJsList);
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    public AjaxResult findDispatchOrderSettleAccountRecordsMX(DgMomFgmJs dgMomFgmJs) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<DgMomFgmJsmx> dgMomFgmJsMxList = JDBCUtils.getForList(conn,DgMomFgmJsmx.class,findDispatchOrderSettleAccountRecordsMX.toString(),dgMomFgmJs.getID());
            if(dgMomFgmJsMxList != null && dgMomFgmJsMxList.size() > 0){
                for (DgMomFgmJsmx dgMomFgmJsmx : dgMomFgmJsMxList) {
                    String momallottedtime = dgMomFgmJsmx.getMOMALLOTTEDTIME();
                    if(momallottedtime!=null && !momallottedtime.equals("")){
                        dgMomFgmJsmx.setMOMALLOTTEDTIME(minConvertMinHour(Integer.parseInt(momallottedtime)));
                    }
                }
            }
            conn.commit();
            return AjaxResult.success(dgMomFgmJsMxList);
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }



    }


    public static String StringPJ(String context,Object... param) {
        String str = null;
        str = MessageFormat.format( context,  param);
        return str;
    }



}



