package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.AssemblyPlan;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.ConstantAllocation;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.DispatchOrderSettleAccounts.DispatchOrderSettleAccount;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.ExtensionPlan.DgMomZzmKc;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.ExtensionPlan.ExtensionPlanServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.ExtensionPlan.ExtensionPlanSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.FixedWelding.DgMomBgRecords;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.FixedWelding.DgMomBgRecordsMx;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.*;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.core.session.CafSession;
import lombok.Synchronized;
import okhttp3.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Service
public class AssemblyPlanServiceImpl implements AssemblyPlanService {


    private static final Logger syslog = LoggerFactory.getLogger(AssemblyPlanServiceImpl.class);
    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");

    /**
     * 查询分配后的生产订单
     * @param dgMomComponentBatchOrder
     * @return
     */

    public AjaxResult queryComponentBatchOrder(DgMomComponentBatchOrder dgMomComponentBatchOrder,Integer limitLength,Integer startPage) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            Integer totality = 0;
            StringBuilder sql = AssemblyPlanSql.queryComponentBatchOrderSql(dgMomComponentBatchOrder);
            List<DgMomComponentBatchOrder> forList = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class,
                    StringUtils.getPageSqlByOracle(sql.toString(), limitLength, startPage).toString());

            if(forList != null && forList.size() >0){
                List<DgMomComponentBatchOrder> forList1 = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class,sql.toString());
                totality = forList1.size();
            }
            conn.commit();
            return AjaxResult.success("查询成功！",forList,totality);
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


    public AjaxResult queryBzList(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = AssemblyPlanSql.queryBzListSql();
            List<DgMomBzgl> forList = JDBCUtils.getForList(conn, DgMomBzgl.class, sql.toString());
            conn.commit();
            return AjaxResult.success(forList);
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

    public AjaxResult queryPanelGradeList(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = AssemblyPlanSql.queryPanelGradeList();
            List<DgMomGpdj> forList = JDBCUtils.getForList(conn, DgMomGpdj.class, sql.toString());
            conn.commit();
            return AjaxResult.success(forList);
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
     * 部件类型
     */
    public AjaxResult queryPartTypeList(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = AssemblyPlanSql.queryPartTypeListSql();
            List<DgMomBjjzdj> forList = JDBCUtils.getForList(conn, DgMomBjjzdj.class, sql.toString());
            conn.commit();
            return AjaxResult.success(forList);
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
     * 根据部件类型ID,查询管屏类型
     */
    public AjaxResult queryTubePanelListByPartTypeID(DgMomComponentBatchOrder dgMomComponentBatchOrder) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            String id = dgMomComponentBatchOrder.getID();
            if(StringUtils.isNull(id)){
                throwException("部件类型ID必传！", -1);
            }
            StringBuilder sql = AssemblyPlanSql.queryTubePanelListByPartTypeID(id);
            List<DgMomGplx> forList = JDBCUtils.getForList(conn, DgMomGplx.class, sql.toString());
            conn.commit();
            return AjaxResult.success(forList);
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

    /**
     * 管屏下发确认保存
     * @param dgMomComponentBatchOrderList
     * @return
     */
    public AjaxResult saveComponentBatchOrder(List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            syslog.error("===========================管屏下发开始"+ dateFormat.format(new Date()));
            syslog.error("===========================管屏下发开始"+ dateFormat.format(new Date()));

//            String caf_web_session = "";
//            ServletRequestAttributes servletRequestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
//            HttpServletRequest request = servletRequestAttributes.getRequest();
//            Cookie[] cookies = request.getCookies();
//            if (cookies != null && cookies.length > 0) {
//                for (Cookie value : cookies) {
//                    if ("caf_web_session".equals(value.getName())) {
//                        caf_web_session = value.getValue();
//                    }
//                }
//            }
            //System.out.println("===========session"+caf_web_session);
            //参数校验;
            checkComponentBatchOrder(dgMomComponentBatchOrderList);
            List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList111 = new ArrayList<>();
            for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList) {
                //查询分配后的生产订单;
                DgMomComponentBatchOrder dgMomComponentBatchOrder_temp = new DgMomComponentBatchOrder();
                dgMomComponentBatchOrder_temp.setID(dgMomComponentBatchOrder.getID());
                StringBuilder sql_temp = AssemblyPlanSql.queryComponentBatchOrderSql(dgMomComponentBatchOrder_temp);
                dgMomComponentBatchOrder_temp = JDBCUtils.getInstance(conn, DgMomComponentBatchOrder.class,sql_temp.toString());
                dgMomComponentBatchOrderList111.add(dgMomComponentBatchOrder_temp);
                if(dgMomComponentBatchOrder_temp==null || dgMomComponentBatchOrder_temp.getID()==null){
                    throwException("查询生产订单信息SQL异常！", -1);
                }
                //校验：部件下的生产订单分批绑定的部件类型ID要保持一致；
                //查询管屏订单；
                DgMomComponentBatchOrder dgMomComponentBatchOrder111 = new DgMomComponentBatchOrder();
                dgMomComponentBatchOrder111.setPARTORDERPLANID(dgMomComponentBatchOrder.getPARTORDERPLANID());
                dgMomComponentBatchOrder111.setGPXFSTAUE(new BigDecimal("1"));
                StringBuilder sql111 = AssemblyPlanSql.queryComponentBatchOrderSql1(dgMomComponentBatchOrder111);
                List<DgMomComponentBatchOrder> forList111 = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class,sql111.toString());
                if(forList111 != null && forList111.size() > 0){
                    for (DgMomComponentBatchOrder momComponentBatchOrder : forList111) {
                        if(!dgMomComponentBatchOrder.getPARTTYPEID().equals(momComponentBatchOrder.getPARTTYPEID())){
                            //同已部件下的生产订单分批绑定的部件类型ID要保持一致
                            throwException("工号:【"+dgMomComponentBatchOrder_temp.getMOMJOBNUMBER()+"】," +
                                    "部件号：【"+dgMomComponentBatchOrder_temp.getMOMPARTSDRAWINGNUMBER()+"】," +
                                    "零件图号：【"+dgMomComponentBatchOrder_temp.getDRAWING()+"】," +
                                    "同一部件下的生产订单分批绑定的部件类型要保持一致", -1);
                        }
                    }
                }
                dgMomComponentBatchOrder.setQTY(dgMomComponentBatchOrder_temp.getQTY());
//                //判断班计划是否下发；
//                StringBuilder sql2 = AssemblyPlanSql.findDispatchOrderMXByID();
//                List<DispatchOrderSettleAccount> forList2 = JDBCUtils.getForList(conn, DispatchOrderSettleAccount.class, sql2.toString(), dgMomComponentBatchOrder.getID());
//                if(forList2 != null && forList2.size()>0){
//                    //派工单已下发；
//                    throwException("工号:【"+dgMomComponentBatchOrder_temp.getMOMJOBNUMBER()+"】," +
//                            "部件号：【"+dgMomComponentBatchOrder_temp.getMOMPARTSDRAWINGNUMBER()+"】," +
//                            "零件图号：【"+dgMomComponentBatchOrder_temp.getDRAWING()+"】," +
//                            "已下发班计划，不能重复操作！", -1);
//                }
            }
            //封装参数请求郭老板的接口，进行创建班计划操作；
            /**
             * {
             *     "finishTeamPlanReqData": [
             *         {
             *             "teamId": "cce4ffe7-b2f1-4d20-a2f4-04b22f2cb209",
             *             "planBeginDate": "2023-09-30",
             *             "planEndDate": "2023-10-20",
             *             "teamPlanQty": 1,
             *             "teamClassesId": "66a26732-4a49-4915-8374-a64808b1f677",
             *             "id": "00ad542e-b4bb-4d6c-b129-189e235bd6dc",
             *             "processRemark": null,
             *             "materialSpecification": {
             *                 "materialId": "be916bc5-f31e-486c-bcca-df062969283d"
             *             }
             *         }
             *     ]
             * }
             * 分批订单--零件清单--工艺路线--工艺路线明细
             *
             */
            //SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
            //==========================================触发生成派工单===================================
//            Map<String,Object> zzparam = new HashMap<>();
//            zzparam.put("ids",dgMomComponentBatchOrderList.stream().map(DgMomComponentBatchOrder::getID).collect(Collectors.joining(",")));
//            String list2Json = JSONUtils.map2Json(zzparam);
//            //System.out.println(list2Json);
//            syslog.info(">>>>>>>>>>>>>>>>>>>>>>请求参数:"+list2Json);
//            //请求老郭接口;
//            OkHttpClient client = new OkHttpClient().newBuilder()
//                    .connectTimeout(1000*60*5,TimeUnit.MILLISECONDS)
//                    .callTimeout(1000*60*5,TimeUnit.MILLISECONDS)
//                    .readTimeout(1000*60*5,TimeUnit.MILLISECONDS)
//                    .writeTimeout(1000*60*5,TimeUnit.MILLISECONDS)
//                    .build();
//            MediaType mediaType = MediaType.parse("application/json");
//            RequestBody body = RequestBody.create(mediaType, list2Json);
//            Request request111 = new Request.Builder()
//                    .url(ConstantAllocation.JKADDRESS+"/api/dgmompt/dgmomgl/v1.0/dgmomglljfpdd_frm/service/batchgeneratedispatchlist")
//                    .method("PUT", body)
//                    .addHeader("Content-Type", "application/json")
////                    .addHeader("Cookie", ConstantAllocation.CAF_WEB_SESSION)
//                    .addHeader("Connection", "close")
//                    .addHeader("Cookie", "caf_web_session="+caf_web_session)
//                    .build();
//            //System.out.println(request111);
//            syslog.info(">>>>>>>>>>>>>>>>>>>>>>返回结果:"+request111);
//            Integer errcode222 = 200;
//            String  errmessge222 = "";
//            try {
//                Response response111 = client.newCall(request111).execute();
//                if(response111.code() != 200){
//                    String returnDate = response111.body().string() + "";
//                    errcode222 = 500;
//                    //请求失败；
//                    Map map = JSONUtils.readJson2Object(returnDate, Map.class);
//                    errmessge222 = map.get("Message").toString();
//                }else{
//                    //更新分批订单;
//                    for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList) {
//                        //修改生产订单信息;
//                        StringBuilder sql = AssemblyPlanSql.updateComponentBatchOrder();
//                        int update = JDBCUtils.update(conn, sql.toString(),
//                                dgMomComponentBatchOrder.getPARTTYPEID(), dgMomComponentBatchOrder.getTUBEPANEL(),
//                                dgMomComponentBatchOrder.getWORKGROUPID(), dgMomComponentBatchOrder.getTUBEPANELLV(),
//                                dgMomComponentBatchOrder.getBEGINDATE().substring(0,10) , dgMomComponentBatchOrder.getID());
//                        if(update == 0){
//                            throwException("更新管屏生产订单SQL异常！", -1);
//                        }
//                        //TO_NUMBER(NVL(scgl.momby12,'0'),'9999')
//                    }
//                    String parttypeid = dgMomComponentBatchOrderList.get(0).getPARTTYPEID();
//                    String partorderplanid = dgMomComponentBatchOrderList.get(0).getPARTORDERPLANID();
//                    //更新部件的类型和部件的下发数量；
//                    StringBuilder updatePartInfo = AssemblyPlanSql.updatePartInfo(parttypeid,dgMomComponentBatchOrderList.size(),partorderplanid);
//                    int update = JDBCUtils.update(conn, updatePartInfo.toString());
//                    if(update == 0){
//                        throwException("更新部件订单SQL异常！", -1);
//                    }
//                }
//            } catch (IOException e) {
//                e.printStackTrace();
//                throwException("接口问题:生成班计划失败！,详细原因："+e.getMessage(), -1);
//            }
//            if(errcode222 != 200){
//                throwException("接口问题:生成班计划失败！,详细原因："+errmessge222, -1);
//            }


            //更新分批订单;
            for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList) {
                //修改生产订单信息;
                StringBuilder sql = AssemblyPlanSql.updateComponentBatchOrder();
                int update = JDBCUtils.update(conn, sql.toString(),
                        dgMomComponentBatchOrder.getPARTTYPEID(), dgMomComponentBatchOrder.getTUBEPANEL(),
                        dgMomComponentBatchOrder.getWORKGROUPID(), dgMomComponentBatchOrder.getTUBEPANELLV(),
                        dgMomComponentBatchOrder.getBEGINDATE().substring(0,10) , dgMomComponentBatchOrder.getID());
                if(update == 0){
                    throwException("更新管屏生产订单SQL异常！", -1);
                }
            }
            String parttypeid = dgMomComponentBatchOrderList.get(0).getPARTTYPEID();
            String partorderplanid = dgMomComponentBatchOrderList.get(0).getPARTORDERPLANID();
            //更新部件的类型和部件的下发数量；
            StringBuilder updatePartInfo = AssemblyPlanSql.updatePartInfo(parttypeid,dgMomComponentBatchOrderList.size(),partorderplanid);
            int update = JDBCUtils.update(conn, updatePartInfo.toString());
            if(update == 0){
                throwException("更新部件订单SQL异常！", -1);
            }


            syslog.error("===========================管屏下发结束"+ dateFormat.format(new Date()));
            syslog.error("===========================管屏下发结束"+ dateFormat.format(new Date()));

            conn.commit();
            return AjaxResult.success();
        } catch (BaseRuntimeException e) {
            syslog.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:"+e.getAlterErrMessage());
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            syslog.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:"+e.getMessage());
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            syslog.error("===========================管屏下发结束"+ dateFormat.format(new Date()));
            syslog.error("===========================管屏下发结束"+ dateFormat.format(new Date()));
            JDBCUtils.closeResource(conn, null, null);
        }
    }


    /**
     * 管屏下发确认保存
     * @param dgMomComponentBatchOrderList
     * @return
     */
    public AjaxResult saveComponentBatchOrder1(List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);


            syslog.error("===========================管屏下发开始---生成班计划"+ dateFormat.format(new Date()));
            syslog.error("===========================管屏下发开始---生成班计划"+ dateFormat.format(new Date()));


            String caf_web_session = "";
            ServletRequestAttributes servletRequestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            HttpServletRequest request = servletRequestAttributes.getRequest();
            Cookie[] cookies = request.getCookies();
            if (cookies != null && cookies.length > 0) {
                for (Cookie value : cookies) {
                    if ("caf_web_session".equals(value.getName())) {
                        caf_web_session = value.getValue();
                    }
                }
            }
            //System.out.println("===========session"+caf_web_session);
            List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList111 = new ArrayList<>();
            for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList) {
                //查询分配后的生产订单;
                DgMomComponentBatchOrder dgMomComponentBatchOrder_temp = new DgMomComponentBatchOrder();
                dgMomComponentBatchOrder_temp.setID(dgMomComponentBatchOrder.getID());
                StringBuilder sql_temp = AssemblyPlanSql.queryComponentBatchOrderSqlWGDJH(dgMomComponentBatchOrder_temp);
                dgMomComponentBatchOrder_temp = JDBCUtils.getInstance(conn, DgMomComponentBatchOrder.class,sql_temp.toString());
                dgMomComponentBatchOrderList111.add(dgMomComponentBatchOrder_temp);
                if(dgMomComponentBatchOrder_temp==null || dgMomComponentBatchOrder_temp.getID()==null){
                    throwException("查询生产订单信息SQL异常！", -1);
                }
                dgMomComponentBatchOrder.setWORKGROUPID(dgMomComponentBatchOrder_temp.getWORKGROUPID());
                dgMomComponentBatchOrder.setBEGINDATE(dgMomComponentBatchOrder_temp.getBEGINDATE());
            }
            for (DgMomComponentBatchOrder dgMomComponentBatchOrder_temp : dgMomComponentBatchOrderList111) {
                //查询派工单是否生成；
                StringBuilder sql1 = AssemblyPlanSql.findDispatchOrderByID();
                List<DispatchOrderSettleAccount> forList = JDBCUtils.getForList(conn, DispatchOrderSettleAccount.class, sql1.toString(), dgMomComponentBatchOrder_temp.getID());
                if(forList == null || forList.size() == 0){
                    //没有派工单；
                    throwException("工号:【"+dgMomComponentBatchOrder_temp.getMOMJOBNUMBER()+"】," +
                            "部件号：【"+dgMomComponentBatchOrder_temp.getMOMPARTSDRAWINGNUMBER()+"】," +
                            "零件图号：【"+dgMomComponentBatchOrder_temp.getDRAWING()+"】," +
                            "接口问题:无派工单！", -1);
                }
            }
            SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
            //==========================================触发生成派工单明细===================================
            List<Map<String,Object>> reqparam = new ArrayList<>();
            for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList) {
                //根据生产订单，查询派工单，将派工单进行班计划操作；
                StringBuilder sql1 = AssemblyPlanSql.findDispatchOrderByID();
                List<DispatchOrderSettleAccount> forList = JDBCUtils.getForList(conn, DispatchOrderSettleAccount.class, sql1.toString(), dgMomComponentBatchOrder.getID());
                for (DispatchOrderSettleAccount dispatchOrderSettleAccount : forList) {
                    Map<String,Object> dispatchOrder = new HashMap<>();
                    dispatchOrder.put("teamId",dgMomComponentBatchOrder.getWORKGROUPID());
                    dispatchOrder.put("planBeginDate",sdf1.format(new Date()));

                    if(StringUtils.isNull(dgMomComponentBatchOrder.getBEGINDATE())){
                        dispatchOrder.put("planEndDate",sdf1.format(new Date()));
                    }else{
                        dispatchOrder.put("planEndDate",dgMomComponentBatchOrder.getBEGINDATE().substring(0,10));
                    }

                    dispatchOrder.put("teamPlanQty",dispatchOrderSettleAccount.getQTY().intValue());
                    dispatchOrder.put("teamClassesId","66a26732-4a49-4915-8374-a64808b1f677");
                    dispatchOrder.put("processRemark","装配计划下发自动生成班计划");
                    dispatchOrder.put("id",dispatchOrderSettleAccount.getID());
                    Map<String,String> wl = new HashMap<>();
                    wl.put("materialId",dispatchOrderSettleAccount.getMATERIALID());
                    dispatchOrder.put("materialSpecification",wl);
                    reqparam.add(dispatchOrder);
                }
            }
            Map<String,Object> zzparam111 = new HashMap<>();
            zzparam111.put("finishTeamPlanReqData",reqparam);
            String list2Json111 = JSONUtils.map2Json(zzparam111);
            //System.out.println("============================================"+list2Json111);
            syslog.info(">>>>>>>>>>>>>>>>>>>>>>请求参数"+list2Json111);
            //请求老郭接口；
            OkHttpClient client111 = new OkHttpClient().newBuilder()
                    .connectTimeout(1000*60*60,TimeUnit.MILLISECONDS)
                    .callTimeout(1000*60*60,TimeUnit.MILLISECONDS)
                    .readTimeout(1000*60*60,TimeUnit.MILLISECONDS)
                    .writeTimeout(1000*60*60,TimeUnit.MILLISECONDS)
                    .build();
            MediaType mediaType111 = MediaType.parse("application/json");
            RequestBody body111 = RequestBody.create(mediaType111, list2Json111);
            Request request222 = new Request.Builder()
                    .url(ConstantAllocation.JKADDRESS+"/api/dgmompt/dgmomgl/v1.0/teamplanedit/service/finishteamplan")
                    .method("PUT", body111)
                    .addHeader("Content-Type", "application/json")
