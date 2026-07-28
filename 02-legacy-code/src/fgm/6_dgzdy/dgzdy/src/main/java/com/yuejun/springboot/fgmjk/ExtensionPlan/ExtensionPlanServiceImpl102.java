package com.yuejun.springboot.fgmjk.ExtensionPlan;

import com.yuejun.springboot.fgmjk.AssemblyPlan.AssemblyPlanSql;
import com.yuejun.springboot.fgmjk.ConstantAllocation;
import com.yuejun.springboot.fgmjk.DispatchOrderSettleAccounts.DgMomFgmJs;
import com.yuejun.springboot.fgmjk.DispatchOrderSettleAccounts.DispatchOrderSettleAccount;
import com.yuejun.springboot.fgmjk.DispatchOrderSettleAccounts.DispatchOrderSettleAccountsServiceImpl;
import com.yuejun.springboot.fgmjk.FixedWelding.DgMomBgRecords;
import com.yuejun.springboot.fgmjk.PartScheduling.DgMomComponentBatchOrderPlus;
import com.yuejun.springboot.fgmjk.PartScheduling.DgMombjpcglcz;
import com.yuejun.springboot.fgmjk.PartScheduling.DgMomptdispatchorderdetail;
import com.yuejun.springboot.fgmjk.PartScheduling.PartSchedulingSql;
import com.yuejun.springboot.fgmjk.RollingPlan.DgMomPartPlan;
import com.yuejun.springboot.fgmjk.layoutApprove.DgMomPtLxwlglljpfbmx;
import com.yuejun.springboot.fgmjk.util.*;
import com.yuejun.springboot.nettyserver.PushMsgService;
import com.yuejun.springboot.wjjk.reportLossreportoverflow.ReportLossReportOverflowServiceImpl;
import io.netty.util.internal.StringUtil;
import okhttp3.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Service
public class ExtensionPlanServiceImpl102 {

    private static final Logger syslog = LoggerFactory.getLogger(ExtensionPlanServiceImpl102.class);

    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");

    SimpleDateFormat dateFormat103 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    @Autowired
    private PushMsgService pushmsgservice;

    /** 接长虚拟报工：按工号+部件图号分段锁，不同工号/部件可并行 */
    private static final ConcurrentHashMap<String, Object> EXTENSION_PLAN_XN_LOCKS = new ConcurrentHashMap<>();

    private static String buildExtensionPlanXnLockKey(ExtensionPlanInfo extensionPlanInfo) {
        if (extensionPlanInfo == null) {
            return "_";
        }
        String jobNumber = extensionPlanInfo.getMOMJOBNUMBER();
        String partDrawingNo = extensionPlanInfo.getMOMPARTSDRAWINGNUMBER();
        return (jobNumber == null ? "" : jobNumber) + "|" + (partDrawingNo == null ? "" : partDrawingNo);
    }


    /**
     * 接长计划任务查询
     * @param extensionPlanInfo
     * @return
     */
    public AjaxResult findExtensionPlanList(ExtensionPlanInfo extensionPlanInfo, Integer limitLength, Integer startPage) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            String loginPersonOrganizationIDAndFactoryId = LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId();
            extensionPlanInfo.setPRIVILEGE(loginPersonOrganizationIDAndFactoryId);

            Integer totality = 0;
            StringBuilder sql = ExtensionPlanSql.findExtensionPlanSql(extensionPlanInfo);

            StringBuilder sqlCount = ExtensionPlanSql.findExtensionPlanSqlCount(extensionPlanInfo);

            List<ExtensionPlanInfo> forList = JDBCUtils.getForList(conn, ExtensionPlanInfo.class, StringUtils.getPageSqlByOracle(sql.toString(), limitLength, startPage).toString());
            if (forList != null && forList.size() > 0) {
                for (ExtensionPlanInfo planInfo : forList) {
                    //管段号转拼法预览；
                    String momnos = planInfo.getMOMNOS();
//                    if(momnos.contains("(1+2+3+4+5+6+7+8+9)+(10+11)")){
//                        System.out.println("=======================================");
//                    }
                    String momspellingdetail = planInfo.getMOMSPELLINGDETAIL();
                    List pfxs = Arrays.asList(momspellingdetail.split("\\+"));
                    System.out.println("===========" + momnos);
                    if (momnos != null && !momnos.equals("") && momnos.contains("(")) {
                        //获取小括号里的字符串；
                        String[] strings = StringUtils.extractStrings(momnos);


                        for (String kh : strings) {
                            String ss1 = kh.split("\\+")[0];
                            String ss2 = kh.split("\\+")[kh.split("\\+").length - 1];
                            String momnos_temp = momnos.replaceAll("\\(", "").replaceAll("\\)", "").replaceAll("\\+", ",");
                            List<String> momnosList = Arrays.asList(momnos_temp.split(","));
                            //判断下标数；
                            int qs = momnosList.indexOf(ss1);
                            int js = momnosList.indexOf(ss2);
//                            int qs = Integer.parseInt(kh.split("\\+")[0]) - ss;
//                            int js = Integer.parseInt(kh.split("\\+")[kh.split("\\+").length - 1]) - ss;
                            String s1 = "(" + pfxs.get(qs);
                            String s2 = pfxs.get(js) + ")";
                            pfxs.set(qs, s1);
                            pfxs.set(js, s2);
                        }

                        String collect = pfxs.stream().collect(Collectors.joining("+")).toString();
                        //System.out.println(collect);
                        planInfo.setMOMSPELLINGDETAIL(collect);
                    }
                }
                BigDecimal totality111 = JDBCUtils.getValue(conn, sqlCount.toString());
                if(totality111 == null){
                    totality111 = new BigDecimal("0");
                }
                totality = totality111.intValue();
            }
            conn.commit();
            return AjaxResult.success("查询成功！", forList, totality);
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
     * @param extensionPlanInfo
     * @return
     */
    public AjaxResult findExtensionPlanDetailList(ExtensionPlanInfo extensionPlanInfo) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);


            List<Map<String, Object>> returnMap = new ArrayList<>();
            String momspellingdetail = extensionPlanInfo.getMOMSPELLINGDETAIL();
            String id = extensionPlanInfo.getID();
            if (StringUtils.isNull(momspellingdetail)) {
                throwException("拼法明细不能为空！", -1);
            }
            if (StringUtils.isNull(id)) {
                throwException("接长计划ID不能为空！", -1);
            }
            //根据接长计划ID，查询接长计划信息；
            StringBuilder jcPlan = ExtensionPlanSql.findExtensionPlanSql111(extensionPlanInfo);
            ExtensionPlanInfo instance = JDBCUtils.getInstance(conn, ExtensionPlanInfo.class, jcPlan.toString());
            String momjobnumber = instance.getMOMJOBNUMBER();
            String mompartsdrawingnumber = instance.getMOMCOMPONENTDRAWINGNO();

            //数据解析；(1000U+U1000U+U1000U)+(U1000U+U1000)+(U1000U+U1000)
            String[] pf_list = StringUtils.extractStrings(momspellingdetail);
            for (String s : pf_list) {
                Map<String, Object> map = new HashMap<>();
                map.put("completestatus", "未齐套");
                map.put("articlesinprocesstrait", s);
                map.put("momplanquantity", extensionPlanInfo.getMOMPLANQUANTITY());
                map.put("inventoryquantity", 0);
                //根据工号，部件号，在制品特征查询库存量;
                StringBuilder zzptz = ExtensionPlanSql.findZzpTzKc(momjobnumber, mompartsdrawingnumber, s);
                DgMomZzmKc instance1 = JDBCUtils.getInstance(conn, DgMomZzmKc.class, zzptz.toString());

                if (instance1 != null) {
                    BigDecimal momnumber = instance1.getMOMNUMBER();
                    if (momnumber != null) {
                        map.put("inventoryquantity", momnumber.doubleValue());
                        if (momnumber.doubleValue() >= extensionPlanInfo.getMOMPLANQUANTITY().doubleValue()) {
                            map.put("completestatus", "已齐套");
                        } else {
                            map.put("completestatus", "部分齐套");
                        }

                    }
                }


                returnMap.add(map);
                momspellingdetail = momspellingdetail.replace(s, "");
            }
            momspellingdetail = momspellingdetail.replace("(", "");
            momspellingdetail = momspellingdetail.replace(")", "");

            String[] split = momspellingdetail.split("\\+");
            for (String s : split) {
                if (!StringUtils.isNull(s) && !s.contains("+")) {
                    Map<String, Object> map = new HashMap<>();
                    map.put("completestatus", "未齐套");
                    map.put("articlesinprocesstrait", s);
                    map.put("momplanquantity", extensionPlanInfo.getMOMPLANQUANTITY());
                    map.put("inventoryquantity", 0);
                    //根据工号，部件号，在制品特征查询库存量;
                    StringBuilder zzptz = ExtensionPlanSql.findZzpTzKc(momjobnumber, mompartsdrawingnumber, s);
                    DgMomZzmKc instance1 = JDBCUtils.getInstance(conn, DgMomZzmKc.class, zzptz.toString());
                    if (instance1 != null) {
                        BigDecimal momnumber = instance1.getMOMNUMBER();
                        if (momnumber != null) {
                            map.put("inventoryquantity", momnumber.doubleValue());
                            if (momnumber.doubleValue() >= extensionPlanInfo.getMOMPLANQUANTITY().doubleValue()) {
                                map.put("completestatus", "已齐套");
                            } else {
                                map.put("completestatus", "部分齐套");
                            }
                        }
                    }
                    returnMap.add(map);
                }
            }


            if (returnMap != null && returnMap.size() > 0) {
                returnMap = returnMap.stream().distinct().collect(Collectors.toList());
            }

            conn.commit();
            return AjaxResult.success("查询成功！", returnMap);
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
     * 抛出错误
     * @param argErrMessage 异常信息
     */
    private static void throwException111(String argErrMessage, int errorCode) throws BaseException {
        BaseRuntimeException baseEx = new BaseRuntimeException();
        baseEx.setAlterErrMessage(argErrMessage);
        baseEx.setErrorCode(errorCode);
        // 抛出异常
        throw baseEx;
    }


    /**
     * 根据拼法ID,查询拼法明细；
     */
    public AjaxResult findPfMxListByID(ExtensionPlanInfo extensionPlanInfo) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<DgMomPtLxwlglljpfbmx> forList_temp = new ArrayList<>();
            Map<Integer, String> map = new HashMap<>();
            map.put(0, "#f5f3da");
            map.put(1, "#b6df98");
            map.put(2, "#eed5ca");
            map.put(3, "#d4e09b");
            map.put(4, "#a44a3f");
            map.put(5, "#e9c46a");
            map.put(6, "#faa9abc9");
            map.put(7, "#c8c7c5");
            map.put(8, "#bad2d0");
            map.put(9, "#74b9c9");
            map.put(10, "#d79091");
            map.put(11, "#2a9d8f");
            map.put(12, "#e9c46a");
            map.put(13, "#f4a261");
            map.put(14, "#e76f51");
            map.put(15, "#f1ccb8");
            map.put(16, "#f2debd");
            map.put(17, "#ef5767");
            map.put(18, "#f1707d");
            map.put(19, "#c8c7c5");
            map.put(20, "#d79091");
            //拼法ID
            String momspellingid = extensionPlanInfo.getMOMSPELLINGID();
            StringBuilder sql = ExtensionPlanSql.findPfMxListByID(momspellingid, "asc", "");
            List<DgMomPtLxwlglljpfbmx> forList = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfbmx.class, sql.toString());
            if (forList != null && forList.size() > 0) {
                String collect = extensionPlanInfo.getMOMNOS();
                String[] pf_list = StringUtils.extractStrings(collect);
                int jsq_temp = 0;
                for (String s : pf_list) {
                    String[] split1 = s.split("\\+");
                    for (String s1 : split1) {
                        forList.get(Integer.parseInt(s1) - 1).setIDENTIFICATIONCOLOR(map.get(jsq_temp));
                    }
                    jsq_temp++;
                    collect = collect.replace(s, "");
                }
                collect = collect.replace("(", "");
                collect = collect.replace(")", "");
                String[] split1 = collect.split("\\+");
                for (String s : split1) {
                    if (!StringUtils.isNull(s) && !s.contains("+")) {
                        forList.get(Integer.parseInt(s) - 1).setIDENTIFICATIONCOLOR(map.get(Integer.parseInt(s) + pf_list.length));
                    }
                }
            }
            if (forList != null && forList.size() > 0) {

                //共用段的管段组；
                String momserialnumbers = extensionPlanInfo.getMOMSERIALNUMBERS();
                if (StringUtils.isEmpty(momserialnumbers)) {
                    momserialnumbers = "";
                }
                for (DgMomPtLxwlglljpfbmx dgMomPtLxwlglljpfbmx : forList) {
                    if (momserialnumbers.contains(dgMomPtLxwlglljpfbmx.getMOMSERIALNUMBER())) {
                        //共用段
                    } else {
                        if (!StringUtils.isEmpty(dgMomPtLxwlglljpfbmx.getIDENTIFICATIONCOLOR())) {
                            dgMomPtLxwlglljpfbmx.setIDENTIFICATIONCOLOR("#f5f4f4");
                        }
                    }
                }

                for (DgMomPtLxwlglljpfbmx dgMomPtLxwlglljpfbmx : forList) {
                    if (!StringUtils.isEmpty(dgMomPtLxwlglljpfbmx.getIDENTIFICATIONCOLOR())) {
                        forList_temp.add(dgMomPtLxwlglljpfbmx);
                    }
                }
            }
            //排序;
            if (extensionPlanInfo.getHJFS().equals("desc")) {
                //倒序
                Collections.reverse(forList_temp);
            }


            //查询料单数据表，获取焊材的信息；
            StringBuilder ldsj_sql = ExtensionPlanSql.findLdsjInfo(extensionPlanInfo);
            List<ExtensionPlanInfo> forList1 = JDBCUtils.getForList(conn, ExtensionPlanInfo.class, ldsj_sql.toString());
            if(forList1 != null && forList1.size() > 0){
                //有焊材信息；
                for (DgMomPtLxwlglljpfbmx dgMomPtLxwlglljpfbmx : forList_temp) {
                    String momserialnumber = dgMomPtLxwlglljpfbmx.getMOMSERIALNUMBER();
                    for (ExtensionPlanInfo planInfo : forList1) {
                        if(momserialnumber.equals(planInfo.getMOMNO())){
                            dgMomPtLxwlglljpfbmx.setMOMWELDINGWIREGRADE(planInfo.getMOMWELDINGWIREGRADE());
                            dgMomPtLxwlglljpfbmx.setMOMWELDINGWIRESPECS(planInfo.getMOMWELDINGWIRESPECS());
                        }
                    }
                }
            }

            conn.commit();
            return AjaxResult.success("查询成功！", forList_temp);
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
     * 接长计划报工;
     */
    public AjaxResult extensionPlanReportWork(ExtensionPlanInfo extensionPlanInfo) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            String productionstatus = "";
            //每次只能报工一个;
            //接长计划报工参数校验
            checkExtensionPlanReportWork(extensionPlanInfo);

            //查询接长计划的完工量;
            StringBuilder jcjhwgl = ExtensionPlanSql.findExtensionPlanWglSql(extensionPlanInfo);
            ExtensionPlanInfo instance3 = JDBCUtils.getInstance(conn, ExtensionPlanInfo.class, jcjhwgl.toString());
            if(instance3==null || instance3.getID()==null){
                throwException("查询不到接长计划订单！", -1);
            }
            BigDecimal momcompletequantity = instance3.getMOMCOMPLETEQUANTITY();
            if (momcompletequantity == null) {
                momcompletequantity = new BigDecimal("0");
            }
            int i = momcompletequantity.intValue() + 1;
            int i1 = extensionPlanInfo.getMOMPLANQUANTITY().intValue();
            if (i > i1) {
                throwException("接长计划订单已完成,不能重复报工！", -1);
            }
            if (i == i1) {
                //完工
                productionstatus = "2";
            } else {
                //生产中；
                productionstatus = "1";
            }
            //更新接长计划表的数量和状态
            StringBuilder sql_update_order333 = ExtensionPlanSql.updateExtensionPlanScheduleYWG();
            int update333 = JDBCUtils.update(conn, sql_update_order333.toString(), productionstatus, i, extensionPlanInfo.getID());
            if (update333 == 0) {
                throwException("更新接长计划订单失败！", -1);
            }
            //==============================================生产订单表====================================================
              //查询生产订单表的信息;
//            String momproductionorderid = extensionPlanInfo.getMOMPRODUCTIONORDERID();
//            StringBuilder findExtensionPlanInfoSQL = ExtensionPlanSql.findMomProductionOrderInfo(momproductionorderid);
//            ExtensionPlanInfo instance = JDBCUtils.getInstance(conn, ExtensionPlanInfo.class, findExtensionPlanInfoSQL.toString());
//            if (instance == null) {
//                throwException("查不到生产订单表的信息！", -1);
//            }
//            //计划数量
//            Integer momplanquantity11 = instance.getMOMPLANQUANTITY().intValue();
//            //累计已完成数量
//            Integer momcompletequantity11 = instance.getMOMCOMPLETEQUANTITY().intValue() + 1;
//            String orderstatus11 = "1";
//            if(momplanquantity11 == momcompletequantity11){
//                //代表：生产订单完工
//                //更新生产订单表的数量和状态
//                orderstatus11 = "2";
//            }
//            StringBuilder sql_update_order222 = AssemblyPlanSql.updateMomComponentOrderScheduleWWG();
//            int update222 = JDBCUtils.update(conn, sql_update_order222.toString(), orderstatus11, momcompletequantity11, extensionPlanInfo.getMOMPRODUCTIONORDERID());
//            if(update222==0){
//                throwException("更新生成订单失败！", -1);
//            }
            //==============================================生产订单分批表================================================
              //一个生产订单对应一个个生产订单分批;
              //查询生产订单表的信息;
//            StringBuilder findMomProductionBatchOrderInfo = ExtensionPlanSql.findMomProductionBatchOrderInfo(momproductionorderid);
//            ExtensionPlanInfo batchOrder = JDBCUtils.getInstance(conn, ExtensionPlanInfo.class, findMomProductionBatchOrderInfo.toString());
//            if (batchOrder == null) {
//                throwException("查不到生产订单分批表的信息！", -1);
//            }

            //查询物料信息;
            StringBuilder wl = ExtensionPlanSql.findWlInfo111(extensionPlanInfo);
            ExtensionPlanInfo instance2 = JDBCUtils.getInstance(conn, ExtensionPlanInfo.class, wl.toString());


//            if(instance2==null || instance2.getID()==null){
//                throwException("零件订单中的物料信息找不到！", -1);
//            }

