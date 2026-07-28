package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.service.impl;


import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.entity.GasCutting;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.entity.Number;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.entity.Shipping;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.service.ShippingService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.sql.ShippingDataSql;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.LogUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.UserData;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * @author LJ
 * @date 2024/1/18$
 * @see
 */
@Service
public class ShippingServiceImpl implements ShippingService {
    JDBCUtils jdbcutils = new JDBCUtils();
    @Override
    public JSONObject selectShippingListData(Shipping shipping) {
        JSONObject JS = new JSONObject();
        JS.put("info","获取加工坡口首页数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            //首页加工坡口数据------------------------------------------------------------------------------
            String dataSql=ShippingDataSql.pageDataSql(ShippingDataSql.conditionalQuerySqlNew(selectShippingListDataSql,shipping,"MOMJOBNUMBER","MOMPARTSDRAWINGNUMBER","MOMPARTSDRAWINGNAME"),shipping.getPageSize(),shipping.getCurrentPage());
            List<Shipping> list=jdbcutils.getForList(conn,Shipping.class,dataSql, Number.ZERO.getNumber(),Number.FIVE.getNumber());
            //数据总数-----------------------------------------------------------------------------------
            String countSql=ShippingDataSql.countDataSql(ShippingDataSql.conditionalQuerySqlNew(selectShippingListDataSql,shipping,"MOMJOBNUMBER","MOMPARTSDRAWINGNUMBER","MOMPARTSDRAWINGNAME"));
            BigDecimal totality=jdbcutils.getValue(conn,countSql ,Number.ZERO.getNumber(),Number.FIVE.getNumber());
            JS.put("data", list==null?new ArrayList<>():list);
            JS.put("totality",totality==null?0:totality);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status",510);
        } finally {
            jdbcutils.closeResource(conn,null,null);
        }
        return JS;
    }