//                    .addHeader("Cookie", ConstantAllocation.CAF_WEB_SESSION)
                    .addHeader("Cookie", "caf_web_session="+caf_web_session)
                    .build();
            Integer errcode222 = 200;
            String  errmessge222 = "";
            try {
                Response response111 = client111.newCall(request222).execute();
                syslog.info(">>>>>>>>>>>>>>>>>>>>>>返回结果"+response111.toString());
                if(response111.code() != 200){
                    String returnDate = response111.body().string() + "";
                    errcode222 = 500;
                    //请求失败；
                    Map map = JSONUtils.readJson2Object(returnDate, Map.class);
                    errmessge222 = map.get("Message").toString();
                }
            } catch (IOException e) {
                e.printStackTrace();
                throwException("接口问题:生成班计划失败！,详细原因："+e.getMessage(), -1);
            }
            if(errcode222 == 500){
                throwException("接口问题:生成班计划失败！,详细原因："+errmessge222, -1);
            }
            syslog.error("===========================管屏下发结束---生成班计划"+ dateFormat.format(new Date()));
            syslog.error("===========================管屏下发结束---生成班计划"+ dateFormat.format(new Date()));
            conn.commit();
            return AjaxResult.success();
        } catch (BaseRuntimeException e) {
            syslog.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:"+e.getAlterErrMessage());
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            syslog.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:"+e.getMessage());
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            syslog.error("===========================管屏下发结束---生成班计划"+ dateFormat.format(new Date()));
            syslog.error("===========================管屏下发结束---生成班计划"+ dateFormat.format(new Date()));
            JDBCUtils.closeResource(conn, null, null);
        }

    }


    private void checkComponentBatchOrder(List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList) throws BaseException {
        if(dgMomComponentBatchOrderList == null || dgMomComponentBatchOrderList.size() == 0){
            throwException("管屏下发数组为空！", -1);
        }
        for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList) {
            if(StringUtils.isNull(dgMomComponentBatchOrder.getID())){
                throwException("管屏生产订单ID为空！", -1);
            }
            if(StringUtils.isNull(dgMomComponentBatchOrder.getPARTTYPEID())){
                throwException("部件类型ID为空！", -1);
            }
//            if(StringUtils.isNull(dgMomComponentBatchOrder.getTUBEPANEL())){
//                throwException("管屏类型ID为空！", -1);
//            }
            if(StringUtils.isNull(dgMomComponentBatchOrder.getWORKGROUPID())){
                throwException("作业组ID为空！", -1);
            }
            if(StringUtils.isNull(dgMomComponentBatchOrder.getTUBEPANELLV())){
                throwException("管屏等级ID为空！", -1);
            }
            if(StringUtils.isNull(dgMomComponentBatchOrder.getBEGINDATE())){
                throwException("计划开始时间为空！", -1);
            }
        }
    }


    /**
     * 查询管屏等级下的大工序信息；
     */
    public AjaxResult findPanelGradeGxInfo(DgMomComponentBatchOrder dgMomComponentBatchOrder) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if(StringUtils.isNull(dgMomComponentBatchOrder.getTUBEPANELLV())){
                throwException("管屏等级ID为空！", -1);
            }
            StringBuilder sql = AssemblyPlanSql.findPanelGradeGxInfo(dgMomComponentBatchOrder.getTUBEPANELLV());
            List<DgMomGpdjMx> forList = JDBCUtils.getForList(conn, DgMomGpdjMx.class, sql.toString());
            conn.commit();
            return AjaxResult.success(forList);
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

    public AjaxResult queryNextComponentBatchOrder(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = AssemblyPlanSql.queryNextComponentBatchOrderSql(dgMomComponentBatchOrder);
            List<DgMomComponentBatchOrder> forList = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, sql.toString());
            conn.commit();
            return AjaxResult.success(forList);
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

    public AjaxResult queryDispatchOrderList(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if(StringUtils.isNull(dgMomComponentBatchOrder.getID())){
                throwException("请求参数问题：生成订单ID为空！", -1);
            }
            //查询派工单;
            StringBuilder sql = AssemblyPlanSql.queryDispatchOrderList();
            List<DispatchOrderSettleAccount> forList = JDBCUtils.getForList(conn, DispatchOrderSettleAccount.class,
                    sql.toString(),dgMomComponentBatchOrder.getID());
            conn.commit();
            return AjaxResult.success(forList);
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


    public AjaxResult queryDispatchOrderListMX(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if(StringUtils.isNull(dgMomComponentBatchOrder.getID())){
                throwException("请求参数问题：生成订单ID为空！", -1);
            }
            //查询派工单;
            StringBuilder sql = AssemblyPlanSql.queryDispatchOrderListMX();
            List<DispatchOrderSettleAccount> forList = JDBCUtils.getForList(conn, DispatchOrderSettleAccount.class,
                    sql.toString(),dgMomComponentBatchOrder.getID());
            conn.commit();
            return AjaxResult.success(forList);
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
     * 查询已经下发装配计划的生产订单
     * @param dgMomComponentBatchOrder
     * @return
     */
    public AjaxResult queryXfComponentBatchOrder(DgMomComponentBatchOrder dgMomComponentBatchOrder,Integer limitLength,Integer startPage) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            Integer totality = 0;
            StringBuilder sql = AssemblyPlanSql.queryXfComponentBatchOrderSql(dgMomComponentBatchOrder);
            List<DgMomComponentBatchOrder> forList = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class,
                    StringUtils.getPageSqlByOracle(sql.toString(), limitLength, startPage).toString());

            if(forList != null && forList.size() >0){
                List<DgMomComponentBatchOrder> forList1 = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class,sql.toString());
                totality = forList1.size();
//                //查询生产订单的完成进度；
//                for (DgMomComponentBatchOrder momComponentBatchOrder : forList) {
//                    String id = momComponentBatchOrder.getID();
//                    StringBuilder sql11 = AssemblyPlanSql.queryComponentBatchOrderSchedule();
//                    List<DgMomComponentBatchOrder> forList2 = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, sql11.toString(), id);
//                    if(forList2 != null && forList2.size() > 0){
//                        BigDecimal schedule = forList2.get(0).getSCHEDULE();
//                        Double aDouble = MathUtil.multiply_2(schedule, 100, 2);
//                        momComponentBatchOrder.setSCHEDULE(new BigDecimal(aDouble.toString()));
//                    }else{
//                        momComponentBatchOrder.setSCHEDULE(new BigDecimal("0"));
//                    }
//                }
            }
            conn.commit();
            return AjaxResult.success("查询成功！",forList,totality);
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
     * 根据生产订单，查询派工单列表及完成进度;
     */
    public AjaxResult queryDispatchOrderListAndSchedule(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if(StringUtils.isNull(dgMomComponentBatchOrder.getID())){
                throwException("请求参数问题：生成订单ID为空！", -1);
            }
            String processnos = "";
            StringBuilder x_process_sql = AssemblyPlanSql.findGpXProcessList(dgMomComponentBatchOrder.getDPRCESSID());
            List<DgMomGpdjMx> x_process_list = JDBCUtils.getForList(conn, DgMomGpdjMx.class, x_process_sql.toString());
            processnos = x_process_list.stream().map(DgMomGpdjMx::getMOMPROCESSCODE).collect(Collectors.joining(","));
            //查询派工单;
            StringBuilder sql = AssemblyPlanSql.queryDispatchOrderListMX1(processnos);
            List<DispatchOrderSettleAccount> forList = JDBCUtils.getForList(conn, DispatchOrderSettleAccount.class,
                    sql.toString(),dgMomComponentBatchOrder.getID());
            if(forList != null && forList.size() > 0){
                for (DispatchOrderSettleAccount dispatchOrderSettleAccount : forList) {
                    String id = dispatchOrderSettleAccount.getID();
                    //根据派工单明细，查询报工进度；
                    StringBuilder sql_bg_schedule = AssemblyPlanSql.queryDispatchOrderBgSchedule(id);
                    DispatchOrderSettleAccount instance = JDBCUtils.getInstance(conn, DispatchOrderSettleAccount.class, sql_bg_schedule.toString());
                    if(instance != null && instance.getSCHEDULEI() != null){
                        Double aDouble = MathUtil.multiply_2(instance.getSCHEDULEI(), 100, 2);
                        dispatchOrderSettleAccount.setSCHEDULE(aDouble.toString()+"");
                    }else{
                        dispatchOrderSettleAccount.setSCHEDULE("0.0");
                    }
                }
            }
            conn.commit();
            return AjaxResult.success(forList);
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
     * 查询班组下的人员信息；
     */
    public AjaxResult queryTeamGroupPersonnel(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if(StringUtils.isNull(dgMomComponentBatchOrder.getID())){
                throwException("请求参数问题：班组ID为空！", -1);
            }
            //查询班组下的人员信息
            StringBuilder sql = AssemblyPlanSql.queryTeamGroupPersonnelSql();
            List<DgMomComponentBatchOrder> forList = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, sql.toString(), dgMomComponentBatchOrder.getID());
            conn.commit();
            return AjaxResult.success(forList);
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
     * 装配计划工序报工
     */
    public AjaxResult dispatchOrderDetailReportWork(DgMomBgRecords dgMomBgRecords) {
        return dispatchOrderDetailReportWorkPT(dgMomBgRecords);
//        Connection conn = null;
//        try {
//            conn = JDBCUtils.getConnection();
//            conn.setAutoCommit(false);
//            //校验派工单明细报工参数
//            checkDispatchOrderDetailReportWork(dgMomBgRecords);
//            //参数校验成功后；封装数据，插入到报工记录表和报工记录明细表;
//            Double workSchedule = 0.0;
//            List<DgMomBgRecordsMx> dgMomBgRecordsMxList = dgMomBgRecords.getDgMomBgRecordsMxList();
//            for (DgMomBgRecordsMx dgMomBgRecordsMx : dgMomBgRecordsMxList) {
//                String momby2 = dgMomBgRecordsMx.getMOMBY2();
//                workSchedule = MathUtil.addPlus(workSchedule,momby2,2);
//            }
//            workSchedule = MathUtil.divide(workSchedule,100,2);
//            BigDecimal qty = dgMomBgRecords.getQTY();
//            java.sql.Date bgdate = new java.sql.Date(new Date().getTime());
//            List<DispatchOrderSettleAccount> dispatchOrderInfoList = dgMomBgRecords.getDispatchOrderInfoList();
//            for (DispatchOrderSettleAccount dispatchOrderSettleAccount : dispatchOrderInfoList) {
//                //封装报工记录信息
//                DgMomBgRecords dgMomBgRecords1 = new DgMomBgRecords();
//                dgMomBgRecords1.setID(UUID.randomUUID().toString());
//                dgMomBgRecords1.setMOMPEPORTINGWORKER(LoginPersonInfo.getLoginPersonInfo());
//                dgMomBgRecords1.setMOMENDTIME(bgdate);
//                dgMomBgRecords1.setMOMDISPATCHORDER(dispatchOrderSettleAccount.getDISPATCHORDERID());
//                dgMomBgRecords1.setMOMDISPATCHORDERDETAIL(dispatchOrderSettleAccount.getID());
//                dgMomBgRecords1.setMOMPARTID(dispatchOrderSettleAccount.getPARTORDERPLANID());
//                dgMomBgRecords1.setMOMCOMPLETEDQUANTNO(MathUtil.multiply_2(qty,workSchedule,2).toString());
//                dgMomBgRecords1.setMOMBY2(workSchedule.toString());
//                dgMomBgRecords1.setMOMCLASSESID(dgMomBgRecords.getMOMCLASSESID());
//                dgMomBgRecords1.setMOMPARTORDER(dgMomBgRecords.getID());
//                //更新派工单明细的完成数量;
//                String wcs = MathUtil.multiply_2(qty, workSchedule, 2).toString();
//                //查询派工单明细信息；
//                StringBuilder sql_mxx = AssemblyPlanSql.queryDispatchOrderMX(dispatchOrderSettleAccount.getID());
//                DispatchOrderSettleAccount instance = JDBCUtils.getInstance(conn, DispatchOrderSettleAccount.class, sql_mxx.toString());
//                if(instance == null || instance.getID() == null){
//                    throwException("班计划找不到!", -1);
//                }
//                Double dispatchnumber = instance.getDISPATCHNUMBER().doubleValue();
//                BigDecimal reportqty = new BigDecimal("0");
//                if(instance.getREPORTQTY()!=null){
//                    reportqty = instance.getREPORTQTY();
//                }
//                Double aDouble = MathUtil.addPlus(wcs, reportqty, 2);
//                String productionstatus = "0";
//
//                if(dispatchnumber.doubleValue() == aDouble.doubleValue()){
//                    //完工
//                    productionstatus = "2";
//                    //更新生产订单分批;
//                    StringBuilder sql_update_order = AssemblyPlanSql.updateMomComponentOrderBgScheduleYWG();
//                    int update = JDBCUtils.update(conn, sql_update_order.toString(), productionstatus, qty, dgMomBgRecords.getID());
//                    if(update==0){
//                        throwException("更新生成订单状态失败！", -1);
//                    }
//                }else{
//                    //生产中；
//                    productionstatus = "1";
//                    //更新生产订单分批;
//                    StringBuilder sql_update_order = AssemblyPlanSql.updateMomComponentOrderBgScheduleWWG();
//                    int update = JDBCUtils.update(conn, sql_update_order.toString(), productionstatus, dgMomBgRecords.getID());
//                    if(update==0){
//                        throwException("更新生成订单状态失败！", -1);
//                    }
//                }
//                //更新班计划的报工数量和生产状态;
//                StringBuilder sql_update = AssemblyPlanSql.updateDispatchOrderBgSchedule();
//                int update1 = JDBCUtils.update(conn, sql_update.toString(), productionstatus, aDouble, dispatchOrderSettleAccount.getID());
//                if(update1==0){
//                    throwException("更新班计划状态失败！", -1);
//                }
//                //更新派工单的报工数量和生产状态
//                StringBuilder sql_update_dis = AssemblyPlanSql.updateDispatchOrderBgSchedule1();
//                int update2 = JDBCUtils.update(conn, sql_update_dis.toString(), productionstatus, aDouble, dispatchOrderSettleAccount.getDISPATCHORDERID());
//                if(update2==0){
//                    throwException("更新派工单状态失败！", -1);
//                }
//                //插入操作;
//                StringBuilder sql = AssemblyPlanSql.insertDgMomBgRecordsSql(dgMomBgRecords1);
//                int update = JDBCUtils.update(conn, sql.toString(),
//                        dgMomBgRecords1.getID(),dgMomBgRecords1.getMOMPEPORTINGWORKER(),dgMomBgRecords1.getMOMENDTIME(),
//                        dgMomBgRecords1.getMOMDISPATCHORDER(),dgMomBgRecords1.getMOMPARTID(),dgMomBgRecords1.getMOMCOMPLETEDQUANTNO(),
//                        dgMomBgRecords1.getMOMDISPATCHORDERDETAIL(),dgMomBgRecords1.getMOMBY2(),dgMomBgRecords1.getMOMCLASSESID(),
//                        dgMomBgRecords1.getMOMPARTORDER());
//                if (update == 0) {
//                    throwException("新增报工记录SQL异常!", -1);
//                }
//                //保存派工单明细的报工记录信息
//                for (DgMomBgRecordsMx dgMomBgRecordsMx : dgMomBgRecordsMxList) {
//
//                    DgMomBgRecordsMx dgMomBgRecordsMx1 = new DgMomBgRecordsMx();
//                    dgMomBgRecordsMx1.setID(UUID.randomUUID().toString());
//                    dgMomBgRecordsMx1.setMOMEMPLOYEEID(dgMomBgRecordsMx.getMOMEMPLOYEEID());
//                    dgMomBgRecordsMx1.setPARENTID(dgMomBgRecords1.getID());
//                    dgMomBgRecordsMx1.setMOMCOMPLETEDQUANTNO(MathUtil.multiply_2(qty,MathUtil.divide(dgMomBgRecordsMx.getMOMBY2(),100,2),2).toString());
//                    dgMomBgRecordsMx1.setMOMBY2(dgMomBgRecordsMx.getMOMBY2());
//                    dgMomBgRecordsMx1.setMOMCREATEEDIT_CREATEDON(bgdate);
//                    dgMomBgRecordsMx1.setMOMTEAMGROUP(dgMomBgRecordsMx.getMOMTEAMGROUP());
//
//                    //保存派工单明细的报工记录明细信息
//                    StringBuilder sql_mx = AssemblyPlanSql.insertDgMomBgRecordsMx();
//                    int update_mx = JDBCUtils.update(conn, sql_mx.toString(),
//                            dgMomBgRecordsMx1.getID(), dgMomBgRecordsMx1.getMOMEMPLOYEEID(), dgMomBgRecordsMx1.getPARENTID(),
//                            dgMomBgRecordsMx1.getMOMCOMPLETEDQUANTNO(),dgMomBgRecordsMx1.getMOMBY2(),dgMomBgRecordsMx1.getMOMCREATEEDIT_CREATEDON(),
//                            dgMomBgRecordsMx1.getMOMTEAMGROUP());
//                    if (update_mx == 0) {
//                        throwException("新增报工记录明细SQL异常!", -1);
//                    }
//                }
//            }
//            conn.commit();
//            return AjaxResult.success();
//        } catch (BaseRuntimeException e) {
//            e.printStackTrace();
//            //异常时数据回滚
//            JDBCUtils.dataRollback(conn);
//            return AjaxResult.error(e.getAlterErrMessage());
//        } catch (Exception e) {
//            e.printStackTrace();
//            //异常时数据回滚
//            JDBCUtils.dataRollback(conn);
//            return AjaxResult.error("系统未知异常，联系管理员！！！");
//        } finally {
//            JDBCUtils.closeResource(conn, null, null);
//        }

    }



    /**
     * 根据派工单ID进行报工撤回操作【派工单明细报工撤回 【以大工序为维度可以批量和单独选择工序进行报工撤回】】
     */
    public AjaxResult dispatchOrderDetailReportWorkCH(DgMomBgRecords dgMomBgRecords) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<DispatchOrderSettleAccount> dispatchOrderInfoList = dgMomBgRecords.getDispatchOrderInfoList();
            if(dispatchOrderInfoList != null && dispatchOrderInfoList.size() > 0){
                //删除报工记录表和报工记录明细表;
                String dispatchorderids = dispatchOrderInfoList.stream().map(DispatchOrderSettleAccount::getDISPATCHORDERID).collect(Collectors.joining(","));
                StringBuilder deleteDgMomBgRecordsMXSql = AssemblyPlanSql.deleteDgMomBgRecordsMXSql(dispatchorderids);
                int update = JDBCUtils.update(conn, deleteDgMomBgRecordsMXSql.toString());
                if(update==0){
                    throwException("删除报工记录明细表失败！", -1);
                }

                StringBuilder deleteDgMomBgRecordsSql = AssemblyPlanSql.deleteDgMomBgRecordsSql(dispatchorderids);
                int update111 = JDBCUtils.update(conn, deleteDgMomBgRecordsSql.toString());
                if(update111==0){
                    throwException("删除报工记录表失败！", -1);
                }

                //更新派工单明细和派工单，将生产状态和完成数量更新成未开始的状态;
                StringBuilder updatePgd = AssemblyPlanSql.updatePgd(dispatchorderids);
                int update222 = JDBCUtils.update(conn, updatePgd.toString());
                if(update222==0){
                    throwException("更新派工单的生产进度失败！", -1);
                }

                StringBuilder updatePgdMx = AssemblyPlanSql.updatePgdMx(dispatchorderids);
                int update333 = JDBCUtils.update(conn, updatePgdMx.toString());
                if(update333==0){
                    throwException("更新派工单明细的生产进度失败！", -1);
                }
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
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }


    private void checkDispatchOrderDetailReportWork(DgMomBgRecords dgMomBgRecords) throws BaseException {
        if(dgMomBgRecords==null){
            throwException("请求参数为空！", -1);
        }
        if(StringUtils.isNull(dgMomBgRecords.getID())){
            throwException("生产订单ID不能为空！", -1);
        }
        if(StringUtils.isNull(dgMomBgRecords.getMOMCLASSESID())){
            throwException("订单的班组ID不能为空！", -1);
        }
        if(StringUtils.isNull(dgMomBgRecords.getQTY())){
            throwException("生产订单的加工数量不能为空！", -1);
        }
        if(dgMomBgRecords.getDispatchOrderInfoList() == null || dgMomBgRecords.getDispatchOrderInfoList().size() == 0){
            throwException("派工单明细不能为空！", -1);
        }
        List<DispatchOrderSettleAccount> dispatchOrderInfoList = dgMomBgRecords.getDispatchOrderInfoList();
        for (DispatchOrderSettleAccount dispatchOrderSettleAccount : dispatchOrderInfoList) {
            if(StringUtils.isNull(dispatchOrderSettleAccount.getID())){
                throwException("派工单ID不能为空！", -1);
            }
        }
        if(dgMomBgRecords.getDgMomBgRecordsMxList() == null || dgMomBgRecords.getDgMomBgRecordsMxList().size() == 0){
            throwException("报工人员信息不能为空！", -1);
        }
        List<DgMomBgRecordsMx> dgMomBgRecordsMxList = dgMomBgRecords.getDgMomBgRecordsMxList();
        for (DgMomBgRecordsMx dgMomBgRecordsMx : dgMomBgRecordsMxList) {
            if(StringUtils.isNull(dgMomBgRecordsMx.getMOMTEAMGROUP())){
                throwException("报工人员的班组不能为空！", -1);
            }
            if(StringUtils.isNull(dgMomBgRecordsMx.getMOMEMPLOYEEID())){
                throwException("报工人员的信息不能为空！", -1);
            }
            if(StringUtils.isNull(dgMomBgRecordsMx.getMOMBY2())){
                throwException("报工人员的工作占比不能为空！", -1);
            }
        }
    }

    /**
     * 查询报工明细;
     */
    public AjaxResult findDispatchOrderReportWorkDetail(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //生产订单ID；
            String id = dgMomComponentBatchOrder.getID();
            if(StringUtils.isNull(id)){
                throwException("生产订单ID不能为空！", -1);
            }

            String processnos = "";
            StringBuilder x_process_sql = AssemblyPlanSql.findGpXProcessList(dgMomComponentBatchOrder.getDPRCESSID());
            List<DgMomGpdjMx> x_process_list = JDBCUtils.getForList(conn, DgMomGpdjMx.class, x_process_sql.toString());
            processnos = x_process_list.stream().map(DgMomGpdjMx::getMOMPROCESSCODE).collect(Collectors.joining(","));
            //根据生产订单ID，查询生产订单下所有的派工单，对应的报工记录信息；
            StringBuilder sql = AssemblyPlanSql.findDispatchOrderReportWorkDetail(processnos);
            List<DgMomBgRecordsMx> forList = JDBCUtils.getForList(conn, DgMomBgRecordsMx.class, sql.toString(),id);
            conn.commit();
            return AjaxResult.success(forList);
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




    public AjaxResult queryPartXCompentList(DgMomScgl dgMomScgl) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            String drawing = dgMomScgl.getDRAWING();
            if(StringUtils.isNull(drawing)){
                throwException("部件图号必传！！！", -1);
            }
            String compentlistSql  = AssemblyPlanSql.queryCompentListSql(drawing);
            List<DgMomScgl> dgMomScglList = JDBCUtils.getForList(conn,DgMomScgl.class,compentlistSql);
            conn.commit();
            return AjaxResult.success(dgMomScglList);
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
     * 查询103的部件计划
     * 手持端
     */
    public AjaxResult queryPartPlanListSCD(DgMomScgl dgMomScgl) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //List<DgMomScgl> forList_temp = new ArrayList<>();
            StringBuilder queryPartPlanListSql = AssemblyPlanSql.queryPartPlanListSqlScd(dgMomScgl);
            List<DgMomScgl> forList = JDBCUtils.getForList(conn, DgMomScgl.class, queryPartPlanListSql.toString());
//            if(forList != null && forList.size() > 0){
//                for (DgMomScgl momScgl : forList) {
//                    String partorderplanid = momScgl.getPARTORDERPLANID();
//                    DgMomComponentBatchOrder dgMomComponentBatchOrder = new DgMomComponentBatchOrder();
//                    dgMomComponentBatchOrder.setPARTORDERPLANID(partorderplanid);
//                    dgMomComponentBatchOrder.setGPXFSTAUE(new BigDecimal("1"));
////                    StringBuilder sql111 = AssemblyPlanSql.queryComponentBatchOrderSql2(dgMomComponentBatchOrder);
////                    //List<DgMomComponentBatchOrder> forList111 = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class,sql111.toString());
////                    BigDecimal value = JDBCUtils.getValue(conn, sql111.toString());
////                    //总屏数
////                    if(value!=null){
////                        momScgl.setZPSNUMBER(value);
////                    }else{
////                        momScgl.setZPSNUMBER(new BigDecimal(0));
////                    }
//                    int zt2 = 0;
//                    //已生产数
//                    dgMomComponentBatchOrder.setPRODUCTIONSTATUS("1,2");
//                    StringBuilder sql333 = AssemblyPlanSql.queryComponentBatchOrderSqlF1(dgMomComponentBatchOrder);
//                    List<DgMomComponentBatchOrder> forList333 = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class,sql333.toString());
//                    if(forList333!=null && forList333.size() > 0){
//                        momScgl.setYSCNUMBER(new BigDecimal(forList333.size()));
//                        for (DgMomComponentBatchOrder momComponentBatchOrder : forList333) {
//                            if(momComponentBatchOrder.getPRODUCTIONSTATUS().equals("2")){
//                                zt2++;
//                            }
//                        }
//                    }else{
//                        momScgl.setYSCNUMBER(new BigDecimal(0));
//                    }
//                    if(momScgl.getYSCNUMBER().intValue()==0){
//                        //未开始；
//                        momScgl.setPRODUCTIONSTATUS("1");
//                    }else if(momScgl.getZPSNUMBER().intValue() == zt2){
//                        //已完成；
//                        momScgl.setPRODUCTIONSTATUS("3");
//                    }else{
//                        //生产中；
//                        momScgl.setPRODUCTIONSTATUS("2");
//                    }
//                }
//                //数据过滤;
//                //1: 未开工,2: 已开工,3: 已完工,
//                if(!StringUtils.isEmpty(dgMomScgl.getPRODUCTIONSTATUS())){
//                    for (DgMomScgl scgl : forList) {
//                        if(scgl.getZPSNUMBER().toString().equals("0")){
//                            continue;
//                        }
//                        if(dgMomScgl.getPRODUCTIONSTATUS().contains(scgl.getPRODUCTIONSTATUS())){
//                            forList_temp.add(scgl);
//                        }
//                    }
//                }else{
//                    forList_temp.addAll(forList);
//                }
//            }
            conn.commit();
            return AjaxResult.success("操作成功",forList);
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
     * 查询103的部件计划
     */
    public AjaxResult queryPartPlanList(DgMomScgl dgMomScgl, Integer limitlength, Integer startpage) {
        Connection conn = null;
        try {
            int totality = 0;
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);


            StringBuilder queryPartPlanListSql = AssemblyPlanSql.queryPartPlanListSql(dgMomScgl);
            List<DgMomScgl> forList = JDBCUtils.getForList(conn, DgMomScgl.class, StringUtils.getPageSqlByOracle(queryPartPlanListSql.toString(), limitlength, startpage).toString());
            if(forList != null && forList.size() > 0){
                List<DgMomScgl> forList1 = JDBCUtils.getForList(conn, DgMomScgl.class,queryPartPlanListSql.toString());
                totality = forList1.size();
            }

            conn.commit();
            return AjaxResult.success("操作成功",forList,totality);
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
     * 查询管屏下的等级及工序工作占比
     */
    public AjaxResult findGpDjAndGxZbList(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            Map<String,Object> returnMap = new HashMap<>();
            List<HashMap<String,Object>> tableData = new ArrayList<>();
            List<HashMap<String,Object>> tableHand = new ArrayList<>();
            HashMap<String,Object>  l1 = new LinkedHashMap<>();
            l1.put("zd","gpdj");
            l1.put("lm","管屏等级");
            tableHand.add(l1);
            //先查询表头；查询所有工序信息；
            StringBuilder sql_gx = AssemblyPlanSql.findGpDjAndGxZbListBt();
            List<DgMomGpdjMx> forList = JDBCUtils.getForList(conn, DgMomGpdjMx.class, sql_gx.toString());
            if(forList!=null && forList.size() > 0){
                int i = 0;
                for (DgMomGpdjMx dgMomGpdjMx : forList) {
                    i++;
                    HashMap<String,Object>  ll = new LinkedHashMap<>();
                    ll.put("zd","gxxh"+i);
                    ll.put("lm",dgMomGpdjMx.getMOMPROCESSNAME());
                    tableHand.add(ll);
                }
                //查询管屏等级信息;
                StringBuilder gpJgDjSql = AssemblyPlanSql.queryPanelGradeList();
                List<DgMomGpdj> gpJgDjList = JDBCUtils.getForList(conn, DgMomGpdj.class, gpJgDjSql.toString());
                if(gpJgDjList!=null && gpJgDjList.size() > 0){
                    for (DgMomGpdj dgMomGpdj : gpJgDjList) {
                        //循环管屏等级，查询等级下的工序信息；
                        HashMap<String,Object> gpJgDjMap = new LinkedHashMap<>();
                        gpJgDjMap.put("gpdj",dgMomGpdj.getMOMTEMPLATENAME());
                        //查询工序信息;
                        int j = 0;
                        for (DgMomGpdjMx dgMomGpdjMx : forList) {
                            j++;
                            String djId = dgMomGpdj.getID();
                            String gxId = dgMomGpdjMx.getID();
                            StringBuilder gpGxZbSql = AssemblyPlanSql.queryGpGxZbList(djId,gxId);
                            List<DgMomGpdjMx> forList1 = JDBCUtils.getForList(conn, DgMomGpdjMx.class, gpGxZbSql.toString());
                            gpJgDjMap.put("gxxh"+j,0);
                            if(forList1 != null && forList1.size() > 0){
                                gpJgDjMap.put("gxxh"+j,forList1.get(0).getMOMJOBPROPORTION());
                            }
                        }
                        tableData.add(gpJgDjMap);
                    }
                    returnMap.put("tableData",tableData);
                }
                returnMap.put("tableHand",tableHand);
            }
            conn.commit();
            return AjaxResult.success("操作成功",returnMap);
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


    public AjaxResult findGpOrderProcessList(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            List<DgMomGpdjMx> d_process_list_temp = new ArrayList<>();
            //查询绑定的部件等级下的大工序；
            StringBuilder d_process_sql = AssemblyPlanSql.findGpOrderProcessList(dgMomComponentBatchOrder.getTUBEPANELLV());
            List<DgMomGpdjMx> d_process_list = JDBCUtils.getForList(conn, DgMomGpdjMx.class, d_process_sql.toString());


            if(d_process_list != null && d_process_list.size() > 0){
                for (DgMomGpdjMx dgMomGpdjMx : d_process_list) {
                    dgMomGpdjMx.setMOMBY2("0");
                    //查询大工序的工序进度；
                    StringBuilder x_process_sql = AssemblyPlanSql.findGpXProcessList(dgMomGpdjMx.getID());
                    List<DgMomGpdjMx> x_process_list = JDBCUtils.getForList(conn, DgMomGpdjMx.class, x_process_sql.toString());
                    if(x_process_list != null && x_process_list.size() > 0){
                        //判断小工序是否有派工单;
                        String momProcessCodes = x_process_list.stream().map(DgMomGpdjMx::getMOMPROCESSCODE).collect(Collectors.joining(","));
                        StringBuilder findxGxSql = AssemblyPlanSql.findxGxSql(momProcessCodes,dgMomComponentBatchOrder.getID());
                        List<DgMomGpdjMx> xgxList = JDBCUtils.getForList(conn, DgMomGpdjMx.class, findxGxSql.toString());
                        if(xgxList == null || xgxList.size() == 0){
                            continue;
                        }
                        //有效工序
                        int yxgxNum = xgxList.size();
                        Double sumBgjd = 0.0;
                        //判断大工序下的小工序，是否报过工；如果报过，计算报工和；
                        //如果未报工，进度为0;
                        StringBuilder findGxJdSql = AssemblyPlanSql.findGxJdSql(momProcessCodes,dgMomComponentBatchOrder.getID());
                        List<DgMomGpdjMx> forList = JDBCUtils.getForList(conn, DgMomGpdjMx.class, findGxJdSql.toString());
                        if(forList != null && forList.size() > 0){
                            //查询每道工序的报工总和
                            //该工序存在报工单;获取报工进度；
                            StringBuilder findGxJd = AssemblyPlanSql.findGxJdAll(dgMomComponentBatchOrder.getID(),momProcessCodes);
                            List<DgMomGpdjMx> forList1 = JDBCUtils.getForList(conn, DgMomGpdjMx.class, findGxJd.toString());
                            for (DgMomGpdjMx momGpdjMx : forList1) {
                                BigDecimal dgxjd = momGpdjMx.getDGXJD();
                                sumBgjd = MathUtil.addPlus(dgxjd,sumBgjd,2);
                            }
                        }else{
                            sumBgjd = 0.0;
                        }
                        sumBgjd = MathUtil.divide(sumBgjd, yxgxNum,2);
                        sumBgjd = MathUtil.multiply(sumBgjd, 100);
                        dgMomGpdjMx.setMOMBY2(sumBgjd.doubleValue()+"");
                        DgMomGpdjMx dgMomGpdjMx_temp = new DgMomGpdjMx();
                        BeanUtils.copyProperties(dgMomGpdjMx,dgMomGpdjMx_temp);
                        d_process_list_temp.add(dgMomGpdjMx_temp);

//                        for (DgMomGpdjMx momGpdjMx : x_process_list) {
//                            //判断该工序是否报过工；
//                            StringBuilder findGxJdSql = AssemblyPlanSql.findGxJdSql(momGpdjMx.getMOMPROCESSCODE(),dgMomComponentBatchOrder.getID());
//                            List<DgMomGpdjMx> forList = JDBCUtils.getForList(conn, DgMomGpdjMx.class, findGxJdSql.toString());
//                            if(forList != null && forList.size() > 0 ){
//                                //该工序存在报工单;获取报工进度；
//                                StringBuilder findGxJd = AssemblyPlanSql.findGxJd(dgMomComponentBatchOrder.getID(),momGpdjMx.getMOMPROCESSCODE());
//                                List<DgMomGpdjMx> forList1 = JDBCUtils.getForList(conn, DgMomGpdjMx.class, findGxJd.toString());
//                                BigDecimal dgxjd = forList1.get(0).getDGXJD();
//                                sumBgjd = MathUtil.addPlus(dgxjd,sumBgjd,2);
//                            }else{
//                                //未报工，工序进度为0；
//                            }
//                                //该工序存在报工单;获取报工进度
//                                StringBuilder findGxJd = AssemblyPlanSql.findGxJd(dgMomComponentBatchOrder.getID(),momGpdjMx.getMOMPROCESSCODE());
//                                List<DgMomGpdjMx> forList1 = JDBCUtils.getForList(conn, DgMomGpdjMx.class, findGxJd.toString());
//                                if(forList1 != null && forList1.size() > 0 ) {
//                                    BigDecimal dgxjd = forList1.get(0).getDGXJD();
//                                    Double jd = MathUtil.multiply(dgxjd, 100);
//                                    dgMomGpdjMx.setMOMBY2(jd.intValue()+"");
//                                    DgMomGpdjMx dgMomGpdjMx_temp = new DgMomGpdjMx();
//                                    BeanUtils.copyProperties(dgMomGpdjMx,dgMomGpdjMx_temp);
//                                    d_process_list_temp.add(dgMomGpdjMx_temp);
//                                    flage = false;
//                                    break;
//                                }
//                            }
//                        }
//                        if(flage){
//                            d_process_list_temp.add(dgMomGpdjMx);
//                        }
                    }else{
                        throwException("大工序【"+dgMomGpdjMx.getMOMPROCESSNAME()+"】下的小工序为空！", -1);
                    }
                }
            }else{
                throwException("该管屏加工等级下的大工序为空！", -1);
            }


            conn.commit();
            return AjaxResult.success("操作成功",d_process_list_temp);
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



//    public AjaxResult findGpOrderProcessList(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
//        Connection conn = null;
//        try {
//            conn = JDBCUtils.getConnection();
//            conn.setAutoCommit(false);
//
//            List<DgMomGpdjMx> d_process_list_temp = new ArrayList<>();
//            //查询绑定的部件等级下的大工序；
//            StringBuilder d_process_sql = AssemblyPlanSql.findGpOrderProcessList(dgMomComponentBatchOrder.getTUBEPANELLV());
//            List<DgMomGpdjMx> d_process_list = JDBCUtils.getForList(conn, DgMomGpdjMx.class, d_process_sql.toString());
//
//
//            if(d_process_list != null && d_process_list.size() > 0){
//                for (DgMomGpdjMx dgMomGpdjMx : d_process_list) {
//                    dgMomGpdjMx.setMOMBY2("0");
//                    //查询大工序的工序进度；
//                    StringBuilder x_process_sql = AssemblyPlanSql.findGpXProcessList(dgMomGpdjMx.getID());
//                    List<DgMomGpdjMx> x_process_list = JDBCUtils.getForList(conn, DgMomGpdjMx.class, x_process_sql.toString());
//                    if(x_process_list != null && x_process_list.size() > 0){
//                        //判断小工序是否有派工单;
//                        String momProcessCodes = x_process_list.stream().map(DgMomGpdjMx::getMOMPROCESSCODE).collect(Collectors.joining(","));
//                        StringBuilder findxGxSql = AssemblyPlanSql.findxGxSql(momProcessCodes,dgMomComponentBatchOrder.getID());
//                        List<DgMomGpdjMx> xgxList = JDBCUtils.getForList(conn, DgMomGpdjMx.class, findxGxSql.toString());
//                        if(xgxList == null || xgxList.size() == 0){
//                            continue;
//                        }
//                        boolean flage = true;
//                        for (DgMomGpdjMx momGpdjMx : x_process_list) {
//                            //判断该工序是否报过工；
//                            StringBuilder findGxJdSql = AssemblyPlanSql.findGxJdSql(momGpdjMx.getMOMPROCESSCODE(),dgMomComponentBatchOrder.getID());
//                            List<DgMomGpdjMx> forList = JDBCUtils.getForList(conn, DgMomGpdjMx.class, findGxJdSql.toString());
//                            if(forList != null && forList.size() > 0 ){
//                                //该工序存在工单;
//                                StringBuilder findGxJd = AssemblyPlanSql.findGxJd(dgMomComponentBatchOrder.getID(),momGpdjMx.getMOMPROCESSCODE());
//                                List<DgMomGpdjMx> forList1 = JDBCUtils.getForList(conn, DgMomGpdjMx.class, findGxJd.toString());
//                                if(forList1 != null && forList1.size() > 0 ) {
//                                    BigDecimal dgxjd = forList1.get(0).getDGXJD();
//                                    Double jd = MathUtil.multiply(dgxjd, 100);
//                                    dgMomGpdjMx.setMOMBY2(jd.intValue()+"");
//                                    DgMomGpdjMx dgMomGpdjMx_temp = new DgMomGpdjMx();
//                                    BeanUtils.copyProperties(dgMomGpdjMx,dgMomGpdjMx_temp);
//                                    d_process_list_temp.add(dgMomGpdjMx_temp);
//                                    flage = false;
//                                    break;
//                                }
//                            }
//                        }
//                        if(flage){
//                            d_process_list_temp.add(dgMomGpdjMx);
//                        }
//                    }else{
//                        throwException("大工序【"+dgMomGpdjMx.getMOMPROCESSNAME()+"】下的小工序为空！", -1);
//                    }
//                }
//            }else{
//                throwException("该管屏加工等级下的大工序为空！", -1);
//            }
//
//
//            conn.commit();
//            return AjaxResult.success("操作成功",d_process_list_temp);
//        } catch (BaseRuntimeException e) {
//            e.printStackTrace();
//            //异常时数据回滚
//            JDBCUtils.dataRollback(conn);
//            return AjaxResult.error(e.getAlterErrMessage());
//        } catch (Exception e) {
//            e.printStackTrace();
//            //异常时数据回滚
//            JDBCUtils.dataRollback(conn);
//            return AjaxResult.error("系统未知异常，联系管理员！！！");
//        } finally {
//            JDBCUtils.closeResource(conn, null, null);
//        }
//    }

//    public AjaxResult findGpOrderProcessList(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
//        Connection conn = null;
//        try {
//            conn = JDBCUtils.getConnection();
//            conn.setAutoCommit(false);
//
//            List<DgMomGpdjMx> d_process_list_temp = new ArrayList<>();
//            //查询绑定的部件等级下的大工序；
//            StringBuilder d_process_sql = AssemblyPlanSql.findGpOrderProcessList(dgMomComponentBatchOrder.getTUBEPANELLV());
//            List<DgMomGpdjMx> d_process_list = JDBCUtils.getForList(conn, DgMomGpdjMx.class, d_process_sql.toString());
//
//
//            //查询所有的工序关系；
//            StringBuilder all_process_sql = AssemblyPlanSql.findAllGpXProcessList();
//            List<DgMomGpdjMx> all_process_list = JDBCUtils.getForList(conn, DgMomGpdjMx.class, all_process_sql.toString());
//
//            //查询部件下该生产订单的所有派工单；
//            StringBuilder findxGxSql = AssemblyPlanSql.findxGxAllSql(dgMomComponentBatchOrder.getID());
//            List<DgMomGpdjMx> allXgxList = JDBCUtils.getForList(conn, DgMomGpdjMx.class, findxGxSql.toString());
//
//            if(d_process_list != null && d_process_list.size() > 0){
//                for (DgMomGpdjMx dgMomGpdjMx : d_process_list) {
//                    dgMomGpdjMx.setMOMBY2("0");
//                    //查询大工序的工序进度；
//                    List<DgMomGpdjMx> x_process_list = all_process_list.stream().filter(e -> e.getPARENTID().equals(dgMomGpdjMx.getID())).collect(Collectors.toList());
//                    if(x_process_list != null && x_process_list.size() > 0){
//                        //判断小工序是否有派工单;
//                        String momProcessCodes = x_process_list.stream().map(DgMomGpdjMx::getMOMPROCESSCODE).collect(Collectors.joining(","));
//                        List<DgMomGpdjMx> xgxList = new ArrayList<>();
//                        if(allXgxList!=null && allXgxList.size() > 0){
//                            xgxList = allXgxList.stream().filter(e -> momProcessCodes.contains(e.getPROCESSNO())).collect(Collectors.toList());
//                        }
//                        if(xgxList == null || xgxList.size() == 0){
//                            continue;
//                        }
//                        boolean flage = true;
//                        for (DgMomGpdjMx momGpdjMx : x_process_list) {
//                            //判断该工序是否报过工；
//                            StringBuilder findGxJdSql = AssemblyPlanSql.findGxJdSql(momGpdjMx.getMOMPROCESSCODE(),dgMomComponentBatchOrder.getID());
//                            List<DgMomGpdjMx> forList = JDBCUtils.getForList(conn, DgMomGpdjMx.class, findGxJdSql.toString());
//                            if(forList != null && forList.size() > 0 ){
//                                //该工序存在工单;
//                                StringBuilder findGxJd = AssemblyPlanSql.findGxJd(dgMomComponentBatchOrder.getID(),momGpdjMx.getMOMPROCESSCODE());
//                                List<DgMomGpdjMx> forList1 = JDBCUtils.getForList(conn, DgMomGpdjMx.class, findGxJd.toString());
//                                if(forList1 != null && forList1.size() > 0 ) {
//                                    BigDecimal dgxjd = forList1.get(0).getDGXJD();
//                                    Double jd = MathUtil.multiply(dgxjd, 100);
//                                    dgMomGpdjMx.setMOMBY2(jd.intValue()+"");
//                                    DgMomGpdjMx dgMomGpdjMx_temp = new DgMomGpdjMx();
//                                    BeanUtils.copyProperties(dgMomGpdjMx,dgMomGpdjMx_temp);
//                                    d_process_list_temp.add(dgMomGpdjMx_temp);
//                                    flage = false;
//                                    break;
//                                }
//                            }
//                        }
//                        if(flage){
//                            d_process_list_temp.add(dgMomGpdjMx);
//                        }
//                    }else{
//                        throwException("大工序【"+dgMomGpdjMx.getMOMPROCESSNAME()+"】下的小工序为空！", -1);
//                    }
//                }
//            }else{
//                throwException("该管屏加工等级下的大工序为空！", -1);
//            }
//
//
//            conn.commit();
//            return AjaxResult.success("操作成功",d_process_list_temp);
//        } catch (BaseRuntimeException e) {
//            e.printStackTrace();
//            //异常时数据回滚
//            JDBCUtils.dataRollback(conn);
//            return AjaxResult.error(e.getAlterErrMessage());
//        } catch (Exception e) {
//            e.printStackTrace();
//            //异常时数据回滚
//            JDBCUtils.dataRollback(conn);
//            return AjaxResult.error("系统未知异常，联系管理员！！！");
//        } finally {
//            JDBCUtils.closeResource(conn, null, null);
//        }
//    }
//

    public AjaxResult findLoginPersonInfo(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            Map<String, String> userInfo = new HashMap<>();

//            //==================================测试代码========================================================================
//            String userId = "b6d9d160-247a-4d3f-9c41-8fb1f7efe88a";
//            userInfo.put("userid", userId);
//            //查询人员所在班组;
//            StringBuilder sql = AssemblyPlanSql.findBzInfo(userId);
//            List<DgMomBzgl> forList = JDBCUtils.getForList(conn, DgMomBzgl.class, sql.toString());
//            if (forList == null || forList.size() == 0) {
//                throwException("该用户没有绑定班组,无法报工！", -1);
//            } else {
//                userInfo.put("teamid", forList.get(0).getID());
//                userInfo.put("momusername", forList.get(0).getMOMUSERNAME());
//            }
//            //==========================================================================================================

            CafSession curSession = CAFContext.current.getCurrentSession();
            if(curSession!=null) {
                String userCode = curSession.getUserCode();
                String userName = curSession.getUserName();
                userInfo.put("userName",userName);
                userInfo.put("userPass","Fgm123456@");
                userInfo.put("userCode",userCode);
                String userId = curSession.getUserId();
                userInfo.put("userid", userId);
                //查询人员所在班组;
                StringBuilder sql = AssemblyPlanSql.findBzInfo(userId);
                List<DgMomBzgl> forList = JDBCUtils.getForList(conn, DgMomBzgl.class, sql.toString());
                if (forList == null || forList.size() == 0) {
                    throwException("该用户没有绑定班组,无法报工！", -1);
                } else {
                    userInfo.put("teamid", forList.get(0).getID());
                }
            }else{
                throwException("用户登录失效，请重新登录！", -1);
            }
            conn.commit();
            return AjaxResult.success("操作成功", userInfo);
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
     * 查询没有分组的工序;
     * 未分组的工序工单，作为普通工序报工；
     */
    public AjaxResult queryDispatchOrderListAndSchedule111(DgMomComponentBatchOrder dgMomComponentBatchOrder) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if(StringUtils.isNull(dgMomComponentBatchOrder.getID())){
                throwException("请求参数问题：生成订单ID为空！", -1);
            }
            if(StringUtils.isNull(dgMomComponentBatchOrder.getTUBEPANELLV())){
                throwException("请求参数问题：部件等级ID为空！", -1);
            }
            if(StringUtils.isNull(dgMomComponentBatchOrder.getORDERSTATUS())){
                throwException("请求参数问题：派工单的生产状态为空！", -1);
            }
            String processnos = "";
            String d_process_ids = "";
            //查询绑定的部件等级下的大工序；
            StringBuilder d_process_sql = AssemblyPlanSql.findGpOrderProcessList(dgMomComponentBatchOrder.getTUBEPANELLV());
            List<DgMomGpdjMx> d_process_list = JDBCUtils.getForList(conn, DgMomGpdjMx.class, d_process_sql.toString());
            if(d_process_list != null && d_process_list.size() > 0){
                d_process_ids = d_process_list.stream().map(DgMomGpdjMx::getID).collect(Collectors.joining(","));
            }else{
                throwException("部件等级下的大工序查询异常!!!", -1);
            }
            //根据大工序，查询小工序
            StringBuilder x_process_sql = AssemblyPlanSql.findGpXDProcessList(d_process_ids);
            List<DgMomGpdjMx> x_process_list = JDBCUtils.getForList(conn, DgMomGpdjMx.class, x_process_sql.toString());
            processnos = x_process_list.stream().map(DgMomGpdjMx::getMOMPROCESSCODE).collect(Collectors.joining(","));
            //查询派工单;
            StringBuilder sql = AssemblyPlanSql.queryDispatchOrderListMX2(processnos,dgMomComponentBatchOrder.getORDERSTATUS());
            List<DispatchOrderSettleAccount> forList = JDBCUtils.getForList(conn, DispatchOrderSettleAccount.class,
                    sql.toString(),dgMomComponentBatchOrder.getID());
            if(forList != null && forList.size() > 0){
                for (DispatchOrderSettleAccount dispatchOrderSettleAccount : forList) {
                    String id = dispatchOrderSettleAccount.getID();
                    //根据派工单明细，查询报工进度；
                    StringBuilder sql_bg_schedule = AssemblyPlanSql.queryDispatchOrderBgSchedule(id);
                    DispatchOrderSettleAccount instance = JDBCUtils.getInstance(conn, DispatchOrderSettleAccount.class, sql_bg_schedule.toString());
                    if(instance != null && instance.getSCHEDULEI() != null){
                        Double aDouble = MathUtil.multiply_2(instance.getSCHEDULEI(), 100, 2);
                        dispatchOrderSettleAccount.setSCHEDULE(aDouble.toString()+"");
                    }else{
                        dispatchOrderSettleAccount.setSCHEDULE("0.0");
                    }
                }

            }
            conn.commit();
            return AjaxResult.success(forList);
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
     * 装配计划工序报工 【以普通工序为维度进行报工】,【以大工序为维度进行报工】
     * 同步锁，避免重复提交
     */
    public synchronized AjaxResult dispatchOrderDetailReportWorkPT(DgMomBgRecords dgMomBgRecords) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);



            syslog.error("===========================装配计划工序报工开始"+ dateFormat.format(new Date()));
            syslog.error("===========================装配计划工序报工开始"+ dateFormat.format(new Date()));


            //校验派工单明细报工参数
            checkDispatchOrderDetailReportWork(dgMomBgRecords);
            //参数校验成功后；封装数据，插入到报工记录表和报工记录明细表;
            Double workSchedule = 0.0;
            List<DgMomBgRecordsMx> dgMomBgRecordsMxList = dgMomBgRecords.getDgMomBgRecordsMxList();
            for (DgMomBgRecordsMx dgMomBgRecordsMx : dgMomBgRecordsMxList) {
                String momby2 = dgMomBgRecordsMx.getMOMBY2();
                workSchedule = MathUtil.addPlus(workSchedule,momby2,2);
            }
            workSchedule = MathUtil.divide(workSchedule,100,2);
            BigDecimal qty = dgMomBgRecords.getQTY();
            java.sql.Date bgdate = new java.sql.Date(new Date().getTime());
            List<DispatchOrderSettleAccount> dispatchOrderInfoList = dgMomBgRecords.getDispatchOrderInfoList();
            for (DispatchOrderSettleAccount dispatchOrderSettleAccount : dispatchOrderInfoList) {

                String bgr = dgMomBgRecordsMxList.stream().map(DgMomBgRecordsMx::getMOMEMPLOYEEID).collect(Collectors.joining(","));
                //记录派工单的报工人及报工时间;MOMEMPLOYEEID
                ExtensionPlanServiceImpl.toRecordsDispatchOrderReportWorkPersonnelandTime(dispatchOrderSettleAccount.getDISPATCHORDERID(),bgr,conn);

                //封装报工记录信息
                DgMomBgRecords dgMomBgRecords1 = new DgMomBgRecords();
                dgMomBgRecords1.setID(UUID.randomUUID().toString());
                dgMomBgRecords1.setMOMPEPORTINGWORKER(LoginPersonInfo.getLoginPersonInfo());
                dgMomBgRecords1.setMOMENDTIME(bgdate);
                dgMomBgRecords1.setMOMDISPATCHORDER(dispatchOrderSettleAccount.getDISPATCHORDERID());
                dgMomBgRecords1.setMOMDISPATCHORDERDETAIL(dispatchOrderSettleAccount.getID());
                dgMomBgRecords1.setMOMPARTID(dispatchOrderSettleAccount.getPARTORDERPLANID());
                dgMomBgRecords1.setMOMCOMPLETEDQUANTNO(MathUtil.multiply_2(qty,workSchedule,2).toString());
                dgMomBgRecords1.setMOMBY2(workSchedule.toString());
                dgMomBgRecords1.setMOMCLASSESID(dgMomBgRecords.getMOMCLASSESID());
                dgMomBgRecords1.setMOMPARTORDER(dgMomBgRecords.getID());
                //更新派工单明细的完成数量;
                String wcs = MathUtil.multiply_2(qty, workSchedule, 2).toString();
                //查询派工单明细信息；
                StringBuilder sql_mxx = AssemblyPlanSql.queryDispatchOrderMX(dispatchOrderSettleAccount.getID());
                DispatchOrderSettleAccount instance = JDBCUtils.getInstance(conn, DispatchOrderSettleAccount.class, sql_mxx.toString());
                if(instance == null || instance.getID() == null){
                    throwException("班计划找不到!", -1);
                }
                Double dispatchnumber = instance.getDISPATCHNUMBER().doubleValue();
                BigDecimal reportqty = new BigDecimal("0");
                if(instance.getREPORTQTY()!=null){
                    reportqty = instance.getREPORTQTY();
                }
                Double aDouble = MathUtil.addPlus(wcs, reportqty, 2);
                String productionstatus = "0";

                if(dispatchnumber.doubleValue() <= aDouble.doubleValue()){
                    //完工
                    productionstatus = "2";
                    //更新班计划的报工数量和生产状态;
                    StringBuilder sql_update = AssemblyPlanSql.updateDispatchOrderBgSchedule();
                    int update11 = JDBCUtils.update(conn, sql_update.toString(), productionstatus,dispatchnumber, dispatchOrderSettleAccount.getID());
                    if(update11==0){
                        throwException("更新派工单明细失败！", -1);
                    }
                    //更新派工单的报工数量和生产状态
                    StringBuilder sql_update_dis = AssemblyPlanSql.updateDispatchOrderBgSchedule1();
                    int update22 = JDBCUtils.update(conn, sql_update_dis.toString(), productionstatus, dispatchnumber,dispatchOrderSettleAccount.getDISPATCHORDERID());
                    if(update22==0){
                        throwException("更新派工单失败！", -1);
                    }

                    //更新DGMOMPTWELDQCTASK  探伤任务表；
                    StringBuilder updateTsInfoSql = AssemblyPlanSql.updateTsInfoSql(dispatchOrderSettleAccount.getDISPATCHORDERID());
                    JDBCUtils.update(conn, updateTsInfoSql.toString());




                }else{
                    //生产中；
                    productionstatus = "1";
                    //更新班计划的报工数量和生产状态;
                    StringBuilder sql_update = AssemblyPlanSql.updateDispatchOrderBgSchedule();
                    int update11 = JDBCUtils.update(conn, sql_update.toString(), productionstatus,aDouble, dispatchOrderSettleAccount.getID());
                    if(update11==0){
                        throwException("更新派工单明细失败！", -1);
                    }
                    //更新派工单的报工数量和生产状态
                    StringBuilder sql_update_dis = AssemblyPlanSql.updateDispatchOrderBgSchedule1();
                    int update22 = JDBCUtils.update(conn, sql_update_dis.toString(), productionstatus,aDouble,dispatchOrderSettleAccount.getDISPATCHORDERID());
                    if(update22==0){
                        throwException("更新派工单失败！", -1);
                    }
                }
                // 由于一个生产订单，存在多个派工单，因此生产订单的完成数量不方便更新；
                // 临时把生产订单设置为生产中；然后通过定时任务去更新生产订单的生产情况；
                // 分批的生产订单
                StringBuilder sql_update_order = AssemblyPlanSql.updateMomComponentOrderBgScheduleWWG();
                int update = JDBCUtils.update(conn, sql_update_order.toString(), "1", dispatchOrderSettleAccount.getBATCHCOMPONENTORDERID());
                if(update==0){
                    throwException("更新分批的生订单状态失败！", -1);
                }

                // 生产订单
                StringBuilder sql_update_order111 = AssemblyPlanSql.updateMomComponentOrderScheduleWWG111();
                int update111 = JDBCUtils.update(conn, sql_update_order111.toString(), "1", dispatchOrderSettleAccount.getCOMPONENTORDERID());
                if(update111==0){
                    throwException("更新生产订单状态失败！", -1);
                }



                //插入操作;
                StringBuilder sql = AssemblyPlanSql.insertDgMomBgRecordsSql(dgMomBgRecords1);
                int update222 = JDBCUtils.update(conn, sql.toString(),
                        dgMomBgRecords1.getID(),dgMomBgRecords1.getMOMPEPORTINGWORKER(),dgMomBgRecords1.getMOMENDTIME(),
                        dgMomBgRecords1.getMOMDISPATCHORDER(),dgMomBgRecords1.getMOMPARTID(),dgMomBgRecords1.getMOMCOMPLETEDQUANTNO(),
                        dgMomBgRecords1.getMOMDISPATCHORDERDETAIL(),dgMomBgRecords1.getMOMBY2(),dgMomBgRecords1.getMOMCLASSESID(),
                        dgMomBgRecords1.getMOMPARTORDER(),null,null,null);
                if (update222 == 0) {
                    throwException("新增报工记录SQL异常!", -1);
                }
                //保存派工单明细的报工记录信息
                for (DgMomBgRecordsMx dgMomBgRecordsMx : dgMomBgRecordsMxList) {
                    DgMomBgRecordsMx dgMomBgRecordsMx1 = new DgMomBgRecordsMx();
                    dgMomBgRecordsMx1.setID(UUID.randomUUID().toString());
                    dgMomBgRecordsMx1.setMOMEMPLOYEEID(dgMomBgRecordsMx.getMOMEMPLOYEEID());
                    dgMomBgRecordsMx1.setPARENTID(dgMomBgRecords1.getID());
                    dgMomBgRecordsMx1.setMOMCOMPLETEDQUANTNO(MathUtil.multiply_2(qty,MathUtil.divide(dgMomBgRecordsMx.getMOMBY2(),100,2),2).toString());
                    dgMomBgRecordsMx1.setMOMBY2(dgMomBgRecordsMx.getMOMBY2());
                    dgMomBgRecordsMx1.setMOMCREATEEDIT_CREATEDON(bgdate);
                    dgMomBgRecordsMx1.setMOMTEAMGROUP(dgMomBgRecordsMx.getMOMTEAMGROUP());
                    dgMomBgRecordsMx1.setMOMBY9(dgMomBgRecordsMx.getMOMBY9());
                    //报工备注
                    dgMomBgRecordsMx1.setMOMBY8(dgMomBgRecordsMx.getMOMBY8());


                    //保存派工单明细的报工记录明细信息
                    StringBuilder sql_mx = AssemblyPlanSql.insertDgMomBgRecordsMx103();
                    int update_mx = JDBCUtils.update(conn, sql_mx.toString(),
                            dgMomBgRecordsMx1.getID(), dgMomBgRecordsMx1.getMOMEMPLOYEEID(), dgMomBgRecordsMx1.getPARENTID(),
                            dgMomBgRecordsMx1.getMOMCOMPLETEDQUANTNO(),dgMomBgRecordsMx1.getMOMBY2(),dgMomBgRecordsMx1.getMOMCREATEEDIT_CREATEDON(),
                            dgMomBgRecordsMx1.getMOMTEAMGROUP(),dgMomBgRecordsMx1.getMOMBY9(),dgMomBgRecordsMx1.getMOMBY8());
                    if (update_mx == 0) {
                        throwException("新增报工记录明细SQL异常!", -1);
                    }
                }
            }


            //查看大工序的完成情况；
            //查询绑定的部件等级下的大工序；

            List<DgMomGpdjMx> d_process_list_temp = new ArrayList<>();
            //查询绑定的部件等级下的大工序；
            StringBuilder d_process_sql = AssemblyPlanSql.findGpOrderProcessList(dgMomBgRecords.getTUBEPANELLV());
            List<DgMomGpdjMx> d_process_list = JDBCUtils.getForList(conn, DgMomGpdjMx.class, d_process_sql.toString());
            if(d_process_list != null && d_process_list.size() > 0){
                for (DgMomGpdjMx dgMomGpdjMx : d_process_list) {
                    dgMomGpdjMx.setMOMBY2("0");
                    //查询大工序的工序进度；
                    StringBuilder x_process_sql = AssemblyPlanSql.findGpXProcessList(dgMomGpdjMx.getID());
                    List<DgMomGpdjMx> x_process_list = JDBCUtils.getForList(conn, DgMomGpdjMx.class, x_process_sql.toString());
                    if(x_process_list != null && x_process_list.size() > 0){
                        //判断小工序是否有派工单;
                        String momProcessCodes = x_process_list.stream().map(DgMomGpdjMx::getMOMPROCESSCODE).collect(Collectors.joining(","));
                        StringBuilder findxGxSql = AssemblyPlanSql.findxGxSql(momProcessCodes,dgMomBgRecords.getID());
                        List<DgMomGpdjMx> xgxList = JDBCUtils.getForList(conn, DgMomGpdjMx.class, findxGxSql.toString());
                        if(xgxList == null || xgxList.size() == 0){
                            continue;
                        }
                        boolean flage = true;
                        for (DgMomGpdjMx momGpdjMx : x_process_list) {
                            //判断该工序是否报过工；
                            StringBuilder findGxJdSql = AssemblyPlanSql.findGxJdSql(momGpdjMx.getMOMPROCESSCODE(),dgMomBgRecords.getID());
                            List<DgMomGpdjMx> forList = JDBCUtils.getForList(conn, DgMomGpdjMx.class, findGxJdSql.toString());
                            if(forList != null && forList.size() > 0 ){
                                //该工序存在工单;
                                StringBuilder findGxJd = AssemblyPlanSql.findGxJd(dgMomBgRecords.getID(),momGpdjMx.getMOMPROCESSCODE());
                                List<DgMomGpdjMx> forList1 = JDBCUtils.getForList(conn, DgMomGpdjMx.class, findGxJd.toString());
                                if(forList1 != null && forList1.size() > 0 ) {
                                    BigDecimal dgxjd = forList1.get(0).getDGXJD();
                                    Double jd = MathUtil.multiply(dgxjd, 100);
                                    dgMomGpdjMx.setMOMBY2(jd.intValue()+"");
                                    DgMomGpdjMx dgMomGpdjMx_temp = new DgMomGpdjMx();
                                    BeanUtils.copyProperties(dgMomGpdjMx,dgMomGpdjMx_temp);
                                    d_process_list_temp.add(dgMomGpdjMx_temp);
                                    flage = false;
                                    break;
                                }
                            }
                        }
                        if(flage){
                            d_process_list_temp.add(dgMomGpdjMx);
                        }
                    }else{
                        throwException("大工序【"+dgMomGpdjMx.getMOMPROCESSNAME()+"】下的小工序为空！", -1);
                    }
                }
            }else{
                throwException("该管屏加工等级下的大工序为空！", -1);
            }




            //更新部件的生产数量;
            //更新生产管理表的装配执行状态;
            //根据部件订单ID，查询管屏订单分批;
            StringBuilder gpSql2222 = AssemblyPlanSql.findxGxAllByPartIDSqlZT111(dispatchOrderInfoList.get(0).getPARTORDERPLANID());
            List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList2222 = JDBCUtils.getForList(conn,DgMomComponentBatchOrder.class,gpSql2222.toString());
            int wks = 0;
            if(dgMomComponentBatchOrderList2222 != null && dgMomComponentBatchOrderList2222.size() > 0){
                for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList2222) {
                    if(dgMomComponentBatchOrder.getPRODUCTIONSTATUS().equals("0")){
                        //未开始单子；
                        wks++;
                    }
                }
                int ykssc = dgMomComponentBatchOrderList2222.size() - wks;
                StringBuilder scglSql2222 = AssemblyPlanSql.updateScGlStatue2222(dispatchOrderInfoList.get(0).getPARTORDERPLANID(),ykssc);
                int update2222 = JDBCUtils.update(conn, scglSql2222.toString());
                if(update2222 ==0 ){
                    throwException("更新部件订单的管屏生产状态异常！！！", -1);
                }
            }






            //更新部件订单的管屏生产状态
            StringBuilder scglSql22 = AssemblyPlanSql.updateScGlStatue(dispatchOrderInfoList.get(0).getPARTORDERPLANID(),"2");
            int update22 = JDBCUtils.update(conn, scglSql22.toString());
            if(update22==0){
                throwException("更新部件订单的管屏生产状态异常！！！", -1);
            }

            boolean flag = true;
            for (DgMomGpdjMx dgMomGpdjMx : d_process_list_temp) {
                if(!dgMomGpdjMx.getMOMBY2().contains("100")){
                    flag = false;
                    break;
                }
            }
            if(flag){
                // 分批的生产订单
                StringBuilder sql_update_order = AssemblyPlanSql.updateMomComponentOrderBgScheduleWWG222();
                int update = JDBCUtils.update(conn, sql_update_order.toString(), dispatchOrderInfoList.get(0).getBATCHCOMPONENTORDERID());
                if(update==0){
                    throwException("更新分批的生订单状态失败！", -1);
                }
                //大工序已完工；
                //生成在制品;
                //生成在制品库存；
                String zzpId = UUID.randomUUID().toString();
                //往在制品库存表中插入数据；
                DgMomZzmKc dgMomZzmKc = new DgMomZzmKc();
                dgMomZzmKc.setID(zzpId);
                //部件图号
                dgMomZzmKc.setMOMCOMPONENTDRAWINGNO(dispatchOrderInfoList.get(0).getPARTSDRAWINGNUMBER());
                //创建人
                dgMomZzmKc.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
                //创建时间
                dgMomZzmKc.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
                dgMomZzmKc.setVERSION(new java.sql.Date(new Date().getTime()));
                dgMomZzmKc.setMOMDATASTATE("0");
                //接长形式
                dgMomZzmKc.setMOMEXTENSIONFORM(null);
                //工号
                dgMomZzmKc.setMOMJOBNUMBER(dispatchOrderInfoList.get(0).getJOBNUMBER());


//                int momlength = 0;
//                List<BigDecimal> collect = forList.stream().map(DgMomPtLxwlglljpfbmx::getMOMLENGTH).collect(Collectors.toList());
//                for (BigDecimal bigDecimal : collect) {
//                    momlength+=bigDecimal.intValue();
//                }
                //总长度
                //dgMomZzmKc.setMOMLENGTH(new BigDecimal(momlength));


                //零件图号
                dgMomZzmKc.setMOMPARTDRAWINGNUMBER(dispatchOrderInfoList.get(0).getCOMPONENTDRAWINGNUMBER());
                //关联工序(派工单明细ID)
                dgMomZzmKc.setMOMRELATEDPROCESSES("装配");
                //头码
                dgMomZzmKc.setMOMTUBECOILTAILCODE(null);
                //未码
                dgMomZzmKc.setMOMTUBECOILTOPCODE(null);
                //物料类型-0: 原材料,1: 在制品,
                dgMomZzmKc.setMOMMATERIALTYPE("1");
                //数量
                dgMomZzmKc.setMOMNUMBER(qty);
                //管屏订单ID
                //dgMomZzmKc.setMOMBY1(dispatchOrderInfoList.get(0).getBATCHCOMPONENTORDERID());
                dgMomZzmKc.setMOMBATCHPRODUCTIONORDERID(dispatchOrderInfoList.get(0).getBATCHCOMPONENTORDERID());



                //报工人(关联GspUser : 用户 的ID)
                dgMomZzmKc.setMOMREPORTINGWORKERS(LoginPersonInfo.getLoginPersonInfo());
                //零件名称
                dgMomZzmKc.setCOMPONENTDRAWINGNAME(dispatchOrderInfoList.get(0).getCOMPONENTDRAWINGNAME());
                //dgMomZzmKc
                //物料形式-0: 机焊后管圈,1: 弯管后管圈,2: 装配管屏,3: 热处理管屏,4: 水压管屏,5: 油包管屏,6: 备料管段,
                dgMomZzmKc.setMOMMATERIALFORM("2");
                //物料状态-0: 未使用,1: 使用中,2: 已使用,
                dgMomZzmKc.setMOMMATERIALSTATE("0");

                dgMomZzmKc.setMOMBATCHNO(dispatchOrderInfoList.get(0).getBATCHNO());

                dgMomZzmKc.setWORKSHOPLD(dispatchOrderInfoList.get(0).getWORKSHOPLD());



//                //在制品库存；
//                StringBuilder insertZzpKcsql = ExtensionPlanSql.insertZzpKcsql333(dgMomZzmKc);
//                int update1 = JDBCUtils.update(conn, insertZzpKcsql.toString(),
//                        dgMomZzmKc.getID(),
//                        dgMomZzmKc.getMOMCOMPONENTDRAWINGNO(),
//                        dgMomZzmKc.getMOMCREATEEDIT_CREATEDBY(),
//                        dgMomZzmKc.getMOMCREATEEDIT_CREATEDON(),
//                        dgMomZzmKc.getVERSION(),
//                        dgMomZzmKc.getMOMDATASTATE(),
//                        dgMomZzmKc.getMOMEXTENSIONFORM(),
//                        dgMomZzmKc.getMOMJOBNUMBER(),
//                        dgMomZzmKc.getMOMLENGTH(),
//                        dgMomZzmKc.getMOMPARTDRAWINGNUMBER(),
//                        dgMomZzmKc.getMOMRELATEDPROCESSES(),
//                        dgMomZzmKc.getMOMTUBECOILTAILCODE(),
//                        dgMomZzmKc.getMOMTUBECOILTOPCODE(),
//                        dgMomZzmKc.getMOMMATERIALTYPE(),
//                        dgMomZzmKc.getMOMNUMBER(),dgMomZzmKc.getMOMBY1(),
//                        dgMomZzmKc.getMOMREPORTINGWORKERS(),
//                        dgMomZzmKc.getCOMPONENTDRAWINGNAME(),
//                        dgMomZzmKc.getMOMMATERIALFORM(),
//                        dgMomZzmKc.getMOMMATERIALSTATE(),dgMomZzmKc.getMOMBATCHNO(),
//                        dgMomZzmKc.getMOMBATCHPRODUCTIONORDERID(),dgMomZzmKc.getWORKSHOPLD()
//                );
//                if(update1==0){
//                    throwException("在制品库存保存失败;！！！", -1);
//                }



                //更新生产管理表的装配执行状态;
                //根据部件订单ID，查询管屏订单分批;
                StringBuilder gpSql = AssemblyPlanSql.findxGxAllByPartIDSqlZT(dispatchOrderInfoList.get(0).getPARTORDERPLANID());
                List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList = JDBCUtils.getForList(conn,DgMomComponentBatchOrder.class,gpSql.toString());
                boolean flag_1 = true;
                if(dgMomComponentBatchOrderList != null && dgMomComponentBatchOrderList.size() > 0){
                    for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList) {
                        if(dgMomComponentBatchOrder.getPRODUCTIONSTATUS().equals("0") || dgMomComponentBatchOrder.getPRODUCTIONSTATUS().equals("1")){
                            flag_1 = false;
                            break;
                        }
                    }
                    if(flag_1){
                        //更新；完工状态；
                        StringBuilder scglSql = AssemblyPlanSql.updateScGlStatue(dispatchOrderInfoList.get(0).getPARTORDERPLANID(),"3");
                        int update2 = JDBCUtils.update(conn, scglSql.toString());
                        if(update2==0){
                            throwException("更新部件订单的管屏生产状态异常！！！", -1);
                        }
                    }
                }

                //完工数据；
                int wcs = 0;
                if(dgMomComponentBatchOrderList2222 != null && dgMomComponentBatchOrderList2222.size() > 0){
                    for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList2222) {
                        if(dgMomComponentBatchOrder.getPRODUCTIONSTATUS().equals("2")){
                            //已完成单子；
                            wcs++;
                        }
                    }
                    StringBuilder scglSql2222 = AssemblyPlanSql.updateScGlStatue2222WC(dispatchOrderInfoList.get(0).getPARTORDERPLANID(),wcs);
                    int update2222 = JDBCUtils.update(conn, scglSql2222.toString());
                    if(update2222 ==0 ){
                        throwException("统计更新部件订单下管屏管屏完成量异常！！！", -1);
                    }
                }
            }

            syslog.error("===========================装配计划工序报工结束"+ dateFormat.format(new Date()));
            syslog.error("===========================装配计划工序报工结束"+ dateFormat.format(new Date()));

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
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            syslog.error("===========================装配计划工序报工结束"+ dateFormat.format(new Date()));
            syslog.error("===========================装配计划工序报工结束"+ dateFormat.format(new Date()));
            JDBCUtils.closeResource(conn, null, null);
        }

    }


    /**
     * 装配计划
     * 手动触发生成在制品
     */
    public AjaxResult generateZzp(DgMomBgRecords dgMomBgRecords) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            syslog.error("===========================装配计划---手动触发生成在制品开始"+ dateFormat.format(new Date()));
            syslog.error("===========================装配计划---手动触发生成在制品开始"+ dateFormat.format(new Date()));

            List<DispatchOrderSettleAccount> dispatchOrderInfoList = dgMomBgRecords.getDispatchOrderInfoList();

            //校验在制品是否生成;
            String batchcomponentorderid = dispatchOrderInfoList.get(0).getBATCHCOMPONENTORDERID();
            StringBuilder sql = AssemblyPlanSql.findZzpInfoByBatchComponentOrderid(batchcomponentorderid);
            DgMomZzmKc instance = JDBCUtils.getInstance(conn, DgMomZzmKc.class, sql.toString());
            if(instance != null && instance.getID() != null){
                throwException("该订单的在制品已生成，不可重复生成!!!", -1);
            }

            BigDecimal qty = dgMomBgRecords.getQTY();
            //生成在制品库存；
            String zzpId = UUID.randomUUID().toString();
            //往在制品库存表中插入数据；
            DgMomZzmKc dgMomZzmKc = new DgMomZzmKc();
            dgMomZzmKc.setID(zzpId);
            //部件图号
            dgMomZzmKc.setMOMCOMPONENTDRAWINGNO(dispatchOrderInfoList.get(0).getPARTSDRAWINGNUMBER());
            //创建人
            dgMomZzmKc.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
            //创建时间
            dgMomZzmKc.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
            dgMomZzmKc.setVERSION(new java.sql.Date(new Date().getTime()));
            dgMomZzmKc.setMOMDATASTATE("0");
            //接长形式
            dgMomZzmKc.setMOMEXTENSIONFORM(null);
            //工号
            dgMomZzmKc.setMOMJOBNUMBER(dispatchOrderInfoList.get(0).getJOBNUMBER());
            //零件图号
            dgMomZzmKc.setMOMPARTDRAWINGNUMBER(dispatchOrderInfoList.get(0).getCOMPONENTDRAWINGNUMBER());
            //关联工序(派工单明细ID)
            dgMomZzmKc.setMOMRELATEDPROCESSES("装配");
            //头码
            dgMomZzmKc.setMOMTUBECOILTAILCODE(null);
            //未码
            dgMomZzmKc.setMOMTUBECOILTOPCODE(null);
            //物料类型-0: 原材料,1: 在制品,
            dgMomZzmKc.setMOMMATERIALTYPE("1");
            //数量
            dgMomZzmKc.setMOMNUMBER(qty);


            //管屏订单ID
            //dgMomZzmKc.setMOMBY1(dispatchOrderInfoList.get(0).getBATCHCOMPONENTORDERID());

            dgMomZzmKc.setMOMBATCHPRODUCTIONORDERID(dispatchOrderInfoList.get(0).getBATCHCOMPONENTORDERID());

            //数据所属车间
            dgMomZzmKc.setWORKSHOPLD(dispatchOrderInfoList.get(0).getWORKSHOPLD());


            //报工人(关联GspUser : 用户 的ID)
            dgMomZzmKc.setMOMREPORTINGWORKERS(LoginPersonInfo.getLoginPersonInfo());
            //零件名称
            dgMomZzmKc.setCOMPONENTDRAWINGNAME(dispatchOrderInfoList.get(0).getCOMPONENTDRAWINGNAME());
            //dgMomZzmKc
            //物料形式-0: 机焊后管圈,1: 弯管后管圈,2: 装配管屏,3: 热处理管屏,4: 水压管屏,5: 油包管屏,6: 备料管段,
            dgMomZzmKc.setMOMMATERIALFORM("2");
            //物料状态-0: 未使用,1: 使用中,2: 已使用,
            dgMomZzmKc.setMOMMATERIALSTATE("0");
            dgMomZzmKc.setMOMBATCHNO(dispatchOrderInfoList.get(0).getBATCHNO());
            //在制品库存；
            StringBuilder insertZzpKcsql = ExtensionPlanSql.insertZzpKcsql333(dgMomZzmKc);
            int update1 = JDBCUtils.update(conn, insertZzpKcsql.toString(),
                    dgMomZzmKc.getID(),
                    dgMomZzmKc.getMOMCOMPONENTDRAWINGNO(),
                    dgMomZzmKc.getMOMCREATEEDIT_CREATEDBY(),
                    dgMomZzmKc.getMOMCREATEEDIT_CREATEDON(),
                    dgMomZzmKc.getVERSION(),
                    dgMomZzmKc.getMOMDATASTATE(),
                    dgMomZzmKc.getMOMEXTENSIONFORM(),
                    dgMomZzmKc.getMOMJOBNUMBER(),
                    dgMomZzmKc.getMOMLENGTH(),
                    dgMomZzmKc.getMOMPARTDRAWINGNUMBER(),
                    dgMomZzmKc.getMOMRELATEDPROCESSES(),
                    dgMomZzmKc.getMOMTUBECOILTAILCODE(),
                    dgMomZzmKc.getMOMTUBECOILTOPCODE(),
                    dgMomZzmKc.getMOMMATERIALTYPE(),
                    dgMomZzmKc.getMOMNUMBER(), dgMomZzmKc.getMOMBY1(),
                    dgMomZzmKc.getMOMREPORTINGWORKERS(),
                    dgMomZzmKc.getCOMPONENTDRAWINGNAME(),
                    dgMomZzmKc.getMOMMATERIALFORM(),
                    dgMomZzmKc.getMOMMATERIALSTATE(), dgMomZzmKc.getMOMBATCHNO(),
                    dgMomZzmKc.getMOMBATCHPRODUCTIONORDERID(),dgMomZzmKc.getWORKSHOPLD()
            );
            if (update1 == 0) {
                throwException("在制品库存保存失败;！！！", -1);
            }


            syslog.error("===========================装配计划---手动触发生成在制品结束"+ dateFormat.format(new Date()));
            syslog.error("===========================装配计划---手动触发生成在制品结束"+ dateFormat.format(new Date()));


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
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            syslog.error("===========================装配计划---手动触发生成在制品结束"+ dateFormat.format(new Date()));
            syslog.error("===========================装配计划---手动触发生成在制品结束"+ dateFormat.format(new Date()));
            JDBCUtils.closeResource(conn, null, null);
        }

    }

    /**
     * 装配计划
     * 手动触发生成在制品
     */
    public AjaxResult generateWebZzp(List<DispatchOrderSettleAccount> dispatchOrderInfoList111 ) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            for (DispatchOrderSettleAccount dispatchOrderSettleAccount : dispatchOrderInfoList111) {
                //校验在制品是否生成;
                String batchcomponentorderid = dispatchOrderSettleAccount.getID();
                StringBuilder sql = AssemblyPlanSql.findZzpInfoByBatchComponentOrderid(batchcomponentorderid);
                DgMomZzmKc instance = JDBCUtils.getInstance(conn, DgMomZzmKc.class, sql.toString());
                if(instance != null && instance.getID() != null){
                    //throwException("该订单的在制品已生成，不可重复生成!!!", -1);
                    continue;
                }
                BigDecimal qty = dispatchOrderSettleAccount.getQTY();
                //生成在制品库存；
                String zzpId = UUID.randomUUID().toString();
                //往在制品库存表中插入数据；
                DgMomZzmKc dgMomZzmKc = new DgMomZzmKc();
                dgMomZzmKc.setID(zzpId);
                //部件图号
                dgMomZzmKc.setMOMCOMPONENTDRAWINGNO(dispatchOrderSettleAccount.getMOMPARTSDRAWINGNUMBER());
                //创建人
                dgMomZzmKc.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
                //创建时间
                dgMomZzmKc.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
                dgMomZzmKc.setVERSION(new java.sql.Date(new Date().getTime()));
                dgMomZzmKc.setMOMDATASTATE("0");
                //接长形式
                dgMomZzmKc.setMOMEXTENSIONFORM(null);
                //工号
                dgMomZzmKc.setMOMJOBNUMBER(dispatchOrderSettleAccount.getMOMJOBNUMBER());
                //零件图号
                dgMomZzmKc.setMOMPARTDRAWINGNUMBER(dispatchOrderSettleAccount.getDRAWING());
                //关联工序(派工单明细ID)
                dgMomZzmKc.setMOMRELATEDPROCESSES("装配");
                //头码
                dgMomZzmKc.setMOMTUBECOILTAILCODE(null);
                //未码
                dgMomZzmKc.setMOMTUBECOILTOPCODE(null);
                //物料类型-0: 原材料,1: 在制品,
                dgMomZzmKc.setMOMMATERIALTYPE("1");
                //数量
                dgMomZzmKc.setMOMNUMBER(qty);
                //管屏订单ID
                //dgMomZzmKc.setMOMBY1(dispatchOrderInfoList.get(0).getBATCHCOMPONENTORDERID());

                dgMomZzmKc.setMOMBATCHPRODUCTIONORDERID(dispatchOrderSettleAccount.getID());

                //数据所属车间
                dgMomZzmKc.setWORKSHOPLD(dispatchOrderSettleAccount.getWORKSHOPLD());

                //报工人(关联GspUser : 用户 的ID)
                dgMomZzmKc.setMOMREPORTINGWORKERS(LoginPersonInfo.getLoginPersonInfo());
                //零件名称
                dgMomZzmKc.setCOMPONENTDRAWINGNAME(dispatchOrderSettleAccount.getCOMPNAME());
                //dgMomZzmKc
                //物料形式-0: 机焊后管圈,1: 弯管后管圈,2: 装配管屏,3: 热处理管屏,4: 水压管屏,5: 油包管屏,6: 备料管段,
                dgMomZzmKc.setMOMMATERIALFORM("2");
                //物料状态-0: 未使用,1: 使用中,2: 已使用,
                dgMomZzmKc.setMOMMATERIALSTATE("0");
                dgMomZzmKc.setMOMBATCHNO(dispatchOrderSettleAccount.getBATCHNO());


                //根据部件图号，零件图号，查询下级管子零件的材质，规格；
                StringBuilder nextLj = AssemblyPlanSql.findNextLjInfo(dispatchOrderSettleAccount.getMOMPARTSDRAWINGNUMBER(),dispatchOrderSettleAccount.getDRAWING());
                DispatchOrderSettleAccount dispatchOrderSettleAccount_temp = JDBCUtils.getInstance(conn,DispatchOrderSettleAccount.class,nextLj.toString());
                if(dispatchOrderSettleAccount_temp != null && dispatchOrderSettleAccount_temp.getMOMMATERIALQUALITY() != null ){
                    //材质
                    dgMomZzmKc.setMOMMATERIALQUALITY(dispatchOrderSettleAccount_temp.getMOMMATERIALQUALITY());
                    //规格
                    dgMomZzmKc.setSPECIFICATION(dispatchOrderSettleAccount_temp.getSPECIFICATION());
                }else{
                    //材质
                    dgMomZzmKc.setMOMMATERIALQUALITY(null);
                    //规格
                    dgMomZzmKc.setSPECIFICATION(null);
                }


                //在制品库存；
                StringBuilder insertZzpKcsql = ExtensionPlanSql.insertZzpKcsql444(dgMomZzmKc);

                int update1 = JDBCUtils.update(conn, insertZzpKcsql.toString(),
                        dgMomZzmKc.getID(),
                        dgMomZzmKc.getMOMCOMPONENTDRAWINGNO(),
                        dgMomZzmKc.getMOMCREATEEDIT_CREATEDBY(),
                        dgMomZzmKc.getMOMCREATEEDIT_CREATEDON(),
                        dgMomZzmKc.getVERSION(),
                        dgMomZzmKc.getMOMDATASTATE(),
                        dgMomZzmKc.getMOMEXTENSIONFORM(),
                        dgMomZzmKc.getMOMJOBNUMBER(),
                        dgMomZzmKc.getMOMLENGTH(),
                        dgMomZzmKc.getMOMPARTDRAWINGNUMBER(),
                        dgMomZzmKc.getMOMRELATEDPROCESSES(),
                        dgMomZzmKc.getMOMTUBECOILTAILCODE(),
                        dgMomZzmKc.getMOMTUBECOILTOPCODE(),
                        dgMomZzmKc.getMOMMATERIALTYPE(),
                        dgMomZzmKc.getMOMNUMBER(), dgMomZzmKc.getMOMBY1(),
                        dgMomZzmKc.getMOMREPORTINGWORKERS(),
                        dgMomZzmKc.getCOMPONENTDRAWINGNAME(),
                        dgMomZzmKc.getMOMMATERIALFORM(),
                        dgMomZzmKc.getMOMMATERIALSTATE(), dgMomZzmKc.getMOMBATCHNO(),
                        dgMomZzmKc.getMOMBATCHPRODUCTIONORDERID(),dgMomZzmKc.getWORKSHOPLD(),
                        dgMomZzmKc.getMOMMATERIALQUALITY(),
                        dgMomZzmKc.getSPECIFICATION()
                );

                if (update1 == 0) {
                    throwException("在制品库存保存失败;！！！", -1);
                }
                //更新分批订单的MOMBY6；
                StringBuilder batchOrderZZP = AssemblyPlanSql.updateComponentBatchOrderZZP(batchcomponentorderid);
                int update2 = JDBCUtils.update(conn, batchOrderZZP.toString());
                if (update2 == 0) {
                    throwException("分批订单是否生成在制品状态更新失败！！！", -1);
                }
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
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }

    public AjaxResult findDispatchOrderReportWorkDetail111(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //派工单明细ID；
            String id = dgMomComponentBatchOrder.getID();
            if(StringUtils.isNull(id)){
                throwException("派工单明细ID不能为空！", -1);
            }

//            String processnos = "";
//            StringBuilder x_process_sql = AssemblyPlanSql.findGpXProcessList(dgMomComponentBatchOrder.getDPRCESSID());
//            List<DgMomGpdjMx> x_process_list = JDBCUtils.getForList(conn, DgMomGpdjMx.class, x_process_sql.toString());
//            processnos = x_process_list.stream().map(DgMomGpdjMx::getMOMPROCESSCODE).collect(Collectors.joining(","));
            //根据生产订单ID，查询生产订单下所有的派工单，对应的报工记录信息；
            StringBuilder sql = AssemblyPlanSql.findDispatchOrderReportWorkDetail111(id);
            List<DgMomBgRecordsMx> forList = JDBCUtils.getForList(conn, DgMomBgRecordsMx.class, sql.toString());
            conn.commit();
            return AjaxResult.success(forList);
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

    public AjaxResult revocationDgMomComponentBatchOrder(DgMomComponentBatchOrder dgmomcomponentbatchorder,String partorderplanid) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            syslog.info(">>>>>>>>>>>>>>>>>>>>>>管屏下发撤回开始");
            String caf_web_session = "";
            ServletRequestAttributes servletRequestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            HttpServletRequest request = servletRequestAttributes.getRequest();
            Cookie[] cookies = request.getCookies();
            if (cookies != null && cookies.length > 0) {
                for (Cookie value : cookies) {
                    if ("caf_web_session".equals(value.getName())) {
                        caf_web_session = value.getValue();
                    }
                }
            }
            String id = dgmomcomponentbatchorder.getID();
            if(StringUtils.isEmpty(id)){
                throwException("至少选择一条已下发的管屏订单！", -1);
            }
            //请求老郭接口；
            Map<String,Object> zzparam111 = new HashMap<>();
            zzparam111.put("ids",id);
            String list2Json111 = JSONUtils.map2Json(zzparam111);
            syslog.info(">>>>>>>>>>>>>>>>>>>>>>请求参数"+list2Json111);
            //请求老郭接口；
            OkHttpClient client111 = new OkHttpClient().newBuilder()
                    .connectTimeout(1000*60*5,TimeUnit.MILLISECONDS)
                    .callTimeout(1000*60*5,TimeUnit.MILLISECONDS)
                    .readTimeout(1000*60*5,TimeUnit.MILLISECONDS)
                    .writeTimeout(1000*60*5,TimeUnit.MILLISECONDS)
                    .build();
            MediaType mediaType111 = MediaType.parse("application/json");
            RequestBody body111 = RequestBody.create(mediaType111, list2Json111);
            Request request222 = new Request.Builder()
                    .url(ConstantAllocation.JKADDRESS+"/api/dgmompt/dgmomgl/v1.0/dgmomglljfpdd_frm/service/revocationdispatchorder")
                    .method("PUT", body111)
                    .addHeader("Content-Type", "application/json")
//                    .addHeader("Cookie", ConstantAllocation.CAF_WEB_SESSION)
                    .addHeader("Cookie", "caf_web_session="+caf_web_session)
                    .build();
            Integer errcode222 = 200;
            String  errmessge222 = "";
            try {
                Response response111 = client111.newCall(request222).execute();
                syslog.info(">>>>>>>>>>>>>>>>>>>>>>返回结果"+response111.toString());
                if(response111.code() != 200){
                    String returnDate = response111.body().string() + "";
                    errcode222 = 500;
                    //请求失败；
                    Map map = JSONUtils.readJson2Object(returnDate, Map.class);
                    errmessge222 = map.get("Message").toString();
                }
            } catch (IOException e) {
                e.printStackTrace();
                throwException("接口问题:详细原因："+e.getMessage(), -1);
            }
            if(errcode222 == 500){
                throwException("接口问题:详细原因："+errmessge222, -1);
            }
            syslog.info(">>>>>>>>>>>>>>>>>>>>>>管屏下发撤回结束");

            //更新管屏订单的状态;
            StringBuilder updateGPsql =  AssemblyPlanSql.updateGPsql(id);
            int update = JDBCUtils.update(conn, updateGPsql.toString());
            if (update == 0) {
                throwException("更新管屏订单的状态失败;！！！", -1);
            }
            //更新部件计划的下发状态
            StringBuilder updatePartOrderSql = AssemblyPlanSql.updatePartOrderSql(partorderplanid,id.split(",").length);
            int update111 = JDBCUtils.update(conn, updatePartOrderSql.toString());
            if (update111 == 0) {
                throwException("更新部件订单的下发数失败;！！！", -1);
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
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }


}