//            //计划数量
//            Integer momplanquantity22 = batchOrder.getMOMPLANQUANTITY().intValue();
//            //累计已完成数量
//            Integer momcompletequantity22 = batchOrder.getMOMCOMPLETEQUANTITY().intValue() + 1;
//
//            String orderstatus22 = "1";
//            if(momplanquantity22 == momcompletequantity22){
//                //代表：生产订单分批完工
//                orderstatus22 = "2";
//            }
//            //更新生产订单分批表的数量和状态
//            StringBuilder sql_update_order2222 = AssemblyPlanSql.updateMomComponentOrderBgScheduleYWG();
//            int update2222 = JDBCUtils.update(conn, sql_update_order2222.toString(), orderstatus22, momcompletequantity22, batchOrder.getID());
//            if(update2222==0){
//                throwException("更新生成订单分批失败！", -1);
//            }
            //=================================================派工单明细更新=========================================================
            String momdispatchingdetailorderid = extensionPlanInfo.getMOMDISPATCHINGDETAILORDERID();
            //查询派工单明细信息；
            StringBuilder sql_mxx = AssemblyPlanSql.queryDispatchOrderMX(momdispatchingdetailorderid);
            DispatchOrderSettleAccount instancemx = JDBCUtils.getInstance(conn, DispatchOrderSettleAccount.class, sql_mxx.toString());
            if (instancemx == null || instancemx.getID() == null) {
                throwException("派工单明细找不到!", -1);
            }
            //记录派工单的报工人及报工时间;
            toRecordsDispatchOrderReportWorkPersonnelandTime(instancemx.getDISPATCHORDERID(), LoginPersonInfo.getLoginPersonInfo(), conn);
            int jhs = instancemx.getDISPATCHNUMBER().intValue();
            int wgs = 0;
            if (instancemx.getREPORTQTY() != null) {
                wgs = instancemx.getREPORTQTY().intValue() + 1;
            } else {
                wgs = 1;
            }
            String productionstatus111 = "0";
            if (jhs == wgs) {
                //完工；
                productionstatus111 = "2";
            } else {
                //生产中；
                productionstatus111 = "1";
            }
            //更新班计划的报工数量和生产状态;
            StringBuilder sql_update = AssemblyPlanSql.updateDispatchOrderBgSchedule();
            int update11 = JDBCUtils.update(conn, sql_update.toString(), productionstatus111, Double.parseDouble(wgs + ""), momdispatchingdetailorderid);
            if (update11 == 0) {
                throwException("更新派工单明细失败！", -1);
            }
            //=================================================派工单更新=========================================================
            if (extensionPlanInfo.getMOMISFULLTURN().equals("1")) {
                //整圈排产，需要更新派工单；
                //查询派工单ID
                StringBuilder disSql = AssemblyPlanSql.findDispatchOrderInfoByID(instancemx.getDISPATCHORDERID());
                DispatchOrderSettleAccount instance = JDBCUtils.getInstance(conn, DispatchOrderSettleAccount.class, disSql.toString());
                if(instance == null || instance.getID() == null){
                    throwException("派工单信息查询失败！！！", -1);
                }
                int jhs111 = instance.getQTY().intValue();
                int wgs111 = 0;
                if (instance.getFINISHEDNUM() != null) {
                    wgs111 = instance.getFINISHEDNUM().intValue() + 1;
                } else {
                    wgs111 = 1;
                }
                String productionstatus222 = "0";
                if (jhs111 == wgs111) {
                    //完工；
                    productionstatus222 = "2";
                } else {
                    //生产中；
                    productionstatus222 = "1";
                }
                //更新派工单的报工数量和生产状态
                StringBuilder sql_update_dis = AssemblyPlanSql.updateDispatchOrderBgSchedule1();
                int update22 = JDBCUtils.update(conn, sql_update_dis.toString(), productionstatus222, Double.parseDouble(wgs111 + ""), instancemx.getDISPATCHORDERID());
                if (update22 == 0) {
                    throwException("更新派工单失败！", -1);
                }
            }
            //============================================================================
            //插入到报工记录表中;
            //封装报工记录信息
            DgMomBgRecords dgMomBgRecords1 = new DgMomBgRecords();
            dgMomBgRecords1.setID(UUID.randomUUID().toString());
            dgMomBgRecords1.setMOMPEPORTINGWORKER(LoginPersonInfo.getLoginPersonInfo());
            dgMomBgRecords1.setMOMENDTIME(new java.sql.Date(new Date().getTime()));
            dgMomBgRecords1.setMOMPARTID(extensionPlanInfo.getMOMPARTID());//部件id
            dgMomBgRecords1.setMOMCOMPLETEDQUANTNO("1");                   //完工数量
            dgMomBgRecords1.setMOMCLASSESID(extensionPlanInfo.getMOMCLASSESID());  //班次表id
            dgMomBgRecords1.setMOMCOMPONENTORDERID(extensionPlanInfo.getMOMPRODUCTIONORDERID());
            dgMomBgRecords1.setMOMHEADERCODE(extensionPlanInfo.getMOMHEADERCODE());
            dgMomBgRecords1.setMOMTAILCODE(extensionPlanInfo.getMOMTAILCODE());
            dgMomBgRecords1.setMOMWELDINGDIRECTION(extensionPlanInfo.getMOMWELDINGDIRECTION());
            dgMomBgRecords1.setMOMEXTENSIONPLANID(extensionPlanInfo.getID());
            dgMomBgRecords1.setMOMPARTORDER(extensionPlanInfo.getMOMBATCHPRODUCTIONORDERID());                                              //零件订单分批id
            dgMomBgRecords1.setMOMDISPATCHORDER(instancemx.getDISPATCHORDERID());                             //派工单ID
            dgMomBgRecords1.setMOMDISPATCHORDERDETAIL(extensionPlanInfo.getMOMDISPATCHINGDETAILORDERID());    //派工单明细ID
            dgMomBgRecords1.setMOMPEPORTINGWORKERCODE(LoginPersonInfo.getLoginPersonCode());
            String zzpId = UUID.randomUUID().toString();
            dgMomBgRecords1.setMOMBY11(zzpId);
            //插入操作;
            StringBuilder sql = ExtensionPlanSql.insertDgMomBgRecordsSql(dgMomBgRecords1);
            int updateBG = JDBCUtils.update(conn, sql.toString(),
                    dgMomBgRecords1.getID(), dgMomBgRecords1.getMOMPEPORTINGWORKER(), dgMomBgRecords1.getMOMENDTIME(),
                    dgMomBgRecords1.getMOMPARTID(), dgMomBgRecords1.getMOMCOMPLETEDQUANTNO(),
                    dgMomBgRecords1.getMOMCOMPONENTORDERID(), dgMomBgRecords1.getMOMHEADERCODE(),
                    dgMomBgRecords1.getMOMTAILCODE(), dgMomBgRecords1.getMOMWELDINGDIRECTION(), dgMomBgRecords1.getMOMEXTENSIONPLANID(),
                    dgMomBgRecords1.getMOMPARTORDER(), dgMomBgRecords1.getMOMDISPATCHORDER(), dgMomBgRecords1.getMOMDISPATCHORDERDETAIL(),
                    dgMomBgRecords1.getMOMPEPORTINGWORKERCODE(),dgMomBgRecords1.getMOMBY11());
            if (updateBG == 0) {
                throwException("新增报工记录SQL异常!", -1);
            }
            List<DgMomPtLxwlglljpfbmx> forList = new ArrayList<>();
            //==========================================================================================================




            //获取焊缝任务信息;
            String momspellingid = extensionPlanInfo.getMOMSPELLINGID();
            String momnos = extensionPlanInfo.getMOMNOS();
            if (momnos.contains("(")) {
                //当前是整圈排产，要考虑共用段已焊接好的情况；焊缝任务无需再次触发；
                //获取小括号里的值；
                String[] strings1 = StringUtils.extractStrings(momnos);
                List<String> pphList = new ArrayList<>();
                for (String s : strings1) {
                    String[] split = s.split("\\+");
                    for (int j = 0; j < split.length; j++) {
                        String qs = split[j];
                        String jw = split[j + 1];
                        pphList.add(qs + "," + jw);
                        if (j == (split.length - 2)) {
                            break;
                        }
                    }
                }
                //----------------------------------------------
                List<String> pphAllList = new ArrayList<>();
                //汇总所有焊接关系；
                momnos = momnos.replaceAll("\\(", "");
                momnos = momnos.replaceAll("\\)", "");





                StringBuilder pfMxSql = ExtensionPlanSql.findPfMxListByID(momspellingid, "asc", momnos.replaceAll("\\+", ","));
                forList = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfbmx.class, pfMxSql.toString());
                if (forList == null || forList.size() == 0) {
                    throwException("拼法明细查询异常！！！", -1);
                }

                String[] split22 = momnos.split("\\+");
                for (int j = 0; j < split22.length; j++) {
                    String qs = split22[j];
                    String jw = split22[j + 1];
                    pphAllList.add(qs + "," + jw);
                    if (j == (split22.length - 2)) {
                        break;
                    }
                }
                pphAllList.removeAll(pphList);
                //查询拼法明细数据;
                for (String pfmxbh : pphAllList) {
                    //触发探伤任务和占用焊缝任务
                    toGenerateWeldTask(momspellingid, pfmxbh, conn, extensionPlanInfo, zzpId,null);
                }
            } else {
                List<String> gdhList = Arrays.asList(momnos.split("\\+"));
                String gyd_numbers = gdhList.stream().collect(Collectors.joining(","));

                StringBuilder pfMxSql = ExtensionPlanSql.findPfMxListByID(momspellingid, "asc", gyd_numbers);
                forList = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfbmx.class, pfMxSql.toString());
                if (forList == null || forList.size() == 0) {
                    throwException("拼法明细查询异常！！！", -1);
                }
                toGenerateWeldTask(momspellingid, gyd_numbers, conn, extensionPlanInfo, zzpId,null);
            }

            //System.out.println(hfIdList);
            //往在制品库存表中插入数据；
            DgMomZzmKc dgMomZzmKc = new DgMomZzmKc();
            dgMomZzmKc.setID(zzpId);
            //部件图号
            dgMomZzmKc.setMOMCOMPONENTDRAWINGNO(extensionPlanInfo.getMOMPARTSDRAWINGNUMBER());
            //创建人
            dgMomZzmKc.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
            //创建时间
            dgMomZzmKc.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
            dgMomZzmKc.setVERSION(new java.sql.Date(new Date().getTime()));
            dgMomZzmKc.setMOMDATASTATE("0");
            //接长形式
            dgMomZzmKc.setMOMEXTENSIONFORM(extensionPlanInfo.getMOMSPELLINGDETAIL());
            //工号
            dgMomZzmKc.setMOMJOBNUMBER(extensionPlanInfo.getMOMJOBNUMBER());
            int momlength = 0;
            List<BigDecimal> collect = forList.stream().map(DgMomPtLxwlglljpfbmx::getMOMLENGTH).collect(Collectors.toList());
            for (BigDecimal bigDecimal : collect) {
                momlength += bigDecimal.intValue();
            }
            //总长度
            dgMomZzmKc.setMOMLENGTH(new BigDecimal(momlength));
            //零件图号
            dgMomZzmKc.setMOMPARTDRAWINGNUMBER(extensionPlanInfo.getMOMCOMPONENTDRAWINGNO());
            //关联工序(派工单明细ID)
            dgMomZzmKc.setMOMRELATEDPROCESSES(extensionPlanInfo.getMOMRELATEDPROCESSES());
            //头码
            dgMomZzmKc.setMOMTUBECOILTAILCODE(extensionPlanInfo.getMOMTAILCODE());
            //未码
            dgMomZzmKc.setMOMTUBECOILTOPCODE(extensionPlanInfo.getMOMHEADERCODE());
            //物料类型-0: 原材料,1: 在制品,
            dgMomZzmKc.setMOMMATERIALTYPE("1");
            //数量
            dgMomZzmKc.setMOMNUMBER(new BigDecimal("1"));
            //接长计划ID
            dgMomZzmKc.setMOMBY1(extensionPlanInfo.getID());
            //报工人(关联GspUser : 用户 的ID)
            dgMomZzmKc.setMOMREPORTINGWORKERS(LoginPersonInfo.getLoginPersonInfo());
            //零件名称
            dgMomZzmKc.setCOMPONENTDRAWINGNAME(null);

            //dgMomZzmKc
            //物料形式-0: 机焊后管圈,1: 弯管后管圈,2: 装配管屏,3: 热处理管屏,4: 水压管屏,5: 油包管屏,6: 备料管段,
            //dgMomZzmKc.setMOMMATERIALFORM("0");
            //物料状态-0: 未使用,1: 使用中,2: 已使用,
            dgMomZzmKc.setMOMMATERIALSTATE("0");

            dgMomZzmKc.setMOMBATCHPRODUCTIONORDERID(extensionPlanInfo.getMOMBATCHPRODUCTIONORDERID());

            if(instance2 != null && instance2.getID() != null){
                dgMomZzmKc.setMOMMATERIALID(instance2.getID());
            }


            //切法ID;
            dgMomZzmKc.setMOMSPELLINGID(extensionPlanInfo.getMOMSPELLINGID());

            //管段号;
            dgMomZzmKc.setMOMNOS(extensionPlanInfo.getMOMNOS().replaceAll("\\(", "").replaceAll("\\)", ""));

            String momisfullturn = extensionPlanInfo.getMOMISFULLTURN();

            List<ExtensionPlanInfo> extensionPlanInfoList = extensionPlanInfo.getExtensionPlanInfoList();

            if (momisfullturn.equals("0")) {
                //公用段(非整圈)
                //判断是否需要上料
                if(extensionPlanInfoList != null && extensionPlanInfoList.size() > 0){
                    //需要上料
                    dgMomZzmKc.setMOMMATERIALFORM("7");
                    //需要上料
                    for (ExtensionPlanInfo planInfo : extensionPlanInfoList) {
                        if(planInfo.getMOMMATERIALFORM().equals("8")){
                            dgMomZzmKc.setMOMMATERIALFORM("8"); //非整圈,弯管后管圈
                            break;
                        }
                    }


                }else{
                    //不需要上料
                    dgMomZzmKc.setMOMMATERIALFORM("7");  //非整圈,机焊后管圈
                }

            }
            if (momisfullturn.equals("1")) {
                //非公用段(整圈)
                //判断是否需要上料
                if(extensionPlanInfoList != null && extensionPlanInfoList.size() > 0){
                    dgMomZzmKc.setMOMMATERIALFORM("0");
                   //需要上料
                    for (ExtensionPlanInfo planInfo : extensionPlanInfoList) {
                        if(planInfo.getMOMMATERIALFORM().equals("8")){
                            dgMomZzmKc.setMOMMATERIALFORM("1"); //整圈,弯管后管圈
                            break;
                        }
                    }
                }else{
                   //不需要上料
                    dgMomZzmKc.setMOMMATERIALFORM("0");  //整圈,机焊后管圈
                }



            }





            String gz_all_code = dgMomZzmKc.getMOMTUBECOILTOPCODE() + "," + dgMomZzmKc.getMOMTUBECOILTAILCODE();
            //精准扣除
            for (ExtensionPlanInfo planInfo : extensionPlanInfoList) {
                gz_all_code = gz_all_code + "," + planInfo.getMOMBY3();
            }
            List<String> split1 = Arrays.asList(gz_all_code.split(","));
            gz_all_code = split1.stream().distinct().collect(Collectors.joining(","));

            dgMomZzmKc.setMOMBY3(gz_all_code);

            dgMomZzmKc.setMOMBY2(extensionPlanInfo.getMOMBY2());

            if(extensionPlanInfo.getMOMWELDINGDIRECTION().equals("正焊")){
                dgMomZzmKc.setMOMBY11("0");
            }
            if(extensionPlanInfo.getMOMWELDINGDIRECTION().equals("反焊")){
                dgMomZzmKc.setMOMBY11("1");
            }


            //工号 、部件图号、零件图号、连续段号、拼法ID
            //条码不能重复(头码不能重复，未码不能重复，头尾码颠倒也不允许)
            StringBuilder tmchecksql666 = AssemblyPlanSql.findBarcodeCF2(dgMomZzmKc.getMOMTUBECOILTOPCODE(),dgMomZzmKc.getMOMTUBECOILTAILCODE(),dgMomZzmKc);
            List<DgMomZzmKc> forList666 = JDBCUtils.getForList(conn, DgMomZzmKc.class, tmchecksql666.toString());
            if(forList666 != null && forList666.size() > 0){
                throwException("报工失败，条码重复!!!", -1);
            }
            //在制品库存；
            StringBuilder insertZzpKcsql = ExtensionPlanSql.insertZzpKcsql111(dgMomZzmKc);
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
                    dgMomZzmKc.getMOMNUMBER(), dgMomZzmKc.getMOMBY1(), dgMomZzmKc.getMOMREPORTINGWORKERS(),
                    dgMomZzmKc.getCOMPONENTDRAWINGNAME(),
                    dgMomZzmKc.getMOMMATERIALFORM(),
                    dgMomZzmKc.getMOMMATERIALSTATE(),
                    dgMomZzmKc.getMOMBATCHPRODUCTIONORDERID(), dgMomZzmKc.getMOMMATERIALID(),
                    dgMomZzmKc.getMOMSPELLINGID(), dgMomZzmKc.getMOMNOS(), dgMomZzmKc.getMOMBY3(),
                    dgMomZzmKc.getMOMBY2(),dgMomZzmKc.getMOMBY11());

            if (update1 == 0) {
                throwException("在制品库存保存失败;！！！", -1);
            }
            //---------------------------------------原料库存扣减---------------------------------------------
            List<Map<String, Object>> returnMap = new ArrayList<>();
            //根据接长计划ID，查询接长计划信息；
            StringBuilder jcPlan = ExtensionPlanSql.findExtensionPlanSql111(extensionPlanInfo);
            ExtensionPlanInfo instance111 = JDBCUtils.getInstance(conn, ExtensionPlanInfo.class, jcPlan.toString());
            String momjobnumber = instance111.getMOMJOBNUMBER();
            String mompartsdrawingnumber = instance111.getMOMPARTSDRAWINGNUMBER();
            //接长计划中的拼法形式
            String momspellingdetail = extensionPlanInfo.getMOMSPELLINGDETAIL();
            //数据解析；(1000U+U1000U+U1000U)+(U1000U+U1000)+(U1000U+U1000)
            String[] pf_list = StringUtils.extractStrings(momspellingdetail);
            for (String s : pf_list) {
                Map<String, Object> map = new HashMap<>();
                map.put("completestatus", "齐套");
                map.put("articlesinprocesstrait", s);
                map.put("momplanquantity", extensionPlanInfo.getMOMPLANQUANTITY());
                map.put("inventoryquantity", 0);
                returnMap.add(map);
                momspellingdetail = momspellingdetail.replace(s, "");
            }
            momspellingdetail = momspellingdetail.replace("(", "");
            momspellingdetail = momspellingdetail.replace(")", "");
            String[] split = momspellingdetail.split("\\+");
            for (String s : split) {
                if (!StringUtils.isNull(s) && !s.contains("+")) {
                    Map<String, Object> map = new HashMap<>();
                    map.put("completestatus", "齐套");
                    map.put("articlesinprocesstrait", s);
                    map.put("momplanquantity", extensionPlanInfo.getMOMPLANQUANTITY());
                    map.put("inventoryquantity", 0);
                    returnMap.add(map);
                }
            }
            if (returnMap != null && returnMap.size() > 0) {
                returnMap = returnMap.stream().distinct().collect(Collectors.toList());
            }
            //库存扣减;
            for (Map<String, Object> map : returnMap) {
                String articlesinprocesstrait = map.get("articlesinprocesstrait") + "";
                String articlesinprocesstrait111 = "(" + map.get("articlesinprocesstrait") + ")";
                //判断是否需要精准匹配
                if (extensionPlanInfo.getMOMSPELLINGDETAIL().contains(articlesinprocesstrait111)) {
                    //连续管段可能需要精准匹配；
                    if (extensionPlanInfoList == null || extensionPlanInfoList.size() == 0) {
                        //这个连续管段未上料不做精准扣除库存；
                        //查询在制品库存，库存扣减；
                        StringBuilder zzptz = ExtensionPlanSql.findZzpTzKc111(momjobnumber, mompartsdrawingnumber, articlesinprocesstrait);
                        DgMomZzmKc instance1 = JDBCUtils.getInstance(conn, DgMomZzmKc.class, zzptz.toString());
                        if (instance1 == null || instance1.getMOMNUMBER() == null) {
                            //throwException("在制品特征:"+articlesinprocesstrait+":在制品库中没有库存！！！", -1);
                        } else {
                            BigDecimal momnumber = instance1.getMOMNUMBER();
                            Double subtract = MathUtil.subtract(momnumber, 1);
                            //物料状态-0: 未使用,1: 使用中,2: 已使用,
                            String mommaterialstate = "";
                            if (subtract.intValue() > 0) {
                                mommaterialstate = "1";
                            }
                            if (subtract.intValue() == 0) {
                                mommaterialstate = "2";
                            }
                            StringBuilder kcUpdate = ExtensionPlanSql.kcUpdateSql();
                            int update3 = JDBCUtils.update(conn, kcUpdate.toString(), subtract, mommaterialstate, instance1.getID());
                            if (update3 == 0) {
                                throwException("在制品特征:" + articlesinprocesstrait + ":在制品库存扣减失败！！！", -1);
                            }
                        }
                    }

                } else {
                    //查询在制品库存，库存扣减；
                    StringBuilder zzptz = ExtensionPlanSql.findZzpTzKc111(momjobnumber, mompartsdrawingnumber, articlesinprocesstrait);
                    DgMomZzmKc instance1 = JDBCUtils.getInstance(conn, DgMomZzmKc.class, zzptz.toString());
                    if (instance1 == null || instance1.getMOMNUMBER() == null) {
                        //throwException("在制品特征:"+articlesinprocesstrait+":在制品库中没有库存！！！", -1);
                    } else {
                        BigDecimal momnumber = instance1.getMOMNUMBER();
                        Double subtract = MathUtil.subtract(momnumber, 1);
                        StringBuilder kcUpdate = ExtensionPlanSql.kcUpdateSql();
                        //物料状态-0: 未使用,1: 使用中,2: 已使用,
                        String mommaterialstate = "";
                        if (subtract.intValue() > 0) {
                            mommaterialstate = "1";
                        }
                        if (subtract.intValue() == 0) {
                            mommaterialstate = "2";
                        }
                        int update3 = JDBCUtils.update(conn, kcUpdate.toString(), subtract, mommaterialstate, instance1.getID());
                        if (update3 == 0) {
                            throwException("在制品特征:" + articlesinprocesstrait + ":在制品库存扣减失败！！！", -1);
                        }
                    }
                }
            }
            //精准扣除
            for (ExtensionPlanInfo planInfo : extensionPlanInfoList) {
                //查询库存；
                StringBuilder sql1111 = ExtensionPlanSql.finXbkkc(planInfo.getID());
                DgMomZzmKc instance1 = JDBCUtils.getInstance(conn, DgMomZzmKc.class, sql1111.toString());
                if (instance1 == null || instance1.getID() == null) {
                    throwException("用于上料的在制品库库存查询失败！！！", -1);
                }
                //需要精准扣除库存;
                BigDecimal momnumber = instance1.getMOMNUMBER();
                Double subtract = MathUtil.subtract(momnumber, 1);
                StringBuilder kcUpdate = ExtensionPlanSql.kcUpdateSql();

                //物料状态-0: 未使用,1: 使用中,2: 已使用,
                String mommaterialstate = "";
                if (subtract.intValue() > 0) {
                    mommaterialstate = "1";
                }
                if (subtract.intValue() == 0) {
                    mommaterialstate = "2";
                }


                int update3 = JDBCUtils.update(conn, kcUpdate.toString(), subtract, mommaterialstate, planInfo.getID());
                if (update3 == 0) {
                    throwException("在制品特征:" + planInfo.getMOMSPELLINGDETAIL() + ":在制品库存扣减失败！！！", -1);
                }


                //更新焊缝明细表绑定的最近在制品ID；
                StringBuilder hfmxbsql = ExtensionPlanSql.updateHfmxbsql(instance1.getID(), zzpId);
                int update44 = JDBCUtils.update(conn, hfmxbsql.toString());
                if (update44 == 0) {
                    throwException("更新焊缝明细表绑定的最新在制品ID", -1);
                }
                //extensionPlanInfoList.remove(planInfo);
                //根据在制品库存ID,查询焊缝任务表,获取该在制品产出的焊缝任务
                StringBuilder hfTaskListSql = ExtensionPlanSql.updateHfTaskList(instance1.getID(), zzpId);
                int update4 = JDBCUtils.update(conn, hfTaskListSql.toString());
                if (update4 == 0) {
                    throwException("焊缝信息绑定的在制品变更失败", -1);
                }
            }
            //throwException("=======================自己手动抛出的异常===================================", -1);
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
     * 接长计划虚拟报工; momjobnumber  mompartsdrawingnumber
     */
    public AjaxResult extensionPlanReportWorkXn(ExtensionPlanInfo extensionPlanInfo) {
        String lockKey = buildExtensionPlanXnLockKey(extensionPlanInfo);
        Object lock = EXTENSION_PLAN_XN_LOCKS.computeIfAbsent(lockKey, k -> new Object());
        synchronized (lock) {
            try {
                return doExtensionPlanReportWorkXn(extensionPlanInfo);
            } finally {
                EXTENSION_PLAN_XN_LOCKS.remove(lockKey, lock);
            }
        }
    }

    private AjaxResult doExtensionPlanReportWorkXn(ExtensionPlanInfo extensionPlanInfo) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //根据工号和部件号，查询拼法表，循环拼法id，每个拼法有根数，再循环根数，单根报工 extensionPlanInfo这里有工号和部件号
            String jobNumber = extensionPlanInfo.getMOMJOBNUMBER();
            String partDrawingNo = extensionPlanInfo.getMOMPARTSDRAWINGNUMBER();
            StringBuilder pfMainSql = ExtensionPlanSql.findPfMainByJobAndPart(jobNumber, partDrawingNo);
            List<ExtensionPlanInfo> pfMainList = JDBCUtils.getForList(conn, ExtensionPlanInfo.class, pfMainSql.toString());
            if (pfMainList == null || pfMainList.isEmpty()) {
                throwException("未找到对应工号和部件号的拼法数据！", -1);
            }
            for (ExtensionPlanInfo pfMain : pfMainList) {
                // 每个拼法的总根数（为空按 0 处理）
                int totalRoots = pfMain.getMOMROOTNUMBER() == null ? 0 : pfMain.getMOMROOTNUMBER().intValue();
                // 已占用根数（为空按 0 处理）
                int usedRoots = pfMain.getMOMROOTNUMBERZY() == null ? 0 : pfMain.getMOMROOTNUMBERZY().intValue();
                int remainRoots = totalRoots - usedRoots;
                if (remainRoots <= 0) {
                    continue;
                }
                try {
                // 按根数循环：每次循环执行一次“单根报工”逻辑（下面 976–1158 的代码体）
                for (int rootIndex = usedRoots; rootIndex < totalRoots; rootIndex++) {
                    //=============== 单根报工开始（原 976–1158 逻辑将继续生效） ===============
                    //查询拼法信息；
                    String momspellingid = pfMain.getID();
                    String mompljlbid = pfMain.getMOMPLJLBID();
                    extensionPlanInfo.setMOMSPELLINGID(momspellingid);
                    extensionPlanInfo.setMOMPLJLBID(mompljlbid);

                    StringBuilder pfInfoSql = ExtensionPlanSql.findPfInfoByID(momspellingid);
                    List<ExtensionPlanInfo> pfInfoList = JDBCUtils.getForList(conn, ExtensionPlanInfo.class, pfInfoSql.toString());
                    if (pfInfoList == null || pfInfoList.size() == 0) {
                        throwException("拼法信息查询异常！！！", -1);
                    }
                    String momnos = pfInfoList.stream()
                            .map(ExtensionPlanInfo::getMOMSERIALNUMBER)
                            .filter(StringUtils::isNotEmpty)
                            .collect(Collectors.joining("+"));
                    if (StringUtils.isEmpty(momnos)) {
                        throwException("拼法信息序号为空！！！", -1);
                    }
                    //获取焊缝任务信息;
                    //这里的逻辑要调整了，所有接长任务视为整圈排产；
                    List<DgMomPtLxwlglljpfbmx> forList = null;
                    String zzpId = UUID.randomUUID().toString();
                    if (momnos.contains("(")) {
                        //当前是整圈排产，要考虑共用段已焊接好的情况；焊缝任务无需再次触发；
                        //获取小括号里的值；
                        String[] strings1 = StringUtils.extractStrings(momnos);
                        List<String> pphList = new ArrayList<>();
                        for (String s : strings1) {
                            String[] split = s.split("\\+");
                            for (int j = 0; j < split.length; j++) {
                                String qs = split[j];
                                String jw = split[j + 1];
                                pphList.add(qs + "," + jw);
                                if (j == (split.length - 2)) {
                                    break;
                                }
                            }
                        }
                        //----------------------------------------------
                        List<String> pphAllList = new ArrayList<>();
                        //汇总所有焊接关系；
                        StringBuilder pfMxSql = ExtensionPlanSql.findPfMxListByID(momspellingid, "asc", momnos.replaceAll("\\+", ","));
                        forList = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfbmx.class, pfMxSql.toString());
                        if (forList == null || forList.size() == 0) {
                            throwException("拼法明细查询异常！！！", -1);
                        }

                        String[] split22 = momnos.split("\\+");
                        for (int j = 0; j < split22.length; j++) {
                            String qs = split22[j];
                            String jw = split22[j + 1];
                            pphAllList.add(qs + "," + jw);
                            if (j == (split22.length - 2)) {
                                break;
                            }
                        }
                        pphAllList.removeAll(pphList);
                        //查询拼法明细数据;
                        for (String pfmxbh : pphAllList) {
                            //触发探伤任务和占用焊缝任务
                            toGenerateWeldTaskXN(momspellingid, pfmxbh, conn, extensionPlanInfo, zzpId, null);
                        }
                    } else {
                        List<String> gdhList = Arrays.asList(momnos.split("\\+"));
                        String gyd_numbers = gdhList.stream().collect(Collectors.joining(","));

                        StringBuilder pfMxSql = ExtensionPlanSql.findPfMxListByID(momspellingid, "asc", gyd_numbers);
                        forList = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfbmx.class, pfMxSql.toString());
                        if (forList == null || forList.size() == 0) {
                            throwException("拼法明细查询异常！！！", -1);
                        }
                        //触发探伤任务和占用焊缝任务
                        toGenerateWeldTaskXN(momspellingid, gyd_numbers, conn, extensionPlanInfo, zzpId, null);
                    }

                    //往在制品库存表中插入数据；
                    DgMomZzmKc dgMomZzmKc = new DgMomZzmKc();
                    dgMomZzmKc.setID(zzpId);
                    //部件图号
                    dgMomZzmKc.setMOMCOMPONENTDRAWINGNO(partDrawingNo);
                    //创建人
                    dgMomZzmKc.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
                    //创建时间
                    dgMomZzmKc.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
                    dgMomZzmKc.setVERSION(new java.sql.Date(new Date().getTime()));
                    dgMomZzmKc.setMOMDATASTATE("0");
                    //接长形式
                    dgMomZzmKc.setMOMEXTENSIONFORM(momnos);
                    //工号
                    dgMomZzmKc.setMOMJOBNUMBER(jobNumber);
                    int momlength = 0;
                    List<BigDecimal> collect = forList.stream().map(DgMomPtLxwlglljpfbmx::getMOMLENGTH).collect(Collectors.toList());
                    for (BigDecimal bigDecimal : collect) {
                        momlength += bigDecimal.intValue();
                    }
                    //总长度
                    dgMomZzmKc.setMOMLENGTH(new BigDecimal(momlength));
                    //零件图号
                    dgMomZzmKc.setMOMPARTDRAWINGNUMBER(pfInfoList.get(0).getMOMCOMPONENTDRAWINGNO());
                    //物料类型-0: 原材料,1: 在制品,
                    dgMomZzmKc.setMOMMATERIALTYPE("1");
                    //数量
                    dgMomZzmKc.setMOMNUMBER(new BigDecimal("1"));
                    //接长计划ID
                    dgMomZzmKc.setMOMBY1(extensionPlanInfo.getID());
                    //报工人(关联GspUser : 用户 的ID)
                    dgMomZzmKc.setMOMREPORTINGWORKERS(LoginPersonInfo.getLoginPersonInfo());
                    //零件名称
                    dgMomZzmKc.setCOMPONENTDRAWINGNAME(null);
                    //物料状态-0: 未使用,1: 使用中,2: 已使用,
                    dgMomZzmKc.setMOMMATERIALSTATE("0");
                    //切法ID;
                    dgMomZzmKc.setMOMSPELLINGID(extensionPlanInfo.getMOMSPELLINGID());
                    //管段号;
                    dgMomZzmKc.setMOMNOS(momnos);
                    //整圈
                    String momisfullturn = "1";
                    List<ExtensionPlanInfo> extensionPlanInfoList = extensionPlanInfo.getExtensionPlanInfoList();
                    if (momisfullturn.equals("0")) {
                        //公用段(非整圈)
                        //判断是否需要上料
                        if (extensionPlanInfoList != null && extensionPlanInfoList.size() > 0) {
                            //需要上料
                            dgMomZzmKc.setMOMMATERIALFORM("7");
                            //需要上料
                            for (ExtensionPlanInfo planInfo : extensionPlanInfoList) {
                                if (planInfo.getMOMMATERIALFORM().equals("8")) {
                                    dgMomZzmKc.setMOMMATERIALFORM("8"); //非整圈,弯管后管圈
                                    break;
                                }
                            }
                        } else {
                            //不需要上料
                            dgMomZzmKc.setMOMMATERIALFORM("7");  //非整圈,机焊后管圈
                        }
                    }
                    if (momisfullturn.equals("1")) {
                        //非公用段(整圈)
                        //判断是否需要上料
                        if (extensionPlanInfoList != null && extensionPlanInfoList.size() > 0) {
                            dgMomZzmKc.setMOMMATERIALFORM("0");
                            //需要上料
                            for (ExtensionPlanInfo planInfo : extensionPlanInfoList) {
                                if (planInfo.getMOMMATERIALFORM().equals("8")) {
                                    dgMomZzmKc.setMOMMATERIALFORM("1"); //整圈,弯管后管圈
                                    break;
                                }
                            }
                        } else {
                            //不需要上料
                            dgMomZzmKc.setMOMMATERIALFORM("0");  //整圈,机焊后管圈
                        }
                    }


                    //正焊
                    dgMomZzmKc.setMOMBY11("0");

                    //在制品库存；
                    StringBuilder insertZzpKcsql = ExtensionPlanSql.insertZzpKcsql111XH(dgMomZzmKc);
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
                            dgMomZzmKc.getMOMNUMBER(), dgMomZzmKc.getMOMBY1(), dgMomZzmKc.getMOMREPORTINGWORKERS(),
                            dgMomZzmKc.getCOMPONENTDRAWINGNAME(),
                            dgMomZzmKc.getMOMMATERIALFORM(),
                            dgMomZzmKc.getMOMMATERIALSTATE(),
                            dgMomZzmKc.getMOMBATCHPRODUCTIONORDERID(), dgMomZzmKc.getMOMMATERIALID(),
                            dgMomZzmKc.getMOMSPELLINGID(), dgMomZzmKc.getMOMNOS(), dgMomZzmKc.getMOMBY3(),
                            dgMomZzmKc.getMOMBY2(), dgMomZzmKc.getMOMBY11(), rootIndex + 1);

                    if (update1 == 0) {
                        throwException("在制品库存保存失败;！！！", -1);
                    }

                    // 单根处理成功后，更新拼法主表占用根数（MOMROOTNUMBERZY + 1）
                    StringBuilder updatePfRootSql = ExtensionPlanSql.updatePfRootNumberZy(momspellingid);
                    int updatePfRoot = JDBCUtils.update(conn, updatePfRootSql.toString());
                    if (updatePfRoot == 0) {
                        throwException("拼法占用根数更新失败！", -1);
                    }
                    //=============== 单根报工结束 ===============
                } // end for rootIndex
                // 每个拼法处理完提交一次，避免数据量大长时间不提交
                conn.commit();
                } catch (BaseRuntimeException e) {
                    // 仅回滚当前拼法未提交部分；此前已 commit 的拼法不受影响
                    JDBCUtils.dataRollback(conn);
                    throw e;
                }
            } // end for pfMain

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
     * 接长计划报工;
     * 补报；
     *
     */
    public AjaxResult extensionPlanReportWorkBB(ExtensionPlanInfo extensionPlanInfo) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            String productionstatus = "";
            //每次只能报工一个;
            //接长计划报工参数校验
            checkExtensionPlanReportWorkBB(extensionPlanInfo);
            //查询接长计划的完工量;
            StringBuilder jcjhwgl = ExtensionPlanSql.findExtensionPlanWglSql(extensionPlanInfo);
            ExtensionPlanInfo instance3 = JDBCUtils.getInstance(conn, ExtensionPlanInfo.class, jcjhwgl.toString());
            if(instance3==null || instance3.getID()==null){
                throwException("查询不到接长计划订单！", -1);
            }
            BigDecimal momcompletequantity = instance3.getMOMCOMPLETEQUANTITY();
            if (momcompletequantity == null) {
                momcompletequantity = new BigDecimal("0");
            }
            int i = momcompletequantity.intValue() + 1;
            int i1 = extensionPlanInfo.getMOMPLANQUANTITY().intValue();
            if (i > i1) {
                throwException("接长计划订单已完成,不能重复报工！", -1);
            }
            if (i == i1) {
                //完工
                productionstatus = "2";
            } else {
                //生产中；
                productionstatus = "1";
            }
            //更新接长计划表的数量和状态
            StringBuilder sql_update_order333 = ExtensionPlanSql.updateExtensionPlanScheduleYWG();
            int update333 = JDBCUtils.update(conn, sql_update_order333.toString(), productionstatus, i, extensionPlanInfo.getID());
            if (update333 == 0) {
                throwException("更新接长计划订单失败！", -1);
            }
            //==============================================生产订单表====================================================
            //查询生产订单表的信息;
//            String momproductionorderid = extensionPlanInfo.getMOMPRODUCTIONORDERID();
//            StringBuilder findExtensionPlanInfoSQL = ExtensionPlanSql.findMomProductionOrderInfo(momproductionorderid);
//            ExtensionPlanInfo instance = JDBCUtils.getInstance(conn, ExtensionPlanInfo.class, findExtensionPlanInfoSQL.toString());
//            if (instance == null) {
//                throwException("查不到生产订单表的信息！", -1);
//            }
//            //计划数量
//            Integer momplanquantity11 = instance.getMOMPLANQUANTITY().intValue();
//            //累计已完成数量
//            Integer momcompletequantity11 = instance.getMOMCOMPLETEQUANTITY().intValue() + 1;
//            String orderstatus11 = "1";
//            if(momplanquantity11 == momcompletequantity11){
//                //代表：生产订单完工
//                //更新生产订单表的数量和状态
//                orderstatus11 = "2";
//            }
//            StringBuilder sql_update_order222 = AssemblyPlanSql.updateMomComponentOrderScheduleWWG();
//            int update222 = JDBCUtils.update(conn, sql_update_order222.toString(), orderstatus11, momcompletequantity11, extensionPlanInfo.getMOMPRODUCTIONORDERID());
//            if(update222==0){
//                throwException("更新生成订单失败！", -1);
//            }
            //==============================================生产订单分批表================================================
            //一个生产订单对应一个个生产订单分批;
            //查询生产订单表的信息;
//            StringBuilder findMomProductionBatchOrderInfo = ExtensionPlanSql.findMomProductionBatchOrderInfo(momproductionorderid);
//            ExtensionPlanInfo batchOrder = JDBCUtils.getInstance(conn, ExtensionPlanInfo.class, findMomProductionBatchOrderInfo.toString());
//            if (batchOrder == null) {
//                throwException("查不到生产订单分批表的信息！", -1);
//            }

            //查询物料信息;
            StringBuilder wl = ExtensionPlanSql.findWlInfo111(extensionPlanInfo);
            ExtensionPlanInfo instance2 = JDBCUtils.getInstance(conn, ExtensionPlanInfo.class, wl.toString());


//            if(instance2==null || instance2.getID()==null){
//                throwException("零件订单中的物料信息找不到！", -1);
//            }