    @Override
    public JSONObject selectShippingDetailListData(Shipping shipping) {
        JSONObject JS = new JSONObject();
        JS.put("info","获取加工坡口明细数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            //加工坡口明细数据------------------------------------------------------------------------------
            String dataSql=ShippingDataSql.pageDataSql(ShippingDataSql.conditionalQuerySqlNew(selectShippingDetailListDataSql,shipping), shipping.getPageSize(),shipping.getCurrentPage());
            List<Shipping> list=jdbcutils.getForList(conn,Shipping.class,dataSql, Number.ZERO.getNumber(),Number.FIVE.getNumber());
            for (int i=0;i<list.size();i++) {
                Shipping headcount=jdbcutils.getInstance(conn,Shipping.class,new ShippingDataSql().getHeadCountSql(),list.get(i).getBID());
                list.get(i).setHEADCOUNT(headcount.getHEADCOUNT());
            }
            list=list.stream().map(object -> {
                Shipping detail = new Shipping();
                BeanUtils.copyProperties(object, detail);
                if(new BigDecimal("0").compareTo(detail.getMOMNUMBER())>=0){
                    detail.setMOMNUMBER(new BigDecimal(Number.ZERO.getNumber()));
                    detail.setCanstatus(Number.ZERO.getNumber());
                }else if(new BigDecimal("0").compareTo(detail.getMOMNUMBER())<0){
                    detail.setCanstatus(Number.FIRST.getNumber());
                }
                return detail;}).collect(Collectors.toList());
            //数据总数-----------------------------------------------------------------------------------
            String countSql=ShippingDataSql.countDataSql(ShippingDataSql.conditionalQuerySqlNew(selectShippingDetailListDataSql,shipping));
            BigDecimal totality=jdbcutils.getValue(conn,countSql ,Number.ZERO.getNumber(),Number.FIVE.getNumber());
            JS.put("data", list==null?new ArrayList<>():list);
            JS.put("totality",totality==null?0:totality);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status",510);
        } finally {
            jdbcutils.closeResource(conn,null,null);
        }
        return JS;
    }
    @Override
    public JSONObject reportingShippingData(Shipping shipping) {
        JSONObject JS = new JSONObject();
        JS.put("info","报工成功!");
        JS.put("status", 200);
        Connection conn = null;
        LogUtil.error("发货报工开始", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            //修改班计划数量-----------------------------------------------------------------------------
            Integer result=jdbcutils.update(conn,updateJHSql,shipping.getID());
            //调光明接口===================================================
//            List<String> users=new ArrayList<>();
//            users.add(new UserData().getUserIDData());
//            if(shipping.getCollaborator()!=null&&shipping.getCollaborator().length>0)
//                for (int i = 0; i < shipping.getCollaborator().length ; i++) {
//                    users.add(shipping.getCollaborator()[i]);
//                }
//            List<Object> list1 = PublicStatisticsMethods.getInstance().encapsulatingData(shipping.getDID(), users);
//            String codeNum = PublicStatisticsMethods.getInstance().pushReportWorkDataToGM(list1);
//            if (codeNum.equals("5000"))
//                throw new RuntimeException("调用统计报工人员接口失败");
            //修改派工单完成量
            Integer result1=jdbcutils.update(conn,updateDisQtySql,shipping.getDID());
            //修改派工单状态
            Integer result2=jdbcutils.update(conn,updateDisStatusSql,Number.TWO.getNumber(),shipping.getDID());
            //jdbcutils.update(conn,updateDisStatusAllSql,Number.TWO.getNumber(),shipping.getDID());
            //查找分批id
            GasCutting bId=jdbcutils.getInstance(conn,GasCutting.class,selectBatIdSql,shipping.getDID());
            //修改分批表完成量
            Integer result3=jdbcutils.update(conn,updateBatQtySql,bId.getID());
            //修改分批表状态
            Integer result4=jdbcutils.update(conn,updateBatStatusSql,Number.TWO.getNumber(),bId.getID());
            //jdbcutils.update(conn,updateBatStatusAllSql,Number.TWO.getNumber(),bId.getID());
            //查找零件id
            GasCutting cId=jdbcutils.getInstance(conn,GasCutting.class,selectCompIdSql,shipping.getDID());
            //修改零件订单表完成量
            Integer result5=jdbcutils.update(conn,updateCompQtySql,cId.getID());
            //修改零件订单表状态
            Integer result6=jdbcutils.update(conn,updateCompStatusSql,Number.TWO.getNumber(),cId.getID());
            //jdbcutils.update(conn,updateCompStatusAllSql,Number.TWO.getNumber(),cId.getID());
            //查找零件id
            GasCutting detailId=jdbcutils.getInstance(conn,GasCutting.class,selectDisDetailSql,shipping.getDID());
            //修改派工单明细完成量
            Integer result7=jdbcutils.update(conn,updateDisDetailQtySql,detailId.getID());
            //修改派工单明细状态
            Integer result8=jdbcutils.update(conn,updateDisDetailStatusSql,Number.TWO.getNumber(),detailId.getID());
            //jdbcutils.update(conn,updateDisDetailStatusAllSql,Number.TWO.getNumber(),detailId.getID());
            //修改在制品库存量
            Integer result9=jdbcutils.update(conn,updateXBKQtySql,shipping.getQty(),shipping.getXID());
            BigDecimal count=jdbcutils.getValue(conn,selectXBKCountSql,shipping.getMOMJOBNUMBER(),shipping.getMOMPARTSDRAWINGNUMBER(),shipping.getCOMPONENTDRAWINGNUMBER(),"发运",shipping.getNOS());
            Integer result10=0;
            if(new BigDecimal("1").compareTo(count)==0){
                result10=jdbcutils.update(conn,updateXBKQtyByQuerySql,shipping.getQty(),shipping.getMOMJOBNUMBER(),shipping.getMOMPARTSDRAWINGNUMBER(),shipping.getCOMPONENTDRAWINGNUMBER(),"发运",shipping.getNOS());
            }else{

                result10=jdbcutils.update(conn,insertXBKSql, UUID.randomUUID().toString(),
                        shipping.getNOS(),
                        shipping.getMOMPARTSDRAWINGNUMBER(),
                        new UserData().getUserData(),
                        new UserData().getNowTime().toString(),
                        new UserData().getUserData(),
                        new UserData().getNowTime().toString(),
                        shipping.getMOMJOBNUMBER(),
                        shipping.getQty(),
                        shipping.getCOMPONENTDRAWINGNUMBER(),
                        "发运",
                        shipping.getMOMLENGTH(),
                        new UserData().getNowTime().toString()
                );
            }
            //报工记录
            String id=UUID.randomUUID().toString();
            Integer result11 = jdbcutils.update(conn, reportingForWorBGkMainSql,
                    id,
                    shipping.getDID(),
                    detailId.getID(),
                    shipping.getQty(),
                    new UserData().getUserData(),
                    new UserData().getNowTime().toString(),
                    "0",
                    new UserData().getNowTime().toString(),
                    cId.getID());

            shipping.getCollaborator().add(new UserData().getUserIDData());
            for (int i = 0; i < shipping.getCollaborator().size(); i++) {
                Integer result12 = jdbcutils.update(conn, reportingForWorkBGDetailSql, UUID.randomUUID().toString(), id, shipping.getQty(), new UserData().getUserData(),new UserData().getNowTime().toString(), "0", shipping.getCollaborator().get(i),"");
                if(result12==0)
                    throw new RuntimeException("报工失败！");
            }

            if(result==0||result1==0||result2==0||result3==0||result4==0||result5==0||result6==0||result7==0||result8==0||result9==0||result10==0||result11==0)
                throw new RuntimeException("报工失败！");

            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status",510);
        } finally {
            LogUtil.error("发货报工结束", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            jdbcutils.closeResource(conn,null,null);
        }
        return JS;
    }
    public static final String getBZIdSql="SELECT DISTINCT " +
            " bz.id " +
            "FROM " +
            " DGMOMPTDGMOMGLHQYBZGL  bz " +
            " LEFT JOIN DGMOMPTABOUTUSERS rs on bz.id=rs.PARENTID " +
            "WHERE " +
            " bz.MOMDATASTATE = '0' " +
            " AND rs.MOMDATASTATE='0' " +
            " AND MOMEMPLOYEEID=?";
    public static final String selectShippingListDataSql="SELECT DISTINCT" +
            " MOMJOBNUMBER, " +
            " MOMPARTSDRAWINGNUMBER, " +
            " MOMPARTSDRAWINGNAME, " +
            " sum( MOMPLANQUANTITY ) MOMPLANQUANTITY, " +
            " SUM( MOMCOMPLETEDQUANTITY ) MOMCOMPLETEDQUANTITY  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJSCZXBJH jh " +
            " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL sc ON sc.ID = jh.MOMPARTORDERID  " +
            "WHERE " +
            " jh.MOMDATASTATE =?" +
            " and jh.MOMTYPE = ?";
    public static final String selectShippingDetailListDataSql="SELECT" +
            " jh.id," +
            " xbk.id xid," +
            " er.id did," +
            " sc.MOMJOBNUMBER," +
            " sc.MOMPARTSDRAWINGNUMBER," +
            " sc.MOMPARTSDRAWINGNAME," +
            " er.COMPONENTDRAWINGNUMBER," +
            " jh.MOMPLANQUANTITY," +
            " jh.MOMCOMPLETEDQUANTITY," +
            " xbk.MOMNUMBER," +
            " xbk.MOMMATERIALFORM," +
            " xbk.momlength," +
            " bat.id bid," +
            " bat.BATCHNO NOS, " +
            " nt.GYBZ," +
            " nvl(jh.MOMCOMPHEADCOUNT,0) MOMCOMPHEADCOUNT " +
            " FROM" +
            " DGMOMPTDGMOMGLLJJSCZXBJH jh" +
            " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL sc ON sc.ID = jh.MOMPARTORDERID" +
            " LEFT JOIN DGMOMPTDISPATCHORDER er ON er.id = jh.MOMDISPATCHLISTID" +
            " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat on bat.id=er.BATCHCOMPONENTORDERID " +
            " LEFT JOIN DGMOMPTDGMOMGLLJEJKGLXBK xbk ON xbk.MOMJOBNUMBER = sc.MOMJOBNUMBER " +
            " AND xbk.MOMCOMPONENTDRAWINGNO = sc.MOMPARTSDRAWINGNUMBER " +
            " AND xbk.MOMPARTDRAWINGNUMBER = er.COMPONENTDRAWINGNUMBER " +
            " AND xbk.MOMRELATEDPROCESSES ='油包'" +
            " LEFT JOIN DGMOMPTDGFGMCOMPONENT nt ON nt.id = er.COMPONENTGID " +
            " WHERE" +
            " jh.MOMDATASTATE = ? " +
            " AND jh.MOMTYPE = ? ";
    public static final String insertXBKSql="INSERT INTO DGMOMPTDGMOMGLLJEJKGLXBK(" +
            " ID," +
            " MOMBATCHNO, " +
            " MOMCOMPONENTDRAWINGNO, " +
            " MOMCREATEEDIT_CREATEDBY," +
            " MOMCREATEEDIT_CREATEDON," +
            " MOMCREATEEDIT_LASTCHANGEDBY," +
            " MOMCREATEEDIT_LASTCHANGEDON," +
            " MOMDATASTATE," +
            " MOMJOBNUMBER," +
            " MOMNUMBER," +
            " MOMPARTDRAWINGNUMBER," +
            " MOMRELATEDPROCESSES," +
            " MOMMATERIALTYPE," +
            " MOMLENGTH," +
            " VERSION)" +
            " values(?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),'0',?,?,?,?,'1',?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'))";

    public static final String updateXBKQtyByQuerySql="update DGMOMPTDGMOMGLLJEJKGLXBK set momnumber=momnumber+?  where id =(select id from DGMOMPTDGMOMGLLJEJKGLXBK where MOMJOBNUMBER=? and MOMCOMPONENTDRAWINGNO=? and MOMPARTDRAWINGNUMBER=? and MOMRELATEDPROCESSES=? and MOMBATCHNO=?)";
    public static final String selectXBKCountSql="select count(*) from DGMOMPTDGMOMGLLJEJKGLXBK where MOMJOBNUMBER=? and MOMCOMPONENTDRAWINGNO=? and MOMPARTDRAWINGNUMBER=? and MOMRELATEDPROCESSES=? and MOMBATCHNO=?";
    public static final String updateDisQtySql="update DGMOMPTDISPATCHORDER set FINISHEDNUM=qty where id=?  ";
    public static final String selectDisDetailSql="select id from DGMOMPTDISPATCHORDERDETAIL where DISPATCHORDERID=? ";
    public static final String updateDisDetailQtySql="update DGMOMPTDISPATCHORDERDETAIL set REPORTQTY=DISPATCHNUMBER where id=?  ";
    public static final String updateDisDetailStatusSql="update DGMOMPTDISPATCHORDERDETAIL set REPORTSTATUS=? where id=?  ";
    public static final String updateDisDetailStatusAllSql="update DGMOMPTDISPATCHORDERDETAIL set REPORTSTATUS=? where id=? and REPORTQTY=DISPATCHNUMBER ";
    public static final String updateDisStatusSql="update DGMOMPTDISPATCHORDER set PRODUCTIONSTATUS=? where id=?  ";
    public static final String updateDisStatusAllSql="update DGMOMPTDISPATCHORDER set PRODUCTIONSTATUS=? where id=? and FINISHEDNUM=qty ";
    public static final String updateXBKQtySql="update DGMOMPTDGMOMGLLJEJKGLXBK set momnumber=momnumber-? where id=? and momnumber>=0";
    public static final String selectBatIdSql="select BATCHCOMPONENTORDERID id from DGMOMPTDISPATCHORDER where id=?";
    public static final String updateBatQtySql="update DGMOMPTCOMPONENTBATCHORDER set FINISHQTY=qty where id= ? ";
    public static final String updateBatStatusSql="update DGMOMPTCOMPONENTBATCHORDER set ORDERSTATUS=? where id=? ";
    public static final String updateBatStatusAllSql="update DGMOMPTCOMPONENTBATCHORDER set ORDERSTATUS=? where id=? and FINISHQTY=qty";
    public static final String selectCompIdSql="select bat.COMPONENTORDERID id from DGMOMPTDISPATCHORDER dis,DGMOMPTCOMPONENTBATCHORDER bat where dis.id=? and dis.BATCHCOMPONENTORDERID=bat.id";
    public static final String updateCompQtySql="update DGMOMPTCOMPONENTORDER set FINISHQTY=qty where id=?";
    public static final String updateCompStatusSql="update DGMOMPTCOMPONENTORDER set ORDERSTATUS=? where id=? ";
    public static final String updateCompStatusAllSql="update DGMOMPTCOMPONENTORDER set ORDERSTATUS=? where id=? and FINISHQTY=qty";
    public static final String selectXBKSql="select * from  DGMOMPTDGMOMGLLJEJKGLXBK  where id=? ";
    public static final String updateJHSql="update DGMOMPTDGMOMGLLJJSCZXBJH set MOMCOMPLETEDQUANTITY=MOMPLANQUANTITY where id=? ";
    public static final String updateJHHSSql="update DGMOMPTDGMOMGLLJJSCZXBJH set MomCompHeadCount=nvl(MomCompHeadCount,0)+? where id=? ";
    public static final String selectHSQtySql="select nvl(MomCompHeadCount,0) MomCompHeadCount from DGMOMPTDGMOMGLLJJSCZXBJH  where id=? ";

    public static final String reportingForWorBGkMainSql = "insert into  DGMOMPTDGMOMGLSCZXBZBG(" +
            "id," +
            "MOMDISPATCHORDER," +
            "MOMDISPATCHORDERDETAIL," +
            "MOMCOMPLETEDQUANTNO," +
            "MOMCREATEEDIT_CREATEDBY," +
            "MOMCREATEEDIT_CREATEDON," +
            "MOMDATASTATE," +
            "MOMENDTIME," +
            "MOMCOMPONENTORDERID" +
            ")  values (?,?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?) ";
    public static final String reportingForWorkBGDetailSql = "insert into DGMOMPTDGMOMHQYBZBGDMX(id," +
            "PARENTID," +
            "MOMCOMPLETEDQUANTNO," +
            "MOMCREATEEDIT_CREATEDBY," +
            "MOMCREATEEDIT_CREATEDON," +
            "MOMDATASTATE," +
            "MOMEMPLOYEEID," +
            "MOMTEAMGROUP) " +
            "values (?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?,?)";
}
