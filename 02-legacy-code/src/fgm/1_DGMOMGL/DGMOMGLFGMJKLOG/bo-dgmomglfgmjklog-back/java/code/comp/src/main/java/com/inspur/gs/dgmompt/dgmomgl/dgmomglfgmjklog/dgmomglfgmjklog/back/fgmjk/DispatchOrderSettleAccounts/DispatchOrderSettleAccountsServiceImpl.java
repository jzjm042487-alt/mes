package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.DispatchOrderSettleAccounts;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.ConstantAllocation;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.*;
import okhttp3.*;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.PathParam;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import static com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.ExtensionPlan.ExtensionPlanServiceImpl.throwException111;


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


    public AjaxResult findDispatchOrderNotSettleAccounts(DispatchOrderSettleAccount dispatchOrderSettleAccount,Integer limitLength,Integer startPage) {
        Connection conn = null;
        findDispatchOrderSql_tj = new StringBuilder("");
        try {
            Integer totality = 0;
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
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
    public AjaxResult saveDispatchOrderComponentJSperson(List<DgMomFgmJsmx> dgMomFgmJsmxList,
                                                         String momDispatchOrderId,
                                                         String momPartid,
                                                         String momTeamGroupId,
                                                         String momlsAbandon,
                                                         String momRemark) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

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


    /**
     * 统一入口
     * 普通派工单报工，统计报工人员及报工时间；
     */
    public AjaxResult recordsDispatchOrderReportWorkPersonnelandTime(List<DgMomFgmJs> dgMomFgmJsList) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //参数校验；统计报工人员及报工时间
            checkDispatchOrderReportWorkPersonnelandTime(dgMomFgmJsList);
            //校验派工单是否有效；
            checkDispatchOrderInfo(dgMomFgmJsList,conn);



            //执行核心业务;
            for (DgMomFgmJs dgMomFgmJs : dgMomFgmJsList) {
                StringBuilder sql = new StringBuilder("SELECT dis.ID,dis.REPORTINGWORKER  FROM " +
                        "  DGMOMPTDISPATCHORDER dis  WHERE " +
                        "  dis.HASDELETED = 0 AND dis.ID = '"+dgMomFgmJs.getDISPATCHORDERID()+"' ");
                List<DgMomFgmJs> forList = JDBCUtils.getForList(conn, DgMomFgmJs.class, sql.toString());
                DgMomFgmJs dgMomFgmJs1 = forList.get(0);
                String reportingworker = dgMomFgmJs1.getREPORTINGWORKER();
                if(reportingworker != null && !reportingworker.equals("")){
                    String dqbgr = dgMomFgmJs.getREPORTINGWORKER() + "," + dgMomFgmJs.getREPORTWORKTIME();
                    if(reportingworker.contains(dqbgr)) {
                        //这个人今天报工了，不在统计了
                        continue;
                    }
                    //存在报工人信息；
                    reportingworker = reportingworker + ";"+dgMomFgmJs.getREPORTINGWORKER()+","+dgMomFgmJs.getREPORTWORKTIME();
                }else{
                    //不存在报工人信息；
                    reportingworker = dgMomFgmJs.getREPORTINGWORKER()+","+dgMomFgmJs.getREPORTWORKTIME();
                }
                //更新数据;
                StringBuilder updateSql = new StringBuilder("update DGMOMPTDISPATCHORDER set REPORTINGWORKER = '"+reportingworker+"' ");
                updateSql.append(" where ID = '"+dgMomFgmJs.getDISPATCHORDERID()+"' ");
                int update = JDBCUtils.update(conn, updateSql.toString());
                if(update == 0){
                    throwException("派工单更新无效;ID:"+dgMomFgmJs.getDISPATCHORDERID(), -1);
                }
            }



            conn.commit();
            return AjaxResult.success("操作成功！");
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }


    /**
     * 统一入口
     * 质检派工单报工，统计报工人员及报工时间；
     */
    public AjaxResult recordsDispatchOrderCheckPersonnelandTime(List<DgMomFgmJs> dgMomFgmJsList) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //参数校验；统计报工人员及报工时间
            checkDispatchOrderReportWorkPersonnelandTime(dgMomFgmJsList);
            //校验派工单是否有效；
            checkDispatchOrderInfo(dgMomFgmJsList,conn);
            //执行核心业务;
            for (DgMomFgmJs dgMomFgmJs : dgMomFgmJsList) {
                StringBuilder sql = new StringBuilder("SELECT dis.ID,dis.QUALITYINSPECTORS as REPORTINGWORKER   FROM " +
                        "  DGMOMPTDISPATCHORDER dis  WHERE " +
                        "  dis.HASDELETED = 0 AND dis.ID = '"+dgMomFgmJs.getDISPATCHORDERID()+"' ");
                List<DgMomFgmJs> forList = JDBCUtils.getForList(conn, DgMomFgmJs.class, sql.toString());
                DgMomFgmJs dgMomFgmJs1 = forList.get(0);
                String reportingworker = dgMomFgmJs1.getREPORTINGWORKER();
                if(reportingworker != null && !reportingworker.equals("")){
                    String dqbgr = dgMomFgmJs.getREPORTINGWORKER() + "," + dgMomFgmJs.getREPORTWORKTIME();
                    if(reportingworker.contains(dqbgr)) {
                        //这个人今天报工了，不在统计了
                        continue;
                    }
                    //存在报工人信息；
                    reportingworker = reportingworker + ";"+dgMomFgmJs.getREPORTINGWORKER()+","+dgMomFgmJs.getREPORTWORKTIME();
                }else{
                    //不存在报工人信息；
                    reportingworker = dgMomFgmJs.getREPORTINGWORKER()+","+dgMomFgmJs.getREPORTWORKTIME();
                }
                //更新数据;
                StringBuilder updateSql = new StringBuilder("update DGMOMPTDISPATCHORDER set QUALITYINSPECTORS = '"+reportingworker+"' ");
                updateSql.append(" where ID = '"+dgMomFgmJs.getDISPATCHORDERID()+"' ");
                int update = JDBCUtils.update(conn, updateSql.toString());
                if(update == 0){
                    throwException("派工单更新无效;ID:"+dgMomFgmJs.getDISPATCHORDERID(), -1);
                }
            }
            conn.commit();
            return AjaxResult.success("操作成功！");
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    public static void checkDispatchOrderInfo(List<DgMomFgmJs> dgMomFgmJsList, Connection conn) throws BaseException {
        for (DgMomFgmJs dgMomFgmJs : dgMomFgmJsList) {
            StringBuilder sql = new StringBuilder("SELECT " +
                    " dis.ID, " +
                    " dis.REPORTINGWORKER  " +
                    "FROM " +
                    " DGMOMPTDISPATCHORDER dis  " +
                    "WHERE " +
                    " dis.HASDELETED = 0  " +
                    " AND dis.ID = '"+dgMomFgmJs.getDISPATCHORDERID()+"' ");
            List<DgMomFgmJs> forList = JDBCUtils.getForList(conn, DgMomFgmJs.class, sql.toString());
            if(forList == null || forList.size() == 0){
                throwException111("派工单的ID无效，找不到派工单;ID:"+dgMomFgmJs.getDISPATCHORDERID(), -1);
            }
        }
    }

    /**
     * 参数校验；统计报工人员及报工时间
     * @param dgMomFgmJsList
     */
    public static void checkDispatchOrderReportWorkPersonnelandTime(List<DgMomFgmJs> dgMomFgmJsList) throws BaseException {
        if(dgMomFgmJsList == null || dgMomFgmJsList.size() == 0){
            throwException111("请求参数为空!", -1);
        }
        for (DgMomFgmJs dgMomFgmJs : dgMomFgmJsList) {
            if(StringUtils.isEmpty(dgMomFgmJs.getDISPATCHORDERID())){
                throwException111("派工单ID不能为空!", -1);
            }
            if(StringUtils.isEmpty(dgMomFgmJs.getREPORTINGWORKER())){
                throwException111("派工单报工人不能为空!", -1);
            }
            if(StringUtils.isEmpty(dgMomFgmJs.getREPORTWORKTIME())){
                throwException111("派工单报工时间不能为空!", -1);
            }
        }
    }




    public static String StringPJ(String context,Object... param) {
        String str = null;
        str = MessageFormat.format( context,  param);
        return str;
    }


    /**
     * 103管屏
     * 一屏一卡,文件号同步
     */
    public AjaxResult synchronizationWjh(DgMomFgmJs dgmomfgmjs) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<DgMomFgmJs> dgMomFgmJsList1 = new ArrayList<>();
            List<DgMomFgmJs> dgMomFgmJsList2 = new ArrayList<>();
            //根据部件的id，查询已经维护好的文件号；
            StringBuilder sql = WjhSql.findYpYk(dgmomfgmjs.getSSBJID());
            List<DgMomFgmJs> forList = JDBCUtils.getForList(conn, DgMomFgmJs.class, sql.toString());
            if(forList == null || forList.size() == 0 ){
                throwException("该部件下的文件号没有维护！！！", -1);
            }

            for (DgMomFgmJs dgMomFgmJs111 : forList) {
                //逐个去匹配工艺路线的文件号;
                StringBuilder gywj = WjhSql.findProcessRouteWjh(dgmomfgmjs,dgMomFgmJs111);
                List<DgMomFgmJs> forList11 = JDBCUtils.getForList(conn, DgMomFgmJs.class, gywj.toString());
                if(forList11!=null && forList11.size() > 0){
                    //判断文件号是否存在；
                    for (DgMomFgmJs momFgmJs : forList11) {
                        if(StringUtils.isEmpty(momFgmJs.getMOMFILENUMBERS())){
                            //文件号不存在，取一屏一卡上维护的文件号，直接更新;
                            DgMomFgmJs momFgmJs_temp = new DgMomFgmJs();
                            momFgmJs_temp.setID(momFgmJs.getID());
                            momFgmJs_temp.setMOMFILENUMBERS(dgMomFgmJs111.getMOMFILENUMBERS()+"@103");
                            dgMomFgmJsList1.add(momFgmJs_temp);
                        }else{
                            //文件号存在，判断两处的文件号是否一致；
                            if(!momFgmJs.getMOMFILENUMBERS().contains(dgMomFgmJs111.getMOMFILENUMBERS())){
                                //文件号不一致，需要处理；
                                //判断该工艺路线明细是否生成；如果生成了，撤回（撤回前判断派工单是否生成；如果生成，不允许撤回）
                                StringBuilder sql222 = new StringBuilder(" SELECT id  FROM  DGMOMPTDGFGMPROCESSROUTEMX mx     " +
                                        " WHERE  mx.PARENTID = '"+momFgmJs.getID()+"' AND mx.MOMDATASTATE = '0' AND ROWNUM = 1 ");
                                List<DgMomFgmJs> forList111 = JDBCUtils.getForList(conn, DgMomFgmJs.class, sql222.toString());
                                if(forList111 == null || forList111.size() == 0){
                                    //该文件号尚未转化，没有生成工艺路线明细，文件号直接更新覆盖
                                    DgMomFgmJs momFgmJs_temp = new DgMomFgmJs();
                                    momFgmJs_temp.setID(momFgmJs.getID());
                                    momFgmJs_temp.setMOMFILENUMBERS(dgMomFgmJs111.getMOMFILENUMBERS()+"@103");
                                    dgMomFgmJsList1.add(momFgmJs_temp);
                                }else{
                                    //工艺路线明细存在，判断派工单是否生成，如果生成了，就报错；
                                    StringBuilder sql333 = new StringBuilder("SELECT DISTINCT     " +
                                            " dis.JOBNUMBER || '--' || dis.PARTSDRAWINGNUMBER AS bjxx     " +
                                            "FROM DGMOMPTDISPATCHORDER dis WHERE  dis.ROUTINGDETAILID = '"+forList111.get(0).getID()+"'");
                                    List<DgMomFgmJs> forList333 = JDBCUtils.getForList(conn, DgMomFgmJs.class, sql333.toString());
                                    if(forList333 != null && forList333.size() > 0){
                                        //派工单存在，清撤回；
                                        String collect = forList333.stream().map(DgMomFgmJs::getBJXX).collect(Collectors.joining(","));
                                        throwException("部件下的管屏:"+dgMomFgmJs111.getMOMCOMPONENTDRAWINGNO()+",已生派工单,部件信息为："+collect, -1);
                                    }else{
                                        //派工单没有生成，撤回工艺路线明细；
                                        DgMomFgmJs dgmomfgmjs_gylx = new DgMomFgmJs();
                                        dgmomfgmjs_gylx.setID(momFgmJs.getID()); //需要撤回的工艺路线明细对应的工艺路线id
                                        dgMomFgmJsList2.add(dgmomfgmjs_gylx);
                                        //更新文件号；
                                        DgMomFgmJs momFgmJs_temp = new DgMomFgmJs();
                                        momFgmJs_temp.setID(momFgmJs.getID());
                                        momFgmJs_temp.setMOMFILENUMBERS(dgMomFgmJs111.getMOMFILENUMBERS()+"@103");
                                        dgMomFgmJsList1.add(momFgmJs_temp);
                                    }
                                }
                            }
                        }
                    }
                }
            }

            if(dgMomFgmJsList1 != null && dgMomFgmJsList1.size() > 0){
                //批量更新工艺路线的文件号
                for (DgMomFgmJs dgMomFgmJs : dgMomFgmJsList1) {
                    StringBuilder wjh_sql = new StringBuilder(" update DGMOMPTDGFGMPROCESSROUTE set " +
                            " MOMFILENUMBERS = '"+dgMomFgmJs.getMOMFILENUMBERS()+"' where id = '"+dgMomFgmJs.getID()+"' ");
                    int update = JDBCUtils.update(conn, wjh_sql.toString());
                    if(update == 0){
                        throwException("批量更新工艺路线的文件号异常", -1);
                    }
                }
            }
            //批量撤回工艺路线明细；
            if(dgMomFgmJsList2 != null && dgMomFgmJsList2.size() > 0){
                String gylxid = dgMomFgmJsList2.stream().map(DgMomFgmJs::getID).collect(Collectors.joining(","));
                StringBuilder gy_sql = new StringBuilder(" update DGMOMPTDGFGMPROCESSROUTEMX set MOMDATASTATE = '1' where PARENTID in ("+StringUtils.conversionDataForIn(gylxid)+")   ");
                int update = JDBCUtils.update(conn, gy_sql.toString());
                if(update == 0){
                    throwException("批量撤回工艺路线明细异常", -1);
                }
            }

            conn.commit();
            return AjaxResult.success("操作成功！");
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }


    public AjaxResult generateGylxmx(DgMomFgmJs dgmomfgmjs) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //指定部件，生成工艺路线明细;
            if(StringUtils.isEmpty(dgmomfgmjs.getSSBJID())){
                throwException("SSBJID为空!", -1);
            }
            //请求生成工艺路线明细的接口;
            OkHttpClient client = new OkHttpClient().newBuilder().build();
            MediaType mediaType = MediaType.parse("text/plain");
            RequestBody body = RequestBody.create(mediaType,"");
            Request request = new Request.Builder()
                    .url(ConstantAllocation.GYLXJKDZ+"/yuejun/esbService/esbDgHttpApi/generateGylxmx/"+dgmomfgmjs.getSSBJID())
                    .method("POST", body)
                    .build();
            Response response = null;
            try {
                response = client.newCall(request).execute();
                if(response.code() == 200) {
                    String returnDate = response.body().string() + "";
                    if(!returnDate.contains("200")){
                        throwException("生成工艺路线明细接口异常!", -1);
                    }
                }else{
                    throwException("生成工艺路线明细接口异常!", -1);
                }
            } catch (IOException e) {
                throwException("生成工艺路线明细接口异常!", -1);
            }
            conn.commit();
            return AjaxResult.success("操作成功！");
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }




    //            删除工艺路线明细 ---------------------------------（第一步）
    //            删除工艺路线主表   ---------------------------------（第二步）
    //            删除物料表 ---------------------------------（第三步）
    //            删除BOM表 ---------------------------------（第四步）
    //            删除零件清单---------------------------------（第五步）
    //            删除零件清单临时表---------------------------------（第六步）
    //            更新零件清单接口表的状态---------------------------------（第七步）
    /**
     * 删除部件工艺信息
     * @param dgmomfgmjs
     * @param cztype
     * @return
     */
    public AjaxResult deleteBjInfo(DgMomFgmJs dgmomfgmjs, Integer cztype) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if(cztype == null){
                throwException("操作类型必传!", -1);
            }
            if(dgmomfgmjs == null || dgmomfgmjs.getDRAWING() == null){
                throwException("部件图号必传!", -1);
            }
            StringBuilder sql = new StringBuilder("");
            switch(cztype){
                case 1:
                    //删除工艺路线明细
                    sql = WjhSql.deleteBjInfo1(dgmomfgmjs);
                    break;
                case 2:
                    //删除工艺路线主表
                    sql = WjhSql.deleteBjInfo2(dgmomfgmjs);
                    break;
//                case 3:
//                    //删除物料表
//                    sql = WjhSql.deleteBjInfo3(dgmomfgmjs);
//                    break;
                case 4:
                    //删除BOM表
                    sql = WjhSql.deleteBjInfo4(dgmomfgmjs);
                    break;
                case 5:
                    //删除零件清单
                    sql = WjhSql.deleteBjInfo5(dgmomfgmjs);
                    break;
                case 6:
                    //删除零件清单临时表
                    sql = WjhSql.deleteBjInfo6(dgmomfgmjs);
                    break;
                case 7:
                    //更新零件清单接口表的状态
                    sql = WjhSql.deleteBjInfo7(dgmomfgmjs);
                    break;
                default:
                    throwException("操作类型不存在!", -1);
                    break;
            }

            int update = JDBCUtils.update(conn, sql.toString());

            conn.commit();
            return AjaxResult.success("操作成功！","本次删除了【"+update+"】条数据！！！");
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }


    public AjaxResult findBjInfo(DgMomFgmJs dgmomfgmjs) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //查询接口表；
            StringBuilder sql = WjhSql.findBjInfoSql(dgmomfgmjs);
            List<DgMomFgmJs> forList = JDBCUtils.getForList(conn, DgMomFgmJs.class, sql.toString());
            conn.commit();
            return AjaxResult.success("操作成功！",forList);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    public AjaxResult findBjInfoCount(DgMomFgmJs dgmomfgmjs, Integer cztype) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if(cztype == null){
                throwException("操作类型必传!", -1);
            }
            if(dgmomfgmjs == null || dgmomfgmjs.getDRAWING() == null){
                throwException("部件图号必传!", -1);
            }
            StringBuilder sql = new StringBuilder("");
            switch(cztype){
                case 1:
                    //查询工艺路线明细
                    sql = WjhSql.findBjInfoCount1(dgmomfgmjs);
                    break;
                case 2:
                    //查询工艺路线主表
                    sql = WjhSql.findBjInfoCount2(dgmomfgmjs);
                    break;
                case 3:
                    //查询物料表
                    sql = WjhSql.findBjInfoCount3(dgmomfgmjs);
                    break;
                case 4:
                    //查询BOM表
                    sql = WjhSql.findBjInfoCount4(dgmomfgmjs);
                    break;
                case 5:
                    //查询零件清单
                    sql = WjhSql.findBjInfoCount5(dgmomfgmjs);
                    break;
                case 6:
                    //查询零件清单临时表
                    sql = WjhSql.findBjInfoCount6(dgmomfgmjs);
                    break;
                case 7:
                    //查询零件清单接口表的状态
                    sql = WjhSql.findBjInfoCount7(dgmomfgmjs);
                    break;
                default:
                    throwException("操作类型不存在!", -1);
                    break;
            }
            Integer count = 0;
            BigDecimal value = JDBCUtils.getValue(conn, sql.toString());
            if(value != null){
                count = value.intValue();
            }
            conn.commit();
            return AjaxResult.success("操作成功！","本次查询了【"+count+"】条数据！！！");
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    public AjaxResult findBjInfoZH(DgMomFgmJs dgmomfgmjs, Integer cztype) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if(cztype == null){
                throwException("操作类型必传!", -1);
            }
            if(dgmomfgmjs!=null){
                if(StringUtils.isEmpty(dgmomfgmjs.getSEARCHTIME1())){
                    throwException("开始搜索日期必传!", -1);
                }
                if(StringUtils.isEmpty(dgmomfgmjs.getSEARCHTIME2())){
                    throwException("结束搜索日期必传!", -1);
                }
            }else{
                throwException("搜索日期必传!", -1);
            }
            StringBuilder sql = new StringBuilder("");
            switch(cztype){
                case 1:
                    //查询零件清单接口表
                    sql = WjhSql.findBjInfoList1(dgmomfgmjs);
                    break;
                case 2:
                    //查询零件清单临时表
                    sql = WjhSql.findBjInfoList2(dgmomfgmjs);
                    break;
                case 3:
                    //查询零件清单正式表
                    sql = WjhSql.findBjInfoList3(dgmomfgmjs);
                    break;
                case 4:
                    //查询BOM表
                    sql = WjhSql.findBjInfoList4(dgmomfgmjs);
                    break;
                default:
                    throwException("操作类型不存在!", -1);
                    break;
            }
            List<DgMomFgmJs> forList = JDBCUtils.getForList(conn, DgMomFgmJs.class, sql.toString());
            conn.commit();
            return AjaxResult.success("操作成功！",forList);
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }


}