//            //计划数量
//            Integer momplanquantity22 = batchOrder.getMOMPLANQUANTITY().intValue();
//            //累计已完成数量
//            Integer momcompletequantity22 = batchOrder.getMOMCOMPLETEQUANTITY().intValue() + 1;
//
//            String orderstatus22 = "1";
//            if(momplanquantity22 == momcompletequantity22){
//                //代表：生产订单分批完工
//                orderstatus22 = "2";
//            }
//            //更新生产订单分批表的数量和状态
//            StringBuilder sql_update_order2222 = AssemblyPlanSql.updateMomComponentOrderBgScheduleYWG();
//            int update2222 = JDBCUtils.update(conn, sql_update_order2222.toString(), orderstatus22, momcompletequantity22, batchOrder.getID());
//            if(update2222==0){
//                throwException("更新生成订单分批失败！", -1);
//            }
            //=================================================派工单明细更新=========================================================
            String momdispatchingdetailorderid = extensionPlanInfo.getMOMDISPATCHINGDETAILORDERID();
            //查询派工单明细信息；
            StringBuilder sql_mxx = AssemblyPlanSql.queryDispatchOrderMX(momdispatchingdetailorderid);
            DispatchOrderSettleAccount instancemx = JDBCUtils.getInstance(conn, DispatchOrderSettleAccount.class, sql_mxx.toString());
            if (instancemx == null || instancemx.getID() == null) {
                throwException("派工单明细找不到!", -1);
            }
            //记录派工单的报工人及报工时间;
            toRecordsDispatchOrderReportWorkPersonnelandTime(instancemx.getDISPATCHORDERID(), LoginPersonInfo.getLoginPersonInfo(), conn);
            int jhs = instancemx.getDISPATCHNUMBER().intValue();
            int wgs = 0;
            if (instancemx.getREPORTQTY() != null) {
                wgs = instancemx.getREPORTQTY().intValue() + 1;
            } else {
                wgs = 1;
            }
            String productionstatus111 = "0";
            if (jhs == wgs) {
                //完工；
                productionstatus111 = "2";
            } else {
                //生产中；
                productionstatus111 = "1";
            }
            //更新班计划的报工数量和生产状态;
            StringBuilder sql_update = AssemblyPlanSql.updateDispatchOrderBgSchedule();
            int update11 = JDBCUtils.update(conn, sql_update.toString(), productionstatus111, Double.parseDouble(wgs + ""), momdispatchingdetailorderid);
            if (update11 == 0) {
                throwException("更新派工单明细失败！", -1);
            }
            //=================================================派工单更新=========================================================
            if (extensionPlanInfo.getMOMISFULLTURN().equals("1")) {
                //整圈排产，需要更新派工单；
                //查询派工单ID
                StringBuilder disSql = AssemblyPlanSql.findDispatchOrderInfoByID(instancemx.getDISPATCHORDERID());
                DispatchOrderSettleAccount instance = JDBCUtils.getInstance(conn, DispatchOrderSettleAccount.class, disSql.toString());
                if(instance == null || instance.getID() == null){
                    throwException("派工单信息查询失败！！！", -1);
                }
                int jhs111 = instance.getQTY().intValue();
                int wgs111 = 0;
                if (instance.getFINISHEDNUM() != null) {
                    wgs111 = instance.getFINISHEDNUM().intValue() + 1;
                } else {
                    wgs111 = 1;
                }
                String productionstatus222 = "0";
                if (jhs111 == wgs111) {
                    //完工；
                    productionstatus222 = "2";
                } else {
                    //生产中；
                    productionstatus222 = "1";
                }
                //更新派工单的报工数量和生产状态
                StringBuilder sql_update_dis = AssemblyPlanSql.updateDispatchOrderBgSchedule1();
                int update22 = JDBCUtils.update(conn, sql_update_dis.toString(), productionstatus222, Double.parseDouble(wgs111 + ""), instancemx.getDISPATCHORDERID());
                if (update22 == 0) {
                    throwException("更新派工单失败！", -1);
                }
            }
            //============================================================================
            //插入到报工记录表中;
            //封装报工记录信息
            DgMomBgRecords dgMomBgRecords1 = new DgMomBgRecords();
            dgMomBgRecords1.setID(UUID.randomUUID().toString());
            dgMomBgRecords1.setMOMPEPORTINGWORKER(LoginPersonInfo.getLoginPersonInfo());
            dgMomBgRecords1.setMOMENDTIME(new java.sql.Date(new Date().getTime()));
            dgMomBgRecords1.setMOMPARTID(extensionPlanInfo.getMOMPARTID());//部件id
            dgMomBgRecords1.setMOMCOMPLETEDQUANTNO("1");                   //完工数量
            dgMomBgRecords1.setMOMCLASSESID(extensionPlanInfo.getMOMCLASSESID());  //班次表id
            dgMomBgRecords1.setMOMCOMPONENTORDERID(extensionPlanInfo.getMOMPRODUCTIONORDERID());
            dgMomBgRecords1.setMOMHEADERCODE(extensionPlanInfo.getMOMHEADERCODE());
            dgMomBgRecords1.setMOMTAILCODE(extensionPlanInfo.getMOMTAILCODE());
            dgMomBgRecords1.setMOMWELDINGDIRECTION(extensionPlanInfo.getMOMWELDINGDIRECTION());
            dgMomBgRecords1.setMOMEXTENSIONPLANID(extensionPlanInfo.getID());
            dgMomBgRecords1.setMOMPARTORDER(extensionPlanInfo.getMOMBATCHPRODUCTIONORDERID());                                              //零件订单分批id
            dgMomBgRecords1.setMOMDISPATCHORDER(instancemx.getDISPATCHORDERID());                             //派工单ID
            dgMomBgRecords1.setMOMDISPATCHORDERDETAIL(extensionPlanInfo.getMOMDISPATCHINGDETAILORDERID());    //派工单明细ID
            dgMomBgRecords1.setMOMPEPORTINGWORKERCODE(LoginPersonInfo.getLoginPersonCode());
            String zzpId = UUID.randomUUID().toString();
            dgMomBgRecords1.setMOMBY11(zzpId);
            //插入操作;
            StringBuilder sql = ExtensionPlanSql.insertDgMomBgRecordsSql(dgMomBgRecords1);
            int updateBG = JDBCUtils.update(conn, sql.toString(),
                    dgMomBgRecords1.getID(), dgMomBgRecords1.getMOMPEPORTINGWORKER(), dgMomBgRecords1.getMOMENDTIME(),
                    dgMomBgRecords1.getMOMPARTID(), dgMomBgRecords1.getMOMCOMPLETEDQUANTNO(),
                    dgMomBgRecords1.getMOMCOMPONENTORDERID(), dgMomBgRecords1.getMOMHEADERCODE(),
                    dgMomBgRecords1.getMOMTAILCODE(), dgMomBgRecords1.getMOMWELDINGDIRECTION(), dgMomBgRecords1.getMOMEXTENSIONPLANID(),
                    dgMomBgRecords1.getMOMPARTORDER(), dgMomBgRecords1.getMOMDISPATCHORDER(), dgMomBgRecords1.getMOMDISPATCHORDERDETAIL(),
                    dgMomBgRecords1.getMOMPEPORTINGWORKERCODE(),dgMomBgRecords1.getMOMBY11());
            if (updateBG == 0) {
                throwException("新增报工记录SQL异常!", -1);
            }
            List<DgMomPtLxwlglljpfbmx> forList = new ArrayList<>();
            //==========================================================================================================




            //获取焊缝任务信息;
            String momspellingid = extensionPlanInfo.getMOMSPELLINGID();
            String momnos = extensionPlanInfo.getMOMNOS();
            if (momnos.contains("(")) {
                //当前是整圈排产，要考虑共用段已焊接好的情况；焊缝任务无需再次触发；
                //获取小括号里的值；
                String[] strings1 = StringUtils.extractStrings(momnos);
                List<String> pphList = new ArrayList<>();
                for (String s : strings1) {
                    String[] split = s.split("\\+");
                    for (int j = 0; j < split.length; j++) {
                        String qs = split[j];
                        String jw = split[j + 1];
                        pphList.add(qs + "," + jw);
                        if (j == (split.length - 2)) {
                            break;
                        }
                    }
                }
                //----------------------------------------------
                List<String> pphAllList = new ArrayList<>();
                //汇总所有焊接关系；
                momnos = momnos.replaceAll("\\(", "");
                momnos = momnos.replaceAll("\\)", "");

                StringBuilder pfMxSql = ExtensionPlanSql.findPfMxListByID(momspellingid, "asc", momnos.replaceAll("\\+", ","));
                forList = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfbmx.class, pfMxSql.toString());
                if (forList == null || forList.size() == 0) {
                    throwException("拼法明细查询异常！！！", -1);
                }
                String[] split22 = momnos.split("\\+");
                for (int j = 0; j < split22.length; j++) {
                    String qs = split22[j];
                    String jw = split22[j + 1];
                    pphAllList.add(qs + "," + jw);
                    if (j == (split22.length - 2)) {
                        break;
                    }
                }
                pphAllList.removeAll(pphList);

                //查询拼法明细数据;
                for (String pfmxbh : pphAllList) {
                    //触发探伤任务和占用焊缝任务
                    toGenerateWeldTask(momspellingid, pfmxbh, conn, extensionPlanInfo, zzpId,null);
                }

            } else {

                List<String> gdhList = Arrays.asList(momnos.split("\\+"));
                String gyd_numbers = gdhList.stream().collect(Collectors.joining(","));
                StringBuilder pfMxSql = ExtensionPlanSql.findPfMxListByID(momspellingid, "asc", gyd_numbers);
                forList = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfbmx.class, pfMxSql.toString());
                if (forList == null || forList.size() == 0) {
                    throwException("拼法明细查询异常！！！", -1);
                }
                toGenerateWeldTask(momspellingid, gyd_numbers, conn, extensionPlanInfo, zzpId,null);

            }

            //System.out.println(hfIdList);
            //往在制品库存表中插入数据；
            DgMomZzmKc dgMomZzmKc = new DgMomZzmKc();
            dgMomZzmKc.setID(zzpId);
            //部件图号
            dgMomZzmKc.setMOMCOMPONENTDRAWINGNO(extensionPlanInfo.getMOMPARTSDRAWINGNUMBER());
            //创建人
            dgMomZzmKc.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
            //创建时间
            dgMomZzmKc.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
            dgMomZzmKc.setVERSION(new java.sql.Date(new Date().getTime()));
            dgMomZzmKc.setMOMDATASTATE("0");
            //接长形式
            dgMomZzmKc.setMOMEXTENSIONFORM(extensionPlanInfo.getMOMSPELLINGDETAIL());
            //工号
            dgMomZzmKc.setMOMJOBNUMBER(extensionPlanInfo.getMOMJOBNUMBER());
            int momlength = 0;
            List<BigDecimal> collect = forList.stream().map(DgMomPtLxwlglljpfbmx::getMOMLENGTH).collect(Collectors.toList());
            for (BigDecimal bigDecimal : collect) {
                momlength += bigDecimal.intValue();
            }
            //总长度
            dgMomZzmKc.setMOMLENGTH(new BigDecimal(momlength));
            //零件图号
            dgMomZzmKc.setMOMPARTDRAWINGNUMBER(extensionPlanInfo.getMOMCOMPONENTDRAWINGNO());
            //关联工序(派工单明细ID)
            dgMomZzmKc.setMOMRELATEDPROCESSES(extensionPlanInfo.getMOMRELATEDPROCESSES());
//            //头码
//            dgMomZzmKc.setMOMTUBECOILTAILCODE(extensionPlanInfo.getMOMTAILCODE());
//            //未码
//            dgMomZzmKc.setMOMTUBECOILTOPCODE(extensionPlanInfo.getMOMHEADERCODE());
            //物料类型-0: 原材料,1: 在制品,
            dgMomZzmKc.setMOMMATERIALTYPE("1");
            //数量
            dgMomZzmKc.setMOMNUMBER(new BigDecimal("1"));
            //接长计划ID
            dgMomZzmKc.setMOMBY1(extensionPlanInfo.getID());
            //报工人(关联GspUser : 用户 的ID)
            dgMomZzmKc.setMOMREPORTINGWORKERS(LoginPersonInfo.getLoginPersonInfo());
            //零件名称
            dgMomZzmKc.setCOMPONENTDRAWINGNAME(null);
            //dgMomZzmKc
            //物料形式-0: 机焊后管圈,1: 弯管后管圈,2: 装配管屏,3: 热处理管屏,4: 水压管屏,5: 油包管屏,6: 备料管段,
            //dgMomZzmKc.setMOMMATERIALFORM("0");
            //物料状态-0: 未使用,1: 使用中,2: 已使用,
            dgMomZzmKc.setMOMMATERIALSTATE("0");
            dgMomZzmKc.setMOMBATCHPRODUCTIONORDERID(extensionPlanInfo.getMOMBATCHPRODUCTIONORDERID());
            if(instance2 != null && instance2.getID() != null){
                dgMomZzmKc.setMOMMATERIALID(instance2.getID());
            }
            //切法ID;
            dgMomZzmKc.setMOMSPELLINGID(extensionPlanInfo.getMOMSPELLINGID());
            //管段号;
            dgMomZzmKc.setMOMNOS(extensionPlanInfo.getMOMNOS().replaceAll("\\(", "").replaceAll("\\)", ""));

            String momisfullturn = extensionPlanInfo.getMOMISFULLTURN();

            List<ExtensionPlanInfo> extensionPlanInfoList = extensionPlanInfo.getExtensionPlanInfoList();

            if (momisfullturn.equals("0")) {
                //公用段(非整圈)
                //判断是否需要上料
                if(extensionPlanInfoList != null && extensionPlanInfoList.size() > 0){
                    //需要上料
                    dgMomZzmKc.setMOMMATERIALFORM("7");
                    //需要上料
                    for (ExtensionPlanInfo planInfo : extensionPlanInfoList) {
                        if(planInfo.getMOMMATERIALFORM().equals("8")){
                            dgMomZzmKc.setMOMMATERIALFORM("8"); //非整圈,弯管后管圈
                            break;
                        }
                    }
                }else{
                    //不需要上料
                    dgMomZzmKc.setMOMMATERIALFORM("7");  //非整圈,机焊后管圈
                }
            }


            if (momisfullturn.equals("1")) {
                //非公用段(整圈)
                //判断是否需要上料
                if(extensionPlanInfoList != null && extensionPlanInfoList.size() > 0){
                    dgMomZzmKc.setMOMMATERIALFORM("0");
                    //需要上料
                    for (ExtensionPlanInfo planInfo : extensionPlanInfoList) {
                        if(planInfo.getMOMMATERIALFORM().equals("8")){
                            dgMomZzmKc.setMOMMATERIALFORM("1"); //整圈,弯管后管圈
                            break;
                        }
                    }
                }else{
                    //不需要上料
                    dgMomZzmKc.setMOMMATERIALFORM("0");  //整圈,机焊后管圈
                }
            }





//            String gz_all_code = dgMomZzmKc.getMOMTUBECOILTOPCODE() + "," + dgMomZzmKc.getMOMTUBECOILTAILCODE();
//            //精准扣除
//            for (ExtensionPlanInfo planInfo : extensionPlanInfoList) {
//                gz_all_code = gz_all_code + "," + planInfo.getMOMBY3();
//            }
//            List<String> split1 = Arrays.asList(gz_all_code.split(","));
//            gz_all_code = split1.stream().distinct().collect(Collectors.joining(","));
//
//            dgMomZzmKc.setMOMBY3(gz_all_code);

            dgMomZzmKc.setMOMBY2(extensionPlanInfo.getMOMBY2());

            if(extensionPlanInfo.getMOMWELDINGDIRECTION().equals("正焊")){
                dgMomZzmKc.setMOMBY11("0");
            }
            if(extensionPlanInfo.getMOMWELDINGDIRECTION().equals("反焊")){
                dgMomZzmKc.setMOMBY11("1");
            }



//            //工号 、部件图号、零件图号、连续段号、拼法ID
//            //条码不能重复(头码不能重复，未码不能重复，头尾码颠倒也不允许)
//            StringBuilder tmchecksql666 = AssemblyPlanSql.findBarcodeCF2(dgMomZzmKc.getMOMTUBECOILTOPCODE(),dgMomZzmKc.getMOMTUBECOILTAILCODE(),dgMomZzmKc);
//            List<DgMomZzmKc> forList666 = JDBCUtils.getForList(conn, DgMomZzmKc.class, tmchecksql666.toString());
//            if(forList666 != null && forList666.size() > 0){
//                throwException("报工失败，条码重复!!!", -1);
//            }


            //在制品库存；
            StringBuilder insertZzpKcsql = ExtensionPlanSql.insertZzpKcsql111(dgMomZzmKc);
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
                    dgMomZzmKc.getMOMNUMBER(), dgMomZzmKc.getMOMBY1(), dgMomZzmKc.getMOMREPORTINGWORKERS(),
                    dgMomZzmKc.getCOMPONENTDRAWINGNAME(),
                    dgMomZzmKc.getMOMMATERIALFORM(),
                    dgMomZzmKc.getMOMMATERIALSTATE(),
                    dgMomZzmKc.getMOMBATCHPRODUCTIONORDERID(), dgMomZzmKc.getMOMMATERIALID(),
                    dgMomZzmKc.getMOMSPELLINGID(), dgMomZzmKc.getMOMNOS(), dgMomZzmKc.getMOMBY3(),
                    dgMomZzmKc.getMOMBY2(),dgMomZzmKc.getMOMBY11());
            if (update1 == 0) {
                throwException("在制品库存保存失败;！！！", -1);
            }


//            //---------------------------------------原料库存扣减---------------------------------------------
//            List<Map<String, Object>> returnMap = new ArrayList<>();
//            //根据接长计划ID，查询接长计划信息；
//            StringBuilder jcPlan = ExtensionPlanSql.findExtensionPlanSql111(extensionPlanInfo);
//            ExtensionPlanInfo instance111 = JDBCUtils.getInstance(conn, ExtensionPlanInfo.class, jcPlan.toString());
//            String momjobnumber = instance111.getMOMJOBNUMBER();
//            String mompartsdrawingnumber = instance111.getMOMPARTSDRAWINGNUMBER();
//            //接长计划中的拼法形式
//            String momspellingdetail = extensionPlanInfo.getMOMSPELLINGDETAIL();
//            //数据解析；(1000U+U1000U+U1000U)+(U1000U+U1000)+(U1000U+U1000)
//            String[] pf_list = StringUtils.extractStrings(momspellingdetail);
//            for (String s : pf_list) {
//                Map<String, Object> map = new HashMap<>();
//                map.put("completestatus", "齐套");
//                map.put("articlesinprocesstrait", s);
//                map.put("momplanquantity", extensionPlanInfo.getMOMPLANQUANTITY());
//                map.put("inventoryquantity", 0);
//                returnMap.add(map);
//                momspellingdetail = momspellingdetail.replace(s, "");
//            }
//            momspellingdetail = momspellingdetail.replace("(", "");
//            momspellingdetail = momspellingdetail.replace(")", "");
//            String[] split = momspellingdetail.split("\\+");
//            for (String s : split) {
//                if (!StringUtils.isNull(s) && !s.contains("+")) {
//                    Map<String, Object> map = new HashMap<>();
//                    map.put("completestatus", "齐套");
//                    map.put("articlesinprocesstrait", s);
//                    map.put("momplanquantity", extensionPlanInfo.getMOMPLANQUANTITY());
//                    map.put("inventoryquantity", 0);
//                    returnMap.add(map);
//                }
//            }
//            if (returnMap != null && returnMap.size() > 0) {
//                returnMap = returnMap.stream().distinct().collect(Collectors.toList());
//            }
//            //库存扣减;
//            for (Map<String, Object> map : returnMap) {
//                String articlesinprocesstrait = map.get("articlesinprocesstrait") + "";
//                String articlesinprocesstrait111 = "(" + map.get("articlesinprocesstrait") + ")";
//                //判断是否需要精准匹配
//                if (extensionPlanInfo.getMOMSPELLINGDETAIL().contains(articlesinprocesstrait111)) {
//                    //连续管段可能需要精准匹配；
//                    if (extensionPlanInfoList == null || extensionPlanInfoList.size() == 0) {
//                        //这个连续管段未上料不做精准扣除库存；
//                        //查询在制品库存，库存扣减；
//                        StringBuilder zzptz = ExtensionPlanSql.findZzpTzKc111(momjobnumber, mompartsdrawingnumber, articlesinprocesstrait);
//                        DgMomZzmKc instance1 = JDBCUtils.getInstance(conn, DgMomZzmKc.class, zzptz.toString());
//                        if (instance1 == null || instance1.getMOMNUMBER() == null) {
//                            //throwException("在制品特征:"+articlesinprocesstrait+":在制品库中没有库存！！！", -1);
//                        } else {
//                            BigDecimal momnumber = instance1.getMOMNUMBER();
//                            Double subtract = MathUtil.subtract(momnumber, 1);
//                            //物料状态-0: 未使用,1: 使用中,2: 已使用,
//                            String mommaterialstate = "";
//                            if (subtract.intValue() > 0) {
//                                mommaterialstate = "1";
//                            }
//                            if (subtract.intValue() == 0) {
//                                mommaterialstate = "2";
//                            }
//                            StringBuilder kcUpdate = ExtensionPlanSql.kcUpdateSql();
//                            int update3 = JDBCUtils.update(conn, kcUpdate.toString(), subtract, mommaterialstate, instance1.getID());
//                            if (update3 == 0) {
//                                throwException("在制品特征:" + articlesinprocesstrait + ":在制品库存扣减失败！！！", -1);
//                            }
//                        }
//                    }
//
//                } else {
//                    //查询在制品库存，库存扣减；
//                    StringBuilder zzptz = ExtensionPlanSql.findZzpTzKc111(momjobnumber, mompartsdrawingnumber, articlesinprocesstrait);
//                    DgMomZzmKc instance1 = JDBCUtils.getInstance(conn, DgMomZzmKc.class, zzptz.toString());
//                    if (instance1 == null || instance1.getMOMNUMBER() == null) {
//                        //throwException("在制品特征:"+articlesinprocesstrait+":在制品库中没有库存！！！", -1);
//                    } else {
//                        BigDecimal momnumber = instance1.getMOMNUMBER();
//                        Double subtract = MathUtil.subtract(momnumber, 1);
//                        StringBuilder kcUpdate = ExtensionPlanSql.kcUpdateSql();
//                        //物料状态-0: 未使用,1: 使用中,2: 已使用,
//                        String mommaterialstate = "";
//                        if (subtract.intValue() > 0) {
//                            mommaterialstate = "1";
//                        }
//                        if (subtract.intValue() == 0) {
//                            mommaterialstate = "2";
//                        }
//                        int update3 = JDBCUtils.update(conn, kcUpdate.toString(), subtract, mommaterialstate, instance1.getID());
//                        if (update3 == 0) {
//                            throwException("在制品特征:" + articlesinprocesstrait + ":在制品库存扣减失败！！！", -1);
//                        }
//                    }
//                }
//            }
//            //精准扣除
//            for (ExtensionPlanInfo planInfo : extensionPlanInfoList) {
//                //查询库存；
//                StringBuilder sql1111 = ExtensionPlanSql.finXbkkc(planInfo.getID());
//                DgMomZzmKc instance1 = JDBCUtils.getInstance(conn, DgMomZzmKc.class, sql1111.toString());
//                if (instance1 == null || instance1.getID() == null) {
//                    throwException("用于上料的在制品库库存查询失败！！！", -1);
//                }
//                //需要精准扣除库存;
//                BigDecimal momnumber = instance1.getMOMNUMBER();
//                Double subtract = MathUtil.subtract(momnumber, 1);
//                StringBuilder kcUpdate = ExtensionPlanSql.kcUpdateSql();
//
//                //物料状态-0: 未使用,1: 使用中,2: 已使用,
//                String mommaterialstate = "";
//                if (subtract.intValue() > 0) {
//                    mommaterialstate = "1";
//                }
//                if (subtract.intValue() == 0) {
//                    mommaterialstate = "2";
//                }
//
//
//                int update3 = JDBCUtils.update(conn, kcUpdate.toString(), subtract, mommaterialstate, planInfo.getID());
//                if (update3 == 0) {
//                    throwException("在制品特征:" + planInfo.getMOMSPELLINGDETAIL() + ":在制品库存扣减失败！！！", -1);
//                }
//
//
//                //更新焊缝明细表绑定的最近在制品ID；
//                StringBuilder hfmxbsql = ExtensionPlanSql.updateHfmxbsql(instance1.getID(), zzpId);
//                int update44 = JDBCUtils.update(conn, hfmxbsql.toString());
//                if (update44 == 0) {
//                    throwException("更新焊缝明细表绑定的最新在制品ID", -1);
//                }
//                //extensionPlanInfoList.remove(planInfo);
//                //根据在制品库存ID,查询焊缝任务表,获取该在制品产出的焊缝任务
//                StringBuilder hfTaskListSql = ExtensionPlanSql.updateHfTaskList(instance1.getID(), zzpId);
//                int update4 = JDBCUtils.update(conn, hfTaskListSql.toString());
//                if (update4 == 0) {
//                    throwException("焊缝信息绑定的在制品变更失败", -1);
//                }
//            }
            //throwException("=======================自己手动抛出的异常===================================", -1);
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

    private void toGenerateWeldTask(String momspellingid, String pfmxbh, Connection conn, ExtensionPlanInfo extensionPlanInfo,
                                    String zzpId,List<Map<String,Object>> weldingList) throws BaseException {
        //根据拼法ID，查询拼法明细;  0表示正焊 1表示反焊
        StringBuilder pfMxSql = ExtensionPlanSql.findPfMxListByID(momspellingid, "asc", pfmxbh);
        List<DgMomPtLxwlglljpfbmx> forList = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfbmx.class, pfMxSql.toString());
        if (forList == null || forList.size() == 0) {
            throwException("拼法明细查询异常！！！", -1);
        }
        ////////////////////////////////////////////////////////////////////////////////////////////////////////////
        //判断是否触发探伤任务;
        if (extensionPlanInfo.getMOMFLAWDETECTIONVERIFICATION() != null) {
            if (extensionPlanInfo.getMOMFLAWDETECTIONVERIFICATION().equals("0")) {
                //必须触发探伤任务；
                List<DgMomgllxwlglljpfbmx> dgMomgllxwlglljpfbmxList = new ArrayList<>();
                if (forList != null && forList.size() > 1) {
                    //生成焊接关系;
                    for (int j = 0; j < forList.size(); j++) {
                        DgMomPtLxwlglljpfbmx dgMomPtLxwlglljpfbmx1 = forList.get(j);
                        DgMomPtLxwlglljpfbmx dgMomPtLxwlglljpfbmx2 = forList.get(j + 1);
                        DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx = new DgMomgllxwlglljpfbmx();
                        dgMomgllxwlglljpfbmx.setHKWZXH(dgMomPtLxwlglljpfbmx1.getMOMSERIALNUMBER());
                        //材质
                        dgMomgllxwlglljpfbmx.setMOMMATERIAL1(dgMomPtLxwlglljpfbmx1.getMOMMATERIAL());
                        dgMomgllxwlglljpfbmx.setMOMMATERIAL2(dgMomPtLxwlglljpfbmx2.getMOMMATERIAL());
                        //规格
                        dgMomgllxwlglljpfbmx.setMOMSPECIFICATION1(dgMomPtLxwlglljpfbmx1.getMOMSPECIFICATION());
                        dgMomgllxwlglljpfbmx.setMOMSPECIFICATION2(dgMomPtLxwlglljpfbmx2.getMOMSPECIFICATION());
                        //坡口(倒角形式)
                        dgMomgllxwlglljpfbmx.setMOMLEFTCHAMFER1(dgMomPtLxwlglljpfbmx1.getMOMRIGHTCHAMFER()); //右坡口
                        //焊口
                        dgMomgllxwlglljpfbmx.setMOMLEFTWELD1(dgMomPtLxwlglljpfbmx1.getMOMRIGHTWELD()); //右焊口
                        dgMomgllxwlglljpfbmxList.add(dgMomgllxwlglljpfbmx);
                        if (j == (forList.size() - 2)) {
                            break;
                        }
                    }
                }
                if (dgMomgllxwlglljpfbmxList != null && dgMomgllxwlglljpfbmxList.size() > 0) {
                    int welding_order = 0;
                    Map<String, Object> weldingMap = null;
                    for (DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx : dgMomgllxwlglljpfbmxList) {
                        if(weldingList != null && weldingList.size() > 0){
                            weldingMap = weldingList.get(welding_order);
                        }
                        welding_order += 1;
                        findHFInfo(conn,dgMomgllxwlglljpfbmx,extensionPlanInfo.getMOMPLJLBID(),zzpId,weldingMap);
                    }
                }
                //////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
            }
        }
    }


    private void toGenerateWeldTaskXN(String momspellingid, String pfmxbh, Connection conn, ExtensionPlanInfo extensionPlanInfo,
                                      String zzpId, List<Map<String, Object>> weldingList) throws BaseException {
        //根据拼法ID，查询拼法明细;  0表示正焊 1表示反焊
        StringBuilder pfMxSql = ExtensionPlanSql.findPfMxListByID(momspellingid, "asc", pfmxbh);
        List<DgMomPtLxwlglljpfbmx> forList = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfbmx.class, pfMxSql.toString());
        if (forList == null || forList.size() == 0) {
            throwException("拼法明细查询异常！！！", -1);
        }
        //必须触发探伤任务；
        List<DgMomgllxwlglljpfbmx> dgMomgllxwlglljpfbmxList = new ArrayList<>();
        if (forList != null && forList.size() > 1) {
            //生成焊接关系;
            for (int j = 0; j < forList.size(); j++) {
                DgMomPtLxwlglljpfbmx dgMomPtLxwlglljpfbmx1 = forList.get(j);
                DgMomPtLxwlglljpfbmx dgMomPtLxwlglljpfbmx2 = forList.get(j + 1);
                DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx = new DgMomgllxwlglljpfbmx();
                dgMomgllxwlglljpfbmx.setHKWZXH(dgMomPtLxwlglljpfbmx1.getMOMSERIALNUMBER());
                //材质
                dgMomgllxwlglljpfbmx.setMOMMATERIAL1(dgMomPtLxwlglljpfbmx1.getMOMMATERIAL());
                dgMomgllxwlglljpfbmx.setMOMMATERIAL2(dgMomPtLxwlglljpfbmx2.getMOMMATERIAL());
                //规格
                dgMomgllxwlglljpfbmx.setMOMSPECIFICATION1(dgMomPtLxwlglljpfbmx1.getMOMSPECIFICATION());
                dgMomgllxwlglljpfbmx.setMOMSPECIFICATION2(dgMomPtLxwlglljpfbmx2.getMOMSPECIFICATION());
                //坡口(倒角形式)
                dgMomgllxwlglljpfbmx.setMOMLEFTCHAMFER1(dgMomPtLxwlglljpfbmx1.getMOMRIGHTCHAMFER()); //右坡口
                //焊口
                dgMomgllxwlglljpfbmx.setMOMLEFTWELD1(dgMomPtLxwlglljpfbmx1.getMOMRIGHTWELD()); //右焊口
                dgMomgllxwlglljpfbmxList.add(dgMomgllxwlglljpfbmx);
                if (j == (forList.size() - 2)) {
                    break;
                }
            }
        }
        if (dgMomgllxwlglljpfbmxList != null && dgMomgllxwlglljpfbmxList.size() > 0) {
            int welding_order = 0;
            Map<String, Object> weldingMap = null;
            for (DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx : dgMomgllxwlglljpfbmxList) {
                if (weldingList != null && weldingList.size() > 0) {
                    weldingMap = weldingList.get(welding_order);
                }
                welding_order += 1;
                findHFInfoXN(conn, dgMomgllxwlglljpfbmx, extensionPlanInfo.getMOMPLJLBID(), zzpId, weldingMap);
            }
        }
    }


    public static void toRecordsDispatchOrderReportWorkPersonnelandTime(String dispatchorderid, String loginPersonInfo, Connection conn) throws BaseException {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        List<DgMomFgmJs> dgMomFgmJsList = new ArrayList<>();
        DgMomFgmJs dgmomfgmjs = new DgMomFgmJs();
        dgmomfgmjs.setDISPATCHORDERID(dispatchorderid);
        dgmomfgmjs.setREPORTINGWORKER(loginPersonInfo);
        dgmomfgmjs.setREPORTWORKTIME(simpleDateFormat.format(new Date()));
        dgMomFgmJsList.add(dgmomfgmjs);
        //============================================================================
        //参数校验；统计报工人员及报工时间
        DispatchOrderSettleAccountsServiceImpl.checkDispatchOrderReportWorkPersonnelandTime(dgMomFgmJsList);
        //校验派工单是否有效；
        DispatchOrderSettleAccountsServiceImpl.checkDispatchOrderInfo(dgMomFgmJsList, conn);
        //执行核心业务;
        for (DgMomFgmJs dgMomFgmJs : dgMomFgmJsList) {
            StringBuilder sql = new StringBuilder("SELECT dis.ID,dis.REPORTINGWORKER  FROM " +
                    "  DGMOMPTDISPATCHORDER dis  WHERE " +
                    "  dis.HASDELETED = 0 AND dis.ID = '" + dgMomFgmJs.getDISPATCHORDERID() + "' ");
            List<DgMomFgmJs> forList = JDBCUtils.getForList(conn, DgMomFgmJs.class, sql.toString());
            DgMomFgmJs dgMomFgmJs1 = forList.get(0);
            String reportingworker = dgMomFgmJs1.getREPORTINGWORKER();
            if (reportingworker != null && !reportingworker.equals("")) {
                String dqbgr = dgMomFgmJs.getREPORTINGWORKER() + "," + dgMomFgmJs.getREPORTWORKTIME();
                if(reportingworker.contains(dqbgr)){
                    //这个人今天报工了，不在统计了
                    continue;
                }else{
                    //存在报工人信息；
                    reportingworker = reportingworker + ";" + dgMomFgmJs.getREPORTINGWORKER() + "," + dgMomFgmJs.getREPORTWORKTIME();
                }
            } else {
                //不存在报工人信息；
                reportingworker = dgMomFgmJs.getREPORTINGWORKER() + "," + dgMomFgmJs.getREPORTWORKTIME();
            }
            //更新数据;
            StringBuilder updateSql = new StringBuilder("update DGMOMPTDISPATCHORDER set REPORTINGWORKER = '" + reportingworker + "' ");
            updateSql.append(" where ID = '" + dgMomFgmJs.getDISPATCHORDERID() + "' ");
            int update = JDBCUtils.update(conn, updateSql.toString());
            if (update == 0) {
                throwException111("派工单更新无效;ID:" + dgMomFgmJs.getDISPATCHORDERID(), -1);
            }
        }
    }

    //接长计划报工参数校验
    private void checkExtensionPlanReportWork(ExtensionPlanInfo extensionPlanInfo) throws BaseException {
        if (extensionPlanInfo == null) {
            throwException("接长计划报工参数不能为空！", -1);
        }
        //连续管段号;
        if (StringUtils.isNull(extensionPlanInfo.getMOMNOS())) {
            throwException("连续管段号不能为空！", -1);
        }
        //接长计划ID
        if (StringUtils.isNull(extensionPlanInfo.getID())) {
            throwException("接长计划ID不能为空！", -1);
        }
        //头码
        if (StringUtils.isNull(extensionPlanInfo.getMOMHEADERCODE())) {
//              //取第一个共用段的头码
//              List<ExtensionPlanInfo> extensionPlanInfoList = extensionPlanInfo.getExtensionPlanInfoList();
//              if(extensionPlanInfoList == null || extensionPlanInfoList.size() == 0){
//                  throwException("共用段上料信息不能为空！", -1);
//              }
//              extensionPlanInfo.setMOMHEADERCODE(extensionPlanInfoList.get(0).getMOMTUBECOILTOPCODE().split("/")[0]);
//            String timestamp = TimestampUtil.generateTimestamp();
//            System.out.println("13位时间戳: " + timestamp);
//            extensionPlanInfo.setMOMHEADERCODE(timestamp);
            throwException("头码不能为空！", -1);
        }
        //未码
        if (StringUtils.isNull(extensionPlanInfo.getMOMTAILCODE())) {
//            //取最后一个共用段的尾码
//            List<ExtensionPlanInfo> extensionPlanInfoList = extensionPlanInfo.getExtensionPlanInfoList();
//            if(extensionPlanInfoList == null || extensionPlanInfoList.size() == 0){
//                throwException("共用段上料信息不能为空！", -1);
//            }
//            extensionPlanInfo.setMOMTAILCODE(extensionPlanInfoList.get(extensionPlanInfoList.size()-1).getMOMTUBECOILTOPCODE().split("/")[1]);
//            String timestamp = TimestampUtil.generateTimestamp();
//            System.out.println("13位时间戳: " + timestamp);
//            extensionPlanInfo.setMOMTAILCODE(timestamp);
            throwException("未码不能为空！", -1);
        }
        //焊接方向
        if (StringUtils.isNull(extensionPlanInfo.getMOMWELDINGDIRECTION())) {
            throwException("焊接方向不能为空！", -1);
        }
//        //生产订单ID
//        if (StringUtils.isNull(extensionPlanInfo.getMOMPRODUCTIONORDERID())) {
//            throwException("生产订单ID不能为空！", -1);
//        }
        //完成数量
        if (StringUtils.isNull(extensionPlanInfo.getMOMCOMPLETEQUANTITY())) {
            throwException("完成数量不能为空！", -1);
        }
        //部件ID
        if (StringUtils.isNull(extensionPlanInfo.getMOMPARTID())) {
            throwException("部件ID不能为空！", -1);
        }
//        //班次ID
//        if(StringUtils.isNull(extensionPlanInfo.getMOMCLASSESID())){
//            throwException("班次ID不能为空！", -1);
//        }
//        //生产订单分批ID
//        if(StringUtils.isNull(extensionPlanInfo.getMOMBATCHPRODUCTIONORDERID())){
//            throwException("生产订单分批ID不能为空！", -1);
//        }
        //生产订单ID
//        if (StringUtils.isNull(extensionPlanInfo.getMOMPRODUCTIONORDERID())) {
//            throwException("生产订单ID不能为空！", -1);
//        }


    }


    //接长计划报工参数校验
    private void checkExtensionPlanReportWorkBB(ExtensionPlanInfo extensionPlanInfo) throws BaseException {
        if (extensionPlanInfo == null) {
            throwException("接长计划报工参数不能为空！", -1);
        }
        //连续管段号;
        if (StringUtils.isNull(extensionPlanInfo.getMOMNOS())) {
            throwException("连续管段号不能为空！", -1);
        }
        //接长计划ID
        if (StringUtils.isNull(extensionPlanInfo.getID())) {
            throwException("接长计划ID不能为空！", -1);
        }
        //头码
//        if (StringUtils.isNull(extensionPlanInfo.getMOMHEADERCODE())) {
//              //取第一个共用段的头码
//              List<ExtensionPlanInfo> extensionPlanInfoList = extensionPlanInfo.getExtensionPlanInfoList();
//              if(extensionPlanInfoList == null || extensionPlanInfoList.size() == 0){
//                  throwException("共用段上料信息不能为空！", -1);
//              }
//              extensionPlanInfo.setMOMHEADERCODE(extensionPlanInfoList.get(0).getMOMTUBECOILTOPCODE().split("/")[0]);
//            String timestamp = TimestampUtil.generateTimestamp();
//            System.out.println("13位时间戳: " + timestamp);
//            extensionPlanInfo.setMOMHEADERCODE(timestamp);
//            throwException("头码不能为空！", -1);
//        }
        //未码
//        if (StringUtils.isNull(extensionPlanInfo.getMOMTAILCODE())) {
//            //取最后一个共用段的尾码
//            List<ExtensionPlanInfo> extensionPlanInfoList = extensionPlanInfo.getExtensionPlanInfoList();
//            if(extensionPlanInfoList == null || extensionPlanInfoList.size() == 0){
//                throwException("共用段上料信息不能为空！", -1);
//            }
//            extensionPlanInfo.setMOMTAILCODE(extensionPlanInfoList.get(extensionPlanInfoList.size()-1).getMOMTUBECOILTOPCODE().split("/")[1]);
//            String timestamp = TimestampUtil.generateTimestamp();
//            System.out.println("13位时间戳: " + timestamp);
//            extensionPlanInfo.setMOMTAILCODE(timestamp);
//            throwException("未码不能为空！", -1);
//        }
        //焊接方向
        if (StringUtils.isNull(extensionPlanInfo.getMOMWELDINGDIRECTION())) {
            throwException("焊接方向不能为空！", -1);
        }
//        //生产订单ID
//        if (StringUtils.isNull(extensionPlanInfo.getMOMPRODUCTIONORDERID())) {
//            throwException("生产订单ID不能为空！", -1);
//        }
        //完成数量
        if (StringUtils.isNull(extensionPlanInfo.getMOMCOMPLETEQUANTITY())) {
            throwException("完成数量不能为空！", -1);
        }
        //部件ID
        if (StringUtils.isNull(extensionPlanInfo.getMOMPARTID())) {
            throwException("部件ID不能为空！", -1);
        }
//        //班次ID
//        if(StringUtils.isNull(extensionPlanInfo.getMOMCLASSESID())){
//            throwException("班次ID不能为空！", -1);
//        }
//        //生产订单分批ID
//        if(StringUtils.isNull(extensionPlanInfo.getMOMBATCHPRODUCTIONORDERID())){
//            throwException("生产订单分批ID不能为空！", -1);
//        }
        //生产订单ID
//        if (StringUtils.isNull(extensionPlanInfo.getMOMPRODUCTIONORDERID())) {
//            throwException("生产订单ID不能为空！", -1);
//        }


    }
    /**
     * 查询产线信息
     */
    public AjaxResult findProductionLineInfoList(ExtensionPlanInfo extensionPlanInfo) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = ExtensionPlanSql.findProductionLineInfoList();
            List<ExtensionPlanInfo> forList = JDBCUtils.getForList(conn, ExtensionPlanInfo.class, sql.toString());
            conn.commit();
            return AjaxResult.success("查询成功！", forList);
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


    public AjaxResult findExtensionPlanListToScada(ExtensionPlanInfo extensionPlanInfo) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<Map<String, Object>> mapList = new ArrayList<>();
            //查询接长计划（机焊计划）
            StringBuilder jcjh_sql = ExtensionPlanSql.findWxfExtensionPlanSql(extensionPlanInfo);
            List<ExtensionPlanInfo> forList = JDBCUtils.getForList(conn, ExtensionPlanInfo.class, jcjh_sql.toString());
            if (forList != null && forList.size() > 0) {
                for (ExtensionPlanInfo planInfo : forList) {
                    Map<String, Object> jhXfMap = new HashMap<>();
                    ExtensionPlanInfo extensionPlanInfo1 = planInfo;
                    Integer zLength = 0;
                    //接长计划ID（唯一标识）
                    jhXfMap.put("plan_id", extensionPlanInfo1.getID());
                    //产线ID
                    jhXfMap.put("Line_id", extensionPlanInfo1.getMOMPRODUCTIONLINESID());
                    //生产任务分批ID（管圈）
                    jhXfMap.put("Task_id", extensionPlanInfo1.getMOMBATCHPRODUCTIONORDERID());
                    //工号
                    jhXfMap.put("Part_no", extensionPlanInfo1.getMOMJOBNUMBER());
                    //部件图号
                    jhXfMap.put("part_drawing_no", extensionPlanInfo1.getMOMPARTSDRAWINGNUMBER());
                    //零件图号
                    jhXfMap.put("DrawingNum", extensionPlanInfo1.getMOMCOMPONENTDRAWINGNO());
                    //管圈数量
                    jhXfMap.put("Num", extensionPlanInfo1.getMOMPLANQUANTITY());
                    //计划开始日期
                    jhXfMap.put("Plan_start_date", extensionPlanInfo1.getBEGINDATESTR());
                    //计划结束日期
                    jhXfMap.put("Plan_end_date", extensionPlanInfo1.getENDDATESTR());
                    //计划班次
                    jhXfMap.put("classes", extensionPlanInfo1.getMOMCLASSESNAME());
                    //任务顺序
                    jhXfMap.put("WeldSequence", extensionPlanInfo1.getSEQUENCENO());
                    //开始时间
                    jhXfMap.put("StartTime", extensionPlanInfo1.getBEGINDATESTR());
                    //结束时间
                    jhXfMap.put("EndTime", extensionPlanInfo1.getENDDATESTR());
                    //派工单明细表ID
                    jhXfMap.put("Order_id", extensionPlanInfo1.getMOMDISPATCHINGDETAILORDERID());
                    //======================================================================================================
                    //根据拼法id,查询拼法明细
                    String momspellingid = extensionPlanInfo1.getMOMSPELLINGID();
                    StringBuilder sql_PF = PartSchedulingSql.findPfMx(momspellingid);
                    List<DgMomPtLxwlglljpfbmx> pfmxList = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfbmx.class, sql_PF.toString());
                    List<Object> splicingList = new ArrayList();
                    if (pfmxList != null && pfmxList.size() > 0) {
                        for (DgMomPtLxwlglljpfbmx dgMomPtLxwlglljpfbmx : pfmxList) {
                            Map<String, Object> pfmxMap = new HashMap<>();
                            //管段分批ID（拼接绑定）
                            pfmxMap.put("Task_id", dgMomPtLxwlglljpfbmx.getID());
                            //管段号（1段、2段、3段）
                            pfmxMap.put("PipeSegNum", dgMomPtLxwlglljpfbmx.getMOMSERIALNUMBER());
                            BigDecimal momlength = dgMomPtLxwlglljpfbmx.getMOMLENGTH();
                            //是否长管(0是1否0否1是)
                            pfmxMap.put("isLong", momlength.intValue() > 1000 ? 0 : 1);
                            //生产订单分批号（管段）(特殊逻辑)
                            StringBuilder sql_scdd = PartSchedulingSql.findMomComponentBatchOrderListSqlBySx(
                                    dgMomPtLxwlglljpfbmx.getMOMPLJLBID(),
                                    dgMomPtLxwlglljpfbmx.getMOMMATERIAL(),
                                    dgMomPtLxwlglljpfbmx.getMOMSPECIFICATION(),
                                    dgMomPtLxwlglljpfbmx.getMOMLENGTH(),
                                    dgMomPtLxwlglljpfbmx.getMOMLEFTCHAMFER(),
                                    dgMomPtLxwlglljpfbmx.getMOMLEFTPOLISH(),
                                    dgMomPtLxwlglljpfbmx.getMOMLEFTINSIDEBORING(),
                                    dgMomPtLxwlglljpfbmx.getMOMLEFTNECKING(),
                                    dgMomPtLxwlglljpfbmx.getMOMLEFTWELD(),
                                    dgMomPtLxwlglljpfbmx.getMOMRIGHTCHAMFER(),
                                    dgMomPtLxwlglljpfbmx.getMOMRIGHTPOLISH(),
                                    dgMomPtLxwlglljpfbmx.getMOMRIGHTINSIDEBORING(),
                                    dgMomPtLxwlglljpfbmx.getMOMRIGHTNECKING(),
                                    dgMomPtLxwlglljpfbmx.getMOMRIGHTWELD()
                            );
                            List<DgMomComponentBatchOrderPlus> forList3 = JDBCUtils.getForList(conn, DgMomComponentBatchOrderPlus.class, sql_scdd.toString());
                            pfmxMap.put("Production_Order", "");
                            if (forList3 != null && forList3.size() > 0) {
                                //零件加工类型Id（生产订单分批ID）
                                pfmxMap.put("Production_Order", forList3.get(0).getID());
                            }
                            //零件图号
                            pfmxMap.put("DrawingNum", extensionPlanInfo1.getMOMCOMPONENTDRAWINGNO());
                            zLength += dgMomPtLxwlglljpfbmx.getMOMLENGTH().intValue();
                            //长度
                            pfmxMap.put("length", dgMomPtLxwlglljpfbmx.getMOMLENGTH());
                            //材质；
                            String momspecifications = dgMomPtLxwlglljpfbmx.getMOMSPECIFICATION();
                            //材料壁厚(mm)
                            pfmxMap.put("Wall_thickness", 0.0);
                            //材料直径(mm)
                            pfmxMap.put("outside_diameter", 0.0);
                            if (StringUtils.isNull(momspecifications)) {
                                //材料壁厚(mm)
                                pfmxMap.put("Wall_thickness", 0.0);
                                //材料直径(mm)
                                pfmxMap.put("outside_diameter", 0.0);
                            } else {
                                if (momspecifications.contains("×")) {
                                    momspecifications = momspecifications.replace("φ", "");
                                    //材料直径(mm)
                                    pfmxMap.put("outside_diameter", new BigDecimal(momspecifications.split("×")[0] + "").doubleValue());
                                    //材料壁厚(mm)
                                    pfmxMap.put("Wall_thickness", new BigDecimal(momspecifications.split("×")[1] + "").doubleValue());
                                }
                            }
                            //原材料材质
                            pfmxMap.put("materia_quality", dgMomPtLxwlglljpfbmx.getMOMMATERIAL());
                            //左坡口形式
                            pfmxMap.put("Left_slope", dgMomPtLxwlglljpfbmx.getMOMLEFTCHAMFER());
                            //左磨光
                            pfmxMap.put("Left_polishing", dgMomPtLxwlglljpfbmx.getMOMLEFTPOLISH());
                            //左内镗
                            pfmxMap.put("Left_inner", dgMomPtLxwlglljpfbmx.getMOMLEFTINSIDEBORING());
                            //左缩口
                            pfmxMap.put("Left_necking", dgMomPtLxwlglljpfbmx.getMOMLEFTNECKING());
                            //右坡口形式
                            pfmxMap.put("Right_slope", dgMomPtLxwlglljpfbmx.getMOMRIGHTCHAMFER());
                            //右磨光
                            pfmxMap.put("Right_polishing", dgMomPtLxwlglljpfbmx.getMOMRIGHTPOLISH());
                            //右内镗
                            pfmxMap.put("Right_inner", dgMomPtLxwlglljpfbmx.getMOMRIGHTINSIDEBORING());
                            //右缩口
                            pfmxMap.put("Right_necking", dgMomPtLxwlglljpfbmx.getMOMRIGHTNECKING());
                            splicingList.add(pfmxMap);
                        }
                        jhXfMap.put("Splicing", splicingList);
                    }
                    //接长总长度，单位mm(),查询拼法明细，把长度累加
                    jhXfMap.put("Length", zLength);
                    mapList.add(jhXfMap);
                }

            }
            conn.commit();
            return AjaxResult.success("操作成功！", mapList);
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
     * 自动组焊线任务（SCADA上位机）
     * 机焊任务报工
     */
    public synchronized AjaxResult scadaReportWorkToMom(ScadaReportWorkToMom scadareportworktomom) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);


            syslog.info(">>>>>>>>>>>>>>>>>>>>>>SCADA机焊任务报工开始");
            StringBuilder info = new StringBuilder("");
            info.append("接长计划ID：");
            info.append(scadareportworktomom.getPlan_id() + ",");
            //=================================================================参数解析;
            checkReportWorkParam(scadareportworktomom);

            List<Map<String, Object>> weldingList = null;
            if(scadareportworktomom.getWelding() != null &&  scadareportworktomom.getWelding().size() > 0){
                weldingList = scadareportworktomom.getWelding();
                //排序；welding_order 焊缝顺序号;
                // 按照 welding_order 升序排序
                Collections.sort(weldingList, new Comparator<Map<String, Object>>() {
                    @Override
                    public int compare(Map<String, Object> o1, Map<String, Object> o2) {
                        Integer order1 = (Integer) o1.get("welding_order");
                        Integer order2 = (Integer) o2.get("welding_order");
                        return order1.compareTo(order2);
                    }
                });
            }




            //集控报工完成时间
            //"endtime": "2024/4/20 11:22:34",
            Date endtime = dateFormat.parse(scadareportworktomom.getEndtime());

            String qqcs = JSONUtils.obj2Json(scadareportworktomom);

            //查询派工单明细信息；
            String order_id = scadareportworktomom.getOrder_id();
            StringBuilder dispatchOrderDetailSql = AssemblyPlanSql.findDispatchOrderDetailByID(order_id);
            DgMomptdispatchorderdetail instance1 = JDBCUtils.getInstance(conn, DgMomptdispatchorderdetail.class, dispatchOrderDetailSql.toString());
            if (instance1 == null || instance1.getID() == null) {
                throwException("班计划找不到!!!", -1);
            }

            //查询物料信息;
            StringBuilder wl = ExtensionPlanSql.findWlInfo(scadareportworktomom);
            ExtensionPlanInfo instance2 = JDBCUtils.getInstance(conn, ExtensionPlanInfo.class, wl.toString());


            //走派工单报工的逻辑;
            DgMomBgRecords dgMomBgRecords1 = new DgMomBgRecords();
            dgMomBgRecords1.setID(UUID.randomUUID().toString());
            //操作人
            dgMomBgRecords1.setMOMPEPORTINGWORKER(LoginPersonInfo.getLoginPersonInfo());
            //操作时间
            dgMomBgRecords1.setMOMENDTIME(new java.sql.Date(new Date().getTime()));
            //派工单明细ID
            dgMomBgRecords1.setMOMDISPATCHORDERDETAIL(scadareportworktomom.getOrder_id());
            //部件ID
            dgMomBgRecords1.setMOMPARTID(null);
            //报工数量
            dgMomBgRecords1.setMOMCOMPLETEDQUANTNO(scadareportworktomom.getNum() + "");
            //班次
            dgMomBgRecords1.setMOMCLASSESID(instance1.getTEAMCLASSES());
            //零件订单分批id
            dgMomBgRecords1.setMOMPARTORDER(instance1.getBATCHCOMPONENTORDERID());
            //派工单ID
            dgMomBgRecords1.setMOMDISPATCHORDER(instance1.getDISPATCHORDERID());



            //自动焊报工参数记录
            List<WeldingDetails> weldingdetails = scadareportworktomom.getWelding_des();
            //==========================================================================
            if (weldingdetails != null && weldingdetails.size() > 0) {
                for (WeldingDetails weldingdetail : weldingdetails) {
                    Integer welding_order = weldingdetail.getWelding_order();
                    List<WeldingProcess> weldingprocess = weldingdetail.getWelding_process();
                    for (WeldingProcess weldingProcess : weldingprocess) {
                        String gather_time = weldingProcess.getGather_time();
                        String parameter = weldingProcess.getParameter();
                        String parameter_values = weldingProcess.getParameter_values();
                        DgMomZdhBg dgmomzdhbg = new DgMomZdhBg();
                        dgmomzdhbg.setID(UUID.randomUUID().toString());
                        //报工记录ID
                        dgmomzdhbg.setMOMBGJLID(dgMomBgRecords1.getID());
                        //操作人
                        dgmomzdhbg.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
                        //操作时间
                        dgmomzdhbg.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
                        //焊口顺序号
                        dgmomzdhbg.setMOMWELDINGORDER(welding_order + "");
                        //采集时间
                        dgmomzdhbg.setMOMGATHERTIME(gather_time);
                        //参数名称
                        dgmomzdhbg.setMOMPARAMETER(parameter);
                        //采集值
                        dgmomzdhbg.setMOMPARAMETERVALUES(parameter_values);
                        dgmomzdhbg.setMOMDATASTATE("0");
                        //执行保存===========================================================================================
                        StringBuilder saveSql = AssemblyPlanSql.saveDgMomzdhbg();
                        int update = JDBCUtils.update(conn, saveSql.toString(),
                                dgmomzdhbg.getID(), dgmomzdhbg.getMOMBGJLID(),
                                dgmomzdhbg.getMOMCREATEEDIT_CREATEDBY(),
                                dgmomzdhbg.getMOMCREATEEDIT_CREATEDON(),
                                dgmomzdhbg.getMOMWELDINGORDER(), dgmomzdhbg.getMOMGATHERTIME(),
                                dgmomzdhbg.getMOMPARAMETER(), dgmomzdhbg.getMOMPARAMETERVALUES(), dgmomzdhbg.getMOMDATASTATE());
                        if (update == 0) {
                            throwException("自动焊报工,参数记录保存异常!", -1);
                        }
                    }
                }
            }

            //============================================更新单据状态====================================================
            //更新派工单明细的完成数量;
            String wcs = scadareportworktomom.getNum() + "";
            Double dispatchnumber = instance1.getDISPATCHNUMBER().doubleValue();
            BigDecimal reportqty = new BigDecimal("0");
            if (instance1.getREPORTQTY() != null) {
                reportqty = instance1.getREPORTQTY();
            }
            Double aDouble = MathUtil.addPlus(wcs, reportqty, 2);
            String productionstatus = "0";

            if (aDouble.doubleValue() > dispatchnumber.doubleValue()) {
                throwException("报工数量异常，报超了!", -1);
            }


            if (dispatchnumber.doubleValue() == aDouble.doubleValue()) {
                //完工
                productionstatus = "2";
            } else {
                //生产中；
                productionstatus = "1";
            }

            //更新派工单明细状态;
            StringBuilder sql_update_order = AssemblyPlanSql.updateDispatchOrderBgSchedule();
            int update = JDBCUtils.update(conn, sql_update_order.toString(), productionstatus, new BigDecimal(aDouble.intValue()), scadareportworktomom.getOrder_id());
            if (update == 0) {
                throwException("更新派工单明细状态失败！", -1);
            }

            //=========================================================================================================================
            //查询派工单的信息；
            StringBuilder sqlDisPatchOrder = AssemblyPlanSql.queryDispatchOrderInfo(instance1.getDISPATCHORDERID());
            DispatchOrderSettleAccount disinstance = JDBCUtils.getInstance(conn, DispatchOrderSettleAccount.class, sqlDisPatchOrder.toString());
            if (disinstance == null || disinstance.getID() == null) {
                throwException("派工单找不到!", -1);
            }
            BigDecimal qty = disinstance.getQTY();
            BigDecimal finishednum = disinstance.getFINISHEDNUM();
            if (finishednum == null) {
                finishednum = new BigDecimal("0");
            }
            Double aDouble1 = MathUtil.addPlus(wcs, finishednum, 2);
            String productionstatus_dis = "0";
            if (qty.intValue() == aDouble1.intValue()) {
                productionstatus_dis = "2";
            } else {
                productionstatus_dis = "1";
            }
            //更新派工单的报工数量和生产状态
            StringBuilder sql_update_dis = AssemblyPlanSql.updateDispatchOrderBgSchedule1();
            int update2 = JDBCUtils.update(conn, sql_update_dis.toString(), productionstatus_dis, aDouble1, instance1.getDISPATCHORDERID());
            if (update2 == 0) {
                throwException("更新派工单状态失败！", -1);
            }
            //=============================接长计划更新；接长计划更新；接长计划更新；==================================================================
            //查询接长计划；
            ExtensionPlanInfo extensionPlanInfo = new ExtensionPlanInfo();
            extensionPlanInfo.setID(scadareportworktomom.getPlan_id());
            //报工量
            Integer num = scadareportworktomom.getNum();
            StringBuilder jcsql = ExtensionPlanSql.findExtensionPlanSqlWXF(extensionPlanInfo);
            List<ExtensionPlanInfo> forList = JDBCUtils.getForList(conn, ExtensionPlanInfo.class, jcsql.toString());
            if (forList == null) {
                throwException("接长计划查不到！", -1);
            }
            BigDecimal momplanquantity = forList.get(0).getMOMPLANQUANTITY();
            BigDecimal momcompletequantity = forList.get(0).getMOMCOMPLETEQUANTITY();
            //0: 未开始,1: 生产中,2: 已完工,
            String momstatus = "0";
            if (momcompletequantity == null) {
                momcompletequantity = new BigDecimal("0");
                if (num > momplanquantity.intValue()) {
                    throwException("接长计划不能超报！", -1);
                }
                if (num == momplanquantity.intValue()) {
                    //完工
                    momstatus = "2";
                }
                if (num < momplanquantity.intValue()) {
                    //生产中
                    momstatus = "1";
                }
            } else if (momcompletequantity != null) {
                int num1 = num + momcompletequantity.intValue();
                if (num1 > momplanquantity.intValue()) {
                    throwException("接长计划不能超报！", -1);
                }
                if (num1 == momplanquantity.intValue()) {
                    //完工
                    momstatus = "2";
                }
                if (num1 < momplanquantity.intValue()) {
                    //生产中
                    momstatus = "1";
                }
            }
            //累计完成数；
            Integer wcs11 = num + momcompletequantity.intValue();
            //更新接长计划；
            StringBuilder updateJCjhSql = ExtensionPlanSql.updateJCjhSql(wcs11, momstatus, scadareportworktomom.getPlan_id());
            int update1 = JDBCUtils.update(conn, updateJCjhSql.toString(), wcs11, momstatus, scadareportworktomom.getPlan_id());
            if (update1 == 0) {
                throwException("更新接长计划失败！", -1);
            }

            String zzpId = UUID.randomUUID().toString();
            //============================================在制品库存；======================
            ExtensionPlanInfo extensionPlanInfo111 = forList.get(0);
            //往在制品库存表中插入数据；
            DgMomZzmKc dgMomZzmKc = new DgMomZzmKc();
            dgMomZzmKc.setID(zzpId);
            //部件图号
            dgMomZzmKc.setMOMCOMPONENTDRAWINGNO(extensionPlanInfo111.getMOMPARTSDRAWINGNUMBER());
            //创建人
            dgMomZzmKc.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
            //创建时间
            dgMomZzmKc.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(endtime.getTime()));

            dgMomZzmKc.setVERSION(new java.sql.Date(new Date().getTime()));


            dgMomZzmKc.setMOMDATASTATE("0");
            //接长形式
            dgMomZzmKc.setMOMEXTENSIONFORM(extensionPlanInfo111.getMOMSPELLINGDETAIL());
            //工号
            dgMomZzmKc.setMOMJOBNUMBER(extensionPlanInfo111.getMOMJOBNUMBER());
            //总长度
            dgMomZzmKc.setMOMLENGTH(extensionPlanInfo111.getMOMDISCHARGELENGTH());
            //零件图号
            dgMomZzmKc.setMOMPARTDRAWINGNUMBER(extensionPlanInfo111.getMOMCOMPONENTDRAWINGNO());
            //关联工序(派工单明细ID)
            dgMomZzmKc.setMOMRELATEDPROCESSES(extensionPlanInfo111.getMOMRELATEDPROCESSES());


            //物料类型-0: 原材料,1: 在制品,
            dgMomZzmKc.setMOMMATERIALTYPE("1");
            //数量
            dgMomZzmKc.setMOMNUMBER(new BigDecimal(num + ""));
            //接长计划ID
            dgMomZzmKc.setMOMBY1(extensionPlanInfo.getID());
            //报工人(关联GspUser : 用户 的ID)
            dgMomZzmKc.setMOMREPORTINGWORKERS(LoginPersonInfo.getLoginPersonInfo());
            //零件名称
            dgMomZzmKc.setCOMPONENTDRAWINGNAME(null);
            //dgMomZzmKc
            //物料形式-0: 机焊后管圈,1: 弯管后管圈,2: 装配管屏,3: 热处理管屏,4: 水压管屏,5: 油包管屏,6: 备料管段,
            dgMomZzmKc.setMOMMATERIALFORM("0");
            //物料状态-0: 未使用,1: 使用中,2: 已使用,
            dgMomZzmKc.setMOMMATERIALSTATE("0");

            dgMomZzmKc.setMOMBATCHPRODUCTIONORDERID(instance1.getBATCHCOMPONENTORDERID());

            dgMomZzmKc.setMOMMATERIALID(instance2.getID());

            //产线id
            dgMomZzmKc.setMOMLINEID(scadareportworktomom.getLine_id());


            if(StringUtils.isNotEmpty(scadareportworktomom.getBbyy())){

                dgMomZzmKc.setMOMBY16(scadareportworktomom.getBbyy());
            }else {
                dgMomZzmKc.setMOMBY16("正常报工");
            }



            //String barcode666 = "";
            if (!scadareportworktomom.getBarcode().contains(",")) {
                //就1个码；
                //头码
                dgMomZzmKc.setMOMTUBECOILTAILCODE(scadareportworktomom.getBarcode());
                //未码
                dgMomZzmKc.setMOMTUBECOILTOPCODE(scadareportworktomom.getBarcode());
                //barcode666 = scadareportworktomom.getBarcode();
            } else {
                //包含,
                String[] split = scadareportworktomom.getBarcode().split(",");
                if (split.length == 1) {
                    //就1个码；
                    //头码
                    dgMomZzmKc.setMOMTUBECOILTAILCODE(split[0]);
                    //未码
                    dgMomZzmKc.setMOMTUBECOILTOPCODE(split[0]);
                    //barcode666 = split[0];
                }
                if (split.length == 2) {
                    //就2个码；
                    //头码
                    dgMomZzmKc.setMOMTUBECOILTAILCODE(split[0].trim().isEmpty() ? split[1] : split[0]);
                    //未码
                    dgMomZzmKc.setMOMTUBECOILTOPCODE(split[1].trim().isEmpty() ? split[0] : split[1]);
                    //barcode666 = dgMomZzmKc.getMOMTUBECOILTOPCODE();
                }
            }



//            //工号 、部件图号、零件图号、连续段号、拼法ID
//            //条码不能重复(头码不能重复，未码不能重复，头尾码颠倒也不允许)
//            StringBuilder tmchecksql666 = AssemblyPlanSql.findBarcodeCF2(dgMomZzmKc.getMOMTUBECOILTOPCODE(),dgMomZzmKc.getMOMTUBECOILTAILCODE(),dgMomZzmKc);
//            List<DgMomZzmKc> forList666 = JDBCUtils.getForList(conn, DgMomZzmKc.class, tmchecksql666.toString());
//            if(forList666 != null && forList666.size() > 0){
//                throwException("报工失败，条码重复!!!", -1);
//            }

            //条码不能重复(头码不能重复，未码不能重复，头尾码颠倒也不允许)
            StringBuilder tmchecksql666 = AssemblyPlanSql.findBarcodeCF(dgMomZzmKc.getMOMTUBECOILTOPCODE(),dgMomZzmKc.getMOMTUBECOILTAILCODE(),dgMomZzmKc);
            List<DgMomZzmKc> forList666 = JDBCUtils.getForList(conn, DgMomZzmKc.class, tmchecksql666.toString());
            if(forList666 != null && forList666.size() > 0){
                throwException("报工失败，条码重复!!!", -1);
            }
            String gz_all_code = dgMomZzmKc.getMOMTUBECOILTOPCODE() + "," + dgMomZzmKc.getMOMTUBECOILTAILCODE();
            dgMomZzmKc.setMOMBY3(gz_all_code);
            dgMomZzmKc.setMOMBY4(qqcs);


            //头码
            dgMomBgRecords1.setMOMHEADERCODE(dgMomZzmKc.getMOMTUBECOILTOPCODE());
            //未码
            dgMomBgRecords1.setMOMTAILCODE(dgMomZzmKc.getMOMTUBECOILTAILCODE());
            //在制品id
            dgMomBgRecords1.setMOMBY11(zzpId);

            //插入操作;//封装报工记录信息
            StringBuilder sql = AssemblyPlanSql.insertDgMomBgRecordsSql(dgMomBgRecords1);
            int update3 = JDBCUtils.update(conn, sql.toString(),
                    dgMomBgRecords1.getID(), dgMomBgRecords1.getMOMPEPORTINGWORKER(), dgMomBgRecords1.getMOMENDTIME(),
                    dgMomBgRecords1.getMOMDISPATCHORDER(), dgMomBgRecords1.getMOMPARTID(), dgMomBgRecords1.getMOMCOMPLETEDQUANTNO(),
                    dgMomBgRecords1.getMOMDISPATCHORDERDETAIL(), dgMomBgRecords1.getMOMBY2(), dgMomBgRecords1.getMOMCLASSESID(),
                    dgMomBgRecords1.getMOMPARTORDER(), dgMomBgRecords1.getMOMHEADERCODE(),
                    dgMomBgRecords1.getMOMTAILCODE(),dgMomBgRecords1.getMOMBY11());
            if (update3 == 0) {
                throwException("新增报工记录SQL异常!", -1);
            }


            //========================================焊缝任务,焊缝任务====================================================
            ExtensionPlanInfo extensionPlanInfo222 = forList.get(0);
            //获取焊缝任务信息;
            String momspellingid = extensionPlanInfo222.getMOMSPELLINGID();
            info.append("拼法主表ID：");
            info.append(momspellingid + ",");
            //根据拼法ID，查询拼法明细;
            StringBuilder pfMxSql = ExtensionPlanSql.findPfMxListByID(momspellingid, "asc", null);
            List<DgMomPtLxwlglljpfbmx> forList222 = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfbmx.class, pfMxSql.toString());
            ////////////////////////////////////////////////////////////////////////////////////////////////////////////
            //判断是否触发探伤任务;
            if (extensionPlanInfo222.getMOMFLAWDETECTIONVERIFICATION() != null) {
                if (extensionPlanInfo222.getMOMFLAWDETECTIONVERIFICATION().equals("0")) {
                    //必须触发探伤任务；
                    List<DgMomgllxwlglljpfbmx> dgMomgllxwlglljpfbmxList = new ArrayList<>();
                    if (forList222 != null && forList222.size() > 1) {
                        //生成焊接关系;
                        for (int j = 0; j < forList222.size(); j++) {
                            DgMomPtLxwlglljpfbmx dgMomPtLxwlglljpfbmx1 = forList222.get(j);
                            DgMomPtLxwlglljpfbmx dgMomPtLxwlglljpfbmx2 = forList222.get(j + 1);
                            DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx = new DgMomgllxwlglljpfbmx();
                            dgMomgllxwlglljpfbmx.setHKWZXH(dgMomPtLxwlglljpfbmx1.getMOMSERIALNUMBER());
                            //材质
                            dgMomgllxwlglljpfbmx.setMOMMATERIAL1(dgMomPtLxwlglljpfbmx1.getMOMMATERIAL());
                            dgMomgllxwlglljpfbmx.setMOMMATERIAL2(dgMomPtLxwlglljpfbmx2.getMOMMATERIAL());
                            //规格
                            dgMomgllxwlglljpfbmx.setMOMSPECIFICATION1(dgMomPtLxwlglljpfbmx1.getMOMSPECIFICATION());
                            dgMomgllxwlglljpfbmx.setMOMSPECIFICATION2(dgMomPtLxwlglljpfbmx2.getMOMSPECIFICATION());
                            //坡口(倒角形式)
                            dgMomgllxwlglljpfbmx.setMOMLEFTCHAMFER1(dgMomPtLxwlglljpfbmx1.getMOMRIGHTCHAMFER()); //右坡口
                            //焊口
                            dgMomgllxwlglljpfbmx.setMOMLEFTWELD1(dgMomPtLxwlglljpfbmx1.getMOMRIGHTWELD()); //右焊口
                            dgMomgllxwlglljpfbmxList.add(dgMomgllxwlglljpfbmx);
                            if (j == (forList222.size() - 2)) {
                                break;
                            }
                        }
                    }
                    int llhks111 = forList222.size() - 1;
                    info.append("焊缝明细数据列表长度：");
                    info.append(forList222.size() + ",");
                    info.append("理论焊口数：");
                    info.append(llhks111 + ",");
                    if (dgMomgllxwlglljpfbmxList != null && dgMomgllxwlglljpfbmxList.size() > 0) {
                        //理论生成焊口数
                        int llhks222 = dgMomgllxwlglljpfbmxList.size();
                        info.append("组合后理论焊口数：");
                        info.append(llhks222 + ",");
                        info.append("焊缝任务明细ID：");


                        int welding_order = 1;
                        for (DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx : dgMomgllxwlglljpfbmxList) {

                            Map<String, Object> weldingMap = null;
                            if(weldingList != null && weldingList.size() > 0){
                                for (Map<String, Object> map : weldingList) {
                                    Integer welding_order1 = Integer.parseInt(map.get("welding_order").toString());
                                    if(welding_order1.intValue() == welding_order){
                                        weldingMap = map;
                                    }
                                }
                            }

                            welding_order += 1;
                            List<DgMomhfmxb> forList1 = findHFInfo(conn,dgMomgllxwlglljpfbmx,extensionPlanInfo222.getMOMPLJLBID(),zzpId,weldingMap);
                            info.append(forList1.get(0).getID() + ",");
                        }
                        //查询实际生成焊口数；
                        StringBuilder tanShangSql = ExtensionPlanSql.findTanShangSql(zzpId);
                        List<DgMomllxhfb> dgMomllxhfbList = JDBCUtils.getForList(conn, DgMomllxhfb.class, tanShangSql.toString());
                        int llhks333 = 0;
                        if (dgMomllxhfbList == null || dgMomllxhfbList.size() == 0) {
                            throwException("实际生成焊口数为空！！！", -1);
                        }
                        llhks333 = dgMomllxhfbList.size();
                        info.append("焊缝探伤任务ID：");
                        String collect1111 = dgMomllxhfbList.stream().map(DgMomllxhfb::getID).collect(Collectors.joining(","));
                        info.append(collect1111 + ",");
                        info.append("实际生成焊口数：");
                        info.append(llhks333 + ",");
                        info.append("在制品ID：");
                        info.append(zzpId + ",");
                        syslog.info(">>>>>>>>>>>>>>>>>>>>>>焊接任务信息:"+info.toString());
                        if (llhks111 == llhks222 && llhks111 == llhks333) {
                            syslog.info("================焊口任务生成成功================");
                        } else {
                            throwException("实际生成焊口数与理论生成焊口数不同！！！", -1);
                        }
                    }
                }
            }
            dgMomZzmKc.setMOMBY5(info.toString());

            dgMomZzmKc.setMOMBY2("102集控");

            dgMomZzmKc.setMOMBY11(scadareportworktomom.getWeldingdirection());

            //在制品库存；
            StringBuilder insertZzpKcsql = ExtensionPlanSql.insertZzpKcsql555(dgMomZzmKc);
            int update111 = JDBCUtils.update(conn, insertZzpKcsql.toString(),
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
                    dgMomZzmKc.getMOMNUMBER(), dgMomZzmKc.getMOMBY1(), dgMomZzmKc.getMOMREPORTINGWORKERS(),
                    dgMomZzmKc.getCOMPONENTDRAWINGNAME(),
                    dgMomZzmKc.getMOMMATERIALFORM(),
                    dgMomZzmKc.getMOMMATERIALSTATE(),
                    dgMomZzmKc.getMOMBATCHPRODUCTIONORDERID(), dgMomZzmKc.getMOMMATERIALID(), dgMomZzmKc.getMOMLINEID(),
                    dgMomZzmKc.getMOMBY3(), dgMomZzmKc.getMOMBY4(), dgMomZzmKc.getMOMBY5(),dgMomZzmKc.getMOMBY6(),
                    dgMomZzmKc.getMOMBY2(),dgMomZzmKc.getMOMBY11(),dgMomZzmKc.getMOMBY16());
            if (update111 == 0) {
                throwException("在制品库存保存失败;！！！", -1);
            }
            //记录派工单的报工人及报工时间;
            toRecordsDispatchOrderReportWorkPersonnelandTime(instance1.getDISPATCHORDERID(), "SCADA上位机", conn);

            throwException("555555555555555555555555555555555555555", -1);

            conn.commit();
            return AjaxResult.success("操作成功！");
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
            syslog.info(">>>>>>>>>>>>>>>>>>>>>>SCADA机焊任务报工结束");
            JDBCUtils.closeResource(conn, null, null);
        }

    }

    private synchronized List<DgMomhfmxb> findHFInfo(Connection conn, DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx, String mompljlbid,
                                                     String zzpId,Map<String, Object> weldingMap) throws BaseException {
        //查询焊缝主表；
        StringBuilder hfb_sql = ExtensionPlanSql.findDgMomllxhfb(dgMomgllxwlglljpfbmx, mompljlbid);
        DgMomllxhfb dgmomllxhfb = JDBCUtils.getInstance(conn, DgMomllxhfb.class, hfb_sql.toString());
        if (dgmomllxhfb == null || dgmomllxhfb.getID() == null) {
            throwException("找不到焊缝任务！！！", -1);
        }
        //查询焊缝明细表；
        String id = dgmomllxhfb.getID();
        StringBuilder sql_hfmx = ExtensionPlanSql.findHfMXInfo(id);
        List<DgMomhfmxb> forList1 = JDBCUtils.getForList(conn, DgMomhfmxb.class, sql_hfmx.toString());
        if (forList1 == null || forList1.size() == 0) {
            throwException("找不到焊缝任务明细！！！", -1);
        }
        List<String> hfIdList = new ArrayList<>();

        hfIdList.add(forList1.get(0).getID());
        //触发焊缝探伤任务;
        StringBuilder tsSql = ExtensionPlanSql.toTsTaskSql(hfIdList, zzpId);
        int update22 = JDBCUtils.update(conn, tsSql.toString());
        if (update22 == 0) {
            throwException("触发焊缝探伤任务失败！！！", -1);
        }
        if(weldingMap != null){
            String welding_order = NullString(weldingMap.get("welding_order"));
            String welding_type = NullString(weldingMap.get("welding_type"));
            String gather_time = NullString(weldingMap.get("gather_time"));
            String remarks = NullString(weldingMap.get("remarks"));
            String welding_starttime = NullString(weldingMap.get("welding_starttime"));
            String welding_endtime = NullString(weldingMap.get("welding_endtime"));
            String upper_v = NullString(weldingMap.get("upper_V"));
            String lower_v = NullString(weldingMap.get("lower_V"));
            String upper_i = NullString(weldingMap.get("upper_I"));
            String lower_i = NullString(weldingMap.get("lower_I"));
            String weldingtorch_no = NullString(weldingMap.get("weldingTorch_no"));
            //更新焊缝明细的占用状态;
            StringBuilder updatHfMx = ExtensionPlanSql.updatHfMxByIds222(hfIdList.get(0),zzpId,
                    dgMomgllxwlglljpfbmx.getHKWZXH(),
                    welding_order,welding_type,gather_time,remarks,welding_starttime,welding_endtime,upper_v,lower_v,upper_i,lower_i,weldingtorch_no);
            int update33 = JDBCUtils.update(conn, updatHfMx.toString());
            if (update33 == 0) {
                throwException("更新焊缝任务占用状态异常！！！", -1);
            }
        }else{
            //更新焊缝明细的占用状态;
            StringBuilder updatHfMx = ExtensionPlanSql.updatHfMxByIds(hfIdList.get(0),zzpId,
                    dgMomgllxwlglljpfbmx.getHKWZXH());
            int update33 = JDBCUtils.update(conn, updatHfMx.toString());
            if (update33 == 0) {
                throwException("更新焊缝任务占用状态异常！！！", -1);
            }
        }
        return forList1;
    }




    private synchronized List<DgMomhfmxb> findHFInfoXN(Connection conn, DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx, String mompljlbid,
                                                     String zzpId,Map<String, Object> weldingMap) throws BaseException {
        //查询焊缝主表；
        StringBuilder hfb_sql = ExtensionPlanSql.findDgMomllxhfb(dgMomgllxwlglljpfbmx, mompljlbid);
        DgMomllxhfb dgmomllxhfb = JDBCUtils.getInstance(conn, DgMomllxhfb.class, hfb_sql.toString());
        if (dgmomllxhfb == null || dgmomllxhfb.getID() == null) {
            throwException("找不到焊缝任务！！！", -1);
        }
        //查询焊缝明细表；
        String id = dgmomllxhfb.getID();
        StringBuilder sql_hfmx = ExtensionPlanSql.findHfMXInfoXN(id);
        List<DgMomhfmxb> forList1 = JDBCUtils.getForList(conn, DgMomhfmxb.class, sql_hfmx.toString());
        if (forList1 == null || forList1.size() == 0) {
            throwException("找不到焊缝任务明细！！！", -1);
        }
        List<String> hfIdList = new ArrayList<>();

        hfIdList.add(forList1.get(0).getID());
        //触发焊缝探伤任务;
        StringBuilder tsSql = ExtensionPlanSql.toTsTaskSqlXN(hfIdList, zzpId);
        int update22 = JDBCUtils.update(conn, tsSql.toString());
        if (update22 == 0) {
            throwException("触发焊缝探伤任务失败！！！", -1);
        }
        if(weldingMap != null){
            String welding_order = NullString(weldingMap.get("welding_order"));
            String welding_type = NullString(weldingMap.get("welding_type"));
            String gather_time = NullString(weldingMap.get("gather_time"));
            String remarks = NullString(weldingMap.get("remarks"));
            String welding_starttime = NullString(weldingMap.get("welding_starttime"));
            String welding_endtime = NullString(weldingMap.get("welding_endtime"));
            String upper_v = NullString(weldingMap.get("upper_V"));
            String lower_v = NullString(weldingMap.get("lower_V"));
            String upper_i = NullString(weldingMap.get("upper_I"));
            String lower_i = NullString(weldingMap.get("lower_I"));
            String weldingtorch_no = NullString(weldingMap.get("weldingTorch_no"));
            //更新焊缝明细的占用状态;
            StringBuilder updatHfMx = ExtensionPlanSql.updatHfMxByIds222XN(hfIdList.get(0),zzpId,
                    dgMomgllxwlglljpfbmx.getHKWZXH(),
                    welding_order,welding_type,gather_time,remarks,welding_starttime,welding_endtime,upper_v,lower_v,upper_i,lower_i,weldingtorch_no);
            int update33 = JDBCUtils.update(conn, updatHfMx.toString());
            if (update33 == 0) {
                throwException("更新焊缝任务占用状态异常！！！", -1);
            }
        }else{
            //更新焊缝明细的占用状态;
            StringBuilder updatHfMx = ExtensionPlanSql.updatHfMxByIdsXN(hfIdList.get(0),zzpId,
                    dgMomgllxwlglljpfbmx.getHKWZXH());
            int update33 = JDBCUtils.update(conn, updatHfMx.toString());
            if (update33 == 0) {
                throwException("更新焊缝任务占用状态异常！！！", -1);
            }
        }
        return forList1;
    }

    private String NullString(Object welding_order) {
        if(welding_order == null || welding_order.toString().equals("")){
            return "null";
        }else{
            return welding_order.toString();
        }
    }


    /**
     * ==================================103
     * 自动组焊线任务（SCADA上位机）
     * 机焊任务报工
     */
    public synchronized AjaxResult scadaReportWorkToMom103(ScadaReportWorkToMom scadareportworktomom) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            syslog.error("===========================103机焊任务报工-----SCADA报工开始"+ dateFormat.format(new Date()));
            syslog.error("===========================103机焊任务报工-----SCADA报工开始"+ dateFormat.format(new Date()));


            StringBuilder info = new StringBuilder("");
            info.append("接长计划ID：");
            info.append(scadareportworktomom.getPlan_id() + ",");
            //=================================================================参数解析;
            checkReportWorkParam103(scadareportworktomom);
            //集控报工完成时间
            Date endtime = dateFormat103.parse(scadareportworktomom.getEndtime());
            String qqcs = JSONUtils.obj2Json(scadareportworktomom);

            String weldindex = "";

            String hfmxID = "";

            int llhks111 = 0;

            //根据接长计划查询【派工单明细表id，生产订单分批id，产线id】
            StringBuilder findJcInfo = AssemblyPlanSql.findExtensionPlanInfoById(scadareportworktomom.getPlan_id());
            ExtensionPlanInfo extensionplaninfo = JDBCUtils.getInstance(conn, ExtensionPlanInfo.class, findJcInfo.toString());
            if(extensionplaninfo == null || extensionplaninfo.getMOMBATCHPRODUCTIONORDERID() == null){
                throwException("接长计划信息查询失败!!!", -1);
            }

            String mombatchproductionorderid = extensionplaninfo.getMOMBATCHPRODUCTIONORDERID();

            //用接长计划的ID，替换批次号
            scadareportworktomom.setPlan_id(extensionplaninfo.getID());

            //赋值；
            scadareportworktomom.setTask_id(extensionplaninfo.getMOMBATCHPRODUCTIONORDERID());     //生产订单分批id
            scadareportworktomom.setOrder_id(extensionplaninfo.getMOMDISPATCHINGDETAILORDERID());  //派工单明细表id
            //scadareportworktomom.setLine_id(extensionplaninfo.getMOMPRODUCTIONLINESID());        //产线id
            checkReportWorkParamFZH103(scadareportworktomom);


            //查询派工单明细信息；
            String order_id = scadareportworktomom.getOrder_id();
            StringBuilder dispatchOrderDetailSql = AssemblyPlanSql.findDispatchOrderDetailByID(order_id);
            DgMomptdispatchorderdetail instance1 = JDBCUtils.getInstance(conn, DgMomptdispatchorderdetail.class, dispatchOrderDetailSql.toString());
            if (instance1 == null || instance1.getID() == null) {
                throwException("班计划找不到!!!", -1);
            }



//            //查询物料信息;
//            StringBuilder wl = ExtensionPlanSql.findWlInfo(scadareportworktomom);
//            ExtensionPlanInfo instance2 = JDBCUtils.getInstance(conn, ExtensionPlanInfo.class, wl.toString());


            //走派工单报工的逻辑;
            DgMomBgRecords dgMomBgRecords1 = new DgMomBgRecords();
            dgMomBgRecords1.setID(UUID.randomUUID().toString());
//            //操作人
//            dgMomBgRecords1.setMOMPEPORTINGWORKER(LoginPersonInfo.getLoginPersonInfo());

            //查询报工人的姓名和编码;
            StringBuilder userInfoSql = ExtensionPlanSql.findUserInfo(scadareportworktomom.getPeportingworkerid());
            DgMomBgRecords userInfo = JDBCUtils.getInstance(conn, DgMomBgRecords.class, userInfoSql.toString());
            if(userInfo == null || userInfo.getUSERID() == null){
                throwException("无效的报工人!!!", -1);
            }
            //操作人
            dgMomBgRecords1.setMOMPEPORTINGWORKER(userInfo.getUSERNAME());


            //操作时间
            dgMomBgRecords1.setMOMENDTIME(new java.sql.Date(new Date().getTime()));
            //派工单明细ID
            dgMomBgRecords1.setMOMDISPATCHORDERDETAIL(scadareportworktomom.getOrder_id());
            //部件ID
            dgMomBgRecords1.setMOMPARTID(null);
            //报工数量
            dgMomBgRecords1.setMOMCOMPLETEDQUANTNO(scadareportworktomom.getNum() + "");
            //班次
            dgMomBgRecords1.setMOMCLASSESID(instance1.getTEAMCLASSES());
            //零件订单分批id
            dgMomBgRecords1.setMOMPARTORDER(mombatchproductionorderid);
            //派工单ID
            dgMomBgRecords1.setMOMDISPATCHORDER(instance1.getDISPATCHORDERID());

            //接长计划id
            dgMomBgRecords1.setMOMEXTENSIONPLANID(scadareportworktomom.getPlan_id());
            //产线id
            dgMomBgRecords1.setMOMPRODUCTIONLINE(scadareportworktomom.getLine_id());
            //报工人编码
            dgMomBgRecords1.setMOMPEPORTINGWORKERCODE(userInfo.getUSERCODE());


            //自动焊报工参数记录
            List<WeldingDetails> weldingdetails = scadareportworktomom.getWelding_des();
            //==========================================================================
            if (weldingdetails != null && weldingdetails.size() > 0) {
                for (WeldingDetails weldingdetail : weldingdetails) {
                    Integer welding_order = weldingdetail.getWelding_order();
                    List<WeldingProcess> weldingprocess = weldingdetail.getWelding_process();
                    for (WeldingProcess weldingProcess : weldingprocess) {
                        String gather_time = weldingProcess.getGather_time();
                        String parameter = weldingProcess.getParameter();
                        String parameter_values = weldingProcess.getParameter_values();
                        DgMomZdhBg dgmomzdhbg = new DgMomZdhBg();
                        dgmomzdhbg.setID(UUID.randomUUID().toString());
                        //报工记录ID
                        dgmomzdhbg.setMOMBGJLID(dgMomBgRecords1.getID());
                        //操作人
                        dgmomzdhbg.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
                        //操作时间
                        dgmomzdhbg.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
                        //焊口顺序号
                        dgmomzdhbg.setMOMWELDINGORDER(welding_order + "");
                        //采集时间
                        dgmomzdhbg.setMOMGATHERTIME(gather_time);
                        //参数名称
                        dgmomzdhbg.setMOMPARAMETER(parameter);
                        //采集值
                        dgmomzdhbg.setMOMPARAMETERVALUES(parameter_values);
                        dgmomzdhbg.setMOMDATASTATE("0");
                        //执行保存===========================================================================================
                        StringBuilder saveSql = AssemblyPlanSql.saveDgMomzdhbg();
                        int update = JDBCUtils.update(conn, saveSql.toString(),
                                dgmomzdhbg.getID(), dgmomzdhbg.getMOMBGJLID(),
                                dgmomzdhbg.getMOMCREATEEDIT_CREATEDBY(),
                                dgmomzdhbg.getMOMCREATEEDIT_CREATEDON(),
                                dgmomzdhbg.getMOMWELDINGORDER(), dgmomzdhbg.getMOMGATHERTIME(),
                                dgmomzdhbg.getMOMPARAMETER(), dgmomzdhbg.getMOMPARAMETERVALUES(), dgmomzdhbg.getMOMDATASTATE());
                        if (update == 0) {
                            throwException("自动焊报工,参数记录保存异常!", -1);
                        }
                    }
                }
            }

            //============================================更新单据状态====================================================
            //更新派工单明细的完成数量;
            String wcs = scadareportworktomom.getNum() + "";
            Double dispatchnumber = instance1.getDISPATCHNUMBER().doubleValue();
            BigDecimal reportqty = new BigDecimal("0");
            if (instance1.getREPORTQTY() != null) {
                reportqty = instance1.getREPORTQTY();
            }
            Double aDouble = MathUtil.addPlus(wcs, reportqty, 2);
            String productionstatus = "0";

            if (aDouble.doubleValue() > dispatchnumber.doubleValue()) {
                throwException("接长计划绑定的报工数量异常，报超了!", -1);
            }


            if (dispatchnumber.doubleValue() == aDouble.doubleValue()) {
                //完工
                productionstatus = "2";
            } else {
                //生产中；
                productionstatus = "1";
            }

            //更新派工单明细状态;
            StringBuilder sql_update_order = AssemblyPlanSql.updateDispatchOrderBgSchedule();
            int update = JDBCUtils.update(conn, sql_update_order.toString(), productionstatus, new BigDecimal(aDouble.intValue()), scadareportworktomom.getOrder_id());
            if (update == 0) {
                throwException("更新派工单明细状态失败！", -1);
            }


            //=========================================================================================================================
            if(instance1.getBATCHCOMPONENTORDERID() != null){
                //查询派工单的信息；
                StringBuilder sqlDisPatchOrder = AssemblyPlanSql.queryDispatchOrderInfo(instance1.getDISPATCHORDERID());
                DispatchOrderSettleAccount disinstance = JDBCUtils.getInstance(conn, DispatchOrderSettleAccount.class, sqlDisPatchOrder.toString());
                if (disinstance == null || disinstance.getID() == null) {
                    throwException("派工单找不到!", -1);
                }
                BigDecimal qty = disinstance.getQTY();
                BigDecimal finishednum = disinstance.getFINISHEDNUM();
                if (finishednum == null) {
                    finishednum = new BigDecimal("0");
                }
                Double aDouble1 = MathUtil.addPlus(wcs, finishednum, 2);
                String productionstatus_dis = "0";
                if (qty.intValue() == aDouble1.intValue()) {
                    productionstatus_dis = "2";
                } else {
                    productionstatus_dis = "1";
                }
                //更新派工单的报工数量和生产状态
                StringBuilder sql_update_dis = AssemblyPlanSql.updateDispatchOrderBgSchedule1();
                int update2 = JDBCUtils.update(conn, sql_update_dis.toString(), productionstatus_dis, aDouble1, instance1.getDISPATCHORDERID());
                if (update2 == 0) {
                    throwException("更新派工单状态失败！", -1);
                }
            }

            //=============================接长计划更新；接长计划更新；接长计划更新；==================================================================
            //查询接长计划；
            ExtensionPlanInfo extensionPlanInfo = new ExtensionPlanInfo();
            extensionPlanInfo.setID(scadareportworktomom.getPlan_id());
            //报工量
            Integer num = scadareportworktomom.getNum();
            StringBuilder jcsql = ExtensionPlanSql.findExtensionPlanSqlWXF103(extensionPlanInfo);
            List<ExtensionPlanInfo> forList = JDBCUtils.getForList(conn, ExtensionPlanInfo.class, jcsql.toString());
            if (forList == null) {
                throwException("接长计划查不到！", -1);
            }
            BigDecimal momplanquantity = forList.get(0).getMOMPLANQUANTITY();
            BigDecimal momcompletequantity = forList.get(0).getMOMCOMPLETEQUANTITY();
            //0: 未开始,1: 生产中,2: 已完工,
            String momstatus = "0";
            if (momcompletequantity == null) {
                momcompletequantity = new BigDecimal("0");
                if (num > momplanquantity.intValue()) {
                    throwException("接长计划不能超报！", -1);
                }
                if (num == momplanquantity.intValue()) {
                    //完工
                    momstatus = "2";
                }
                if (num < momplanquantity.intValue()) {
                    //生产中
                    momstatus = "1";
                }
            } else if (momcompletequantity != null) {
                int num1 = num + momcompletequantity.intValue();
                if (num1 > momplanquantity.intValue()) {
                    throwException("接长计划不能超报！", -1);
                }
                if (num1 == momplanquantity.intValue()) {
                    //完工
                    momstatus = "2";
                }
                if (num1 < momplanquantity.intValue()) {
                    //生产中
                    momstatus = "1";
                }
            }
            //累计完成数；
            Integer wcs11 = num + momcompletequantity.intValue();
            //更新接长计划；
            StringBuilder updateJCjhSql = ExtensionPlanSql.updateJCjhSql(wcs11, momstatus, scadareportworktomom.getPlan_id());
            int update1 = JDBCUtils.update(conn, updateJCjhSql.toString(), wcs11, momstatus, scadareportworktomom.getPlan_id());
            if (update1 == 0) {
                throwException("更新接长计划失败！", -1);
            }

            String zzpId = UUID.randomUUID().toString();
            //============================================在制品库存；======================
            ExtensionPlanInfo extensionPlanInfo111 = forList.get(0);
            //往在制品库存表中插入数据；
            DgMomZzmKc dgMomZzmKc = new DgMomZzmKc();
            dgMomZzmKc.setID(zzpId);
            //部件图号
            dgMomZzmKc.setMOMCOMPONENTDRAWINGNO(extensionPlanInfo111.getMOMPARTSDRAWINGNUMBER());
            //创建人
            dgMomZzmKc.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
            //创建时间
            dgMomZzmKc.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(endtime.getTime()));

            dgMomZzmKc.setVERSION(new java.sql.Date(new Date().getTime()));


            dgMomZzmKc.setMOMDATASTATE("0");
            //接长形式
            dgMomZzmKc.setMOMEXTENSIONFORM(extensionPlanInfo111.getMOMSPELLINGDETAIL());
            //工号
            dgMomZzmKc.setMOMJOBNUMBER(extensionPlanInfo111.getMOMJOBNUMBER());
            //总长度
            dgMomZzmKc.setMOMLENGTH(extensionPlanInfo111.getMOMDISCHARGELENGTH());
            //零件图号
            dgMomZzmKc.setMOMPARTDRAWINGNUMBER(extensionPlanInfo111.getMOMCOMPONENTDRAWINGNO());
            //关联工序(派工单明细ID)
            dgMomZzmKc.setMOMRELATEDPROCESSES(extensionPlanInfo111.getMOMRELATEDPROCESSES());


            //物料类型-0: 原材料,1: 在制品,
            dgMomZzmKc.setMOMMATERIALTYPE("1");
            //数量
            dgMomZzmKc.setMOMNUMBER(new BigDecimal(num + ""));
            //接长计划ID
            dgMomZzmKc.setMOMBY1(extensionPlanInfo.getID());
            //报工人(关联GspUser : 用户 的ID)
            dgMomZzmKc.setMOMREPORTINGWORKERS(LoginPersonInfo.getLoginPersonInfo());
            //零件名称
            dgMomZzmKc.setCOMPONENTDRAWINGNAME(null);
            //dgMomZzmKc
            //物料形式-0: 机焊后管圈,1: 弯管后管圈,2: 装配管屏,3: 热处理管屏,4: 水压管屏,5: 油包管屏,6: 备料管段,
            dgMomZzmKc.setMOMMATERIALFORM("0");
            //物料状态-0: 未使用,1: 使用中,2: 已使用,
            dgMomZzmKc.setMOMMATERIALSTATE("0");

            dgMomZzmKc.setMOMBATCHPRODUCTIONORDERID(mombatchproductionorderid);

            //dgMomZzmKc.setMOMMATERIALID(instance2.getID());

            //产线id
            dgMomZzmKc.setMOMLINEID(scadareportworktomom.getLine_id());


            //String barcode666 = "";
            if (!scadareportworktomom.getBarcode().contains(",")) {
                //就1个码；
                //头码
                dgMomZzmKc.setMOMTUBECOILTAILCODE(scadareportworktomom.getBarcode());
                //未码
                dgMomZzmKc.setMOMTUBECOILTOPCODE(scadareportworktomom.getBarcode());
                //barcode666 = scadareportworktomom.getBarcode();
            } else {
                //包含,
                String[] split = scadareportworktomom.getBarcode().split(",");
                if (split.length == 1) {
                    //就1个码；
                    //头码
                    dgMomZzmKc.setMOMTUBECOILTAILCODE(split[0]);
                    //未码
                    dgMomZzmKc.setMOMTUBECOILTOPCODE(split[0]);
                    //barcode666 = split[0];
                }
                if (split.length == 2) {
                    //就2个码；
                    //头码
                    dgMomZzmKc.setMOMTUBECOILTAILCODE(split[0].trim().isEmpty() ? split[1] : split[0]);
                    //未码
                    dgMomZzmKc.setMOMTUBECOILTOPCODE(split[1].trim().isEmpty() ? split[0] : split[1]);
                    //barcode666 = dgMomZzmKc.getMOMTUBECOILTOPCODE();
                }
            }



//            //工号 、部件图号、零件图号、连续段号、拼法ID
//            //条码不能重复(头码不能重复，未码不能重复，头尾码颠倒也不允许)
//            StringBuilder tmchecksql666 = AssemblyPlanSql.findBarcodeCF2(dgMomZzmKc.getMOMTUBECOILTOPCODE(),dgMomZzmKc.getMOMTUBECOILTAILCODE(),dgMomZzmKc);
//            List<DgMomZzmKc> forList666 = JDBCUtils.getForList(conn, DgMomZzmKc.class, tmchecksql666.toString());
//            if(forList666 != null && forList666.size() > 0){
//                throwException("报工失败，条码重复!!!", -1);
//            }

            //条码不能重复(头码不能重复，未码不能重复，头尾码颠倒也不允许)
            StringBuilder tmchecksql666 = AssemblyPlanSql.findBarcodeCF103(dgMomZzmKc.getMOMTUBECOILTOPCODE(),dgMomZzmKc.getMOMTUBECOILTAILCODE(),dgMomZzmKc);
            List<DgMomZzmKc> forList666 = JDBCUtils.getForList(conn, DgMomZzmKc.class, tmchecksql666.toString());
            if(forList666 != null && forList666.size() > 0){
                throwException("报工失败，条码重复!!!", -1);
            }

            String gz_all_code = dgMomZzmKc.getMOMTUBECOILTOPCODE() + "," + dgMomZzmKc.getMOMTUBECOILTAILCODE();
            dgMomZzmKc.setMOMBY3(gz_all_code);
            dgMomZzmKc.setMOMBY4(qqcs);


            //头码
            dgMomBgRecords1.setMOMHEADERCODE(dgMomZzmKc.getMOMTUBECOILTOPCODE());
            //未码
            dgMomBgRecords1.setMOMTAILCODE(dgMomZzmKc.getMOMTUBECOILTAILCODE());
            //在制品id
            dgMomBgRecords1.setMOMBY11(zzpId);

            //插入操作;//封装报工记录信息
            StringBuilder sql = AssemblyPlanSql.insertDgMomBgRecordsSql103(dgMomBgRecords1);
            int update3 = JDBCUtils.update(conn, sql.toString(),
                    dgMomBgRecords1.getID(), dgMomBgRecords1.getMOMPEPORTINGWORKER(), dgMomBgRecords1.getMOMENDTIME(),
                    dgMomBgRecords1.getMOMDISPATCHORDER(), dgMomBgRecords1.getMOMPARTID(), dgMomBgRecords1.getMOMCOMPLETEDQUANTNO(),
                    dgMomBgRecords1.getMOMDISPATCHORDERDETAIL(), dgMomBgRecords1.getMOMBY2(), dgMomBgRecords1.getMOMCLASSESID(),
                    dgMomBgRecords1.getMOMPARTORDER(), dgMomBgRecords1.getMOMHEADERCODE(),
                    dgMomBgRecords1.getMOMTAILCODE(),dgMomBgRecords1.getMOMBY11(),
                    dgMomBgRecords1.getMOMPRODUCTIONLINE(),dgMomBgRecords1.getMOMEXTENSIONPLANID(),dgMomBgRecords1.getMOMPEPORTINGWORKERCODE());
            if (update3 == 0) {
                throwException("新增报工记录SQL异常!", -1);
            }


            //========================================焊缝任务,焊缝任务====================================================
            ExtensionPlanInfo extensionPlanInfo222 = forList.get(0);
            //获取焊缝任务信息;
            String momspellingid = extensionPlanInfo222.getMOMSPELLINGID();


            info.append("拼法主表ID：");
            info.append(momspellingid + ",");

            String momisstandardend = null;

            //根据拼法ID，查询拼法明细;
            StringBuilder pfMxSql = ExtensionPlanSql.findPfMxListByID(momspellingid, "asc", null);
            List<DgMomPtLxwlglljpfbmx> forList222 = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfbmx.class, pfMxSql.toString());
            ////////////////////////////////////////////////////////////////////////////////////////////////////////////
            //判断是否触发探伤任务;
            if (extensionPlanInfo222.getMOMFLAWDETECTIONVERIFICATION() != null) {
                if (extensionPlanInfo222.getMOMFLAWDETECTIONVERIFICATION().equals("0")) {
                    //是否基准段（0：否，1：是）
                    momisstandardend = forList222.get(0).getMOMISSTANDARDEND();
                    //必须触发探伤任务；
                    List<DgMomgllxwlglljpfbmx> dgMomgllxwlglljpfbmxList = new ArrayList<>();
                    if (forList222 != null && forList222.size() > 1) {
                        //生成焊接关系;
                        for (int j = 0; j < forList222.size(); j++) {
                            DgMomPtLxwlglljpfbmx dgMomPtLxwlglljpfbmx1 = forList222.get(j);
                            DgMomPtLxwlglljpfbmx dgMomPtLxwlglljpfbmx2 = forList222.get(j + 1);
                            DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx = new DgMomgllxwlglljpfbmx();

                            dgMomgllxwlglljpfbmx.setHKWZXH(dgMomPtLxwlglljpfbmx1.getMOMSERIALNUMBER());

                            //材质
                            dgMomgllxwlglljpfbmx.setMOMMATERIAL1(dgMomPtLxwlglljpfbmx1.getMOMMATERIAL());
                            dgMomgllxwlglljpfbmx.setMOMMATERIAL2(dgMomPtLxwlglljpfbmx2.getMOMMATERIAL());
                            //规格
                            dgMomgllxwlglljpfbmx.setMOMSPECIFICATION1(dgMomPtLxwlglljpfbmx1.getMOMSPECIFICATION());
                            dgMomgllxwlglljpfbmx.setMOMSPECIFICATION2(dgMomPtLxwlglljpfbmx2.getMOMSPECIFICATION());
                            //坡口(倒角形式)
                            dgMomgllxwlglljpfbmx.setMOMLEFTCHAMFER1(dgMomPtLxwlglljpfbmx1.getMOMRIGHTCHAMFER()); //右坡口
                            //焊口
                            dgMomgllxwlglljpfbmx.setMOMLEFTWELD1(dgMomPtLxwlglljpfbmx1.getMOMRIGHTWELD()); //右焊口
                            dgMomgllxwlglljpfbmxList.add(dgMomgllxwlglljpfbmx);
                            if (j == (forList222.size() - 2)) {
                                break;
                            }
                        }
                    }


                    llhks111 = forList222.size() - 1;


                    info.append("焊缝明细数据列表长度：");
                    info.append(forList222.size() + ",");

                    info.append("理论焊口数：");
                    info.append(llhks111 + ",");

                    if (dgMomgllxwlglljpfbmxList != null && dgMomgllxwlglljpfbmxList.size() > 0) {
                        //理论生成焊口数
                        int llhks222 = dgMomgllxwlglljpfbmxList.size();

                        info.append("组合后理论焊口数：");
                        info.append(llhks222 + ",");

                        info.append("焊缝任务明细ID：");


                        for (DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx : dgMomgllxwlglljpfbmxList) {
                            List<String> hfIdList = new ArrayList<>();


//                            //查询焊缝主表；
//                            StringBuilder hfb_sql = ExtensionPlanSql.findDgMomllxhfb103(dgMomgllxwlglljpfbmx, extensionPlanInfo222.getMOMPLJLBID(),extensionplaninfo.getMOMPARTID());
//                            DgMomllxhfb dgmomllxhfb = JDBCUtils.getInstance(conn, DgMomllxhfb.class, hfb_sql.toString());
//                            if (dgmomllxhfb == null || dgmomllxhfb.getID() == null) {
//                                throwException("找不到焊缝任务！！！", -1);
//                            }
//                            //查询焊缝明细表；
//                            String id = dgmomllxhfb.getID();


                            //查询焊缝主表；
                            StringBuilder hfb_sql = ExtensionPlanSql.findDgMomllxhfb103(dgMomgllxwlglljpfbmx, extensionPlanInfo222.getMOMPLJLBID(),extensionplaninfo.getMOMPARTID());
                            List<DgMomllxhfb> dgMomllxhfbList = JDBCUtils.getForList(conn, DgMomllxhfb.class, hfb_sql.toString());
                            if (dgMomllxhfbList == null || dgMomllxhfbList.size() == 0) {
                                throwException("找不到焊缝任务主表！！！", -1);
                            }
                            //查询焊缝明细表；
                            String id = dgMomllxhfbList.stream().map(DgMomllxhfb::getID).collect(Collectors.joining(","));
                            StringBuilder sql_hfmx = ExtensionPlanSql.findHfMXInfo103(id);


                            //StringBuilder sql_hfmx = ExtensionPlanSql.findHfMXInfo(id);
                            List<DgMomhfmxb> forList1 = JDBCUtils.getForList(conn, DgMomhfmxb.class, sql_hfmx.toString());
                            if (forList1 == null || forList1.size() == 0) {
                                throwException("找不到焊缝任务明细！！！", -1);
                            }
                            hfIdList.add(forList1.get(0).getID());

                            info.append(forList1.get(0).getID() + ",");


                            if(weldindex == null || weldindex.equals("")){
                                weldindex = forList1.get(0).getMOMWELDCODE();
                            }else{
                                weldindex = weldindex+","+forList1.get(0).getMOMWELDCODE();
                            }



                            syslog.info(">>>>>>>>>>>>>>>>>>>>>>焊缝编号:"+weldindex);

                            //触发焊缝探伤任务;
                            StringBuilder tsSql = ExtensionPlanSql.toTsTaskSql(hfIdList, zzpId);
                            int update22 = JDBCUtils.update(conn, tsSql.toString());
                            if (update22 == 0) {
                                throwException("触发焊缝探伤任务失败！！！", -1);
                            }


                            //更新焊缝明细的占用状态;
                            StringBuilder updatHfMx = ExtensionPlanSql.updatHfMxByIds(hfIdList.get(0),zzpId,
                                    dgMomgllxwlglljpfbmx.getHKWZXH());
                            int update33 = JDBCUtils.update(conn, updatHfMx.toString());
                            if (update33 == 0) {
                                throwException("更新焊缝任务占用状态异常！！！", -1);
                            }

                            if(StringUtils.isEmpty(hfmxID)){
                                hfmxID = forList1.get(0).getID();
                            }

                        }

                        //查询实际生成焊口数；
                        StringBuilder tanShangSql = ExtensionPlanSql.findTanShangSql(zzpId);
                        List<DgMomllxhfb> dgMomllxhfbList = JDBCUtils.getForList(conn, DgMomllxhfb.class, tanShangSql.toString());

                        int llhks333 = 0;
                        if (dgMomllxhfbList == null || dgMomllxhfbList.size() == 0) {
                            throwException("实际生成焊口数为空！！！", -1);
                        }
                        llhks333 = dgMomllxhfbList.size();


                        info.append("焊缝探伤任务ID：");

                        String collect1111 = dgMomllxhfbList.stream().map(DgMomllxhfb::getID).collect(Collectors.joining(","));
                        info.append(collect1111 + ",");


                        info.append("实际生成焊口数：");
                        info.append(llhks333 + ",");


                        info.append("在制品ID：");
                        info.append(zzpId + ",");

                        syslog.error(">>>>>>>>>>>>>>>>>>>>>>焊接任务信息:"+info.toString());

//                        if (llhks111 == llhks222 && llhks111 == llhks333) {
//                            syslog.info("================焊口任务生成成功================");
//                        } else {
//                            throwException("实际生成焊口数与理论生成焊口数不同！！！", -1);
//                        }

                    }
                }
            }


            //查询焊缝明细对应的检验标准；
            StringBuilder jybz = ExtensionPlanSql.findJyBz(hfmxID);
            DgMomllxhfb instance = JDBCUtils.getInstance(conn, DgMomllxhfb.class, jybz.toString());
            Map<String,Object> jkMap111 = new HashMap<>();
            List<Map<String,Object>> paramMapList = new ArrayList<>();
            String[] split = weldindex.split(",");
            if(momisstandardend != null && !momisstandardend.equals("")){
                if(momisstandardend.equals("1")){
                    int sxh = split.length;
                    //倒序编
                    for (String s : split) {
                        Map<String,Object> jkMap = new HashMap<>();
                        jkMap.put("barcodcode",dgMomZzmKc.getMOMTUBECOILTAILCODE());  //在制品条码
                        jkMap.put("wledcode",s);                                      //焊口编码
                        jkMap.put("isrepair",0);                                      //是否返修:0、正常，1、返修
                        jkMap.put("Number",sxh);                                      //焊口顺序号
                        paramMapList.add(jkMap);
                        sxh-=1;
                    }
                }
                if(momisstandardend.equals("0")){
                    //正序编
                    int sxh = 1;
                    for (String s : split) {
                        Map<String,Object> jkMap = new HashMap<>();
                        jkMap.put("barcodcode",dgMomZzmKc.getMOMTUBECOILTAILCODE());  //在制品条码
                        jkMap.put("wledcode",s);                                      //焊口编码
                        jkMap.put("isrepair",0);                                      //是否返修:0、正常，1、返修
                        jkMap.put("Number",sxh);                                      //焊口顺序号
                        paramMapList.add(jkMap);
                        sxh+=1;
                    }
                }
            }

            jkMap111.put("inspection",instance.getMOMLLEVELCODE());
            jkMap111.put("weldcodes",paramMapList);
            System.out.println("======================请求参数"+JSONUtils.map2Json(jkMap111));

            dgMomZzmKc.setMOMBY2("103集控");
            dgMomZzmKc.setMOMBY6(JSONUtils.map2Json(jkMap111));
            dgMomZzmKc.setMOMBY5(info.toString());
            //在制品库存；
            StringBuilder insertZzpKcsql = ExtensionPlanSql.insertZzpKcsql(dgMomZzmKc);
            int update111 = JDBCUtils.update(conn, insertZzpKcsql.toString(),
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
                    dgMomZzmKc.getMOMNUMBER(), dgMomZzmKc.getMOMBY1(), dgMomZzmKc.getMOMREPORTINGWORKERS(),
                    dgMomZzmKc.getCOMPONENTDRAWINGNAME(),
                    dgMomZzmKc.getMOMMATERIALFORM(),
                    dgMomZzmKc.getMOMMATERIALSTATE(),
                    dgMomZzmKc.getMOMBATCHPRODUCTIONORDERID(), dgMomZzmKc.getMOMMATERIALID(), dgMomZzmKc.getMOMLINEID(),
                    dgMomZzmKc.getMOMBY3(), dgMomZzmKc.getMOMBY4(), dgMomZzmKc.getMOMBY5(),dgMomZzmKc.getMOMBY6(),
                    dgMomZzmKc.getMOMBY2(),dgMomZzmKc.getMOMBY11());
            if (update111 == 0) {
                throwException("在制品库存保存失败;！！！", -1);
            }

            if(instance1.getBATCHCOMPONENTORDERID() != null){
                //记录派工单的报工人及报工时间;
                toRecordsDispatchOrderReportWorkPersonnelandTime(instance1.getDISPATCHORDERID(), "SCADA上位机103", conn);
            }


            throwException("1111111111111111111111111111111111111111111111111111111111", -1);

            syslog.error(">>>>>>>>>>>>>>>>>>>>>>请求参数:"+JSONUtils.map2Json(jkMap111));



            //请求集控系统接口;
            RequestBody body = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), JSONUtils.map2Json(jkMap111));
            OkHttpClient client = new OkHttpClient();
            Request request = new Request.Builder()
                    .url(ConstantAllocation.ESB + "/com.dec.mfg.mdc.103.PostSpliceWeldBaseOrder")
                    .method("POST", body)
                    .addHeader("Content-Type", "application/json")
                    .addHeader("ClientId", "com.dec.mfg.scada")
                    .addHeader("OperationCode", "com.dec.mfg.mdc.103.PostSpliceWeldBaseOrder")
                    .build();
            try {
                Response response = client.newCall(request).execute();
                String returnDate = response.body().string();
                System.out.println("====================返回结果"+returnDate);
                syslog.info(">>>>>>>>>>>>>>>>>>>>>>返回结果:"+returnDate);
                if (response.code() == 200) {
                    if(!returnDate.contains("100")){
                        throwException("集控系统接口异常:"+returnDate, -1);
                    }
                } else {
                    throwException("集控系统接口异常", -1);
                }
            } catch (IOException e) {
                throwException("集控系统接口异常:" + e.getMessage(), -1);
            }

            syslog.error("===========================103机焊任务报工-----SCADA报工结束"+ dateFormat.format(new Date()));
            syslog.error("===========================103机焊任务报工-----SCADA报工结束"+ dateFormat.format(new Date()));


            conn.commit();
            return AjaxResult.success("操作成功！");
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
            syslog.error("===========================103机焊任务报工-----SCADA报工结束"+ dateFormat.format(new Date()));
            syslog.error("===========================103机焊任务报工-----SCADA报工结束"+ dateFormat.format(new Date()));
            JDBCUtils.closeResource(conn, null, null);
        }
    }


    private void checkReportWorkParam(ScadaReportWorkToMom scadareportworktomom) throws BaseException {

        String plan_id = scadareportworktomom.getPlan_id();
        if (StringUtils.isNull(plan_id)) {
            throwException("接长计划ID不能为空！", -1);
        }
        String barcode = scadareportworktomom.getBarcode();
        if (StringUtils.isNull(barcode)) {
            throwException("条码不能为空！", -1);
        }
        //派工单明细表id
        String order_id = scadareportworktomom.getOrder_id();
        if (StringUtils.isNull(order_id)) {
            throwException("派工单明细表ID不能为空！", -1);
        }
        //报工数量（报工量恒定为1）
        Integer completedquantnonum = scadareportworktomom.getNum();
        if (completedquantnonum == null) {
            completedquantnonum = 1;
        }
        if (completedquantnonum > 1) {
            throwException("报工量恒定为1！", -1);
        }
        //产线id
        String line_id = scadareportworktomom.getLine_id();
        if (StringUtils.isNull(line_id)) {
            throwException("产线ID不能为空！", -1);
        }
        //完工时间
        String endtime = scadareportworktomom.getEndtime();
        if (StringUtils.isNull(endtime)) {
            throwException("完工时间不能为空！", -1);
        }
        //生产订单分批id
        String productorderidtask_id = scadareportworktomom.getTask_id();
        if (StringUtils.isNull(productorderidtask_id)) {
            throwException("生产订单分批ID不能为空！", -1);
        }
        //报工人id
        String peportingworkerid = scadareportworktomom.getPeportingworkerid();
        if (StringUtils.isNull(peportingworkerid)) {
            throwException("报工人ID不能为空！", -1);
        }

//        //任务状态（0进行中 1完工）
//        Integer task_type = scadareportworktomom.getTask_type();
//        if(task_type==null){
//            throwException("任务状态不能为空！", -1);
//        }
//        if(task_type > 1){
//            throwException("任务状态字典错误！", -1);
//        }


//        List<WeldingDetails> weldingdetails = scadareportworktomom.getWelding_des();
//        if(weldingdetails == null || weldingdetails.size() == 0){
//            throwException("焊接详情不能为空！", -1);
//        }
//        for (WeldingDetails weldingdetail : weldingdetails) {
//            Integer welding_order = weldingdetail.getWelding_order();
//            if(welding_order == null){
//                throwException("焊口顺序号不能为空！", -1);
//            }
//            List<WeldingProcess> weldingprocess = weldingdetail.getWelding_process();
//            if(weldingprocess == null || weldingprocess.size() == 0){
//                throwException("焊接参数不能为空！", -1);
//            }
//            for (WeldingProcess weldingProcess : weldingprocess) {
//                String gather_time = weldingProcess.getGather_time();
//                if(StringUtils.isNull(gather_time)){
//                    throwException("采集时间不能为空！", -1);
//                }
//                String parameter = weldingProcess.getParameter();
//                if(StringUtils.isNull(parameter)){
//                    throwException("参数名称不能为空！", -1);
//                }
//                String parameter_values = weldingProcess.getParameter_values();
//                if(StringUtils.isNull(parameter_values)){
//                    throwException("采集值不能为空！", -1);
//                }
//            }
//        }
    }


    private void checkReportWorkParam103(ScadaReportWorkToMom scadareportworktomom) throws BaseException {

        String plan_id = scadareportworktomom.getPlan_id();
        if (StringUtils.isNull(plan_id)) {
            throwException("接长计划ID不能为空！", -1);
        }
        String barcode = scadareportworktomom.getBarcode();
        if (StringUtils.isNull(barcode)) {
            throwException("条码不能为空！", -1);
        }
        //报工数量（报工量恒定为1）
        Integer completedquantnonum = scadareportworktomom.getNum();
        if (completedquantnonum == null) {
            completedquantnonum = 1;
        }
        if (completedquantnonum > 1) {
            throwException("报工量恒定为1！", -1);
        }
        //完工时间
        String endtime = scadareportworktomom.getEndtime();
        if (StringUtils.isNull(endtime)) {
            throwException("完工时间不能为空！", -1);
        }
        //报工人id
        String peportingworkerid = scadareportworktomom.getPeportingworkerid();
        if (StringUtils.isNull(peportingworkerid)) {
            throwException("报工人ID不能为空！", -1);
        }
//        //任务状态（0进行中 1完工）
//        Integer task_type = scadareportworktomom.getTask_type();
//        if(task_type==null){
//            throwException("任务状态不能为空！", -1);
//        }
//        if(task_type > 1){
//            throwException("任务状态字典错误！", -1);
//        }
//        List<WeldingDetails> weldingdetails = scadareportworktomom.getWelding_des();
//        if(weldingdetails == null || weldingdetails.size() == 0){
//            throwException("焊接详情不能为空！", -1);
//        }
//        for (WeldingDetails weldingdetail : weldingdetails) {
//            Integer welding_order = weldingdetail.getWelding_order();
//            if(welding_order == null){
//                throwException("焊口顺序号不能为空！", -1);
//            }
//            List<WeldingProcess> weldingprocess = weldingdetail.getWelding_process();
//            if(weldingprocess == null || weldingprocess.size() == 0){
//                throwException("焊接参数不能为空！", -1);
//            }
//            for (WeldingProcess weldingProcess : weldingprocess) {
//                String gather_time = weldingProcess.getGather_time();
//                if(StringUtils.isNull(gather_time)){
//                    throwException("采集时间不能为空！", -1);
//                }
//                String parameter = weldingProcess.getParameter();
//                if(StringUtils.isNull(parameter)){
//                    throwException("参数名称不能为空！", -1);
//                }
//                String parameter_values = weldingProcess.getParameter_values();
//                if(StringUtils.isNull(parameter_values)){
//                    throwException("采集值不能为空！", -1);
//                }
//            }
//        }
    }


    private void checkReportWorkParamFZH103(ScadaReportWorkToMom scadareportworktomom) throws BaseException {

        String plan_id = scadareportworktomom.getPlan_id();
        if (StringUtils.isNull(plan_id)) {
            throwException("接长计划ID不能为空！", -1);
        }
        String barcode = scadareportworktomom.getBarcode();
        if (StringUtils.isNull(barcode)) {
            throwException("条码不能为空！", -1);
        }
        //派工单明细表id
        String order_id = scadareportworktomom.getOrder_id();
        if (StringUtils.isNull(order_id)) {
            throwException("派工单明细表ID不能为空！", -1);
        }
        //报工数量（报工量恒定为1）
        Integer completedquantnonum = scadareportworktomom.getNum();
        if (completedquantnonum == null) {
            completedquantnonum = 1;
        }
        if (completedquantnonum > 1) {
            throwException("报工量恒定为1！", -1);
        }
        //产线id
        String line_id = scadareportworktomom.getLine_id();
        if (StringUtils.isNull(line_id)) {
            throwException("产线ID不能为空！", -1);
        }
        //完工时间
        String endtime = scadareportworktomom.getEndtime();
        if (StringUtils.isNull(endtime)) {
            throwException("完工时间不能为空！", -1);
        }
        //生产订单分批id
        String productorderidtask_id = scadareportworktomom.getTask_id();
        if (StringUtils.isNull(productorderidtask_id)) {
            throwException("生产订单分批ID不能为空！", -1);
        }
        //报工人id
        String peportingworkerid = scadareportworktomom.getPeportingworkerid();
        if (StringUtils.isNull(peportingworkerid)) {
            throwException("报工人ID不能为空！", -1);
        }


//        //任务状态（0进行中 1完工）
//        Integer task_type = scadareportworktomom.getTask_type();
//        if(task_type==null){
//            throwException("任务状态不能为空！", -1);
//        }
//        if(task_type > 1){
//            throwException("任务状态字典错误！", -1);
//        }
//        List<WeldingDetails> weldingdetails = scadareportworktomom.getWelding_des();
//        if(weldingdetails == null || weldingdetails.size() == 0){
//            throwException("焊接详情不能为空！", -1);
//        }
//        for (WeldingDetails weldingdetail : weldingdetails) {
//            Integer welding_order = weldingdetail.getWelding_order();
//            if(welding_order == null){
//                throwException("焊口顺序号不能为空！", -1);
//            }
//            List<WeldingProcess> weldingprocess = weldingdetail.getWelding_process();
//            if(weldingprocess == null || weldingprocess.size() == 0){
//                throwException("焊接参数不能为空！", -1);
//            }
//            for (WeldingProcess weldingProcess : weldingprocess) {
//                String gather_time = weldingProcess.getGather_time();
//                if(StringUtils.isNull(gather_time)){
//                    throwException("采集时间不能为空！", -1);
//                }
//                String parameter = weldingProcess.getParameter();
//                if(StringUtils.isNull(parameter)){
//                    throwException("参数名称不能为空！", -1);
//                }
//                String parameter_values = weldingProcess.getParameter_values();
//                if(StringUtils.isNull(parameter_values)){
//                    throwException("采集值不能为空！", -1);
//                }
//            }
//        }


    }

    /**
     * 接长计划下发-接口下发
     * @param extensionPlanInfo
     * @return
     */
    public AjaxResult xfExtensionPlanListWXF(ExtensionPlanInfo extensionPlanInfo) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //StringBuilder sql = ExtensionPlanSql.findExtensionPlanSqlWXF(extensionPlanInfo);
            //List<ExtensionPlanInfo> forList = JDBCUtils.getForList(conn, ExtensionPlanInfo.class, sql.toString());
            //组装数据
            List<Map<String, Object>> mapList = new ArrayList<>();
            Set<String> bjxxSet = new HashSet<>();
            //查询接长计划（机焊计划）
            StringBuilder jcjh_sql = ExtensionPlanSql.findWxfExtensionPlanSql(extensionPlanInfo);
            List<ExtensionPlanInfo> forList = JDBCUtils.getForList(conn, ExtensionPlanInfo.class, jcjh_sql.toString());
            if (forList != null && forList.size() > 0) {

                pushmsgservice.pushMsgToOne(extensionPlanInfo.getUID(), "数据处理启动开始............");
                pushmsgservice.pushMsgToOne(extensionPlanInfo.getUID(), "一共有" + forList.size() + "条任务............");

                String jcjhId = forList.stream().map(ExtensionPlanInfo::getID).collect(Collectors.joining(","));
                int ii = 0;
                for (ExtensionPlanInfo planInfo : forList) {
                    ii++;
                    pushmsgservice.pushMsgToOne(extensionPlanInfo.getUID(), "处理第" + ii + "条任务开始............");
                    pushmsgservice.pushMsgToOne(extensionPlanInfo.getUID(), "处理第" + ii + "条任务开始............");
                    ExtensionPlanInfo extensionPlanInfo1 = planInfo;
                    String jobnumber = extensionPlanInfo1.getMOMJOBNUMBER();
                    String momcomponentdrawingno = extensionPlanInfo1.getMOMCOMPONENTDRAWINGNO();
                    String partsdrawingnumber = extensionPlanInfo1.getMOMPARTSDRAWINGNUMBER();
                    String bjxx = "【" + jobnumber + " : " + partsdrawingnumber + "," + momcomponentdrawingno + "】";
                    bjxxSet.add(bjxx);
                    Map<String, Object> jhXfMap = new HashMap<>();
                    Integer zLength = 0;
                    //接长计划ID（唯一标识）
                    jhXfMap.put("plan_id", extensionPlanInfo1.getID());
                    //产线ID
                    jhXfMap.put("Line_id", extensionPlanInfo1.getMOMPRODUCTIONLINESID());
                    //生产任务分批ID（管圈）
                    jhXfMap.put("Taskid", extensionPlanInfo1.getMOMBATCHPRODUCTIONORDERID());
                    //工号
                    jhXfMap.put("Part_no", extensionPlanInfo1.getMOMJOBNUMBER());
                    jhXfMap.put("projectname", extensionPlanInfo1.getMOMPROJECTNAME());


                    //派工单明细表ID
                    jhXfMap.put("order_id", extensionPlanInfo1.getMOMDISPATCHINGDETAILORDERID());
                    //部件图号
                    jhXfMap.put("Part_drawing_no", extensionPlanInfo1.getMOMPARTSDRAWINGNUMBER());
                    //零件图号
                    jhXfMap.put("DrawingNum", extensionPlanInfo1.getMOMCOMPONENTDRAWINGNO() + "/" + extensionPlanInfo1.getMOMNONUMBER());
                    //接长总长度，单位mm
                    jhXfMap.put("Length", extensionPlanInfo1.getMOMBLANKINGLENGTH());
                    //管圈数量
                    jhXfMap.put("Num", extensionPlanInfo1.getMOMPLANQUANTITY());

                    String momwavenumber = extensionPlanInfo1.getMOMWAVENUMBER();
                    if (momwavenumber == null || momwavenumber.equals("")) {
                        momwavenumber = "0";
                    }
                    jhXfMap.put("wavenumber", Integer.parseInt(momwavenumber));

                    //计划开始日期
                    jhXfMap.put("Plan_start_date", extensionPlanInfo1.getMOMPLANSTARTTIMESTR());
                    //计划结束日期
                    jhXfMap.put("Plan_end_date", extensionPlanInfo1.getMOMPLANENDTIMESTR());
                    //计划班次
                    jhXfMap.put("classes", extensionPlanInfo1.getMOMCLASSESNAME());
                    //任务顺序
                    jhXfMap.put("WeldSequence", extensionPlanInfo1.getSEQUENCENO());
                    //开始时间
                    jhXfMap.put("StartTime", extensionPlanInfo1.getMOMPLANSTARTTIMESTR());
                    //结束时间
                    jhXfMap.put("EndTime", extensionPlanInfo1.getMOMPLANENDTIMESTR());
                    //======================================================================================================
                    //根据拼法id,查询拼法明细
                    String momspellingid = extensionPlanInfo1.getMOMSPELLINGID();
                    String momweldingdirection = extensionPlanInfo1.getMOMWELDINGDIRECTION();


                    jhXfMap.put("weldingdirection", momweldingdirection);

                    StringBuilder sql_PF = PartSchedulingSql.findPfMxP(momspellingid, momweldingdirection);
                    List<DgMomPtLxwlglljpfbmx> pfmxList = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfbmx.class, sql_PF.toString());
                    List<Object> splicingList = new ArrayList();
                    if (pfmxList != null && pfmxList.size() > 0) {
                        int i = 1;
                        for (DgMomPtLxwlglljpfbmx dgMomPtLxwlglljpfbmx : pfmxList) {
                            Map<String, Object> pfmxMap = new HashMap<>();
//                            //管段分批ID（拼接绑定）
//                            pfmxMap.put("Task_id",dgMomPtLxwlglljpfbmx.getID());
                            //管段号（1段、2段、3段）
                            pfmxMap.put("PipeSegNum", i++);
                            BigDecimal momlength = dgMomPtLxwlglljpfbmx.getMOMLENGTH();
                            //是否长管(0是1否0否1是)
                            pfmxMap.put("isLong", momlength.intValue() > 1000 ? 1 : 0);
                            //生产订单分批号（管段）(特殊逻辑)
                            StringBuilder sql_scdd = PartSchedulingSql.findMomComponentBatchOrderListSqlBySx(
                                    dgMomPtLxwlglljpfbmx.getMOMPLJLBID(),
                                    dgMomPtLxwlglljpfbmx.getMOMMATERIAL(),
                                    dgMomPtLxwlglljpfbmx.getMOMSPECIFICATION(),
                                    dgMomPtLxwlglljpfbmx.getMOMLENGTH(),
                                    dgMomPtLxwlglljpfbmx.getMOMLEFTCHAMFER(),
                                    dgMomPtLxwlglljpfbmx.getMOMLEFTPOLISH(),
                                    dgMomPtLxwlglljpfbmx.getMOMLEFTINSIDEBORING(),
                                    dgMomPtLxwlglljpfbmx.getMOMLEFTNECKING(),
                                    dgMomPtLxwlglljpfbmx.getMOMLEFTWELD(),
                                    dgMomPtLxwlglljpfbmx.getMOMRIGHTCHAMFER(),
                                    dgMomPtLxwlglljpfbmx.getMOMRIGHTPOLISH(),
                                    dgMomPtLxwlglljpfbmx.getMOMRIGHTINSIDEBORING(),
                                    dgMomPtLxwlglljpfbmx.getMOMRIGHTNECKING(),
                                    dgMomPtLxwlglljpfbmx.getMOMRIGHTWELD()
                            );
                            List<DgMomComponentBatchOrderPlus> forList3 = JDBCUtils.getForList(conn, DgMomComponentBatchOrderPlus.class, sql_scdd.toString());
                            pfmxMap.put("Task_id", "");
                            if (forList3 != null && forList3.size() > 0) {
                                //零件加工类型Id（生产订单分批ID）
                                pfmxMap.put("Task_id", forList3.get(0).getID());
                            }else{
                                //反着查
                                StringBuilder sql_scdd_f = PartSchedulingSql.findMomComponentBatchOrderListSqlBySx(
                                        dgMomPtLxwlglljpfbmx.getMOMPLJLBID(),
                                        dgMomPtLxwlglljpfbmx.getMOMMATERIAL(),
                                        dgMomPtLxwlglljpfbmx.getMOMSPECIFICATION(),
                                        dgMomPtLxwlglljpfbmx.getMOMLENGTH(),
                                        dgMomPtLxwlglljpfbmx.getMOMRIGHTCHAMFER(),
                                        dgMomPtLxwlglljpfbmx.getMOMRIGHTPOLISH(),
                                        dgMomPtLxwlglljpfbmx.getMOMRIGHTINSIDEBORING(),
                                        dgMomPtLxwlglljpfbmx.getMOMRIGHTNECKING(),
                                        dgMomPtLxwlglljpfbmx.getMOMRIGHTWELD(),
                                        dgMomPtLxwlglljpfbmx.getMOMLEFTCHAMFER(),
                                        dgMomPtLxwlglljpfbmx.getMOMLEFTPOLISH(),
                                        dgMomPtLxwlglljpfbmx.getMOMLEFTINSIDEBORING(),
                                        dgMomPtLxwlglljpfbmx.getMOMLEFTNECKING(),
                                        dgMomPtLxwlglljpfbmx.getMOMLEFTWELD()
                                );
                                List<DgMomComponentBatchOrderPlus> forListf = JDBCUtils.getForList(conn, DgMomComponentBatchOrderPlus.class, sql_scdd_f.toString());
                                if (forListf != null && forListf.size() > 0) {
                                    pfmxMap.put("Task_id", forListf.get(0).getID());
                                }else{
                                    throwException("根据拼法明细查询不到生产订单分批!!!", -1);
                                }
                            }
                            //零件图号
                            pfmxMap.put("DrawingNum", extensionPlanInfo1.getMOMCOMPONENTDRAWINGNO());
                            zLength += dgMomPtLxwlglljpfbmx.getMOMLENGTH().intValue();
                            //长度
                            pfmxMap.put("length", dgMomPtLxwlglljpfbmx.getMOMLENGTH());
                            //材质；
                            String momspecifications = dgMomPtLxwlglljpfbmx.getMOMSPECIFICATION();
                            //材料壁厚(mm)
                            pfmxMap.put("Wall_thickness", 0.0);
                            //材料直径(mm)
                            pfmxMap.put("outside_diameter", 0.0);
                            if (StringUtils.isNull(momspecifications)) {
                                //材料壁厚(mm)
                                pfmxMap.put("Wall_thickness", 0.0);
                                //材料直径(mm)
                                pfmxMap.put("outside_diameter", 0.0);
                            } else {
                                if (momspecifications.contains("×")) {
                                    momspecifications = momspecifications.replace("φ", "");
                                    //材料直径(mm)
                                    pfmxMap.put("outside_diameter", new BigDecimal(momspecifications.split("×")[0] + "").doubleValue());
                                    //材料壁厚(mm)
                                    pfmxMap.put("Wall_thickness", new BigDecimal(momspecifications.split("×")[1] + "").doubleValue());
                                }
                            }
                            //原材料材质
                            pfmxMap.put("materia_quality", dgMomPtLxwlglljpfbmx.getMOMMATERIAL());


//                            //左坡口形式
//                            pfmxMap.put("Left_slope",dgMomPtLxwlglljpfbmx.getMOMLEFTCHAMFER());
//                            //左磨光
//                            pfmxMap.put("Left_polishing",dgMomPtLxwlglljpfbmx.getMOMLEFTPOLISH());
//                            //左内镗
//                            pfmxMap.put("Left_inner",dgMomPtLxwlglljpfbmx.getMOMLEFTINSIDEBORING());
//                            //左缩口
//                            pfmxMap.put("Left_necking",dgMomPtLxwlglljpfbmx.getMOMLEFTNECKING());
//                            //右坡口形式
//                            pfmxMap.put("Right_slope",dgMomPtLxwlglljpfbmx.getMOMRIGHTCHAMFER());
//                            //右磨光
//                            pfmxMap.put("Right_polishing",dgMomPtLxwlglljpfbmx.getMOMRIGHTPOLISH());
//                            //右内镗
//                            pfmxMap.put("Right_inner",dgMomPtLxwlglljpfbmx.getMOMRIGHTINSIDEBORING());
//                            //右缩口
//                            pfmxMap.put("Right_necking",dgMomPtLxwlglljpfbmx.getMOMRIGHTNECKING());


                            //考虑正反焊问题；
                            if(momweldingdirection != null && momweldingdirection.equals("0")){
                                //正焊
                            }else{
                                //反焊
                                //左坡口形式
                                String momleftchamfer = dgMomPtLxwlglljpfbmx.getMOMLEFTCHAMFER();
                                //左磨光
                                String momleftpolish = dgMomPtLxwlglljpfbmx.getMOMLEFTPOLISH();
                                //左内镗
                                String momleftinsideboring = dgMomPtLxwlglljpfbmx.getMOMLEFTINSIDEBORING();
                                //左缩口
                                String momleftnecking = dgMomPtLxwlglljpfbmx.getMOMLEFTNECKING();
                                //右坡口形式
                                String momrightchamfer = dgMomPtLxwlglljpfbmx.getMOMRIGHTCHAMFER();
                                //右磨光
                                String momrightpolish = dgMomPtLxwlglljpfbmx.getMOMRIGHTPOLISH();
                                //右内镗
                                String momrightinsideboring = dgMomPtLxwlglljpfbmx.getMOMRIGHTINSIDEBORING();
                                //右缩口
                                String momrightnecking = dgMomPtLxwlglljpfbmx.getMOMRIGHTNECKING();
                                String momleftweld = dgMomPtLxwlglljpfbmx.getMOMLEFTWELD();
                                String momrightweld = dgMomPtLxwlglljpfbmx.getMOMRIGHTWELD();
                                //================================================================
                                dgMomPtLxwlglljpfbmx.setMOMLEFTCHAMFER(momrightchamfer);
                                dgMomPtLxwlglljpfbmx.setMOMRIGHTCHAMFER(momleftchamfer);
                                dgMomPtLxwlglljpfbmx.setMOMLEFTPOLISH(momrightpolish);
                                dgMomPtLxwlglljpfbmx.setMOMRIGHTPOLISH(momleftpolish);
                                dgMomPtLxwlglljpfbmx.setMOMLEFTINSIDEBORING(momrightinsideboring);
                                dgMomPtLxwlglljpfbmx.setMOMRIGHTINSIDEBORING(momleftinsideboring);
                                dgMomPtLxwlglljpfbmx.setMOMLEFTNECKING(momrightnecking);
                                dgMomPtLxwlglljpfbmx.setMOMRIGHTNECKING(momleftnecking);
                                dgMomPtLxwlglljpfbmx.setMOMLEFTWELD(momrightweld);
                                dgMomPtLxwlglljpfbmx.setMOMRIGHTWELD(momleftweld);
                            }


                            //1#坡口形式（0 不坡口，1U 型坡口，2V 型坡口，3V 型+内镗）
                            if (dgMomPtLxwlglljpfbmx.getMOMLEFTCHAMFER() == null) {                  //左坡口
                                pfmxMap.put("broove_1", 0);
                            } else if (dgMomPtLxwlglljpfbmx.getMOMLEFTCHAMFER().contains("Ｕ")) {    //左坡口
                                pfmxMap.put("broove_1", 1);
                            } else if (dgMomPtLxwlglljpfbmx.getMOMLEFTCHAMFER().contains("V")) {     //左坡口
                                if (dgMomPtLxwlglljpfbmx.getMOMLEFTINSIDEBORING() == null) {         //左内镗
                                    pfmxMap.put("broove_1", 2);
                                } else {
                                    pfmxMap.put("broove_1", 3);
                                }
                            }

                            //2#坡口形式（0 不坡口，1U 型坡口，2V 型坡口，3V 型+内镗）
                            if (dgMomPtLxwlglljpfbmx.getMOMRIGHTCHAMFER() == null) {                 //右坡口
                                pfmxMap.put("broove_2", 0);
                            } else if (dgMomPtLxwlglljpfbmx.getMOMRIGHTCHAMFER().contains("Ｕ")) {   //右坡口
                                pfmxMap.put("broove_2", 1);
                            } else if (dgMomPtLxwlglljpfbmx.getMOMRIGHTCHAMFER().contains("V")) {   //右坡口
                                if (dgMomPtLxwlglljpfbmx.getMOMRIGHTINSIDEBORING() == null) {          //右内镗
                                    pfmxMap.put("broove_2", 2);
                                } else {
                                    pfmxMap.put("broove_2", 3);
                                }
                            }

                            //1#坡口DK值（取左内镗值）
                            pfmxMap.put("DK_1", dgMomPtLxwlglljpfbmx.getMOMLEFTINSIDEBORING());
                            //2#坡口DK值（取右内镗值）
                            pfmxMap.put("DK_2", dgMomPtLxwlglljpfbmx.getMOMRIGHTINSIDEBORING());
                            //1#磨光（0否1是）（取左磨光值）
                            pfmxMap.put("polish_1", dgMomPtLxwlglljpfbmx.getMOMLEFTPOLISH());
                            //2#磨光（0否1是）（取右磨光值）
                            pfmxMap.put("polish_2", dgMomPtLxwlglljpfbmx.getMOMRIGHTPOLISH());






                            splicingList.add(pfmxMap);
                        }
                        jhXfMap.put("Splicing", splicingList);
                    }
                    //接长总长度，单位mm(),查询拼法明细，把长度累加
                    jhXfMap.put("Length", zLength);
                    mapList.add(jhXfMap);

                    pushmsgservice.pushMsgToOne(extensionPlanInfo.getUID(), "处理第" + ii + "条任务结束............");
                    pushmsgservice.pushMsgToOne(extensionPlanInfo.getUID(), "处理第" + ii + "条任务结束............");

                }

                //======================================================================================================
                //保存排产
                DgMombjpcglcz dgMombjpcglcz = new DgMombjpcglcz();
                dgMombjpcglcz.setID(UUID.randomUUID().toString());
                //dgMombjpcglcz.setMOMBY1(jcjhId);//选择的接长计划ID
                dgMombjpcglcz.setMOMBY2(bjxxSet.stream().collect(Collectors.joining(",")));
                dgMombjpcglcz.setMOMBY3("自动焊接长接口日志");
                dgMombjpcglcz.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
                dgMombjpcglcz.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
                dgMombjpcglcz.setMOMDATASTATE("0");
                dgMombjpcglcz.setMOMPROSCHEDULPER(dgMombjpcglcz.getMOMCREATEEDIT_CREATEDBY());
                dgMombjpcglcz.setMOMPROSCHEDULTIME(dgMombjpcglcz.getMOMCREATEEDIT_CREATEDON());
                dgMombjpcglcz.setMOMPROSCHEDULSTATUE("0");
                //保存
                StringBuilder sql1 = PartSchedulingSql.saveDgMombjpcglcz();
                int update111 = JDBCUtils.updatePlus(conn, sql1.toString(),
                        JSONUtils.list2Json(mapList),
                        dgMombjpcglcz.getID(), dgMombjpcglcz.getMOMBY1(), dgMombjpcglcz.getMOMBY2(), dgMombjpcglcz.getMOMBY3(),
                        dgMombjpcglcz.getMOMCREATEEDIT_CREATEDBY(), dgMombjpcglcz.getMOMCREATEEDIT_CREATEDON(),
                        dgMombjpcglcz.getMOMDATASTATE(), dgMombjpcglcz.getMOMPROSCHEDULPER(), dgMombjpcglcz.getMOMPROSCHEDULTIME(),
                        dgMombjpcglcz.getMOMPROSCHEDULSTATUE());
                if (update111 == 0) {
                    throwException("保存排产时SQL失败!!!", -1);
                }

                pushmsgservice.pushMsgToOne(extensionPlanInfo.getUID(), "保存排产记录............");
                pushmsgservice.pushMsgToOne(extensionPlanInfo.getUID(), "保存排产记录............");


                //==========================================================================================================
                //已下发的接长计划不能重复下发;
                StringBuilder updateDispatchorderdetailSql = PartSchedulingSql.updateExtensionPlanSql(jcjhId);
                int update = JDBCUtils.update(conn, updateDispatchorderdetailSql.toString());
                if (update == 0) {
                    throwException("派工单的排产状态更新失败!!!", -1);
                }
                System.out.println("=====================接长计划下发请求参数：" + JSONUtils.list2Json(mapList));

                //请求集控系统接口;
                RequestBody body = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), JSONUtils.list2Json(mapList));
                OkHttpClient client = new OkHttpClient();
                Request request = new Request.Builder()
                        .url(ConstantAllocation.ESB + "/com.dec.mfg.mdc.102.PostProductionPlanDJX")
                        .method("POST", body)
                        .addHeader("Content-Type", "application/json")
                        .addHeader("ClientId", "com.dec.mfg.scada")
                        .addHeader("OperationCode", "com.dec.mfg.mdc.102.PostProductionPlanDJX")
                        .build();
                try {
                    Response response = client.newCall(request).execute();
                    String returnDate = response.body().string();
                    if (response.code() == 200) {
                        Map map = JSONUtils.readJson2Object(returnDate, Map.class);
                        Boolean returnStaute = (Boolean) map.get("data");
                        if (!returnStaute) {
                            throwException(map.get("mesg") + "", -1);
                        }
                    } else {
                        throwException("集控系统接口异常", -1);
                    }
                } catch (IOException e) {
                    throwException("集控系统接口异常:" + e.getMessage(), -1);
                }



            }
            //==========================================================================================================
            conn.commit();
            return AjaxResult.success("操作成功！", forList);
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
            pushmsgservice.pushMsgToOne(extensionPlanInfo.getUID(), "数据处理最终结束............");
            pushmsgservice.pushMsgToOne(extensionPlanInfo.getUID(), "数据处理最终结束............");
        }
    }


    /**
     * 接口下发
     * 接长计划任务查询
     * @param extensionPlanInfo
     * @return
     */
    public AjaxResult findExtensionPlanListWXF(ExtensionPlanInfo extensionPlanInfo) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = ExtensionPlanSql.findExtensionPlanSqlWXF(extensionPlanInfo);
            List<ExtensionPlanInfo> forList = JDBCUtils.getForList(conn, ExtensionPlanInfo.class, sql.toString());
            conn.commit();
            return AjaxResult.success("查询成功！", forList);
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

    public AjaxResult findExtensionPlanSchedulingJL(DgMombjpcglcz dgMombjpcglcz, Integer limitlength, Integer startpage) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            dgMombjpcglcz.setMOMBY3("自动焊接长接口日志");
            Integer totality = 0;
            StringBuilder sql = PartSchedulingSql.findPartPlanProductionSchedulingJL(dgMombjpcglcz);
            List<DgMombjpcglcz> forList = JDBCUtils.getForList(conn, DgMombjpcglcz.class,
                    StringUtils.getPageSqlByOracle(sql.toString(), limitlength, startpage).toString());
            if (forList != null && forList.size() > 0) {
                List<DgMombjpcglcz> forList1 = JDBCUtils.getForList(conn, DgMombjpcglcz.class, sql.toString());
                totality = forList1.size();
            }
            conn.commit();
            return AjaxResult.success("查询成功", forList, totality);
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
     * 扫码上料
     * 可扫头码，或者未码
     */
    public AjaxResult scanCodeToLoadMaterial(ExtensionPlanInfo extensionPlanInfo) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            String nowyjppgd = extensionPlanInfo.getNOWYJPPGD();
            if (StringUtils.isEmpty(nowyjppgd)) {
                //System.out.println("当前暂未上料！！！");
            } else {
                //System.out.println("当前已上料管段：" + nowyjppgd);
                String[] split = nowyjppgd.split(",");
                String momnos = extensionPlanInfo.getMOMNOS();
                for (String s : split) {
                    //(1+2+3+4)+5+(6+7+8)
                    //0+(1+2+3+4)+5+(6+7+8)
                    String aa = "(" + s + ")+";
                    String bb = "+(" + s + ")";
                    momnos = momnos.replace(aa, "");
                    momnos = momnos.replace(bb, "");
                }
                extensionPlanInfo.setMOMNOS(momnos);
            }


            //可扫头码，或者未码
            String momheadercode = extensionPlanInfo.getMOMHEADERCODE();
            String momtailcode = extensionPlanInfo.getMOMTAILCODE();


            if (StringUtils.isEmpty(momheadercode) && StringUtils.isEmpty(momtailcode)) {
                throwException("扫描的条码无效，条码为空;", -1);
            }

            String dsz = "";
            String momnos1 = extensionPlanInfo.getMOMNOS();
            String[] strings1 = StringUtils.extractStrings(momnos1);
            for (String s : strings1) {
                String[] split = s.split("\\+");
                int length = split.length;
                dsz += length + ",";
            }

            //判断条码是否有效;
            if (StringUtils.isEmpty(momheadercode)) {
                momheadercode = "";
            }
            if (StringUtils.isEmpty(momtailcode)) {
                momtailcode = "";
            }


            String new_code = momheadercode + momtailcode;
            //查询线边库；
            StringBuilder xbk = ExtensionPlanSql.findXbkByCode(new_code);
            List<DgMomZzmKc> forList = JDBCUtils.getForList(conn, DgMomZzmKc.class, xbk.toString());
            if (forList == null || forList.size() == 0) {
                throwException("扫描的条码无效,线边库中没有匹配上的在制品1！;", -1);
            }
            //匹配优先级
            //本管圈的相同管段:【接长计划的拼法ID】和【连续管段号相同】
            String momspellingid = extensionPlanInfo.getMOMSPELLINGID();
            //查询线边库；
            StringBuilder xbk1 = ExtensionPlanSql.findXbkByCode111(new_code, momspellingid);
            List<DgMomZzmKc> forList1 = JDBCUtils.getForList(conn, DgMomZzmKc.class, xbk1.toString());
            if (forList1 == null || forList1.size() == 0) {
                //System.out.println("【接长计划拼法ID】相同的不存在;");
                //查询其他拼法的在制品;
                return BtMomspellingid(extensionPlanInfo, conn, new_code, dsz);
            } else {
                boolean flag = false;
                DgMomZzmKc dgMomZzmKc_temp = new DgMomZzmKc();
                //存在；判断连续管段是否匹配；
                for (DgMomZzmKc dgMomZzmKc : forList1) {
                    String momnos = "(" + dgMomZzmKc.getMOMNOS() + ")";
                    if (extensionPlanInfo.getMOMNOS().contains(momnos)) {
                        //匹配上了;
                        flag = true;
                        BeanUtils.copyProperties(dgMomZzmKc, dgMomZzmKc_temp);
                        dgMomZzmKc_temp.setNOWPPGD(dgMomZzmKc.getMOMNOS());
                        dgMomZzmKc_temp.setMOMOVERTURN("0");
                        break;
                    }
                }
                if (flag) {
                    conn.commit();
                    return AjaxResult.success("操作成功！", dgMomZzmKc_temp);
                } else {
                    return BtMomspellingid(extensionPlanInfo, conn, new_code, dsz);
                }
            }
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
     * 扫码上料
     * 可扫头码，或者未码
     * 强制上料
     */
    public AjaxResult qZscanCodeToLoadMaterial(ExtensionPlanInfo extensionPlanInfo) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            //可扫头码，或者未码
            String momheadercode = extensionPlanInfo.getMOMHEADERCODE();
            String momtailcode = extensionPlanInfo.getMOMTAILCODE();
            if (StringUtils.isEmpty(momheadercode) && StringUtils.isEmpty(momtailcode)) {
                throwException("扫描的条码无效，条码为空;", -1);
            }
            //判断条码是否有效;
            if (StringUtils.isEmpty(momheadercode)) {
                momheadercode = "";
            }
            if (StringUtils.isEmpty(momtailcode)) {
                momtailcode = "";
            }
            String new_code = momheadercode + momtailcode;
            //查询线边库；
            StringBuilder xbk = ExtensionPlanSql.findXbkByCode666(new_code);
            List<DgMomZzmKc> forList = JDBCUtils.getForList(conn, DgMomZzmKc.class, xbk.toString());
            if (forList == null || forList.size() == 0) {
                throwException("扫描的条码无效,线边库中不存在该条码对应的在制品1！;", -1);
            }
            //查询同部件计划下的在制品；
            StringBuilder tbjXbkSql = ExtensionPlanSql.findTbjXbkSql(extensionPlanInfo,new_code);
            DgMomZzmKc dgmomzzmkc = JDBCUtils.getInstance(conn, DgMomZzmKc.class, tbjXbkSql.toString());
            if (dgmomzzmkc == null || dgmomzzmkc.getID() == null) {
                throwException("扫描的条码无效,线边库中不存在该条码对应的在制品1！;", -1);
            }
            dgmomzzmkc.setMOMOVERTURN("0");

            conn.commit();

            return AjaxResult.success("操作成功！", dgmomzzmkc);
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

    private AjaxResult BtMomspellingid(ExtensionPlanInfo extensionPlanInfo, Connection conn, String new_code, String dsz) throws BaseException, SQLException {

        //=================================================================================================
        //【本管圈的相同管段】没有匹配上;
        //查询相同【排料记录ID】一样的共用段;
        StringBuilder sql = ExtensionPlanSql.findExtensionPlan2Sql(extensionPlanInfo.getID());
        ExtensionPlanInfo instance = JDBCUtils.getInstance(conn, ExtensionPlanInfo.class, sql.toString());
        if (instance == null || instance.getMOMDISCHARGEID() == null) {
            throwException("查询不到，相同【排料记录ID】一样的共用段;", -1);
        }
        String momdischargeid = instance.getMOMDISCHARGEID();
        //查询与当前排料id一样的线边库库存；
        StringBuilder sql2 = ExtensionPlanSql.findXbkByCode222(new_code, momdischargeid);
        List<DgMomZzmKc> forList2 = JDBCUtils.getForList(conn, DgMomZzmKc.class, sql2.toString());
        if (forList2 == null || forList2.size() == 0) {
            throwException("查询不到与当前排料id一样的线边库库存！;", -1);
        }
        for (DgMomZzmKc dgMomZzmKc : forList2) {
            //连续管段号;
            String momnos = dgMomZzmKc.getMOMNOS();
            //拼法主表ID
            String momspellingid1 = dgMomZzmKc.getMOMSPELLINGID();
            Integer duan = momnos.split("\\+").length;
            //匹配段数与当前执行的接长计划需要上料段数是否一致；
            if (!dsz.contains(duan + ",")) {
                throwException("匹配的段数与当前执行的接长计划需要上料段数不一致！;", -1);
            }
            //拼法明细表:材质、外径、壁厚 左右坡口
            String duan_number = momnos.replaceAll("\\+", ",");
            StringBuilder pfmx = ExtensionPlanSql.findPfMxList(momspellingid1, duan_number, "asc");
            List<DgMomgllxwlglljpfbmx> dgMomgllxwlglljpfbmxList = JDBCUtils.getForList(conn, DgMomgllxwlglljpfbmx.class, pfmx.toString());
            if (dgMomgllxwlglljpfbmxList == null || dgMomgllxwlglljpfbmxList.size() == 0) {
                throwException("拼法明细查询异常！;", -1);
            }

            String zzpinfo = "";
            for (DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx : dgMomgllxwlglljpfbmxList) {
                String ppzd1 = gydPP(dgMomgllxwlglljpfbmx);
                zzpinfo += ppzd1 + ",";
            }


            //反这匹配
            StringBuilder pfmxx = ExtensionPlanSql.findPfMxList(momspellingid1, duan_number, "desc");
            List<DgMomgllxwlglljpfbmx> dgMomgllxwlglljpfbmxList1111 = JDBCUtils.getForList(conn, DgMomgllxwlglljpfbmx.class, pfmxx.toString());
            if (dgMomgllxwlglljpfbmxList1111 == null || dgMomgllxwlglljpfbmxList1111.size() == 0) {
                throwException("拼法明细查询异常！;", -1);
            }
            String zzpinfoFFF = "";
            for (DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx : dgMomgllxwlglljpfbmxList1111) {
                String ppzd1 = gydPPF(dgMomgllxwlglljpfbmx);
                zzpinfoFFF += ppzd1 + ",";
            }


            //获取当前任务的连续管段的信息；判断是否匹配上；
            String momnos2 = extensionPlanInfo.getMOMNOS();
            String[] strings2 = StringUtils.extractStrings(momnos2);
            for (String s : strings2) {
                String s1 = s.replaceAll("\\+", ",");
                StringBuilder pfmx2 = ExtensionPlanSql.findPfMxList(extensionPlanInfo.getMOMSPELLINGID(), s1, "asc");
                List<DgMomgllxwlglljpfbmx> dgMomgllxwlglljpfbmxList2 = JDBCUtils.getForList(conn, DgMomgllxwlglljpfbmx.class, pfmx2.toString());
                if (dgMomgllxwlglljpfbmxList2 == null || dgMomgllxwlglljpfbmxList2.size() == 0) {
                    throwException("当前任务的拼法明细查询异常！;", -1);
                }

                String zzpinfo2 = "";
                for (DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx : dgMomgllxwlglljpfbmxList2) {
                    String ppzd1 = gydPP(dgMomgllxwlglljpfbmx);
                    zzpinfo2 += ppzd1 + ",";
                }

                if (zzpinfo.equals(zzpinfo2)) {
                    //该线边库库存可以；
                    dgMomZzmKc.setNOWPPGD(s);
                    dgMomZzmKc.setMOMOVERTURN("0");
                    conn.commit();
                    return AjaxResult.success("操作成功！", dgMomZzmKc);
                }

                if (zzpinfoFFF.equals(zzpinfo2)) {
                    //该线边库库存可以；
                    dgMomZzmKc.setNOWPPGD(s);
                    dgMomZzmKc.setMOMOVERTURN("1");
                    conn.commit();
                    return AjaxResult.success("操作成功！", dgMomZzmKc);
                }


            }
        }
        //=================================================================================================
        conn.commit();
        return AjaxResult.error("未匹配上！请检查【材质，规格，段长，左右倒角，左右内镗，左右磨光，左右焊口，左右缩口】");
    }

    private String gydPP(DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx) {
        String ppzd = "";
        //材质
        if (StringUtils.isEmpty(dgMomgllxwlglljpfbmx.getMOMMATERIAL())) {
            dgMomgllxwlglljpfbmx.setMOMMATERIAL("空");
        }
        ppzd += dgMomgllxwlglljpfbmx.getMOMMATERIAL() + "&&";

        //规格
        if (StringUtils.isEmpty(dgMomgllxwlglljpfbmx.getMOMSPECIFICATION())) {
            dgMomgllxwlglljpfbmx.setMOMSPECIFICATION("空");
        }
        ppzd += dgMomgllxwlglljpfbmx.getMOMSPECIFICATION() + "&&";

        //段长
        if (StringUtils.isEmpty(dgMomgllxwlglljpfbmx.getMOMLENGTH())) {
            dgMomgllxwlglljpfbmx.setMOMLENGTH("空");
        }
        ppzd += dgMomgllxwlglljpfbmx.getMOMLENGTH() + "&&";
        ;

        //左倒角
        if (StringUtils.isEmpty(dgMomgllxwlglljpfbmx.getMOMLEFTCHAMFER())) {
            dgMomgllxwlglljpfbmx.setMOMLEFTCHAMFER("空");
        }
        ppzd += dgMomgllxwlglljpfbmx.getMOMLEFTCHAMFER() + "&&";
        ;

        //左内镗
        if (StringUtils.isEmpty(dgMomgllxwlglljpfbmx.getMOMLEFTINSIDEBORING())) {
            dgMomgllxwlglljpfbmx.setMOMLEFTINSIDEBORING("空");
        }
        ppzd += dgMomgllxwlglljpfbmx.getMOMLEFTINSIDEBORING() + "&&";
        ;

        //左磨光
        if (StringUtils.isEmpty(dgMomgllxwlglljpfbmx.getMOMLEFTPOLISH())) {
            dgMomgllxwlglljpfbmx.setMOMLEFTPOLISH("空");
        }
        ppzd += dgMomgllxwlglljpfbmx.getMOMLEFTPOLISH() + "&&";
        ;

        //左焊口
        if (StringUtils.isEmpty(dgMomgllxwlglljpfbmx.getMOMLEFTWELD())) {
            dgMomgllxwlglljpfbmx.setMOMLEFTWELD("空");
        }
        ppzd += dgMomgllxwlglljpfbmx.getMOMLEFTWELD() + "&&";
        ;

        //左缩口
        if (StringUtils.isEmpty(dgMomgllxwlglljpfbmx.getMOMLEFTNECKING())) {
            dgMomgllxwlglljpfbmx.setMOMLEFTNECKING("空");
        }
        ppzd += dgMomgllxwlglljpfbmx.getMOMLEFTNECKING() + "&&";
        ;

        //右倒角
        if (StringUtils.isEmpty(dgMomgllxwlglljpfbmx.getMOMRIGHTCHAMFER())) {
            dgMomgllxwlglljpfbmx.setMOMRIGHTCHAMFER("空");
        }
        ppzd += dgMomgllxwlglljpfbmx.getMOMRIGHTCHAMFER() + "&&";
        ;

        //右内镗
        if (StringUtils.isEmpty(dgMomgllxwlglljpfbmx.getMOMRIGHTINSIDEBORING())) {
            dgMomgllxwlglljpfbmx.setMOMRIGHTINSIDEBORING("空");
        }
        ppzd += dgMomgllxwlglljpfbmx.getMOMRIGHTINSIDEBORING() + "&&";
        ;

        //右磨光
        if (StringUtils.isEmpty(dgMomgllxwlglljpfbmx.getMOMRIGHTPOLISH())) {
            dgMomgllxwlglljpfbmx.setMOMRIGHTPOLISH("空");
        }
        ppzd += dgMomgllxwlglljpfbmx.getMOMRIGHTPOLISH() + "&&";
        ;

        //右焊口
        if (StringUtils.isEmpty(dgMomgllxwlglljpfbmx.getMOMRIGHTWELD())) {
            dgMomgllxwlglljpfbmx.setMOMRIGHTWELD("空");
        }
        ppzd += dgMomgllxwlglljpfbmx.getMOMRIGHTWELD() + "&&";
        ;

        //右缩口
        if (StringUtils.isEmpty(dgMomgllxwlglljpfbmx.getMOMRIGHTNECKING())) {
            dgMomgllxwlglljpfbmx.setMOMRIGHTNECKING("空");
        }
        ppzd += dgMomgllxwlglljpfbmx.getMOMRIGHTNECKING() + "&&";
        ;
        return ppzd;
    }


    private String gydPPF(DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx) {
        String ppzd = "";
        //材质
        if (StringUtils.isEmpty(dgMomgllxwlglljpfbmx.getMOMMATERIAL())) {
            dgMomgllxwlglljpfbmx.setMOMMATERIAL("空");
        }
        ppzd += dgMomgllxwlglljpfbmx.getMOMMATERIAL() + "&&";

        //规格
        if (StringUtils.isEmpty(dgMomgllxwlglljpfbmx.getMOMSPECIFICATION())) {
            dgMomgllxwlglljpfbmx.setMOMSPECIFICATION("空");
        }
        ppzd += dgMomgllxwlglljpfbmx.getMOMSPECIFICATION() + "&&";

        //段长
        if (StringUtils.isEmpty(dgMomgllxwlglljpfbmx.getMOMLENGTH())) {
            dgMomgllxwlglljpfbmx.setMOMLENGTH("空");
        }
        ppzd += dgMomgllxwlglljpfbmx.getMOMLENGTH() + "&&";


        //================================================================================================================


        //右倒角
        if (StringUtils.isEmpty(dgMomgllxwlglljpfbmx.getMOMRIGHTCHAMFER())) {
            dgMomgllxwlglljpfbmx.setMOMRIGHTCHAMFER("空");
        }
        ppzd += dgMomgllxwlglljpfbmx.getMOMRIGHTCHAMFER() + "&&";


        //右内镗
        if (StringUtils.isEmpty(dgMomgllxwlglljpfbmx.getMOMRIGHTINSIDEBORING())) {
            dgMomgllxwlglljpfbmx.setMOMRIGHTINSIDEBORING("空");
        }
        ppzd += dgMomgllxwlglljpfbmx.getMOMRIGHTINSIDEBORING() + "&&";


        //右磨光
        if (StringUtils.isEmpty(dgMomgllxwlglljpfbmx.getMOMRIGHTPOLISH())) {
            dgMomgllxwlglljpfbmx.setMOMRIGHTPOLISH("空");
        }
        ppzd += dgMomgllxwlglljpfbmx.getMOMRIGHTPOLISH() + "&&";


        //右焊口
        if (StringUtils.isEmpty(dgMomgllxwlglljpfbmx.getMOMRIGHTWELD())) {
            dgMomgllxwlglljpfbmx.setMOMRIGHTWELD("空");
        }
        ppzd += dgMomgllxwlglljpfbmx.getMOMRIGHTWELD() + "&&";


        //右缩口
        if (StringUtils.isEmpty(dgMomgllxwlglljpfbmx.getMOMRIGHTNECKING())) {
            dgMomgllxwlglljpfbmx.setMOMRIGHTNECKING("空");
        }
        ppzd += dgMomgllxwlglljpfbmx.getMOMRIGHTNECKING() + "&&";


        //==============================================================================================================

        //左倒角
        if (StringUtils.isEmpty(dgMomgllxwlglljpfbmx.getMOMLEFTCHAMFER())) {
            dgMomgllxwlglljpfbmx.setMOMLEFTCHAMFER("空");
        }
        ppzd += dgMomgllxwlglljpfbmx.getMOMLEFTCHAMFER() + "&&";


        //左内镗
        if (StringUtils.isEmpty(dgMomgllxwlglljpfbmx.getMOMLEFTINSIDEBORING())) {
            dgMomgllxwlglljpfbmx.setMOMLEFTINSIDEBORING("空");
        }
        ppzd += dgMomgllxwlglljpfbmx.getMOMLEFTINSIDEBORING() + "&&";


        //左磨光
        if (StringUtils.isEmpty(dgMomgllxwlglljpfbmx.getMOMLEFTPOLISH())) {
            dgMomgllxwlglljpfbmx.setMOMLEFTPOLISH("空");
        }
        ppzd += dgMomgllxwlglljpfbmx.getMOMLEFTPOLISH() + "&&";


        //左焊口
        if (StringUtils.isEmpty(dgMomgllxwlglljpfbmx.getMOMLEFTWELD())) {
            dgMomgllxwlglljpfbmx.setMOMLEFTWELD("空");
        }
        ppzd += dgMomgllxwlglljpfbmx.getMOMLEFTWELD() + "&&";


        //左缩口
        if (StringUtils.isEmpty(dgMomgllxwlglljpfbmx.getMOMLEFTNECKING())) {
            dgMomgllxwlglljpfbmx.setMOMLEFTNECKING("空");
        }
        ppzd += dgMomgllxwlglljpfbmx.getMOMLEFTNECKING() + "&&";

        //==============================================================================================================


        return ppzd;
    }

    /**
     * 校验是否需要扫码上料
     */
    public AjaxResult checkScanCodeToLoadMaterial(ExtensionPlanInfo extensionPlanInfo) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<ExtensionPlanInfo> extensionPlanInfoList = new ArrayList<>();
            String momnos1 = extensionPlanInfo.getMOMNOS();
            String[] strings1 = StringUtils.extractStrings(momnos1);
            for (String s : strings1) {
                ExtensionPlanInfo extensionplaninfo = new ExtensionPlanInfo();
                extensionplaninfo.setNOWPPGD(s);
                extensionPlanInfoList.add(extensionplaninfo);
            }
            conn.commit();
            return AjaxResult.success("查询成功", extensionPlanInfoList);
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

    public AjaxResult getHeadAndTailCode(String lineId) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //根据产线编码查询url
            StringBuilder sql = new StringBuilder(" select ID,MOMLINECODE,URL from DGMOMPTDGYJYLINEMANAGEMENT where ID = '" + lineId + "'");
            LineManagement lineManagement = JDBCUtils.getInstance(conn,LineManagement.class,sql.toString());
            if(lineManagement == null || lineManagement.getId() == null){
                throwException("产线不存在", -1);
            }
            if(StringUtils.isNull(lineManagement.getUrl())){
                throwException("产线未绑定剥标机地址", -1);
            }
//            String xmlParam = HttpClientUtils.getXmlInfo("1");
//            System.out.println(xmlParam);
//            String result = HttpClientUtils.postXML("http://" + lineManagement.getUrl() + "/BobiaoWeb.asmx", xmlParam);
////            //===============测试====================
////            String xmlParam = HttpClientUtils.getXmlInfo("1");
////            System.out.println(xmlParam);
////            String result = HttpClientUtils.postXML("http://192.168.23.99:9000/BobiaoWeb.asmx", xmlParam);
////            //===============测试====================
//            Map<String, Object> resultMap = JSONUtils.readJson2Object(HttpClientUtils.getTargetXmlValue(result, "QueryResult"), Map.class);
//            if (StringUtils.isNull(resultMap)) {
//                throwException("剥标机接口请求失败", -1);
//            }
//            String code = (String) resultMap.get("resultState");
//            if (StringUtils.isEmpty(code) || "0".equals(code)) {
//                throwException("剥标机接口请求失败", -1);
//            }
            conn.commit();
            return AjaxResult.success("查询成功",2000000);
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
     * 产线变更
     * @param id
     * @param momproductionlinesid
     * @return
     */
    public AjaxResult updateMomproductionlines(String id, String momproductionlinesid) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = ExtensionPlanSql.updateMomproductionlines(id,momproductionlinesid);
            int update = JDBCUtils.update(conn, sql.toString());
            if (update == 0) {
                throwException("派产线变更失败!!!", -1);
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

    public AjaxResult findZzpInfoByCode(String allCode) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //查询线边库；
            StringBuilder xbk = ExtensionPlanSql.findXbkByCode666(allCode);
            List<DgMomZzmKc> forList = JDBCUtils.getForList(conn, DgMomZzmKc.class, xbk.toString());
            if (forList == null || forList.size() == 0) {
                throwException("扫描的条码无效,线边库中不存在该条码对应的在制品！;", -1);
            }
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


    /**
     *
     * 根据工号，部件号
     * 查询部件临改信息
     *
     */
    public AjaxResult findBjLgInfo(DgMomPartPlan dgmompartplan) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = ExtensionPlanSql.findBjLgInfo(dgmompartplan);
            List<DgMomPartPlan> dgMomPartPlanList = JDBCUtils.getForList(conn,DgMomPartPlan.class,sql.toString());
            conn.commit();
            return AjaxResult.success("操作成功！",dgMomPartPlanList);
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
     *
     * 根据接长计划id,查询在制品信息
     *
     */
    public AjaxResult findZzpInfo(String id) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = ExtensionPlanSql.findZzpInfo(id);
            List<DgMomZzmKc> dgMomPartPlanList = JDBCUtils.getForList(conn,DgMomZzmKc.class,sql.toString());
            conn.commit();
            return AjaxResult.success("操作成功！",dgMomPartPlanList);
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
     *
     * 自动组焊线任务（SCADA上位机） 机焊任务报工------撤回
     * 机焊任务报工------撤回
     * 102
     * 根据在制品ID
     *
     */
    public AjaxResult scadaReportWorkToMomCancel(ScadaReportWorkToMom scadareportworktomom) {
        Connection conn = null;
        try {

            syslog.error("===================MOM系统进行机焊任务报工撤回开始");
            syslog.error("===================MOM系统进行机焊任务报工撤回开始");

            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            String zzpid = scadareportworktomom.getZzpid();
            if(zzpid == null || zzpid.equals("")){
                throwException("请求参数为空", -1);
            }
            //根据在制品ID，查询在制品表，获取接长计划ID（MOMBY1）
            //根据在制品ID，查询派工单明细ID;
            StringBuilder sql111 = ExtensionPlanSql.findExtensionPlanSqlById(zzpid);
            ExtensionPlanInfo extensionplaninfo = JDBCUtils.getInstance(conn,ExtensionPlanInfo.class,sql111.toString());
            if(extensionplaninfo == null ||
                    extensionplaninfo.getMOMDISPATCHINGDETAILORDERID() == null ||
                    extensionplaninfo.getJCJHID() == null){
                throwException("接长计划查询失败", -1);
            }
            //更新派工单明细表;
            StringBuilder updateDispatchorderdetailSql = ExtensionPlanSql.updateDispatchorderdetailSql(extensionplaninfo.getMOMDISPATCHINGDETAILORDERID());
            int updateDispatchorderdetailCount = JDBCUtils.update(conn, updateDispatchorderdetailSql.toString());
            if(updateDispatchorderdetailCount == 0){
                throwException("更新派工单明细表失败", -1);
            }
            //更新派工单表
            StringBuilder updateDispatchorderSql = ExtensionPlanSql.updateDispatchorderSql(extensionplaninfo.getMOMDISPATCHINGDETAILORDERID());
            int updateDispatchorderCount = JDBCUtils.update(conn, updateDispatchorderSql.toString());
            if(updateDispatchorderCount == 0){
                throwException("更新派工单表失败", -1);
            }
            //更新接长计划表
            StringBuilder updateExtensionplanInfoSql = ExtensionPlanSql.updateExtensionplanInfoSql(extensionplaninfo.getJCJHID());
            int updateExtensionplanInfoCount = JDBCUtils.update(conn, updateExtensionplanInfoSql.toString());
            if(updateExtensionplanInfoCount == 0){
                throwException("更新接长计划表失败", -1);
            }
            //删除报工记录
            StringBuilder deleteBzBgSql = ExtensionPlanSql.deleteBzBgSql(zzpid);
            int deleteBzBgCount = JDBCUtils.update(conn, deleteBzBgSql.toString());
            if(deleteBzBgCount == 0){
                throwException("删除报工记录表失败", -1);
            }
            //删除在制品表
            StringBuilder deleteZzpSql = ExtensionPlanSql.deleteZzpSql(zzpid);
            int deleteZzpCount = JDBCUtils.update(conn, deleteZzpSql.toString());
            if(deleteZzpCount == 0){
                throwException("删除在制品表失败", -1);
            }
            //更新探伤表；
            StringBuilder updateWeldqcTaskSql = ExtensionPlanSql.updateWeldqcTaskSql(zzpid);
            int updateWeldqcTaskCount = JDBCUtils.update(conn, updateWeldqcTaskSql.toString());
            if(updateWeldqcTaskCount == 0){
                throwException("更新探伤表失败", -1);
            }

            //更新焊缝明细表
            StringBuilder updateHfmxbSql = ExtensionPlanSql.updateHfmxbSql(zzpid);
            int updateHfmxbCount = JDBCUtils.update(conn, updateHfmxbSql.toString());
            if(updateHfmxbCount == 0){
                throwException("更新焊缝明细表", -1);
            }


            //请求集控的接口做机焊任务的撤回
            Map<String,Object> requestMap = new HashMap<>();
            requestMap.put("plan_id",extensionplaninfo.getJCJHID());
            requestMap.put("barcode",extensionplaninfo.getMOMTUBECOILTOPCODE()+","+extensionplaninfo.getMOMTUBECOILTAILCODE());
            syslog.error("===================请求参数：" + JSONUtils.map2Json(requestMap));
            //请求集控系统接口;
            RequestBody body = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), JSONUtils.map2Json(requestMap));
            OkHttpClient client = new OkHttpClient();
            Request request = new Request.Builder()
                    .url(ConstantAllocation.ESB_ZS+"/com.dec.mfg.mdc.102.PostEscalationWrokZHX")
                    .method("POST", body)
                    .addHeader("Content-Type", "application/json")
                    .addHeader("ClientId", "com.dec.mfg.scada")
                    .addHeader("OperationCode", "com.dec.mfg.mdc.102.PostEscalationWrokZHX")
                    .build();
            try {
                Response response = client.newCall(request).execute();
                String returnDate = response.body().string();
                syslog.error("===================返回结果：+"+returnDate);
                if(response.code() == 200){
                    Map map = JSONUtils.readJson2Object(returnDate, Map.class);
                    Boolean returnStaute = (Boolean) map.get("data");
                    if(!returnStaute){
                        throwException(map.get("mesg")+"", -1);
                    }
                }else{
                    throwException("集控系统接口异常", -1);
                }
            } catch (IOException e) {
                throwException("集控系统接口异常:"+e.getMessage(), -1);
            }

            syslog.error("===================MOM系统进行机焊任务报工撤回开始");
            syslog.error("===================MOM系统进行机焊任务报工撤回开始");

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
     * MOM系统录入信息进行补报发起操作
     * 102机焊任务报工(补报转发操作)
     */
    public AjaxResult scadaReportWorkToMomBb(ScadaReportWorkToMom scadareportworktomom) {
        try {
            syslog.error("===================MOM系统录入信息进行补报发起操作开始");
            syslog.error("===================MOM系统录入信息进行补报发起操作开始");
            //参数校验；
            checkReportWorkParam(scadareportworktomom);
            //请求集控系统的接口，发起补报通知;
            Map<String,Object> requestMap = new HashMap<>();
            //派工单明细ID
            requestMap.put("order_id",scadareportworktomom.getOrder_id());
            //接长计划ID
            requestMap.put("plan_id",scadareportworktomom.getPlan_id());
            //报工数量，默认1
            requestMap.put("num",1);
            //产线ID
            requestMap.put("line_id",scadareportworktomom.getLine_id());
            //报工时间
            requestMap.put("endtime",scadareportworktomom.getEndtime());
            //头码/未码
            requestMap.put("barcode",scadareportworktomom.getBarcode());
            //分批订单ID
            requestMap.put("task_id",scadareportworktomom.getTask_id());
            //报工人
            requestMap.put("peportingworkerid",scadareportworktomom.getPeportingworkerid());
            //部件号
            requestMap.put("part_drawing_no",scadareportworktomom.getPart_drawing_no());
            //部件图号
            requestMap.put("drawingnum",scadareportworktomom.getDrawingnum());
            //工号
            requestMap.put("part_no",scadareportworktomom.getPart_no());
            //焊接方向
            requestMap.put("weldingdirection",scadareportworktomom.getWeldingdirection());
            //补报原因
            requestMap.put("bbyy",scadareportworktomom.getBbyy());
            syslog.error("===================请求参数：" + JSONUtils.map2Json(requestMap));
            //请求集控系统接口;
            RequestBody body = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), JSONUtils.map2Json(requestMap));
            OkHttpClient client = new OkHttpClient();
            Request request = new Request.Builder()
                    .url(ConstantAllocation.ESB_ZS+"/com.dec.mfg.mdc.102.PostEscalationWrokZHX")
                    .method("POST", body)
                    .addHeader("Content-Type", "application/json")
                    .addHeader("ClientId", "com.dec.mfg.scada")
                    .addHeader("OperationCode", "com.dec.mfg.mdc.102.PostEscalationWrokZHX")
                    .build();
            try {
                Response response = client.newCall(request).execute();
                String returnDate = response.body().string();
                syslog.error("===================返回结果：+"+returnDate);
                if(response.code() == 200){
                    Map map = JSONUtils.readJson2Object(returnDate, Map.class);
                    Boolean returnStaute = (Boolean) map.get("data");
                    if(!returnStaute){
                        throwException(map.get("mesg")+"", -1);
                    }
                }else{
                    throwException("集控系统接口异常", -1);
                }
            } catch (IOException e) {
                throwException("集控系统接口异常:"+e.getMessage(), -1);
            }

            syslog.error("===================MOM系统录入信息进行补报发起操作结束");
            syslog.error("===================MOM系统录入信息进行补报发起操作结束");

            return AjaxResult.success("操作成功！");
        } catch (BaseRuntimeException e) {
            e.printStackTrace();
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        }
    }



}




















