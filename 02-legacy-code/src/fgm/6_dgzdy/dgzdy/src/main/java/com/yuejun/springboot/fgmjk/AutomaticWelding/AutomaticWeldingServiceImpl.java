package com.yuejun.springboot.fgmjk.AutomaticWelding;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.yuejun.springboot.fgmjk.AssemblyPlan.AssemblyPlanSql;
import com.yuejun.springboot.fgmjk.AssemblyPlan.DgMomComponentBatchOrder;
import com.yuejun.springboot.fgmjk.AssemblyPlan.DgMomScgl;
import com.yuejun.springboot.fgmjk.ConstantAllocation;
import com.yuejun.springboot.fgmjk.DispatchOrderSettleAccounts.DispatchOrderSettleAccount;
import com.yuejun.springboot.fgmjk.ExtensionPlan103.DgMomgllxwlglljpfbmx;
import com.yuejun.springboot.fgmjk.PartScheduling.DgMomDispatchOrder;
import com.yuejun.springboot.fgmjk.PartScheduling.DgMombjpcglcz;
import com.yuejun.springboot.fgmjk.PartScheduling.PartSchedulingSql;
import com.yuejun.springboot.fgmjk.util.*;
import okhttp3.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

@Service
public class AutomaticWeldingServiceImpl {


    private static final Logger syslog = LoggerFactory.getLogger(AutomaticWeldingServiceImpl.class);

    SimpleDateFormat timeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");


    /**
     * 查询已经做过计划编制的部件计划
     *
     * @param dgmomscgl
     * @return
     */
    public AjaxResult findPartPlanListYbz(DgMomScgl dgmomscgl, Integer limitlength, Integer startpage) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            Integer totality = 0;
            StringBuilder findpartplanlistsql = AutomaticWeldingSql.findPartPlanListSql222(dgmomscgl);
            List<DgMomScgl> forList = JDBCUtils.getForList(conn, DgMomScgl.class,
                    StringUtils.getPageSqlByOracle(findpartplanlistsql.toString(), limitlength, startpage).toString());
            if (forList != null && forList.size() > 0) {
                //获取部件订单id
                String partorderplanids = forList.stream().map(DgMomScgl::getID).collect(Collectors.joining(","));
                StringBuilder findGpOrderListSql_111 = AutomaticWeldingSql.findGpOrderListSqlYHAll_111(partorderplanids);
                //StringBuilder findGpOrderListSql_333 = AutomaticWeldingSql.findGpOrderListSqlYHAll_333(StringUtils.getPageSqlByOracle(findpartplanlistsql.toString(), limitlength, startpage).toString());
                //根据部件订单的id，查询管屏的零件订单
                List<DgMomComponentBatchOrder> zdhListall_111 = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, findGpOrderListSql_111.toString());
                if (zdhListall_111 != null && zdhListall_111.size() > 0) {
                    //根据零件订单的id，查询管屏的分批零件订单
                    String orderids = zdhListall_111.stream().map(DgMomComponentBatchOrder::getID).collect(Collectors.joining(","));
                    StringBuilder findGpOrderListSql = AutomaticWeldingSql.findGpOrderListSqlYHAll(orderids);
                    List<DgMomComponentBatchOrder> zdhListall = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, findGpOrderListSql.toString());
                    if (zdhListall != null && zdhListall.size() > 0) {
                        Map<String, List<DgMomComponentBatchOrder>> collect = zdhListall.stream().collect(Collectors.groupingBy(DgMomComponentBatchOrder::getPARTORDERPLANID));
                        for (DgMomScgl dgMomScgl : forList) {
                            List<DgMomComponentBatchOrder> zdhList = collect.get(dgMomScgl.getID());
                            if (zdhList != null && zdhList.size() > 0) {
                                if (zdhList != null && zdhList.size() > 0) {
                                    dgMomScgl.setZPSNUMBER(new BigDecimal(zdhList.size()));
                                    Integer yscnumber = 0;
                                    String momby1 = "1";
                                    for (DgMomComponentBatchOrder dgMomComponentBatchOrder : zdhList) {
                                        int temp = 0;
                                        BigDecimal finishqty = dgMomComponentBatchOrder.getFINISHQTY();
                                        if (finishqty == null) {
                                            temp = 0;
                                        } else {
                                            temp = finishqty.intValue();
                                        }
                                        yscnumber += temp;
                                        dgMomScgl.setMOMBY1(momby1);
                                        dgMomScgl.setYSCNUMBER(new BigDecimal(yscnumber));
                                    }
                                }
                            }
                        }
                    }
                    List<DgMomScgl> forList1 = JDBCUtils.getForList(conn, DgMomScgl.class, findpartplanlistsql.toString());
                    totality = forList1.size();
                }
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
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    /**
     * 查询已生成落料订单的部件计划
     *
     * @param dgmomscgl
     * @return
     */
    public AjaxResult findPartPlanList(DgMomScgl dgmomscgl, Integer limitlength, Integer startpage) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            Integer totality = 0;
            StringBuilder findpartplanlistsql = AutomaticWeldingSql.findPartPlanListSql111(dgmomscgl, null);
            List<DgMomScgl> forList = JDBCUtils.getForList(conn, DgMomScgl.class,
                    StringUtils.getPageSqlByOracle(findpartplanlistsql.toString(), limitlength, startpage).toString());
            if (forList != null && forList.size() > 0) {
                //获取部件订单id
                String partorderplanids = forList.stream().map(DgMomScgl::getID).collect(Collectors.joining(","));
                StringBuilder findGpOrderListSql_222 = AutomaticWeldingSql.findGpOrderListSqlYHAll_111(partorderplanids);
                //StringBuilder findGpOrderListSql_222 = AutomaticWeldingSql.findGpOrderListSqlYHAll_222(StringUtils.getPageSqlByOracle(findpartplanlistsql.toString(), limitlength, startpage).toString());
                //根据部件订单的id，查询管屏的零件订单
                List<DgMomComponentBatchOrder> zdhListall_111 = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, findGpOrderListSql_222.toString());
                if (zdhListall_111 != null && zdhListall_111.size() > 0) {
                    //根据零件订单的id，查询管屏的分批零件订单
                    String orderids = zdhListall_111.stream().map(DgMomComponentBatchOrder::getID).collect(Collectors.joining(","));
                    StringBuilder findGpOrderListSql = AutomaticWeldingSql.findGpOrderListSqlYHAll(orderids);
                    List<DgMomComponentBatchOrder> zdhListall = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, findGpOrderListSql.toString());
                    if (zdhListall != null && zdhListall.size() > 0) {
                        Map<String, List<DgMomComponentBatchOrder>> collect = zdhListall.stream().collect(Collectors.groupingBy(DgMomComponentBatchOrder::getPARTORDERPLANID));
                        for (DgMomScgl dgMomScgl : forList) {
                            List<DgMomComponentBatchOrder> zdhList = collect.get(dgMomScgl.getID());
                            if (zdhList != null && zdhList.size() > 0) {
                                dgMomScgl.setZPSNUMBER(new BigDecimal(zdhList.size()));
                                Integer yxfnumber = 0;
                                Integer yscnumber = 0;
                                for (DgMomComponentBatchOrder dgMomComponentBatchOrder : zdhList) {
                                    int temp = 0;
                                    BigDecimal finishqty = dgMomComponentBatchOrder.getFINISHQTY();
                                    if (finishqty == null) {
                                        temp = 0;
                                    } else {
                                        temp = finishqty.intValue();
                                    }
                                    yscnumber += temp;
                                    String cdpandxpstaue = dgMomComponentBatchOrder.getCDPANDXPSTAUE();
                                    if (cdpandxpstaue != null && cdpandxpstaue.equals("1")) {
                                        yxfnumber++;
                                    }
                                }
                                dgMomScgl.setYSCNUMBER(new BigDecimal(yscnumber));
                                dgMomScgl.setYXFNUMBER(new BigDecimal(yxfnumber));
                            }
                        }
                    }
                }
                List<DgMomScgl> forList1 = JDBCUtils.getForList(conn, DgMomScgl.class, findpartplanlistsql.toString());
                totality = forList1.size();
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
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    public AjaxResult findGpOrderList(DgMomScgl dgmomscgl) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            //=============================层级序号业务====================================
            StringBuilder findGpOrderListSql111 = AutomaticWeldingSql.findGpOrderListSql111(dgmomscgl);
            List<DgMomComponentBatchOrder> forList111 = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, findGpOrderListSql111.toString());
            if (forList111 != null && forList111.size() > 0) {
                if (StringUtils.isEmpty(forList111.get(0).getMOMLEVELCODECJ())) {
                    //初始值1001，四位
                    int cjm = 1001;
                    for (DgMomComponentBatchOrder dgMomComponentBatchOrder : forList111) {
                        dgMomComponentBatchOrder.setMOMLEVELCODECJ(cjm + "");
                        cjm++;
                        //修改层级码；
                        StringBuilder updateSql = AutomaticWeldingSql.updateBatchOrderSql(dgMomComponentBatchOrder);
                        int update = JDBCUtils.update(conn, updateSql.toString());
                        if (update == 0) {
                            throwException("数据操作失败！", -1);
                        }
                    }
                }
            }
            //=============================层级序号业务====================================
            //根据部件计划查询管屏信息;
            StringBuilder findGpOrderListSql = AutomaticWeldingSql.findGpOrderListSql(dgmomscgl);
            List<DgMomComponentBatchOrder> zdhList = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, findGpOrderListSql.toString());

            conn.commit();
            return AjaxResult.success("查询成功！", zdhList);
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

    public AjaxResult findGpAndCdpAndXpOrderList(DgMomScgl dgmomscgl) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<DgMomComponentBatchOrder> zdhListz = new ArrayList<>();
            //根据部件计划查询管屏信息(已经做过计划编制的管屏)
            StringBuilder findGpOrderListSql = AutomaticWeldingSql.findGpOrderListSqlJHBZ(dgmomscgl);
            List<DgMomComponentBatchOrder> forList = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, findGpOrderListSql.toString());
            if (forList != null && forList.size() > 0) {
                //根据管屏查询管屏下的次大屏和小屏;
                for (DgMomComponentBatchOrder dgMomComponentBatchOrder : forList) {
//                    if(dgMomComponentBatchOrder.getCOMPNAME().contains("14")){
//                        System.out.println("11111111111");
//                    }
                    StringBuilder gpAndCdpAndXpOrderSql = AutomaticWeldingSql.findGpAndCdpAndXpOrderSql(dgMomComponentBatchOrder);
                    List<DgMomComponentBatchOrder> zdhList = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, gpAndCdpAndXpOrderSql.toString());
                    if (zdhList != null && zdhList.size() > 0) {
                        for (DgMomComponentBatchOrder momComponentBatchOrder : zdhList) {
                            momComponentBatchOrder.setGPDDFPID(dgMomComponentBatchOrder.getID());
                            momComponentBatchOrder.setBEGINDATE(null);
                            momComponentBatchOrder.setPCJM(dgMomComponentBatchOrder.getMOMLEVELCODECJ());

                            //=======================================================================================================
                            StringBuilder findXPSql = AutomaticWeldingSql.findXPSql();
                            //小屏形式
                            List<AutomaticWeldPaoDetail> data = JDBCUtils.getForList(conn, AutomaticWeldPaoDetail.class, findXPSql.toString(),
                                    momComponentBatchOrder.getMOMJOBNUMBER(),
                                    momComponentBatchOrder.getMOMPARTSDRAWINGNUMBER(),
                                    momComponentBatchOrder.getDRAWING(),
                                    momComponentBatchOrder.getLENGTHNUM());
                            String extensionType = "";
                            if (data != null && data.size() > 0) {
                                List<AutomaticWeldPaoDetail> detailList = data.stream().filter(distinctByKey(n -> n.getID())).collect(Collectors.toList());
                                for (int j = 0; j < detailList.size(); j++) {
                                    String s = "";
                                    for (int i = 0; i < data.size(); i++) {
                                        if (detailList.get(j).getID().equals(data.get(i).getID())) {
                                            if (data.get(i).getMOMORIENTATION() != null) {
                                                if (data.get(i).getMOMISSTANDARDEND().equals("1")) {
                                                    if (data.get(i).getMOMORIENTATION().contains("上") || data.get(i).getMOMORIENTATION().contains("左")) {
                                                        s = s + data.get(i).getMOMORIENTATION() + " " + data.get(i).getMOMLENGTH() + "+";
                                                    } else
                                                        s = s + data.get(i).getMOMLENGTH() + " " + data.get(i).getMOMORIENTATION() + "+";
                                                } else
                                                    s = s + data.get(i).getMOMLENGTH() + "+";
                                            } else
                                                s = s + data.get(i).getMOMLENGTH() + "+";
                                        }
                                    }
                                    s = s.substring(0, s.length() - 1);
                                    extensionType += "," + s;
                                }
                            }
                            //========================================================================================================
                            momComponentBatchOrder.setJCXS(extensionType);

                        }
                        zdhListz.addAll(zdhList);
                    }
                }
            }
            conn.commit();
            return AjaxResult.success("查询成功！", zdhListz);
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


//    public JSONObject getExtensionType(ExtensionFormVo vo) {
//        JSONObject JS = new JSONObject();
//        JS.put("info", "获取拼法数据成功!");
//        JS.put("status", 200);
//        Connection conn = null;
//        try {
//            conn = jdbcutils.getConnection();
//            conn.setAutoCommit(false);
//            if(vo.getExtensionForms()!=null&&vo.getExtensionForms().size()>0)
//                for (int t = 0; t < vo.getExtensionForms().size(); t++) {
//                    //小屏形式
//                    List<AutomaticWeldPaoDetail> data = jdbcutils.getForList(conn, AutomaticWeldPaoDetail.class, AutomaticWeldingPaoSql.getExtensionForm.getAutomaticWeldingPaoSql(),
//                            vo.getExtensionForms().get(t).getMOMJOBNUMBER(),
//                            vo.getExtensionForms().get(t).getMOMPARTSDRAWINGNUMBER(),
//                            vo.getExtensionForms().get(t).getMOMCOMPONENTDRAWINGNO(),
//                            vo.getExtensionForms().get(t).getMOMLENGTH());
//                    String extensionType = "";
//                    if (data != null && data.size() > 0) {
//                        List<AutomaticWeldPaoDetail> detailList = data.stream().filter(distinctByKey(n -> n.getID())).collect(Collectors.toList());
//                        for (int j = 0; j < detailList.size(); j++) {
//                            String s = "";
//                            for (int i = 0; i < data.size(); i++) {
//                                if (detailList.get(j).getID().equals(data.get(i).getID())) {
//                                    if (data.get(i).getMOMORIENTATION() != null) {
//                                        if (data.get(i).getMOMISSTANDARDEND().equals("1")) {
//                                            if (data.get(i).getMOMORIENTATION().contains("上") || data.get(i).getMOMORIENTATION().contains("左")) {
//                                                s = s + data.get(i).getMOMORIENTATION() + " " + data.get(i).getMOMLENGTH() + "+";
//                                            } else
//                                                s = s + data.get(i).getMOMLENGTH() + " " + data.get(i).getMOMORIENTATION() + "+";
//                                        } else
//                                            s = s + data.get(i).getMOMLENGTH() + "+";
//                                    } else
//                                        s = s + data.get(i).getMOMLENGTH() + "+";
//                                }
//                            }
//                            s = s.substring(0, s.length() - 1);
//                            extensionType += "," + s;
//                        }
//                        vo.getExtensionForms().get(t).setFORM(extensionType == "" ? "" : extensionType.substring(1));
//                    }
//                }
//            JS.put("data",vo);
//            conn.commit();
//        } catch (Exception e) {
//            //异常时数据回滚
//            jdbcutils.dataRollback(conn);
//            e.printStackTrace();
//            if (e.getLocalizedMessage() == null) {
//                JS.put("info", "空指针异常!");
//            } else
//                JS.put("info", e.getLocalizedMessage());
//            JS.put("status", 510);
//        } finally {
//            jdbcutils.closeResource(conn, null, null);
//        }
//        return JS;
//    }


    /**
     * 根据管屏订单的ID,查询管屏下的次大屏和小屏；
     *
     * @param dgMomComponentBatchOrder
     * @return
     */
    public AjaxResult findCdpAndXpOrderList(DgMomComponentBatchOrder dgMomComponentBatchOrder, Integer czle) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<DgMomComponentBatchOrder> forList = new ArrayList<>();
            if (dgMomComponentBatchOrder.getCOMPNAME().contains("管屏") || dgMomComponentBatchOrder.getCOMPNAME().contains("管组")) {
                StringBuilder cdpSql = AutomaticWeldingSql.findCdpAndXPOrderListSql(dgMomComponentBatchOrder);
                forList = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, cdpSql.toString());
                if (forList != null && forList.size() > 0) {
                    for (DgMomComponentBatchOrder momComponentBatchOrder : forList) {
                        if (momComponentBatchOrder.getLJLB().equals("小屏")) {
                            momComponentBatchOrder.setHASCHILDREN(false);
                        } else {
                            //当前是次大屏，判断次大屏下是否存在小屏或者次大屏
                            momComponentBatchOrder.setHASCHILDREN(false);
                            //查询次大屏；
                            StringBuilder cdpSql1111 = AutomaticWeldingSql.findCdpOrderListSql(momComponentBatchOrder);
                            List<DgMomComponentBatchOrder> forList1111 = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, cdpSql1111.toString());
                            if (forList1111 != null && forList1111.size() > 0) {
                                //有次大屏;
                                momComponentBatchOrder.setHASCHILDREN(true);
                            } else {
                                //查询小屏信息;
                                StringBuilder xpSql2222 = AutomaticWeldingSql.findXpOrderListSql(momComponentBatchOrder);
                                List<DgMomComponentBatchOrder> forList2222 = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, xpSql2222.toString());
                                if (forList2222 != null && forList2222.size() > 0) {
                                    //有小大屏;
                                    momComponentBatchOrder.setHASCHILDREN(true);
                                }
                            }
                        }
                    }
                }
            }
            if (dgMomComponentBatchOrder.getCOMPNAME().contains("次大屏")) {
                //根据次大屏查询次大屏
                StringBuilder cdpSql = AutomaticWeldingSql.findCdpOrderListSql(dgMomComponentBatchOrder);
                List<DgMomComponentBatchOrder> forList111 = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, cdpSql.toString());
                if (forList111 != null && forList111.size() > 0) {
                    for (DgMomComponentBatchOrder momComponentBatchOrder : forList111) {
                        momComponentBatchOrder.setHASCHILDREN(false);
                        //判断次大屏下是否有下级；
                        //查询小屏信息;
                        StringBuilder xpSql2222 = AutomaticWeldingSql.findXpOrderListSql(momComponentBatchOrder);
                        List<DgMomComponentBatchOrder> forList2222 = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, xpSql2222.toString());
                        if (forList2222 != null && forList2222.size() > 0) {
                            //有小大屏;
                            momComponentBatchOrder.setHASCHILDREN(true);
                        }
                    }
                    forList.addAll(forList111);
                }
                //查询小屏信息;
                StringBuilder xpSql = AutomaticWeldingSql.findXpOrderListSql(dgMomComponentBatchOrder);
                List<DgMomComponentBatchOrder> forList222 = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, xpSql.toString());
                if (forList222 != null && forList222.size() > 0) {
                    for (DgMomComponentBatchOrder momComponentBatchOrder : forList222) {
                        momComponentBatchOrder.setHASCHILDREN(false);
                    }
                    forList.addAll(forList222);
                }
            }

            if (forList != null && forList.size() > 0) {
                int cjm = 1001;
                for (DgMomComponentBatchOrder momComponentBatchOrder : forList) {
                    //更新序号;
                    if (StringUtils.isEmpty(momComponentBatchOrder.getMOMLEVELCODECJ())) {
                        //=========处理层级码；
                        String momlevelcodecj = dgMomComponentBatchOrder.getMOMLEVELCODECJ();
                        momComponentBatchOrder.setMOMLEVELCODECJ(momlevelcodecj + cjm);
                        cjm++;
                        //修改层级码；
                        StringBuilder updateSql = AutomaticWeldingSql.updateBatchOrderSql(momComponentBatchOrder);
                        int update = JDBCUtils.update(conn, updateSql.toString());
                        if (update == 0) {
                            throwException("数据操作失败！", -1);
                        }
                    }
                }
            }

            //处理次次大屏问题；
            if (forList != null && forList.size() > 0) {
                for (DgMomComponentBatchOrder momComponentBatchOrder : forList) {
                    String ljlb = momComponentBatchOrder.getLJLB();
                    String momlevelcodecj = momComponentBatchOrder.getMOMLEVELCODECJ();
                    if (ljlb.equals("次大屏") && momlevelcodecj.length() == 12) {
                        //该零件是次次大屏;
                        //查询小屏信息，赋值层级码；
                        StringBuilder xpSql = AutomaticWeldingSql.findXpOrderListSqlYH555(momComponentBatchOrder);
                        List<DgMomComponentBatchOrder> forList222 = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, xpSql.toString());
                        int cjm = 1001;
                        if (forList222 != null && forList222.size() > 0) {
                            for (DgMomComponentBatchOrder momComponentBatchOrder222 : forList222) {
                                momComponentBatchOrder222.setMOMLEVELCODECJ(momlevelcodecj + cjm);
                                cjm++;
                                //===================
                                //修改层级码；
                                StringBuilder updateSql = AutomaticWeldingSql.updateBatchOrderSql(momComponentBatchOrder222);
                                int update = JDBCUtils.update(conn, updateSql.toString());
                                if (update == 0) {
                                    throwException("数据操作失败！", -1);
                                }
                                System.out.println("=====================更新小屏=================");
                            }
                        }
                    }
                }
            }

            if (czle == 1) {
                //更新部件同步状态;
                StringBuilder updatePartMomBy10Sql = AutomaticWeldingSql.updatePartMomBy10Sql(dgMomComponentBatchOrder.getPARTORDERPLANID());
                int update = JDBCUtils.update(conn, updatePartMomBy10Sql.toString());
                if (update == 0) {
                    throwException("部件更新失败！", -1);
                }
            }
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
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            System.out.println("================================");
            JDBCUtils.closeResource(conn, null, null);
        }


    }


    /**
     * 小屏和次大屏下发派工,生成班计划
     *
     * @param dgMomComponentBatchOrderList
     * @return
     */
    public AjaxResult makeCdpAndXpClassPlan(List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList) {


        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);


            syslog.info(">>>>>>>>>>>>>>>>>>>>>>自动焊班计划结束");
            String caf_web_session = "";
            ServletRequestAttributes servletRequestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            HttpServletRequest request = servletRequestAttributes.getRequest();
            javax.servlet.http.Cookie[] cookies = request.getCookies();
            if (cookies != null && cookies.length > 0) {
                for (Cookie value : cookies) {
                    if ("caf_web_session".equals(value.getName())) {
                        caf_web_session = value.getValue();
                    }
                }
            }
            System.out.println("===========session" + caf_web_session);
            //参数校验；
            if (dgMomComponentBatchOrderList == null || dgMomComponentBatchOrderList.size() == 0) {
                throwException("请选择管屏订单！", -1);
            }

            List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList_clh = new ArrayList<>();

//            for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList) {
//                //设备ID
//                String devicetypeid = dgMomComponentBatchOrder.getDEVICETYPEID();
//                if (StringUtils.isEmpty(devicetypeid)) {
//                    throwException("选中的数据，设备必填！", -1);
//                }
//                String begindate = dgMomComponentBatchOrder.getBEGINDATE();
//                if (StringUtils.isEmpty(begindate)) {
//                    throwException("选中的数据，计划开始时间必填！", -1);
//
//                }
//                String bcxfnuber = dgMomComponentBatchOrder.getBCXFNUBER();
//                if (StringUtils.isEmpty(bcxfnuber)) {
//                    throwException("选中的数据，本次下发量必填！", -1);
//                }
//
//                if (dgMomComponentBatchOrder.getLJLB().equals("次大屏")) {
//                    dgMomComponentBatchOrder.setBCXFNUBER("1");
//                    //次大屏一次只能下发1个；
//                    int i = dgMomComponentBatchOrder.getQTY().intValue();
//                    for (int j = 0; j < i; j++) {
//                        dgMomComponentBatchOrderList_clh.add(dgMomComponentBatchOrder);
//                    }
//                } else {
//                    dgMomComponentBatchOrder.setBCXFNUBER(dgMomComponentBatchOrder.getQTY().toString());
//                    dgMomComponentBatchOrderList_clh.add(dgMomComponentBatchOrder);
//                }
//
//
//            }

            for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList) {
                //设备ID
                String devicetypeid = dgMomComponentBatchOrder.getDEVICETYPEID();
                if(StringUtils.isEmpty(devicetypeid)){
                    throwException("选中的数据，设备必填！", -1);
                }
                String begindate = dgMomComponentBatchOrder.getBEGINDATE();
                if(StringUtils.isEmpty(begindate)){
                    throwException("选中的数据，计划开始时间必填！", -1);
                }
                String bcxfnuber = dgMomComponentBatchOrder.getBCXFNUBER();
                if(StringUtils.isEmpty(bcxfnuber)){
                    throwException("选中的数据，本次下发量必填！", -1);
                }
                if(dgMomComponentBatchOrder.getLJLB().equals("次大屏")){
                    //次大屏一次只能下发1个；
                    int i = dgMomComponentBatchOrder.getQTY().intValue();
                    for (int j = 0; j < i; j++) {
                        DgMomComponentBatchOrder dgMomComponentBatchOrder_temp = new DgMomComponentBatchOrder();
                        BeanUtils.copyProperties(dgMomComponentBatchOrder,dgMomComponentBatchOrder_temp);
                        dgMomComponentBatchOrder_temp.setBCXFNUBER("1");
                        dgMomComponentBatchOrder_temp.setMOMBY6(""+j);
                        dgMomComponentBatchOrderList_clh.add(dgMomComponentBatchOrder_temp);
                    }
                }else{

                    if(dgMomComponentBatchOrder.getLJLB().equals("小屏") && dgMomComponentBatchOrder.getMOMLEVELCODECJ().length() == 8){
                        //小屏一次只能下发1个；
                        int i = dgMomComponentBatchOrder.getQTY().intValue();
                        for (int j = 0; j < i; j++) {
                            DgMomComponentBatchOrder dgMomComponentBatchOrder_temp = new DgMomComponentBatchOrder();
                            BeanUtils.copyProperties(dgMomComponentBatchOrder,dgMomComponentBatchOrder_temp);
                            dgMomComponentBatchOrder_temp.setBCXFNUBER("1");
                            dgMomComponentBatchOrder_temp.setMOMBY6(""+j);
                            dgMomComponentBatchOrderList_clh.add(dgMomComponentBatchOrder_temp);
                        }
                    }else{
                        DgMomComponentBatchOrder dgMomComponentBatchOrder_temp = new DgMomComponentBatchOrder();
                        BeanUtils.copyProperties(dgMomComponentBatchOrder,dgMomComponentBatchOrder_temp);
                        dgMomComponentBatchOrder_temp.setBCXFNUBER(dgMomComponentBatchOrder.getQTY().toString());
                        dgMomComponentBatchOrder_temp.setMOMBY6("" + 0);
                        dgMomComponentBatchOrderList_clh.add(dgMomComponentBatchOrder_temp);

                    }
                }
            }


            for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList_clh) {
                //生成自动焊任务=========
                SimpleDateFormat timeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                DgMomFgmzdhewb dgMomFgmzdhewb = new DgMomFgmzdhewb();
                dgMomFgmzdhewb.setID(UUID.randomUUID().toString());
                dgMomFgmzdhewb.setMOMCOMPONENTORDERID(dgMomComponentBatchOrder.getID());  //次大屏，小屏，订单分批id
                dgMomFgmzdhewb.setMOMDATASTATE("0");
                dgMomFgmzdhewb.setMOMDEMANDQTY(dgMomComponentBatchOrder.getBCXFNUBER());
                dgMomFgmzdhewb.setMOMDISPATCHINGGROUP(dgMomComponentBatchOrder.getWORKGROUPID());
                dgMomFgmzdhewb.setMOMLEADTIME(dgMomComponentBatchOrder.getENDDATESTR());
                dgMomFgmzdhewb.setMOMPLANSTARTTIME(dgMomComponentBatchOrder.getBEGINDATE());
                dgMomFgmzdhewb.setMOMPARTORDERID(dgMomComponentBatchOrder.getPARTORDERPLANID());
                dgMomFgmzdhewb.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
                dgMomFgmzdhewb.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
                //下发设备
                dgMomFgmzdhewb.setMOMBY10(dgMomComponentBatchOrder.getDEVICETYPEID());
                dgMomFgmzdhewb.setMOMBY9(dgMomComponentBatchOrder.getLJLB());

                dgMomFgmzdhewb.setMOMBY6(dgMomComponentBatchOrder.getMOMBY6());


                dgMomFgmzdhewb.setWORKCENTER("BC");

                dgMomFgmzdhewb.setMOMCOMPONENTORDERIDP(dgMomComponentBatchOrder.getCOMPONENTORDERID());

                StringBuilder saveZdhSql = AutomaticWeldingSql.toSaveZdhSql(dgMomFgmzdhewb);
                int update1 = JDBCUtils.update(conn, saveZdhSql.toString(),
                        dgMomFgmzdhewb.getID(), dgMomFgmzdhewb.getMOMCOMPONENTORDERID(), dgMomFgmzdhewb.getMOMDATASTATE(),
                        dgMomFgmzdhewb.getMOMDEMANDQTY(), dgMomFgmzdhewb.getMOMDISPATCHINGGROUP(), dgMomFgmzdhewb.getMOMLEADTIME(),
                        dgMomFgmzdhewb.getMOMPARTORDERID(), dgMomFgmzdhewb.getMOMPLANSTARTTIME(), dgMomFgmzdhewb.getMOMCREATEEDIT_CREATEDBY(),
                        dgMomFgmzdhewb.getMOMCREATEEDIT_CREATEDON(), dgMomFgmzdhewb.getMOMBY10(), dgMomFgmzdhewb.getMOMBY9(), dgMomFgmzdhewb.getWORKCENTER(), dgMomFgmzdhewb.getMOMCOMPONENTORDERIDP(), dgMomFgmzdhewb.getMOMBY6());
                if (update1 == 0) {
                    throwException("生成自动焊任务生成失败,SQL异常！", -1);
                }


                //自动焊任务ID
                dgMomComponentBatchOrder.setZDHTASKID(dgMomFgmzdhewb.getID());
                //更新订单分批数据（派发数量）
                StringBuilder cdpAndXpSql = AutomaticWeldingSql.findCdpAndXpSql(dgMomComponentBatchOrder);
                DgMomComponentBatchOrder dgMomComponentBatchOrder222 = JDBCUtils.getInstance(conn, DgMomComponentBatchOrder.class, cdpAndXpSql.toString());
                String momby8 = dgMomComponentBatchOrder222.getMOMBY8();
                int momby88 = Integer.parseInt(momby8) + Integer.parseInt(dgMomComponentBatchOrder.getBCXFNUBER());
                if (dgMomComponentBatchOrder222.getQTY().intValue() < momby88) {
                    throwException("不可超额下发！！！", -1);
                }
                dgMomComponentBatchOrder222.setMOMBY8(momby88 + "");
                //更新分批订单；
                StringBuilder updateCdpSql = AutomaticWeldingSql.updateCdpSql();
                int update222 = JDBCUtils.update(conn, updateCdpSql.toString(), dgMomComponentBatchOrder222.getMOMBY8(), dgMomComponentBatchOrder222.getID());
                if (update222 == 0) {
                    throwException("更新累计下发数量SQL异常！", -1);
                }
            }
            //更新班计划的下发状态；
            //查询计划数和累计下发数；

            String assemblyplanstatus = "0";
            DgMomScgl dgmomscgl11 = new DgMomScgl();
            dgmomscgl11.setPARTORDERPLANID(dgMomComponentBatchOrderList.get(0).getPARTORDERPLANID());
            List<DgMomComponentBatchOrder> zdhListz = new ArrayList<>();
            //根据部件计划查询管屏信息;
            StringBuilder findGpOrderListSql = AutomaticWeldingSql.findGpOrderListSql(dgmomscgl11);
            List<DgMomComponentBatchOrder> forList = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, findGpOrderListSql.toString());
            if (forList != null && forList.size() > 0) {
                //根据管屏查询管屏下的次大屏和小屏;
                for (DgMomComponentBatchOrder dgMomComponentBatchOrder : forList) {
                    StringBuilder gpAndCdpAndXpOrderSql = AutomaticWeldingSql.findGpAndCdpAndXpOrderSql(dgMomComponentBatchOrder);
                    List<DgMomComponentBatchOrder> zdhList = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, gpAndCdpAndXpOrderSql.toString());
                    if (zdhList != null && zdhList.size() > 0) {
                        for (DgMomComponentBatchOrder momComponentBatchOrder : zdhList) {
                            momComponentBatchOrder.setGPDDFPID(dgMomComponentBatchOrder.getID());
                            momComponentBatchOrder.setBEGINDATE(null);
                            momComponentBatchOrder.setPCJM(dgMomComponentBatchOrder.getMOMLEVELCODECJ());
                        }
                        zdhListz.addAll(zdhList);
                    }
                }
                int jhl = 0;
                int pfl = 0;
                for (DgMomComponentBatchOrder dgMomComponentBatchOrder : zdhListz) {
                    String momby8 = dgMomComponentBatchOrder.getMOMBY8();
                    if (StringUtils.isEmpty(momby8)) {
                        momby8 = "0";
                    }
                    jhl = jhl + dgMomComponentBatchOrder.getQTY().intValue();
                    pfl = pfl + Integer.parseInt(momby8);
                }
                if (pfl == 0) {
                    assemblyplanstatus = "0";
                } else if (jhl == pfl) {
                    assemblyplanstatus = "2";
                } else {
                    assemblyplanstatus = "1";
                }
                //更新下发情况；
                StringBuilder updateSCGL = AutomaticWeldingSql.updateSCGLSql(dgMomComponentBatchOrderList.get(0).getPARTORDERPLANID(), assemblyplanstatus);
                int update111 = JDBCUtils.update(conn, updateSCGL.toString());
                if (update111 == 0) {
                    throwException("更新生产管理表SQL异常！", -1);
                }
            }


            //数据去重；
            List<DispatchOrderSettleAccount> pgdList = new ArrayList<>();
            //List<String> collect = dgMomComponentBatchOrderList.stream().map(DgMomComponentBatchOrder::getID).collect(Collectors.toList());
            //根据分批生产订单ID，查询派工单;
            for (DgMomComponentBatchOrder dgmomcomponentbatchorder : dgMomComponentBatchOrderList) {
                String s = dgmomcomponentbatchorder.getID();
                //信息校验
                //============查询分批生产订单信息====================
                StringBuilder scddfpSql = AutomaticWeldingSql.findFpScddOrderListSql(s);
                DgMomComponentBatchOrder dgMomComponentBatchOrder_temp = JDBCUtils.getInstance(conn, DgMomComponentBatchOrder.class, scddfpSql.toString());
                //判断该生产订单是否做过班计划;如果已做，跳过，否则向下执行;
                StringBuilder sql1 = AssemblyPlanSql.findDispatchOrderByID();
                List<DispatchOrderSettleAccount> forList111 = JDBCUtils.getForList(conn, DispatchOrderSettleAccount.class, sql1.toString(), s);
                if (forList111 == null || forList111.size() == 0) {
                    //没有派工单；
                    throwException("工号:【" + dgMomComponentBatchOrder_temp.getMOMJOBNUMBER() + "】," +
                            "部件号：【" + dgMomComponentBatchOrder_temp.getMOMPARTSDRAWINGNUMBER() + "】," +
                            "零件图号：【" + dgMomComponentBatchOrder_temp.getDRAWING() + "】," +
                            "没有派工单，无法下发班计划", -1);
                }
                //封装派工单ID
                for (DispatchOrderSettleAccount dispatchOrderSettleAccount : forList111) {
                    dispatchOrderSettleAccount.setBCXFNUBER(dgmomcomponentbatchorder.getBCXFNUBER());
                    dispatchOrderSettleAccount.setENDDATESTR(dgmomcomponentbatchorder.getENDDATESTR());
                    dispatchOrderSettleAccount.setBEGINDATE(dgmomcomponentbatchorder.getBEGINDATE());
                    dispatchOrderSettleAccount.setDEVICETYPEID(dgmomcomponentbatchorder.getDEVICETYPEID());
                    dispatchOrderSettleAccount.setZDHTASKID(dgmomcomponentbatchorder.getZDHTASKID());
                }
                pgdList.addAll(forList111);
            }

            //==========================================触发生成派工单明细===================================
            SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
            List<Map<String, Object>> reqparam = new ArrayList<>();
            for (DispatchOrderSettleAccount dispatchorder : pgdList) {
                //查询派工单信息;
                StringBuilder findPgdInfo = AutomaticWeldingSql.findPgdInfo(dispatchorder.getID());
                DgMomDispatchOrder instance = JDBCUtils.getInstance(conn, DgMomDispatchOrder.class, findPgdInfo.toString());
                Map<String, Object> dispatchOrder = new HashMap<>();
                dispatchOrder.put("teamId", instance.getWORKGROUPID());                     //班组
                dispatchOrder.put("planBeginDate", dispatchorder.getBEGINDATE());
                dispatchOrder.put("planEndDate", dispatchorder.getENDDATESTR());
                dispatchOrder.put("teamPlanQty", Integer.parseInt(dispatchorder.getBCXFNUBER()));
                dispatchOrder.put("teamClassesId", "66a26732-4a49-4915-8374-a64808b1f677"); //班次
                dispatchOrder.put("processRemark", "装配计划下发自动生成班计划");
                dispatchOrder.put("devicetypeId", dispatchorder.getDEVICETYPEID());
                dispatchOrder.put("zdhTaskId", dispatchorder.getZDHTASKID());
                dispatchOrder.put("id", instance.getID());
                Map<String, String> wl = new HashMap<>();
                wl.put("materialId", instance.getMATERIALID());
                dispatchOrder.put("materialSpecification", wl);
                reqparam.add(dispatchOrder);
            }
            Map<String, Object> zzparam111 = new HashMap<>();
            zzparam111.put("finishTeamPlanReqData", reqparam);
            String list2Json111 = JSONUtils.map2Json(zzparam111);
            //System.out.println("====================请求老郭接口参数====================");
            //System.out.println(list2Json111);
            //System.out.println("====================请求老郭接口参数====================");

            syslog.info(">>>>>>>>>>>>>>>>>>>>>>请求接口参数");
            syslog.info(">>>>>>>>>>>>>>>>>>>>>>" + list2Json111);

            //请求老郭接口；
            OkHttpClient client111 = new OkHttpClient().newBuilder().build();
            MediaType mediaType111 = MediaType.parse("application/json");
            RequestBody body111 = RequestBody.create(mediaType111, list2Json111);
            Request request111 = new Request.Builder()
                    .url(ConstantAllocation.JKADDRESS + "/api/dgmompt/dgmomgl/v1.0/teamplanedit/service/finishteamplan")
                    .method("PUT", body111)
                    .addHeader("Content-Type", "application/json")
//                    .addHeader("Cookie", CAF_WEB_SESSION)
                    .addHeader("Cookie", "caf_web_session=" + caf_web_session)
                    .build();
            Response response111 = client111.newCall(request111).execute();

            //System.out.println("=========="+response111.toString());
            syslog.info(">>>>>>>>>>>>>>>>>>>>>>接口返回信息");
            syslog.info(">>>>>>>>>>>>>>>>>>>>>>" + response111.toString());

            if (response111.code() != 200) {
                String returnDate = response111.body().string() + "";
                //请求失败；
                Map map = JSONUtils.readJson2Object(returnDate, Map.class);
                throwException("接口问题:生成班计划失败！,详细原因：" + map.get("Detail"), -1);
            }

            conn.commit();
            return AjaxResult.success("操作成功！");
        } catch (BaseRuntimeException e) {
            syslog.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getAlterErrMessage());
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            e.printStackTrace();
            syslog.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            syslog.info(">>>>>>>>>>>>>>>>>>>>>>自动焊班计划结束");
            JDBCUtils.closeResource(conn, null, null);
        }


    }


    /**
     * 小屏和次大屏下发派工,生成班计划
     *
     * @param dgMomComponentBatchOrderList
     * @return
     */
    public void makeCdpAndXpClassPlan222(List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList, Connection conn,String kua) throws BaseException, IOException {
        SimpleDateFormat timeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        syslog.info(">>>>>>>>>>>>>>>>>>>>>>自动焊班计开始");
        String caf_web_session = "";
        ServletRequestAttributes servletRequestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = servletRequestAttributes.getRequest();
        javax.servlet.http.Cookie[] cookies = request.getCookies();
        if (cookies != null && cookies.length > 0) {
            for (Cookie value : cookies) {
                if ("caf_web_session".equals(value.getName())) {
                    caf_web_session = value.getValue();
                }
            }
        }
        System.out.println("===========session" + caf_web_session);
        //参数校验；
        if (dgMomComponentBatchOrderList == null || dgMomComponentBatchOrderList.size() == 0) {
            throwException("请选择管屏订单！", -1);
        }

        List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList_clh = new ArrayList<>();

        for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList) {
            //开始时间
            dgMomComponentBatchOrder.setBEGINDATE(timeFormat.format(new Date()));
            if (dgMomComponentBatchOrder.getLJLB().equals("次大屏")) {
                //次大屏一次只能下发1个；
                int i = dgMomComponentBatchOrder.getQTY().intValue();
                for (int j = 0; j < i; j++) {
                    DgMomComponentBatchOrder dgMomComponentBatchOrder_temp = new DgMomComponentBatchOrder();
                    BeanUtils.copyProperties(dgMomComponentBatchOrder, dgMomComponentBatchOrder_temp);
                    dgMomComponentBatchOrder_temp.setBCXFNUBER("1");
                    dgMomComponentBatchOrder_temp.setMOMBY6("" + j);
                    dgMomComponentBatchOrderList_clh.add(dgMomComponentBatchOrder_temp);
                }
            } else {

                if (dgMomComponentBatchOrder.getLJLB().equals("小屏") && dgMomComponentBatchOrder.getMOMLEVELCODECJ().length() == 8) {
                    //小屏一次只能下发1个；
                    int i = dgMomComponentBatchOrder.getQTY().intValue();
                    for (int j = 0; j < i; j++) {
                        DgMomComponentBatchOrder dgMomComponentBatchOrder_temp = new DgMomComponentBatchOrder();
                        BeanUtils.copyProperties(dgMomComponentBatchOrder, dgMomComponentBatchOrder_temp);
                        dgMomComponentBatchOrder_temp.setBCXFNUBER("1");
                        dgMomComponentBatchOrder_temp.setMOMBY6("" + j);
                        dgMomComponentBatchOrderList_clh.add(dgMomComponentBatchOrder_temp);
                    }
                } else {

                    DgMomComponentBatchOrder dgMomComponentBatchOrder_temp = new DgMomComponentBatchOrder();
                    BeanUtils.copyProperties(dgMomComponentBatchOrder, dgMomComponentBatchOrder_temp);
                    dgMomComponentBatchOrder_temp.setBCXFNUBER(dgMomComponentBatchOrder.getQTY().toString());
                    dgMomComponentBatchOrder_temp.setMOMBY6("" + 0);
                    dgMomComponentBatchOrderList_clh.add(dgMomComponentBatchOrder_temp);

                }
            }
        }


        Map<String, List<String>> zdhTaskIdMap = new HashMap<>();


        for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList_clh) {
            //判断数据是否存在；
            StringBuilder zdhSql = AutomaticWeldingSql.findZDHJHinfo(dgMomComponentBatchOrder.getID(), dgMomComponentBatchOrder.getMOMBY6());
            List<DgMomFgmzdhewb> forList = JDBCUtils.getForList(conn, DgMomFgmzdhewb.class, zdhSql.toString());
            if (forList != null && forList.size() > 0) {
                continue;
            }
            //生成自动焊任务=========
            DgMomFgmzdhewb dgMomFgmzdhewb = new DgMomFgmzdhewb();
            dgMomFgmzdhewb.setID(UUID.randomUUID().toString());
            dgMomFgmzdhewb.setMOMCOMPONENTORDERID(dgMomComponentBatchOrder.getID());  //次大屏，小屏，订单分批id
            dgMomFgmzdhewb.setMOMDATASTATE("0");
            dgMomFgmzdhewb.setMOMDEMANDQTY(dgMomComponentBatchOrder.getBCXFNUBER());
            dgMomFgmzdhewb.setMOMDISPATCHINGGROUP(dgMomComponentBatchOrder.getWORKGROUPID());
            dgMomFgmzdhewb.setMOMLEADTIME(dgMomComponentBatchOrder.getENDDATESTR());
            dgMomFgmzdhewb.setMOMPLANSTARTTIME(dgMomComponentBatchOrder.getBEGINDATE());
            dgMomFgmzdhewb.setMOMPARTORDERID(dgMomComponentBatchOrder.getPARTORDERPLANID());
            dgMomFgmzdhewb.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
            dgMomFgmzdhewb.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
            dgMomFgmzdhewb.setWORKCENTER("AB");
            //下发设备
            dgMomFgmzdhewb.setMOMBY10(dgMomComponentBatchOrder.getDEVICETYPEID());

            dgMomFgmzdhewb.setMOMBY9(dgMomComponentBatchOrder.getLJLB());

            dgMomFgmzdhewb.setMOMBY6(dgMomComponentBatchOrder.getMOMBY6());

            dgMomFgmzdhewb.setMOMCOMPONENTORDERIDP(dgMomComponentBatchOrder.getCOMPONENTORDERID());

            StringBuilder saveZdhSql = AutomaticWeldingSql.toSaveZdhSql(dgMomFgmzdhewb);
            int update1 = JDBCUtils.update(conn, saveZdhSql.toString(),
                    dgMomFgmzdhewb.getID(), dgMomFgmzdhewb.getMOMCOMPONENTORDERID(), dgMomFgmzdhewb.getMOMDATASTATE(),
                    dgMomFgmzdhewb.getMOMDEMANDQTY(), dgMomFgmzdhewb.getMOMDISPATCHINGGROUP(), dgMomFgmzdhewb.getMOMLEADTIME(),
                    dgMomFgmzdhewb.getMOMPARTORDERID(), dgMomFgmzdhewb.getMOMPLANSTARTTIME(), dgMomFgmzdhewb.getMOMCREATEEDIT_CREATEDBY(),
                    dgMomFgmzdhewb.getMOMCREATEEDIT_CREATEDON(), dgMomFgmzdhewb.getMOMBY10(), dgMomFgmzdhewb.getMOMBY9(), dgMomFgmzdhewb.getWORKCENTER(), dgMomFgmzdhewb.getMOMCOMPONENTORDERIDP(), dgMomFgmzdhewb.getMOMBY6());
            if (update1 == 0) {
                throwException("生成自动焊任务生成失败,SQL异常！", -1);
            }
            //自动焊任务ID
            dgMomComponentBatchOrder.setZDHTASKID(dgMomFgmzdhewb.getID());


//            它的结构可以理解成这样：
//            {
//                "订单分批ID1": ["自动焊任务ID1", "自动焊任务ID2"],
//                "订单分批ID2": ["自动焊任务ID3"]
//            }
            List<String> zdhTaskIdList = zdhTaskIdMap.computeIfAbsent(dgMomComponentBatchOrder.getID(), key -> new ArrayList<>());
            zdhTaskIdList.add(dgMomFgmzdhewb.getID());


            //更新订单分批数据（派发数量）
            StringBuilder cdpAndXpSql = AutomaticWeldingSql.findCdpAndXpSql(dgMomComponentBatchOrder);
            DgMomComponentBatchOrder dgMomComponentBatchOrder222 = JDBCUtils.getInstance(conn, DgMomComponentBatchOrder.class, cdpAndXpSql.toString());
            String momby8 = dgMomComponentBatchOrder222.getMOMBY8();
            int momby88 = Integer.parseInt(momby8) + Integer.parseInt(dgMomComponentBatchOrder.getBCXFNUBER());
            if (dgMomComponentBatchOrder222.getQTY().intValue() < momby88) {
                throwException("不可超额下发！！！", -1);
            }
            dgMomComponentBatchOrder222.setMOMBY8(momby88 + "");
            //更新分批订单；
            StringBuilder updateCdpSql = AutomaticWeldingSql.updateCdpSql();
            int update222 = JDBCUtils.update(conn, updateCdpSql.toString(), dgMomComponentBatchOrder222.getMOMBY8(), dgMomComponentBatchOrder222.getID());
            if (update222 == 0) {
                throwException("更新累计下发数量SQL异常！", -1);
            }
        }


        //更新班计划的下发状态；
        //查询计划数和累计下发数；
        String assemblyplanstatus = "0";
        DgMomScgl dgmomscgl11 = new DgMomScgl();
        dgmomscgl11.setPARTORDERPLANID(dgMomComponentBatchOrderList.get(0).getPARTORDERPLANID());
        List<DgMomComponentBatchOrder> zdhListz = new ArrayList<>();
        //根据部件计划查询管屏信息;
        StringBuilder findGpOrderListSql = AutomaticWeldingSql.findGpOrderListSql(dgmomscgl11);
        List<DgMomComponentBatchOrder> forList = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, findGpOrderListSql.toString());
        if (forList != null && forList.size() > 0) {
            //根据管屏查询管屏下的次大屏和小屏;
            for (DgMomComponentBatchOrder dgMomComponentBatchOrder : forList) {

                StringBuilder gpAndCdpAndXpOrderSql = AutomaticWeldingSql.findGpAndCdpAndXpOrderSql(dgMomComponentBatchOrder);
                List<DgMomComponentBatchOrder> zdhList = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, gpAndCdpAndXpOrderSql.toString());
                if (zdhList != null && zdhList.size() > 0) {
                    for (DgMomComponentBatchOrder momComponentBatchOrder : zdhList) {
                        momComponentBatchOrder.setGPDDFPID(dgMomComponentBatchOrder.getID());
                        momComponentBatchOrder.setBEGINDATE(null);
                        momComponentBatchOrder.setPCJM(dgMomComponentBatchOrder.getMOMLEVELCODECJ());
                    }
                    zdhListz.addAll(zdhList);
                }
            }
            int jhl = 0;
            int pfl = 0;
            for (DgMomComponentBatchOrder dgMomComponentBatchOrder : zdhListz) {
                String momby8 = dgMomComponentBatchOrder.getMOMBY8();
                if (StringUtils.isEmpty(momby8)) {
                    momby8 = "0";
                }
                jhl = jhl + dgMomComponentBatchOrder.getQTY().intValue();
                pfl = pfl + Integer.parseInt(momby8);
            }
            if (pfl == 0) {
                assemblyplanstatus = "0";
            } else if (jhl == pfl) {
                assemblyplanstatus = "2";
            } else {
                assemblyplanstatus = "1";
            }
            //更新下发情况；
            StringBuilder updateSCGL = AutomaticWeldingSql.updateSCGLSql(dgMomComponentBatchOrderList.get(0).getPARTORDERPLANID(), assemblyplanstatus);
            int update111 = JDBCUtils.update(conn, updateSCGL.toString());
            if (update111 == 0) {
                throwException("更新生产管理表SQL异常！", -1);
            }
        }

        //数据去重；
        List<DispatchOrderSettleAccount> pgdList = new ArrayList<>();
        //List<String> collect = dgMomComponentBatchOrderList.stream().map(DgMomComponentBatchOrder::getID).collect(Collectors.toList());
        //根据分批生产订单ID，查询派工单;
        for (DgMomComponentBatchOrder dgmomcomponentbatchorder : dgMomComponentBatchOrderList) {
            String s = dgmomcomponentbatchorder.getID();
            //信息校验
            //============查询分批生产订单信息====================
            StringBuilder scddfpSql = AutomaticWeldingSql.findFpScddOrderListSql(s);
            DgMomComponentBatchOrder dgMomComponentBatchOrder_temp = JDBCUtils.getInstance(conn, DgMomComponentBatchOrder.class, scddfpSql.toString());
            //判断该生产订单是否做过班计划;如果已做，跳过，否则向下执行;
            StringBuilder sql1 = AssemblyPlanSql.findDispatchOrderByID();
            List<DispatchOrderSettleAccount> forList111 = JDBCUtils.getForList(conn, DispatchOrderSettleAccount.class, sql1.toString(), s);
            if (forList111 == null || forList111.size() == 0) {
                //没有派工单；
                throwException("工号:【" + dgMomComponentBatchOrder_temp.getMOMJOBNUMBER() + "】," +
                        "部件号：【" + dgMomComponentBatchOrder_temp.getMOMPARTSDRAWINGNUMBER() + "】," +
                        "零件图号：【" + dgMomComponentBatchOrder_temp.getDRAWING() + "】," +
                        "没有派工单，无法下发班计划", -1);
            }
            //dgmomcomponentbatchorder.setBCXFNUBER(dgmomcomponentbatchorder.getQTY().toString());
            //封装派工单ID
            for (DispatchOrderSettleAccount dispatchOrderSettleAccount : forList111) {

                if(kua.contains("AB")){
                    dispatchOrderSettleAccount.setBCXFNUBER(dgmomcomponentbatchorder.getQTY().toString());
                }else{
                    dispatchOrderSettleAccount.setBCXFNUBER(dgmomcomponentbatchorder.getBCXFNUBER());
                }
                //dispatchOrderSettleAccount.setBCXFNUBER(dgmomcomponentbatchorder.getBCXFNUBER());   //分批订单的计划量，自动焊任务做拆分，但分批订单和派工单不做拆分
                dispatchOrderSettleAccount.setENDDATESTR(dgmomcomponentbatchorder.getENDDATESTR());
                dispatchOrderSettleAccount.setBEGINDATE(dgmomcomponentbatchorder.getBEGINDATE());
                dispatchOrderSettleAccount.setDEVICETYPEID(dgmomcomponentbatchorder.getDEVICETYPEID());
                List<String> zdhTaskIdList = zdhTaskIdMap.get(dgmomcomponentbatchorder.getID());
                if (zdhTaskIdList != null && zdhTaskIdList.size() > 0) {
                    dispatchOrderSettleAccount.setZDHTASKID(String.join(",", zdhTaskIdList));
                }
            }
            pgdList.addAll(forList111);
        }
        //throwException("==========================", -1);
        //==========================================触发生成派工单明细===================================
        SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
        List<Map<String, Object>> reqparam = new ArrayList<>();
        for (DispatchOrderSettleAccount dispatchorder : pgdList) {
            //查询派工单信息;
            StringBuilder findPgdInfo = AutomaticWeldingSql.findPgdInfo(dispatchorder.getID());
            DgMomDispatchOrder instance = JDBCUtils.getInstance(conn, DgMomDispatchOrder.class, findPgdInfo.toString());
            Map<String, Object> dispatchOrder = new HashMap<>();
            dispatchOrder.put("teamId", instance.getWORKGROUPID());                     //班组
            dispatchOrder.put("planBeginDate", dispatchorder.getBEGINDATE().substring(0, 10));
            dispatchOrder.put("planEndDate", dispatchorder.getENDDATESTR().substring(0, 10));
            dispatchOrder.put("teamPlanQty", Integer.parseInt(dispatchorder.getBCXFNUBER()));
            dispatchOrder.put("teamClassesId", "66a26732-4a49-4915-8374-a64808b1f677"); //班次
            dispatchOrder.put("processRemark", "装配计划下发自动生成班计划");
            dispatchOrder.put("devicetypeId", dispatchorder.getDEVICETYPEID());
            dispatchOrder.put("zdhTaskId", dispatchorder.getZDHTASKID());
            dispatchOrder.put("id", instance.getID());
            Map<String, String> wl = new HashMap<>();
            wl.put("materialId", instance.getMATERIALID());
            dispatchOrder.put("materialSpecification", wl);
            reqparam.add(dispatchOrder);
        }
        Map<String, Object> zzparam111 = new HashMap<>();
        zzparam111.put("finishTeamPlanReqData", reqparam);
        String list2Json111 = JSONUtils.map2Json(zzparam111);

        syslog.info(">>>>>>>>>>>>>>>>>>>>>>请求接口参数");
        syslog.info(">>>>>>>>>>>>>>>>>>>>>>" + list2Json111);

//            //请求老郭接口；
//            OkHttpClient client111 = new OkHttpClient().newBuilder().build();
//            MediaType mediaType111 = MediaType.parse("application/json");
//            RequestBody body111 = RequestBody.create(mediaType111, list2Json111);
//            Request request111 = new Request.Builder()
//                    .url(ConstantAllocation.JKADDRESS +"/api/dgmompt/dgmomgl/v1.0/teamplanedit/service/finishteamplan")
//                    .method("PUT", body111)
//                    .addHeader("Content-Type", "application/json")
//                    .addHeader("Cookie", ConstantAllocation.CAF_WEB_SESSION)
////                    .addHeader("Cookie", "caf_web_session="+caf_web_session)
//                    .build();
//            Response response111 = client111.newCall(request111).execute();
//            syslog.info(">>>>>>>>>>>>>>>>>>>>>>接口返回信息");
//            syslog.info(">>>>>>>>>>>>>>>>>>>>>>"+response111.toString());
//            if(response111.code()!=200){
//                String returnDate = response111.body().string() + "";
//                //请求失败；
//                Map map = JSONUtils.readJson2Object(returnDate, Map.class);
//                throwException("接口问题:生成班计划失败！,详细原因："+map.get("Detail"), -1);
//            }
    }


//    /**
//     * 管屏为维度下发派工
//     * 生成班计划
//     */
//    public AjaxResult makeCdpAndXpClassPlanByGP(List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList) {
//        Connection conn = null;
//        try {
//            conn = JDBCUtils.getConnection();
//            conn.setAutoCommit(false);
//            syslog.info(">>>>>>>>>>>>>>>>>>>>>>[管屏维度]自动焊班计划结束");
////            //过滤掉选中管屏中已编制的数据；
////            if(dgMomComponentBatchOrderList == null || dgMomComponentBatchOrderList.size() == 0){
////                throwException("请选择管屏订单！", -1);
////            }
////            String batchorderid = dgMomComponentBatchOrderList.stream().map(DgMomComponentBatchOrder::getID).collect(Collectors.joining(","));
////            //过滤掉选中管屏中已编制的数据；
////            StringBuilder sqlwbzgp = AutomaticWeldingSql.findYBZGP(batchorderid);
////            List<DgMomComponentBatchOrder> forLists = JDBCUtils.getForLists(conn, DgMomComponentBatchOrder.class, sqlwbzgp.toString());
////            if(forLists == null || forLists.size() == 0){
////                throwException("选中的管屏订单都已编制了！", -1);
////            }
//
//
//            //执行更新操作;
//            for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList) {
//                //更新管屏=================
//                StringBuilder updateSQL = AutomaticWeldingSql.updateScFpbSql111(dgMomComponentBatchOrder);
//                int update = JDBCUtils.update(conn, updateSQL.toString());
//                if(update == 0){
//                    throwException("更新分批订单SQL异常！", -1);
//                }
//                //更新次大屏和次次大屏及小屏数据=================
//                StringBuilder gpAndCdpAndXpOrderSql = AutomaticWeldingSql.findGpAndCdpAndXpOrderSqlAll111(dgMomComponentBatchOrder);
//                List<DgMomComponentBatchOrder> zdhList  = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, gpAndCdpAndXpOrderSql.toString());
//                if(zdhList!=null && zdhList.size() > 0) {
//                    for (DgMomComponentBatchOrder momComponentBatchOrder : zdhList) {
//                        momComponentBatchOrder.setWORKGROUPID(dgMomComponentBatchOrder.getWORKGROUPID());
//                        momComponentBatchOrder.setENDDATESTR(dgMomComponentBatchOrder.getENDDATESTR());
//                        StringBuilder updateSQL1 = AutomaticWeldingSql.updateScFpbSql111(momComponentBatchOrder);
//                        int update1 = JDBCUtils.update(conn, updateSQL1.toString());
//                        if(update1 == 0){
//                            throwException("更新分批订单SQL异常！", -1);
//                        }
//                    }
//                }
//            }
//
//
//
//
//
//
////            String caf_web_session = "";
////            ServletRequestAttributes servletRequestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
////            HttpServletRequest request = servletRequestAttributes.getRequest();
////            javax.servlet.http.Cookie[] cookies = request.getCookies();
////            if (cookies != null && cookies.length > 0) {
////                for (Cookie value : cookies) {
////                    if ("caf_web_session".equals(value.getName())) {
////                        caf_web_session = value.getValue();
////                    }
////                }
////            }
////            System.out.println("===========session"+caf_web_session);
////            //参数校验；
////            if(dgMomComponentBatchOrderList == null || dgMomComponentBatchOrderList.size() == 0){
////                throwException("请选择管屏订单！", -1);
////            }
////
////            List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList_temp = new ArrayList<>();
////
////            for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList) {
////                //设备ID
////                String devicetypeid = dgMomComponentBatchOrder.getDEVICETYPEID();
////                if(StringUtils.isEmpty(devicetypeid)){
////                    throwException("选中的数据，设备必填！", -1);
////                }
////                String begindate = dgMomComponentBatchOrder.getBEGINDATE();
////                if(StringUtils.isEmpty(begindate)){
////                    throwException("选中的数据，计划开始时间必填！", -1);
////
////                }
////                String bcxfnuber = dgMomComponentBatchOrder.getBCXFNUBER();
////                if(StringUtils.isEmpty(bcxfnuber)){
////                    throwException("选中的数据，本次下发量必填！", -1);
////                }
//////                if(dgMomComponentBatchOrder.getLJLB().contains("次大屏")){
//////                    //查询次大屏下是否还有次大屏；如果有次次大屏要一起下发；
//////                    StringBuilder gpAndCdpAndXpOrderSql = AutomaticWeldingSql.findGpAndCdpAndXpOrderSql111(dgMomComponentBatchOrder);
//////                    List<DgMomComponentBatchOrder> zdhList  = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, gpAndCdpAndXpOrderSql.toString());
//////                    if(zdhList!=null && zdhList.size() > 0){
//////                        for (DgMomComponentBatchOrder momComponentBatchOrder : zdhList) {
//////                            momComponentBatchOrder.setDEVICETYPEID(devicetypeid);
//////                            momComponentBatchOrder.setBEGINDATE(begindate);
//////                            momComponentBatchOrder.setBCXFNUBER(bcxfnuber);
//////                        }
//////                        dgMomComponentBatchOrderList_temp.addAll(zdhList);
//////                    }
//////                }
////            }
////
//////            if(dgMomComponentBatchOrderList_temp != null && dgMomComponentBatchOrderList_temp.size() > 0){
//////                dgMomComponentBatchOrderList.addAll(dgMomComponentBatchOrderList_temp);
//////            }
////
//////            String gpIdss = dgMomComponentBatchOrderList.stream().map(DgMomComponentBatchOrder::getID).collect(Collectors.joining(","));
//////            StringBuilder updateGpSql = AutomaticWeldingSql.updateGpSql(gpIdss);
//////            int updategp = JDBCUtils.update(conn, updateGpSql.toString());
//////            if(updategp == 0){
//////                throwException("更新管屏分批订单SQL异常！", -1);
//////            }
//////            List<String> pgd = new ArrayList<>();
////
////
////            for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList) {
////
////
////                //生成自动焊任务=========
////                SimpleDateFormat timeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
////                DgMomFgmzdhewb dgMomFgmzdhewb = new DgMomFgmzdhewb();
////                dgMomFgmzdhewb.setID(UUID.randomUUID().toString());
////                dgMomFgmzdhewb.setMOMCOMPONENTORDERID(dgMomComponentBatchOrder.getID());  //次大屏，小屏，订单分批id
////                dgMomFgmzdhewb.setMOMDATASTATE("0");
////                dgMomFgmzdhewb.setMOMDEMANDQTY(dgMomComponentBatchOrder.getBCXFNUBER());
////                dgMomFgmzdhewb.setMOMDISPATCHINGGROUP(dgMomComponentBatchOrder.getWORKGROUPID());
////                dgMomFgmzdhewb.setMOMLEADTIME(dgMomComponentBatchOrder.getENDDATESTR());
////                dgMomFgmzdhewb.setMOMPLANSTARTTIME(dgMomComponentBatchOrder.getBEGINDATE());
////                dgMomFgmzdhewb.setMOMPARTORDERID(dgMomComponentBatchOrder.getPARTORDERPLANID());
////                dgMomFgmzdhewb.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
////                dgMomFgmzdhewb.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
////
////
////                //下发设备
////                dgMomFgmzdhewb.setMOMBY10(dgMomComponentBatchOrder.getDEVICETYPEID());
////                dgMomFgmzdhewb.setMOMBY9(dgMomComponentBatchOrder.getLJLB());
////
////                StringBuilder saveZdhSql = AutomaticWeldingSql.toSaveZdhSql(dgMomFgmzdhewb);
////                int update1 = JDBCUtils.update(conn, saveZdhSql.toString(),
////                        dgMomFgmzdhewb.getID(), dgMomFgmzdhewb.getMOMCOMPONENTORDERID(), dgMomFgmzdhewb.getMOMDATASTATE(),
////                        dgMomFgmzdhewb.getMOMDEMANDQTY(), dgMomFgmzdhewb.getMOMDISPATCHINGGROUP(), dgMomFgmzdhewb.getMOMLEADTIME(),
////                        dgMomFgmzdhewb.getMOMPARTORDERID(), dgMomFgmzdhewb.getMOMPLANSTARTTIME(), dgMomFgmzdhewb.getMOMCREATEEDIT_CREATEDBY(),
////                        dgMomFgmzdhewb.getMOMCREATEEDIT_CREATEDON(),dgMomFgmzdhewb.getMOMBY10(),dgMomFgmzdhewb.getMOMBY9());
////                if(update1==0){
////                    throwException("生成自动焊任务生成失败,SQL异常！", -1);
////                }
////                //自动焊任务ID
////                dgMomComponentBatchOrder.setZDHTASKID(dgMomFgmzdhewb.getID());
////
////
////                //更新订单分批数据（派发数量）
////                StringBuilder cdpAndXpSql =  AutomaticWeldingSql.findCdpAndXpSql(dgMomComponentBatchOrder);
////                DgMomComponentBatchOrder dgMomComponentBatchOrder222 = JDBCUtils.getInstance(conn, DgMomComponentBatchOrder.class, cdpAndXpSql.toString());
////                String momby8 = dgMomComponentBatchOrder222.getMOMBY8();
////                int momby88 = Integer.parseInt(momby8) + Integer.parseInt(dgMomComponentBatchOrder.getBCXFNUBER());
////                if(dgMomComponentBatchOrder222.getQTY().intValue() < momby88){
////                    throwException("不可超额下发！！！", -1);
////                }
////                dgMomComponentBatchOrder222.setMOMBY8(momby88+"");
////                //更新分批订单；
////                StringBuilder updateCdpSql = AutomaticWeldingSql.updateCdpSql();
////                int update222 = JDBCUtils.update(conn, updateCdpSql.toString(), dgMomComponentBatchOrder222.getMOMBY8(), dgMomComponentBatchOrder222.getID());
////                if(update222==0){
////                    throwException("更新累计下发数量SQL异常！", -1);
////                }
////
////
//////                //管屏订单的ID,查找次大屏，小屏的生产订单分批信息;
//////                //查询次大屏列表；
//////                StringBuilder cdpSql =  AutomaticWeldingSql.findCdpOrderListSql(dgMomComponentBatchOrder);
//////                List<DgMomComponentBatchOrder> forList = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, cdpSql.toString());
//////                if(forList != null && forList.size() > 0){
//////                    //更新分批表;
//////                    String fpbIds = forList.stream().map(DgMomComponentBatchOrder::getID).collect(Collectors.joining(","));
//////                    StringBuilder updateScFpb = AutomaticWeldingSql.updateScFpbSql(fpbIds,dgMomComponentBatchOrder);
//////                    int update = JDBCUtils.update(conn, updateScFpb.toString());
//////                    if(update == 0){
//////                        throwException("更新分批订单SQL异常！", -1);
//////                    }
//////
//////                    for (DgMomComponentBatchOrder momComponentBatchOrder : forList) {
//////                        //次大屏的分批ID
//////                        fpdd.add(momComponentBatchOrder.getID());
//////                        //查询小屏信息;
//////                        StringBuilder xpSql =  AutomaticWeldingSql.findXpOrderListSql(momComponentBatchOrder);
//////                        List<DgMomComponentBatchOrder> forList1 = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, xpSql.toString());
//////                        if(forList1==null || forList1.size() == 0){
//////                            throwException("管屏图号【"+dgMomComponentBatchOrder.getDRAWING()+"】对应的小屏分批订单找不到！", -1);
//////                        }
//////                        for (DgMomComponentBatchOrder componentBatchOrder : forList1) {
//////                            fpdd.add(componentBatchOrder.getID());
//////                        }
//////                        //更新分批表;
//////                        String fpbIds111 = forList1.stream().map(DgMomComponentBatchOrder::getID).collect(Collectors.joining(","));
//////                        StringBuilder updateScFpb111 = AutomaticWeldingSql.updateScFpbSql(fpbIds111,dgMomComponentBatchOrder);
//////                        int update111 = JDBCUtils.update(conn, updateScFpb111.toString());
//////                        if(update111 == 0){
//////                            throwException("更新分批订单SQL异常！", -1);
//////                        }
//////
//////                    }
//////                }else{
//////                    throwException("管屏图号【"+dgMomComponentBatchOrder.getDRAWING()+"】对应的次大屏分批订单找不到！", -1);
//////                }
////            }
////
////
////            //更新班计划的下发状态；
////            //查询计划数和累计下发数；
////            String assemblyplanstatus = "0";
////            DgMomScgl dgmomscgl11 = new DgMomScgl();
////            dgmomscgl11.setPARTORDERPLANID(dgMomComponentBatchOrderList.get(0).getPARTORDERPLANID());
////            List<DgMomComponentBatchOrder> zdhListz = new ArrayList<>();
////            //根据部件计划查询管屏信息;
////            StringBuilder findGpOrderListSql = AutomaticWeldingSql.findGpOrderListSql(dgmomscgl11);
////            List<DgMomComponentBatchOrder> forList = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, findGpOrderListSql.toString());
////            if(forList != null && forList.size() > 0){
////                //根据管屏查询管屏下的次大屏和小屏;
////                for (DgMomComponentBatchOrder dgMomComponentBatchOrder : forList) {
////                    StringBuilder gpAndCdpAndXpOrderSql = AutomaticWeldingSql.findGpAndCdpAndXpOrderSql(dgMomComponentBatchOrder);
////                    List<DgMomComponentBatchOrder> zdhList  = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, gpAndCdpAndXpOrderSql.toString());
////                    if(zdhList!=null && zdhList.size() > 0){
////                        for (DgMomComponentBatchOrder momComponentBatchOrder : zdhList) {
////                            momComponentBatchOrder.setGPDDFPID(dgMomComponentBatchOrder.getID());
////                            momComponentBatchOrder.setBEGINDATE(null);
////                            momComponentBatchOrder.setPCJM(dgMomComponentBatchOrder.getMOMLEVELCODECJ());
////                        }
////                        zdhListz.addAll(zdhList);
////                    }
////                }
////                int jhl = 0;
////                int pfl = 0;
////                for (DgMomComponentBatchOrder dgMomComponentBatchOrder : zdhListz) {
////                    String momby8 = dgMomComponentBatchOrder.getMOMBY8();
////                    if(StringUtils.isEmpty(momby8)){
////                        momby8 = "0";
////                    }
////                    jhl = jhl + dgMomComponentBatchOrder.getQTY().intValue();
////                    pfl = pfl + Integer.parseInt(momby8);
////                }
////                if(pfl==0){
////                    assemblyplanstatus = "0";
////                }else if(jhl==pfl){
////                    assemblyplanstatus = "2";
////                }else{
////                    assemblyplanstatus = "1";
////                }
////                //更新下发情况；
////                StringBuilder updateSCGL = AutomaticWeldingSql.updateSCGLSql(dgMomComponentBatchOrderList.get(0).getPARTORDERPLANID(),assemblyplanstatus);
////                int update111 = JDBCUtils.update(conn, updateSCGL.toString());
////                if(update111 == 0){
////                    throwException("更新生产管理表SQL异常！", -1);
////                }
////            }
////
////
////
////
////
////
////
////
////
////
////
////
////
////
////
////
////
////
////
////
////
////
////            //数据去重；
////            List<DispatchOrderSettleAccount> pgdList = new ArrayList<>();
////            //List<String> collect = dgMomComponentBatchOrderList.stream().map(DgMomComponentBatchOrder::getID).collect(Collectors.toList());
////            //根据分批生产订单ID，查询派工单;
////            for (DgMomComponentBatchOrder dgmomcomponentbatchorder : dgMomComponentBatchOrderList) {
////                String s = dgmomcomponentbatchorder.getID();
////                //信息校验
////                //============查询分批生产订单信息====================
////                StringBuilder scddfpSql =  AutomaticWeldingSql.findFpScddOrderListSql(s);
////                DgMomComponentBatchOrder dgMomComponentBatchOrder_temp = JDBCUtils.getInstance(conn, DgMomComponentBatchOrder.class, scddfpSql.toString());
////                //判断该生产订单是否做过班计划;如果已做，跳过，否则向下执行;
////                StringBuilder sql1 = AssemblyPlanSql.findDispatchOrderByID();
////                List<DispatchOrderSettleAccount> forList111 = JDBCUtils.getForList(conn, DispatchOrderSettleAccount.class, sql1.toString(), s);
////                if(forList111 == null || forList111.size() == 0){
////                    //没有派工单；
////                    throwException("工号:【"+dgMomComponentBatchOrder_temp.getMOMJOBNUMBER()+"】," +
////                            "部件号：【"+dgMomComponentBatchOrder_temp.getMOMPARTSDRAWINGNUMBER()+"】," +
////                            "零件图号：【"+dgMomComponentBatchOrder_temp.getDRAWING()+"】," +
////                            "没有派工单，无法下发班计划", -1);
////                }
////                //封装派工单ID
////                for (DispatchOrderSettleAccount dispatchOrderSettleAccount : forList111) {
////                    dispatchOrderSettleAccount.setBCXFNUBER(dgmomcomponentbatchorder.getBCXFNUBER());
////                    dispatchOrderSettleAccount.setENDDATESTR(dgmomcomponentbatchorder.getENDDATESTR());
////                    dispatchOrderSettleAccount.setBEGINDATE(dgmomcomponentbatchorder.getBEGINDATE());
////                    dispatchOrderSettleAccount.setDEVICETYPEID(dgmomcomponentbatchorder.getDEVICETYPEID());
////                    dispatchOrderSettleAccount.setZDHTASKID(dgmomcomponentbatchorder.getZDHTASKID());
////                }
////                pgdList.addAll(forList111);
//////                //判断班计划是否下发；
//////                StringBuilder sql2 = AssemblyPlanSql.findDispatchOrderMXByID();
//////                List<DispatchOrderSettleAccount> forList2 = JDBCUtils.getForList(conn, DispatchOrderSettleAccount.class, sql2.toString(), s);
//////                if(forList2 != null && forList2.size()>0){
//////                    //派工单已下发；
//////                    throwException("工号:【"+dgMomComponentBatchOrder_temp.getMOMJOBNUMBER()+"】," +
//////                            "部件号：【"+dgMomComponentBatchOrder_temp.getMOMPARTSDRAWINGNUMBER()+"】," +
//////                            "零件图号：【"+dgMomComponentBatchOrder_temp.getDRAWING()+"】," +
//////                            "已下发班计划，不能重复操作！", -1);
//////                }
////            }
////
//////          //==========================================触发生成派工单明细===================================
////            SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
////            List<Map<String,Object>> reqparam = new ArrayList<>();
////            for (DispatchOrderSettleAccount dispatchorder : pgdList) {
////                //查询派工单信息;
////                StringBuilder findPgdInfo = AutomaticWeldingSql.findPgdInfo(dispatchorder.getID());
////                DgMomDispatchOrder instance = JDBCUtils.getInstance(conn, DgMomDispatchOrder.class, findPgdInfo.toString());
////                Map<String,Object> dispatchOrder = new HashMap<>();
////                dispatchOrder.put("teamId",instance.getWORKGROUPID());                     //班组
////                dispatchOrder.put("planBeginDate",dispatchorder.getBEGINDATE());
////                dispatchOrder.put("planEndDate",dispatchorder.getENDDATESTR());
////                dispatchOrder.put("teamPlanQty",Integer.parseInt(dispatchorder.getBCXFNUBER()));
////                dispatchOrder.put("teamClassesId","66a26732-4a49-4915-8374-a64808b1f677"); //班次
////                dispatchOrder.put("processRemark","装配计划下发自动生成班计划");
////                dispatchOrder.put("devicetypeId",dispatchorder.getDEVICETYPEID());
////                dispatchOrder.put("zdhTaskId",dispatchorder.getZDHTASKID());
////                dispatchOrder.put("id",instance.getID());
////                Map<String,String> wl = new HashMap<>();
////                wl.put("materialId",instance.getMATERIALID());
////                dispatchOrder.put("materialSpecification",wl);
////                reqparam.add(dispatchOrder);
////            }
////            Map<String,Object> zzparam111 = new HashMap<>();
////            zzparam111.put("finishTeamPlanReqData",reqparam);
////            String list2Json111 = JSONUtils.map2Json(zzparam111);
////            //System.out.println("====================请求老郭接口参数====================");
////            //System.out.println(list2Json111);
////            //System.out.println("====================请求老郭接口参数====================");
////
////            syslog.info(">>>>>>>>>>>>>>>>>>>>>>请求接口参数");
////            syslog.info(">>>>>>>>>>>>>>>>>>>>>>"+list2Json111);
////
////            //请求老郭接口；
////            OkHttpClient client111 = new OkHttpClient().newBuilder().build();
////            MediaType mediaType111 = MediaType.parse("application/json");
////            RequestBody body111 = RequestBody.create(mediaType111, list2Json111);
////            Request request111 = new Request.Builder()
////                    .url(ConstantAllocation.JKADDRESS +"/api/dgmompt/dgmomgl/v1.0/teamplanedit/service/finishteamplan")
////                    .method("PUT", body111)
////                    .addHeader("Content-Type", "application/json")
//////                    .addHeader("Cookie", CAF_WEB_SESSION)
////                    .addHeader("Cookie", "caf_web_session="+caf_web_session)
////                    .build();
////            Response response111 = client111.newCall(request111).execute();
////
////            //System.out.println("=========="+response111.toString());
////            syslog.info(">>>>>>>>>>>>>>>>>>>>>>接口返回信息");
////            syslog.info(">>>>>>>>>>>>>>>>>>>>>>"+response111.toString());
////
////            if(response111.code()!=200){
////                String returnDate = response111.body().string() + "";
////                //请求失败；
////                Map map = JSONUtils.readJson2Object(returnDate, Map.class);
////                throwException("接口问题:生成班计划失败！,详细原因："+map.get("Detail"), -1);
////            }
//
//            conn.commit();
//            return AjaxResult.success("操作成功！");
//        } catch (BaseRuntimeException e) {
//            syslog.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:"+e.getAlterErrMessage());
//            e.printStackTrace();
//            //异常时数据回滚
//            JDBCUtils.dataRollback(conn);
//            return AjaxResult.error(e.getAlterErrMessage());
//        } catch (Exception e) {
//            e.printStackTrace();
//            syslog.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:"+e.getMessage());
//            //异常时数据回滚
//            JDBCUtils.dataRollback(conn);
//            return AjaxResult.error("系统未知异常，联系管理员！！！");
//        } finally {
//            syslog.info(">>>>>>>>>>>>>>>>>>>>>>自动焊班计划结束");
//            JDBCUtils.closeResource(conn, null, null);
//        }
//
//
//
//    }
//
//

    /**
     * 抛出错误
     *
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
     * 自动焊计划下发，更新班组和计划完成时间;
     */
    public AjaxResult updateComponentBatchOrderList(String kua, List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            //参数校验；
            if (dgMomComponentBatchOrderList == null || dgMomComponentBatchOrderList.size() == 0) {
                throwException("请求参数为空!!!", -1);
            }

            for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList) {
                String enddatestr = dgMomComponentBatchOrder.getENDDATESTR();
                if (StringUtils.isEmpty(enddatestr)) {
                    throwException("计划完成时间必填!!!", -1);
                }
            }

            //执行更新操作;
            for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList) {
                //更新管屏=================
                StringBuilder updateSQL = AutomaticWeldingSql.updateScFpbSql111(dgMomComponentBatchOrder, kua);
                int update = JDBCUtils.update(conn, updateSQL.toString());
                if (update == 0) {
                    throwException("更新分批订单SQL异常！", -1);
                }
                //更新次大屏和次次大屏及小屏数据=================
                StringBuilder gpAndCdpAndXpOrderSql = AutomaticWeldingSql.findGpAndCdpAndXpOrderSqlAll111(dgMomComponentBatchOrder);
                List<DgMomComponentBatchOrder> zdhList = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, gpAndCdpAndXpOrderSql.toString());
                if (zdhList != null && zdhList.size() > 0) {
                    for (DgMomComponentBatchOrder momComponentBatchOrder : zdhList) {
                        momComponentBatchOrder.setENDDATESTR(dgMomComponentBatchOrder.getENDDATESTR());
                        StringBuilder updateSQL1 = AutomaticWeldingSql.updateScFpbSql111(momComponentBatchOrder, kua);
                        int update1 = JDBCUtils.update(conn, updateSQL1.toString());
                        if (update1 == 0) {
                            throwException("更新分批订单SQL异常！", -1);
                        }
                    }
                }
            }


            //===================================自动焊班计划状态==============================
            String assemblyplanstatus = "0";
            DgMomScgl dgmomscgl11 = new DgMomScgl();
            dgmomscgl11.setPARTORDERPLANID(dgMomComponentBatchOrderList.get(0).getPARTORDERPLANID());
            List<DgMomComponentBatchOrder> zdhListz = new ArrayList<>();
            //根据部件计划查询管屏信息;
            StringBuilder findGpOrderListSql = AutomaticWeldingSql.findGpOrderListSql(dgmomscgl11);
            List<DgMomComponentBatchOrder> forList = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, findGpOrderListSql.toString());
            if (forList != null && forList.size() > 0) {
                //根据管屏查询管屏下的次大屏和小屏;
                for (DgMomComponentBatchOrder dgMomComponentBatchOrder : forList) {
                    StringBuilder gpAndCdpAndXpOrderSql = AutomaticWeldingSql.findGpAndCdpAndXpOrderSql(dgMomComponentBatchOrder);
                    List<DgMomComponentBatchOrder> zdhList = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, gpAndCdpAndXpOrderSql.toString());
                    if (zdhList != null && zdhList.size() > 0) {
                        for (DgMomComponentBatchOrder momComponentBatchOrder : zdhList) {
                            momComponentBatchOrder.setGPDDFPID(dgMomComponentBatchOrder.getID());
                            momComponentBatchOrder.setBEGINDATE(null);
                            momComponentBatchOrder.setPCJM(dgMomComponentBatchOrder.getMOMLEVELCODECJ());
                        }
                        zdhListz.addAll(zdhList);
                    }
                }
                int jhl = 0;
                int pfl = 0;
                for (DgMomComponentBatchOrder dgMomComponentBatchOrder : zdhListz) {
                    String momby8 = dgMomComponentBatchOrder.getMOMBY8();
                    if (StringUtils.isEmpty(momby8)) {
                        momby8 = "0";
                    }
                    jhl = jhl + dgMomComponentBatchOrder.getQTY().intValue();
                    pfl = pfl + Integer.parseInt(momby8);
                }
                if (pfl == 0) {
                    assemblyplanstatus = "0";
                } else if (jhl == pfl) {
                    assemblyplanstatus = "2";
                } else {
                    assemblyplanstatus = "1";
                }

                if (kua.equals("AB")) {
                    //更新下发情况；
                    StringBuilder updateSCGL = AutomaticWeldingSql.updateSCGLSqlK(dgMomComponentBatchOrderList.get(0).getPARTORDERPLANID(), assemblyplanstatus, kua);
                    int update111 = JDBCUtils.update(conn, updateSCGL.toString());
                    if (update111 == 0) {
                        throwException("更新生产管理表SQL异常！", -1);
                    }
                } else {
                    //更新下发情况；
                    StringBuilder updateSCGL = AutomaticWeldingSql.updateSCGLSql(dgMomComponentBatchOrderList.get(0).getPARTORDERPLANID(), assemblyplanstatus);
                    int update111 = JDBCUtils.update(conn, updateSCGL.toString());
                    if (update111 == 0) {
                        throwException("更新生产管理表SQL异常！", -1);
                    }
                }


            }
            //===================================自动焊计划编制状态==============================
            //查询部件下的管屏；
            //获取部件订单id
            String partorderplanids = dgMomComponentBatchOrderList.get(0).getPARTORDERPLANID();
            StringBuilder findGpOrderListSql_111 = AutomaticWeldingSql.findGpOrderListSqlYHAll_111(partorderplanids);
            //根据部件订单的id，查询管屏的零件订单
            List<DgMomComponentBatchOrder> zdhListall_111 = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, findGpOrderListSql_111.toString());
            if (zdhListall_111 != null && zdhListall_111.size() > 0) {
                //根据零件订单的id，查询管屏的分批零件订单
                String orderids = zdhListall_111.stream().map(DgMomComponentBatchOrder::getID).collect(Collectors.joining(","));
                StringBuilder findGpOrderListSql_222 = AutomaticWeldingSql.findGpOrderListSqlYHAll(orderids);
                List<DgMomComponentBatchOrder> zdhList = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, findGpOrderListSql_222.toString());
                if (zdhList != null && zdhList.size() > 0) {
                    Integer yxfnumber = 0;
                    String momby8 = "0";
                    for (DgMomComponentBatchOrder dgMomComponentBatchOrder : zdhList) {

                        String cdpandxpstaue = dgMomComponentBatchOrder.getCDPANDXPSTAUE();
                        if (cdpandxpstaue != null && cdpandxpstaue.equals("1")) {
                            yxfnumber++;
                        }
                    }
                    if (yxfnumber == 0) {
                        //未编制
                        momby8 = "0";
                    } else if (yxfnumber == zdhList.size()) {
                        momby8 = "2";
                    } else {
                        momby8 = "1";
                    }
                    //更新下发情况；
                    StringBuilder updateSCGL = AutomaticWeldingSql.updateSCGLSql111(partorderplanids, momby8);
                    int update111 = JDBCUtils.update(conn, updateSCGL.toString());
                    if (update111 == 0) {
                        throwException("更新生产管理表SQL异常！", -1);
                    }
                }
            }


            if (kua.contains("AB")) {
                //自动下发班计划；
                //查询次大屏和小屏订单；
                String sql_zd = "";
                for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList) {
                    String momlevelcodecj = dgMomComponentBatchOrder.getMOMLEVELCODECJ();
                    sql_zd += " batch.MOMLEVELCODECJ LIKE '" + momlevelcodecj + "%' or";
                }
                sql_zd = sql_zd.substring(0, sql_zd.length() - 2);
                StringBuilder sql = AutomaticWeldingSql.findGpAndCdpAndXpOrderSql222(dgMomComponentBatchOrderList.get(0).getPARTORDERPLANID(), sql_zd);
                List<DgMomComponentBatchOrder> forLists = JDBCUtils.getForLists(conn, DgMomComponentBatchOrder.class, sql.toString());
                if (forLists != null && forLists.size() > 0) {
                    //throwException("查询次大屏和小屏订单SQL异常！", -1);
                    makeCdpAndXpClassPlan222(forLists,conn,kua);
                }
            }
//            throwException("===============手动异常抛出================", -1);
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
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }


    /**
     * 自动焊计划下发，更新班组和计划完成时间;
     */
    public AjaxResult updateComponentBatchOrderListBY(String kua, List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //参数校验；
            if (dgMomComponentBatchOrderList == null || dgMomComponentBatchOrderList.size() == 0) {
                throwException("请求参数为空!!!", -1);
            }
            //执行更新操作;
            for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList) {
                //更新管屏=================
                StringBuilder updateSQL = AutomaticWeldingSql.updateScFpbSql111(dgMomComponentBatchOrder, kua);
                int update = JDBCUtils.update(conn, updateSQL.toString());
                if (update == 0) {
                    throwException("更新分批订单SQL异常！", -1);
                }
                //更新次大屏和次次大屏及小屏数据=================
                StringBuilder gpAndCdpAndXpOrderSql = AutomaticWeldingSql.findGpAndCdpAndXpOrderSqlAll111(dgMomComponentBatchOrder);
                List<DgMomComponentBatchOrder> zdhList = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, gpAndCdpAndXpOrderSql.toString());
                if (zdhList != null && zdhList.size() > 0) {
                    for (DgMomComponentBatchOrder momComponentBatchOrder : zdhList) {
                        momComponentBatchOrder.setENDDATESTR(dgMomComponentBatchOrder.getENDDATESTR());
                        StringBuilder updateSQL1 = AutomaticWeldingSql.updateScFpbSql111(momComponentBatchOrder, kua);
                        int update1 = JDBCUtils.update(conn, updateSQL1.toString());
                        if (update1 == 0) {
                            throwException("更新分批订单SQL异常！", -1);
                        }
                    }
                }
            }

            if (kua.contains("AB")) {
                //自动下发班计划;
                //查询次大屏和小屏订单；
                String sql_zd = "";
                for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList) {
                    String momlevelcodecj = dgMomComponentBatchOrder.getMOMLEVELCODECJ();
                    sql_zd += " batch.MOMLEVELCODECJ LIKE '" + momlevelcodecj + "%' or";
                }
                sql_zd = sql_zd.substring(0, sql_zd.length() - 2);
                StringBuilder sql = AutomaticWeldingSql.findGpAndCdpAndXpOrderSql222(dgMomComponentBatchOrderList.get(0).getPARTORDERPLANID(), sql_zd);
                List<DgMomComponentBatchOrder> forLists = JDBCUtils.getForLists(conn, DgMomComponentBatchOrder.class, sql.toString());
                if (forLists != null && forLists.size() > 0) {
                    //throwException("查询次大屏和小屏订单SQL异常！", -1);
                    makeCdpAndXpClassPlan222(forLists,conn,kua);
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
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    public AjaxResult findGpAndCdpAndXpOrderListFZ(List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //参数校验；
            if (dgMomComponentBatchOrderList == null || dgMomComponentBatchOrderList.size() == 0) {
                throwException("请求参数为空", -1);
            }


            List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList111 = new ArrayList<>();
            for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList) {
                dgMomComponentBatchOrder.setFZZD(dgMomComponentBatchOrder.getGPDDFPID() + "fgm" + dgMomComponentBatchOrder.getDRAWING() + "fgm" + dgMomComponentBatchOrder.getBATCHNO() + "fgm" + dgMomComponentBatchOrder.getPCJM());
            }
            Map<String, List<DgMomComponentBatchOrder>> collect = dgMomComponentBatchOrderList.stream().collect(Collectors.groupingBy(DgMomComponentBatchOrder::getFZZD));
            for (String s : collect.keySet()) {
                DgMomComponentBatchOrder dgmomcomponentbatchorder = new DgMomComponentBatchOrder();
                String[] fgms = s.split("fgm");
                dgmomcomponentbatchorder.setID(fgms[0].toString());
                dgmomcomponentbatchorder.setDRAWING(fgms[1].toString());
                dgmomcomponentbatchorder.setBATCHNO(fgms[2].toString());
                dgmomcomponentbatchorder.setPCJM(fgms[3].toString());

                dgmomcomponentbatchorder.setDGMOMCOMPONENTBATCHORDERLIST(collect.get(s));
                dgMomComponentBatchOrderList111.add(dgmomcomponentbatchorder);
            }
            if (dgMomComponentBatchOrderList111 != null && dgMomComponentBatchOrderList111.size() > 0) {
                Collections.sort(dgMomComponentBatchOrderList111, Comparator.comparing(DgMomComponentBatchOrder::getPCJM));
            }
            conn.commit();
            return AjaxResult.success("操作成功！", dgMomComponentBatchOrderList111);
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

    public AjaxResult findSBTZ(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = AutomaticWeldingSql.findSBTZSql();
            List<DgMomComponentBatchOrder> forList = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, sql.toString());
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
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    private static <T> Predicate<T> distinctByKey(Function<? super T, ?> keyExtractor) {
        Set<Object> seen = ConcurrentHashMap.newKeySet();
        return t -> seen.add(keyExtractor.apply(t));
    }


    public AjaxResult xfAutomaticWeldTask(DgMomComponentBatchOrder dgMomComponentBatchOrder, Integer cztype) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);


//            syslog.error("===========================自动焊任务下发 次大屏为主开始"+ dateFormat.format(new Date()));
//            syslog.error("===========================自动焊任务下发 次大屏为主开始"+ dateFormat.format(new Date()));

            List<LinkedHashMap<String, Object>> requestParamList = new ArrayList<>();
            List<LinkedHashMap<String, Object>> xxpList_temp = new ArrayList<>();
            DgMomFgmzdhewb dgMomFgmzdhewb111 = new DgMomFgmzdhewb();
            Boolean iszk = true;
            //查询AB跨的次大屏数据;
            StringBuilder findGpAutomaticWeldTaskSql = AutomaticWeldingSql.findGpAutomaticWeldTask(dgMomComponentBatchOrder);
            List<DgMomFgmzdhewb> cdpList = JDBCUtils.getForList(conn, DgMomFgmzdhewb.class, findGpAutomaticWeldTaskSql.toString());
            if (cdpList != null && cdpList.size() > 0) {
                dgMomFgmzdhewb111 = cdpList.get(0);
                String id = dgMomFgmzdhewb111.getID();
                //查询接口表；
                StringBuilder jkInfoSql = AutomaticWeldingSql.findJkInfo(id);
                DgMombjpcglcz dgMombjpcglcz_temp = JDBCUtils.getInstance(conn, DgMombjpcglcz.class, jkInfoSql.toString());
                if (dgMombjpcglcz_temp == null || dgMombjpcglcz_temp.getID() == null) {
                    iszk = true;
                } else {
                    iszk = false;
                }
                for (DgMomFgmzdhewb dgMomFgmzdhewb : cdpList) {
                    LinkedHashMap<String, Object> cdpMap = new LinkedHashMap<>();
                    //自动焊ID
                    String zdhId = dgMomFgmzdhewb.getID();
                    //解绑操作；
                    //查询自动焊绑定的拼法数据；
                    StringBuilder pfbXxSql = AutomaticWeldingSql.findZdhBdPf(zdhId);
                    List<DgMomgllxwlglljpfbmx> bdOfPfbList = JDBCUtils.getForList(conn, DgMomgllxwlglljpfbmx.class, pfbXxSql.toString());
                    if (bdOfPfbList == null || bdOfPfbList.size() == 0) {
                        //之前没有绑定过；
                        //iscf = true;
                    } else {
                        //解绑操作；
                        for (DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx : bdOfPfbList) {
                            List ids = new ArrayList();
                            String momby2 = dgMomgllxwlglljpfbmx.getMOMBY2();
                            String[] split = momby2.split(",");
                            for (String s : split) {
                                if (!s.equals(zdhId)) {
                                    ids.add(s);
                                }
                            }
                            if (ids == null || ids.size() == 0) {
                                StringBuilder updatePfbSql = AutomaticWeldingSql.updatePfbSql2(dgMomgllxwlglljpfbmx.getID());
                                int update = JDBCUtils.update(conn, updatePfbSql.toString());
                                if (update == 0) {
                                    throwException("更新拼法解绑操作失败!!!", -1);
                                }
                            } else {
                                StringBuilder updatePfbSql = AutomaticWeldingSql.updatePfbSql(ids, ids.size() + "", dgMomgllxwlglljpfbmx.getID());
                                int update = JDBCUtils.update(conn, updatePfbSql.toString());
                                if (update == 0) {
                                    throwException("更新拼法解绑操作失败!!!", -1);
                                }
                            }
                        }
                    }
                    String gz_length = "0.0";
                    if (StringUtils.isNotEmpty(dgMomFgmzdhewb.getMERGELENGTH())) {
                        gz_length = dgMomFgmzdhewb.getMERGELENGTH();
                    } else if(dgMomFgmzdhewb.getTUBELENGTH() != null){
                        gz_length = dgMomFgmzdhewb.getTUBELENGTH().toString();
                    }
                    //查询落料单自动焊表（工号，部件号，零件号，长度，拼屏形式）
                    StringBuilder lldSql = AutomaticWeldingSql.findZdhLldSql(dgMomFgmzdhewb);
                    DgMomgllxlldzdh lldInfo = JDBCUtils.getInstance(conn, DgMomgllxlldzdh.class, lldSql.toString());
                    if (lldInfo == null || lldInfo.getID() == null) {
                        throwException("查询不到落料单自动焊信息！！！", -1);
                    }

                    //查询拼法（工号，部件号，零件号，长度）
                    StringBuilder pfbInfoSql = AutomaticWeldingSql.findPfbInfo(dgMomFgmzdhewb);
                    DgMomgllxwlglljpfbmx fbb = JDBCUtils.getInstance(conn, DgMomgllxwlglljpfbmx.class, pfbInfoSql.toString());

                    //查询拼法（工号，部件号，零件号，长度）
                    StringBuilder pfbInfoSql222 = AutomaticWeldingSql.findPfbInfoList(dgMomFgmzdhewb);
                    List<DgMomgllxwlglljpfbmx> fbblist = JDBCUtils.getForList(conn, DgMomgllxwlglljpfbmx.class, pfbInfoSql222.toString());


                    //设备ID(目前没有)
                    cdpMap.put("MachineId", null);
                    //计划ID（唯一标识）(班计划表次大屏主键ID)
                    cdpMap.put("plan_id", dgMomFgmzdhewb.getID());
                    //任务ID号(班计划表次大屏主键ID)
                    cdpMap.put("plan_task_id", dgMomFgmzdhewb.getID());
                    //工号
                    cdpMap.put("part_no", dgMomFgmzdhewb.getJOBNUMBER());
                    //部件图号
                    cdpMap.put("part_drawing_no", dgMomFgmzdhewb.getPARTSDRAWINGNUMBER());
                    //零件图号
                    cdpMap.put("component_no", dgMomFgmzdhewb.getCOMPONENTDRAWINGNUMBER());
                    //产线ID
                    cdpMap.put("line_id", "f1e0b7df-c8b6-441c-88b0-1ee4a06dfd9b");
                    //产线名称
                    cdpMap.put("line_name", "MPM自动生产线");
                    //管屏ID(次大屏零件订单id)
                    cdpMap.put("TubeScreenId", dgMomFgmzdhewb.getCOMPONENTORDERID());


                    //原材料材质（自动焊落料单表）
                    cdpMap.put("material_quality", lldInfo.getMOMMATERIAL());
                    //原材料外径mm（自动焊落料单表） φ38.1×8
                    cdpMap.put("outside_diameter", Double.parseDouble(lldInfo.getMOMSPECIFICATION().replace("φ", "").split("×")[0]));
                    //原材料壁厚mm（自动焊落料单表）
                    cdpMap.put("wall_thickness", Double.parseDouble(lldInfo.getMOMSPECIFICATION().replace("φ", "").split("×")[1]));
                    //原材料长度mm（零件订单：管子长度字段）
                    cdpMap.put("material_length", Double.parseDouble(gz_length));
                    //原材料数量零件订单：管子根数字段）
                    cdpMap.put("material_number", dgMomFgmzdhewb.getTUBENUM().doubleValue() / dgMomFgmzdhewb.getQTY().doubleValue());
                    //成屏的形式(5+5+5+4)（零件订单表：MOMBY10）
                    cdpMap.put("TubeScreenStyle", dgMomFgmzdhewb.getMOMBY10());
                    //成屏的长（零件订单：管子长度字段）
                    cdpMap.put("TubeScreenLong", Double.parseDouble(gz_length));
                    //成屏的宽（次大屏的管子根数*外径+次大屏管子根数-1*最大扁钢宽度）
                    int tubenum1 = dgMomFgmzdhewb.getTUBENUM().intValue();
                    BigDecimal wj = new BigDecimal(lldInfo.getMOMSPECIFICATION().replace("φ", "").split("×")[0]);
                    int tubenum2 = dgMomFgmzdhewb.getTUBENUM().intValue() - 1;


                    Double bgMaxVal = 0.0;
                    //节距
                    BigDecimal momsectiondistance = lldInfo.getMOMSECTIONDISTANCE();
                    //扁钢宽度
                    BigDecimal momflatsteelwidth = lldInfo.getMOMFLATSTEELWIDTH();

                    //查询次大屏下的扁钢
                    StringBuilder findNextBGSql = AutomaticWeldingSql.findNextBGSql(dgMomFgmzdhewb.getCOMPONENTGID());
                    List<DgMomgllxwlglljpfbmx> bgList = JDBCUtils.getForList(conn, DgMomgllxwlglljpfbmx.class, findNextBGSql.toString());
                    if (bgList == null || bgList.size() == 0) {
                        throwException("找不到扁钢信息！！！", -1);
                    }

                    if (momsectiondistance == null || momflatsteelwidth == null) {

                        List<Double> bgkdlist = new ArrayList<>();
                        for (DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx : bgList) {
                            if (dgMomgllxwlglljpfbmx.getSSBJGUID().contains("MX-")) {
                                //一体化部件
                                String momspecification = dgMomgllxwlglljpfbmx.getMOMSPECIFICATION();
                                String bgkd = momspecification.split(";")[0].split("×")[1];
                                try {
                                    Double i = Double.parseDouble(bgkd);
                                    bgkdlist.add(i);
                                } catch (NumberFormatException e) {
                                    throwException("扁钢外径解析异常:" + dgMomgllxwlglljpfbmx.getCOMPNAME(), -1);
                                }
                            } else {
                                //CAPP部件
                                String compcode = dgMomgllxwlglljpfbmx.getCOMPCODE();
                                String compname = dgMomgllxwlglljpfbmx.getCOMPNAME();
                                compname = compname.replace(compcode, "");
                                compname = compname.replace("[]", "");
                                String bgkd = compname.split(";")[0].split("×")[1];
                                try {
                                    Double i = Double.parseDouble(bgkd);
                                    bgkdlist.add(i);
                                } catch (NumberFormatException e) {
                                    throwException("扁钢外径解析异常:" + dgMomgllxwlglljpfbmx.getCOMPNAME(), -1);
                                }
                            }
                        }
                        Optional<Double> max = bgkdlist.stream().max(Comparator.naturalOrder());
                        bgMaxVal = max.get();
                    } else {
                        bgMaxVal = momflatsteelwidth.doubleValue();
                    }


                    Double bghd = 0.0;
                    for (DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx : bgList) {
                        if (dgMomgllxwlglljpfbmx.getSSBJGUID().contains("MX-")) {
                            //一体化部件
                            String momspecification = dgMomgllxwlglljpfbmx.getMOMSPECIFICATION();
                            int v = (int) Double.parseDouble(bgMaxVal.toString());
                            if (momspecification.split(";")[0].contains(v + "")) {
                                bghd = Double.parseDouble(momspecification.split(";")[0].split("×")[0]);
                                continue;
                            }
                        } else {
                            String compcode = dgMomgllxwlglljpfbmx.getCOMPCODE();
                            String compname = dgMomgllxwlglljpfbmx.getCOMPNAME();
                            compname = compname.replace(compcode, "");
                            compname = compname.replace("[]", "");
                            int v = (int) Double.parseDouble(bgMaxVal.toString());
                            if (compname.split(";")[0].contains(v + "")) {
                                bghd = Double.parseDouble(compname.split(";")[0].split("×")[0].replace("扁钢", ""));
                                continue;
                            }
                        }
                    }


                    //运算；
                    Double aDouble1 = MathUtil.multiply_2(tubenum1, wj, 2);
                    Double aDouble2 = MathUtil.multiply_2(tubenum2, bgMaxVal, 2);
                    Double aDouble = MathUtil.addPlus(aDouble1, aDouble2, 2);

                    cdpMap.put("TubeScreenWidth", aDouble);


                    //斜率
                    cdpMap.put("Slope", lldInfo.getMOMSLOPE().doubleValue());
                    //钢管焊接左边距(MOMWELDINGPOSITION1)
                    cdpMap.put("TubeLeftMargin", lldInfo.getMOMFLATSTEELPOSITION1());
                    //钢管焊接右边距(MOMWELDINGPOSITION2)
                    cdpMap.put("TubeRightMargin", lldInfo.getMOMFLATSTEELPOSITION2());
                    //扁钢焊接左边距(MOMWELDINGPOSITION1)
                    cdpMap.put("FlatSteelLeftMargin", lldInfo.getMOMFLATSTEELPOSITION1());
                    //扁钢焊接右边距(MOMWELDINGPOSITION2)
                    cdpMap.put("FlatSteelRightMargin", lldInfo.getMOMFLATSTEELPOSITION2());
                    //跑屏所需要的接长管数量（部件计划id+零件图号+长度去零件拼法表查询）
                    if (fbb == null) {
                        cdpMap.put("SplicedTubeNum", new BigDecimal("0"));
                    } else {
                        cdpMap.put("SplicedTubeNum", fbb.getMOMROOTNUMBER());
                    }

                    //给定焊接电压
                    cdpMap.put("WeldingV", null);
                    //给定焊接电流
                    cdpMap.put("WeldingC", null);
                    //焊材牌号
                    cdpMap.put("WeldMaterial_qualitySpec", null);
                    //焊材规格（mm）
                    cdpMap.put("WeldMaterial_qualitySize", null);
                    //焊接速度（m/h）
                    cdpMap.put("WeldingSpeed", null);
                    //计划开始时间
                    cdpMap.put("plan_start_time", dgMomFgmzdhewb.getMOMPLANSTARTTIME());
                    //计划结束时间
                    cdpMap.put("plan_end_time", dgMomFgmzdhewb.getMOMLEADTIME());
                    //======================================================================================================
                    //封装小屏;
                    //查询次大管屏下的小屏订单;
                    StringBuilder xpInfoList = AutomaticWeldingSql.findXpZdhListSql(dgMomFgmzdhewb);
                    List<DgMomFgmzdhewb> xpList = JDBCUtils.getForList(conn, DgMomFgmzdhewb.class, xpInfoList.toString());
                    if (xpList == null || xpList.size() == 0) {
                        throwException("找不到次大屏下的小屏信息！！！", -1);
                    }
                    List<LinkedHashMap<String, Object>> smalltubescreen = new ArrayList<>();

                    //斜率赋值
                    //次大屏下如果只有一个小屏，斜率为正，即不做处理
                    //次大屏下如果多个小屏，小屏长度不同，斜率为正，即不做处理
                    //次大屏下如果多个小屏，小屏长度相同，斜率奇数为正，偶数为负；即特殊处理
                    //次大屏下如果小屏小屏斜率为0，即不做处理
                    boolean is_ts_cl = false;
                    if (xpList.size() > 1) {
                        List<BigDecimal> tubelengthList = xpList.stream().map(DgMomFgmzdhewb::getTUBELENGTH).distinct().collect(Collectors.toList());
                        if (tubelengthList.size() == 1) {
                            //次大屏下如果多个小屏，小屏长度相同，斜率奇数为正，偶数为负；即特殊处理
                            is_ts_cl = true; //即特殊处理
                        }
                    }

                    int iii = 1;
                    for (DgMomFgmzdhewb momFgmzdhewb : xpList) {
                        LinkedHashMap<String, Object> xpMap = new LinkedHashMap<>();
                        xpMap.put("Slope", lldInfo.getMOMSLOPE());
                        if (is_ts_cl && lldInfo.getMOMSLOPE().doubleValue() > 0) {
                            if (iii % 2 == 0) {
                                //偶数
                                //斜率
                                xpMap.put("Slope", -lldInfo.getMOMSLOPE().doubleValue());
                            }
                        }
                        iii++;
                        //查询落料单自动焊表（工号，部件号，零件号，长度）
                        StringBuilder xplldSql = AutomaticWeldingSql.findZdhLldSql(momFgmzdhewb);
                        DgMomgllxlldzdh xplldInfo = JDBCUtils.getInstance(conn, DgMomgllxlldzdh.class, xplldSql.toString());
                        if (xplldInfo == null || xplldInfo.getID() == null) {
                            throwException("查询不到落料单自动焊信息！！！", -1);
                        }
//                        //任务ID(零件订单id)
//                        xpMap.put("TaskID", momFgmzdhewb.getCOMPONENTORDERID());
//                        //小屏编码(自动焊任务ID)
//                        xpMap.put("STSCode", momFgmzdhewb.getID());


                        //任务ID(零件订单id)
                        xpMap.put("TaskID", UUID.randomUUID().toString());
                        //小屏编码(自动焊任务ID)
                        xpMap.put("STSCode", momFgmzdhewb.getCOMPONENTORDERID());


                        //钢管数量
                        xpMap.put("TubeNum", momFgmzdhewb.getTUBENUM());
                        //扁钢数量
                        xpMap.put("FlatSteelNum", momFgmzdhewb.getTUBENUM().intValue() - 1);

                        //左节距,单位：mm（空）
                        xpMap.put("TubeIntervalLeft", null);
                        //右节距,单位：mm（空）
                        xpMap.put("TubeIntervalRight", null);
                        //圆管焊接左边距
                        xpMap.put("TubeLeftMargin", lldInfo.getMOMFLATSTEELPOSITION1());
                        //圆管焊接右边距
                        xpMap.put("TubeRightMargin", lldInfo.getMOMFLATSTEELPOSITION2());
                        //扁钢焊接左边距
                        xpMap.put("FlatSteelLeftMargin", lldInfo.getMOMFLATSTEELPOSITION1());
                        //扁钢焊接右边距
                        xpMap.put("FlatSteelRightMargin", lldInfo.getMOMFLATSTEELPOSITION2());

                        String gzx_length = null;
                        if (StringUtils.isNotEmpty(momFgmzdhewb.getMERGELENGTH())) {
                            gzx_length = momFgmzdhewb.getMERGELENGTH();
                        } else {
                            gzx_length = momFgmzdhewb.getTUBELENGTH().toString();
                        }

                        //小屏长mm
                        xpMap.put("SmallScreenLong", Double.parseDouble(momFgmzdhewb.getTUBELENGTH().toString()));  //小屏订单的管子长度


                        //小屏的宽（小屏的管子根数*外径+小屏管子根数-1*最大扁钢宽度）
                        int tubenum222 = momFgmzdhewb.getTUBENUM().intValue();
                        Double wj222 = Double.parseDouble(xplldInfo.getMOMSPECIFICATION().replace("φ", "").split("×")[0]);
                        int tubenum333 = momFgmzdhewb.getTUBENUM().intValue() - 1;
                        Double bgMaxVal222 = bgMaxVal;
                        //运算；
                        Double aDouble222 = MathUtil.multiply_2(tubenum222, wj222, 2);
                        Double aDouble333 = MathUtil.multiply_2(tubenum333, bgMaxVal222, 2);
                        Double aDouble444 = MathUtil.addPlus(aDouble222, aDouble333, 2);
                        //小屏宽mm
                        xpMap.put("SmallScreenWidth", aDouble444);
                        Double aDoublejj = MathUtil.addPlus(bgMaxVal222, wj222, 2);

                        //TubuInterval  的计算逻辑，如果DGMOMPTDGMOMGLLXLLDZDH中
                        //MOMSECTIONDISTANCE节距和MOMFLATSTEELWIDTH扁钢宽度存在,取MOMSECTIONDISTANCE节距
                        //节距扁钢的宽度+管子的外径
//                        xpMap.put("TubuInterval", aDoublejj);
//                        //节距扁钢的宽度+管子的外径
//                        cdpMap.put("TubuInterval", aDoublejj);
                        //TubuInterval  的计算逻辑，如果DGMOMPTDGMOMGLLXLLDZDH中
                        //MOMSECTIONDISTANCE节距和MOMFLATSTEELWIDTH扁钢宽度存在,取MOMSECTIONDISTANCE节距
                        if (momsectiondistance == null) {
                            //节距扁钢的宽度+管子的外径
                            xpMap.put("TubuInterval", aDoublejj);
                            cdpMap.put("TubuInterval", aDoublejj);
                        } else {
                            //节距
                            xpMap.put("TubuInterval", momsectiondistance);
                            cdpMap.put("TubuInterval", momsectiondistance);
                        }
                        //xpMap.put("WeldingLR", lldInfo.getMOMDATUMTERMINAL());


                        List<LinkedHashMap<String, Object>> xxpList = new ArrayList<>();
                        //==================================================================================================
                        //小屏详情
                        int i = momFgmzdhewb.getTUBENUM().intValue();

                        //管子数量;
                        BigDecimal tubenum = dgMomFgmzdhewb.getTUBENUM();
                        BigDecimal momrootnumber_temp = new BigDecimal("-10");

                        for (int j = 1; j <= (i * 2 - 1); j++) {

                            LinkedHashMap<String, Object> xxpMap = new LinkedHashMap<>();

                            //材质
                            xxpMap.put("material_quality", xplldInfo.getMOMMATERIAL());
                            //外径mm
                            xxpMap.put("outside_diameter", Double.parseDouble(xplldInfo.getMOMSPECIFICATION().replace("φ", "").split("×")[0]));
                            //壁厚mm
                            xxpMap.put("wall_thickness", Double.parseDouble(xplldInfo.getMOMSPECIFICATION().replace("φ", "").split("×")[1]));
                            //圆管长度mm
                            xxpMap.put("material_length", Double.parseDouble(gzx_length));
                            //扁钢长度mm
                            xxpMap.put("flatsteel_long", xplldInfo.getMOMREQUIREDLENGTH()); //扁钢长度

                            //成排弯端
                            if (lldInfo.getMOMBENDINGEND() != null && !lldInfo.getMOMBENDINGEND().equals("")) {
                                if (lldInfo.getMOMBENDINGEND().contains("左")) {
                                    BigDecimal momflatsteellength = xplldInfo.getMOMREQUIREDLENGTH();
                                    BigDecimal momflatsteelposition2 = xplldInfo.getMOMFLATSTEELPOSITION2();
                                    Double aDouble3 = MathUtil.subtractPlus(momflatsteellength, momflatsteelposition2, 2) + 100.00;
                                    //扁钢长度mm
                                    xxpMap.put("flatsteel_long", aDouble3); //扁钢长度
                                }
                                if (lldInfo.getMOMBENDINGEND().contains("右")) {
                                    BigDecimal momflatsteellength = xplldInfo.getMOMREQUIREDLENGTH();
                                    BigDecimal momflatsteelposition1 = xplldInfo.getMOMFLATSTEELPOSITION1();
                                    Double aDouble3 = MathUtil.subtractPlus(momflatsteellength, momflatsteelposition1, 2) + 100.00;
                                    //扁钢长度mm0
                                    xxpMap.put("flatsteel_long", aDouble3); //扁钢长度
                                }
                                xpMap.put("WeldingLR", lldInfo.getMOMBENDINGEND());
                                cdpMap.put("WeldingLR", lldInfo.getMOMBENDINGEND());

                            } else {
                                //基准端
                                if (lldInfo.getMOMDATUMTERMINAL() != null && !lldInfo.getMOMDATUMTERMINAL().equals("")) {
                                    if (lldInfo.getMOMDATUMTERMINAL().contains("左")) {
                                        BigDecimal momflatsteellength = xplldInfo.getMOMREQUIREDLENGTH();
                                        BigDecimal momflatsteelposition2 = xplldInfo.getMOMFLATSTEELPOSITION2();
                                        Double aDouble3 = MathUtil.subtractPlus(momflatsteellength, momflatsteelposition2, 2) + 100.00;
                                        //扁钢长度mm
                                        xxpMap.put("flatsteel_long", aDouble3); //扁钢长度
                                    }
                                    if (lldInfo.getMOMDATUMTERMINAL().contains("右")) {
                                        BigDecimal momflatsteellength = xplldInfo.getMOMREQUIREDLENGTH();
                                        BigDecimal momflatsteelposition1 = xplldInfo.getMOMFLATSTEELPOSITION1();
                                        Double aDouble3 = MathUtil.subtractPlus(momflatsteellength, momflatsteelposition1, 2) + 100.00;
                                        //扁钢长度mm
                                        xxpMap.put("flatsteel_long", aDouble3); //扁钢长度
                                    }
                                }
                                xpMap.put("WeldingLR", lldInfo.getMOMDATUMTERMINAL());
                                cdpMap.put("WeldingLR", lldInfo.getMOMDATUMTERMINAL());
                            }


                            //扁钢宽度mm
                            xxpMap.put("flatsteel_width", bgMaxVal);

                            //厚度
                            xxpMap.put("flatsteel_thickness", bghd);

                            //顺序号（出料）
                            xxpMap.put("index", j);

                            if (j % 2 == 1) {
                                //奇数   管子
                                //(1是管子，2是扁钢)
                                xxpMap.put("type", 1);
                            } else {
                                //偶数   扁钢
                                //(1是管子，2是扁钢)
                                xxpMap.put("type", 2);
                                if (fbblist != null && fbblist.size() > 0) {
                                    for (DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx : fbblist) {
                                        BigDecimal momrootnumber = dgMomgllxwlglljpfbmx.getMOMROOTNUMBER();
                                        if (momrootnumber.intValue() > 0) {
                                            dgMomgllxwlglljpfbmx.setMOMROOTNUMBER(new BigDecimal(momrootnumber.intValue() - 1));
                                            break;
                                        }
                                    }
                                }
                            }

                            //接长形式（8000+4000）
                            xxpMap.put("splicestyle", "");
                            if (xxpMap.get("type").toString().equals("1")) {
                                //管子
                                if (fbblist != null && fbblist.size() > 0) {
                                    for (DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx : fbblist) {
                                        List<String> zyList = new ArrayList();
                                        //判断该拼法是否有效；查询该拼法的占用情况;
                                        StringBuilder pfzyListSql = AutomaticWeldingSql.findPfzyList(dgMomgllxwlglljpfbmx.getID());
                                        DgMomgllxwlglljpfbmx dgmomgllxwlglljpfbmx_dq = JDBCUtils.getInstance(conn, DgMomgllxwlglljpfbmx.class, pfzyListSql.toString());
                                        if (dgmomgllxwlglljpfbmx_dq.getMOMROOTNUMBER().intValue()
                                                == new BigDecimal(dgmomgllxwlglljpfbmx_dq.getMOMBY3()).intValue()) {
                                            //已全部占用；
                                            continue;
                                        }
                                        //数据可用;
                                        //做一次占用；
                                        String momby2 = dgmomgllxwlglljpfbmx_dq.getMOMBY2();
                                        if (momby2 == null || momby2.equals("")) {
                                            zyList.add(zdhId);
                                            String momby3 = "1";
                                            //更新拼法表；
                                            StringBuilder updatePfbSql = AutomaticWeldingSql.updatePfbSql(zyList, momby3, dgMomgllxwlglljpfbmx.getID());
                                            int update = JDBCUtils.update(conn, updatePfbSql.toString());
                                            if (update == 0) {
                                                throwException("更新拼法占用失败!!!", -1);
                                            }
                                        } else {
                                            //多次占用；
                                            zyList.addAll(Arrays.asList(momby2.split(",")));
                                            zyList.add(zdhId);
                                            String momby3 = zyList.size() + "";
                                            //更新拼法表；
                                            StringBuilder updatePfbSql = AutomaticWeldingSql.updatePfbSql(zyList, momby3, dgMomgllxwlglljpfbmx.getID());
                                            int update = JDBCUtils.update(conn, updatePfbSql.toString());
                                            if (update == 0) {
                                                throwException("更新拼法占用失败!!!", -1);
                                            }
                                        }
                                        BigDecimal momrootnumber = dgMomgllxwlglljpfbmx.getMOMROOTNUMBER();
                                        if (momrootnumber.intValue() > 0) {
                                            if (momrootnumber_temp.intValue() == -10) {
                                                momrootnumber_temp = momrootnumber;
                                                momrootnumber_temp = new BigDecimal(momrootnumber_temp.intValue() - 1);
                                                //已赋值
                                                //可取值；
                                                //查询拼法明细；
                                                StringBuilder pfbMxInfoSql555 = AutomaticWeldingSql.findPfMxbInfo(dgMomgllxwlglljpfbmx);
                                                List<DgMomgllxwlglljpfbmx> fbbMxList555 = JDBCUtils.getForList(conn, DgMomgllxwlglljpfbmx.class, pfbMxInfoSql555.toString());
                                                if (fbbMxList555 == null || fbbMxList555.size() == 0) {
                                                    throwException("找不到拼法明细信息！！！", -1);
                                                }
                                                StringBuilder pfbMxInfoSql666 = AutomaticWeldingSql.findPfMxbJzdInfo(dgMomgllxwlglljpfbmx);
                                                List<DgMomgllxwlglljpfbmx> fbbMxList666 = JDBCUtils.getForList(conn, DgMomgllxwlglljpfbmx.class, pfbMxInfoSql666.toString());
                                                if (fbbMxList666 == null || fbbMxList666.size() == 0) {
                                                    StringBuilder jcxx = new StringBuilder("");
                                                    for (DgMomgllxwlglljpfbmx momgllxwlglljpfbmx : fbbMxList555) {
                                                        jcxx.append(momgllxwlglljpfbmx.getMOMLENGTH().intValue() + "+");
                                                    }
                                                    xxpMap.put("splicestyle", jcxx.substring(0, jcxx.length() - 1));
                                                } else {
                                                    StringBuilder jcxx = new StringBuilder("");
                                                    for (DgMomgllxwlglljpfbmx momgllxwlglljpfbmx : fbbMxList555) {
                                                        jcxx.append(momgllxwlglljpfbmx.getMOMLENGTH().intValue() + "+");
                                                    }
                                                    if (fbbMxList666.get(0).getMOMORIENTATION().contains("左")) {
                                                        xxpMap.put("splicestyle", "左" + jcxx.substring(0, jcxx.length() - 1));
                                                    }
                                                    if (fbbMxList666.get(0).getMOMORIENTATION().contains("右")) {
                                                        xxpMap.put("splicestyle", jcxx.substring(0, jcxx.length() - 1) + "右");
                                                    }
                                                }
                                                break;
                                            } else if (momrootnumber_temp.intValue() > 0) {
                                                momrootnumber_temp = new BigDecimal(momrootnumber_temp.intValue() - 1);
                                                //可取值；
                                                //查询拼法明细；
                                                StringBuilder pfbMxInfoSql555 = AutomaticWeldingSql.findPfMxbInfo(dgMomgllxwlglljpfbmx);
                                                List<DgMomgllxwlglljpfbmx> fbbMxList555 = JDBCUtils.getForList(conn, DgMomgllxwlglljpfbmx.class, pfbMxInfoSql555.toString());
                                                if (fbbMxList555 == null || fbbMxList555.size() == 0) {
                                                    throwException("找不到拼法明细信息！！！", -1);
                                                }
                                                StringBuilder pfbMxInfoSql666 = AutomaticWeldingSql.findPfMxbJzdInfo(dgMomgllxwlglljpfbmx);
                                                List<DgMomgllxwlglljpfbmx> fbbMxList666 = JDBCUtils.getForList(conn, DgMomgllxwlglljpfbmx.class, pfbMxInfoSql666.toString());
                                                if (fbbMxList666 == null || fbbMxList666.size() == 0) {
                                                    StringBuilder jcxx = new StringBuilder("");
                                                    for (DgMomgllxwlglljpfbmx momgllxwlglljpfbmx : fbbMxList555) {
                                                        jcxx.append(momgllxwlglljpfbmx.getMOMLENGTH().intValue() + "+");
                                                    }
                                                    xxpMap.put("splicestyle", jcxx.substring(0, jcxx.length() - 1));
                                                } else {
                                                    StringBuilder jcxx = new StringBuilder("");
                                                    for (DgMomgllxwlglljpfbmx momgllxwlglljpfbmx : fbbMxList555) {
                                                        jcxx.append(momgllxwlglljpfbmx.getMOMLENGTH().intValue() + "+");
                                                    }
                                                    if (fbbMxList666.get(0).getMOMORIENTATION().contains("左")) {
                                                        xxpMap.put("splicestyle", "左" + jcxx.substring(0, jcxx.length() - 1));
                                                    }
                                                    if (fbbMxList666.get(0).getMOMORIENTATION().contains("右")) {
                                                        xxpMap.put("splicestyle", jcxx.substring(0, jcxx.length() - 1) + "右");
                                                    }
                                                }
                                                break;
                                            }
                                        }
                                    }
                                }
                            }

                            xxpList.add(xxpMap);
                        }
                        xpMap.put("TubeScreen", xxpList);  //小屏详情

                        xxpList_temp.addAll(xxpList);

                        smalltubescreen.add(xpMap);
                    }
                    cdpMap.put("SmallTubeScreen", smalltubescreen);
                    requestParamList.add(cdpMap);
                }
            }

            LinkedHashMap<String, Object> cdpMap_Re = new LinkedHashMap<>();
            cdpMap_Re.put("TubeScreens", requestParamList);

            syslog.info(">>>>>>>>>>>>>>>>>>>>>>请求参数:" + JSONUtils.map2Json(cdpMap_Re));


            if (cztype != null && cztype == 0) {
                List<LinkedHashMap<String, Object>> xxpList_temp_gz = new ArrayList<>();
                //数据预览展示；
                //数据过滤;把扁钢过滤掉；
                for (LinkedHashMap<String, Object> stringObjectLinkedHashMap : xxpList_temp) {
                    //(1是管子，2是扁钢)
                    String type = stringObjectLinkedHashMap.get("type").toString();
                    if (type.equals("1")) {
                        //材质
                        String material_quality = NullValues(stringObjectLinkedHashMap.get("material_quality"));
                        //长度
                        String material_length = NullValues(stringObjectLinkedHashMap.get("material_length"));
                        //外径mm
                        String outside_diameter = NullValues(stringObjectLinkedHashMap.get("outside_diameter"));
                        //壁厚mm
                        String wall_thickness = NullValues(stringObjectLinkedHashMap.get("wall_thickness"));
                        //接长形式
                        String splicestyle = NullValues(stringObjectLinkedHashMap.get("splicestyle"));

                        stringObjectLinkedHashMap.put("hbzd", material_quality + "," + material_length + ","
                                + outside_diameter + "," + wall_thickness + "," + splicestyle);
                        stringObjectLinkedHashMap.put("jobnumber", dgMomFgmzdhewb111.getJOBNUMBER());
                        stringObjectLinkedHashMap.put("partsdrawingnumber", dgMomFgmzdhewb111.getPARTSDRAWINGNUMBER());
                        xxpList_temp_gz.add(stringObjectLinkedHashMap);
                    }
                }
                List<LinkedHashMap<String, Object>> zz_list = new ArrayList<>();
                List<LinkedHashMap<String, Object>> jk_list = new ArrayList<>();
                //数据合并;按照材质，规格，长度，接长形式数据合并；
                Map<String, List<LinkedHashMap<String, Object>>> hbzdMap = xxpList_temp_gz.stream().collect(Collectors.groupingBy(map -> map.get("hbzd").toString()));
                for (String o : hbzdMap.keySet()) {
                    List<LinkedHashMap<String, Object>> linkedHashMaps = hbzdMap.get(o);
                    LinkedHashMap<String, Object> stringObjectLinkedHashMap = linkedHashMaps.get(0);
                    stringObjectLinkedHashMap.put("gznumber", linkedHashMaps.size());
                    Integer fjkkc = findKc(stringObjectLinkedHashMap, "1872213051931889665", "1");
                    Integer bdkc = findKc(stringObjectLinkedHashMap, "1872185896766279682", "41");
                    stringObjectLinkedHashMap.put("fjkkc", fjkkc);
                    stringObjectLinkedHashMap.put("bdkc", bdkc);

                    zz_list.add(stringObjectLinkedHashMap);
                    //====================================
                    LinkedHashMap<String, Object> stringObjectLinkedHashMap_JK = new LinkedHashMap();
                    stringObjectLinkedHashMap_JK.put("WorkCenterID", "LK");
                    stringObjectLinkedHashMap_JK.put("TaskId", UUID.randomUUID().toString());

                    stringObjectLinkedHashMap_JK.put("SourceWarehouseID", "3");
                    stringObjectLinkedHashMap_JK.put("DestWarehouseID", "4");
                    stringObjectLinkedHashMap_JK.put("RackID", null);

                    stringObjectLinkedHashMap_JK.put("part_no", dgMomFgmzdhewb111.getJOBNUMBER());
                    stringObjectLinkedHashMap_JK.put("part_drawing_no", dgMomFgmzdhewb111.getPARTSDRAWINGNUMBER());
                    stringObjectLinkedHashMap_JK.put("component_no", null);

                    stringObjectLinkedHashMap_JK.put("material_quality", stringObjectLinkedHashMap.get("material_quality"));
                    stringObjectLinkedHashMap_JK.put("outside_diameter", stringObjectLinkedHashMap.get("outside_diameter") + "");
                    stringObjectLinkedHashMap_JK.put("wall_thickness", stringObjectLinkedHashMap.get("wall_thickness") + "");

                    stringObjectLinkedHashMap_JK.put("material_length", stringObjectLinkedHashMap.get("material_length"));

                    //===========需求数-分拣库
                    if (fjkkc != null && fjkkc > 0
                            && fjkkc >= Integer.parseInt(stringObjectLinkedHashMap.get("gznumber") + "")) {
                        //无需转库
                        continue;
                    }
                    if (fjkkc != null && fjkkc > 0
                            && fjkkc < Integer.parseInt(stringObjectLinkedHashMap.get("gznumber") + "")) {
                        //需转库
                        stringObjectLinkedHashMap_JK.put("material_number",
                                Integer.parseInt(stringObjectLinkedHashMap.get("gznumber") + "") - fjkkc);
                    }
                    if (fjkkc == null || fjkkc == 0) {
                        //需转库
                        stringObjectLinkedHashMap_JK.put("material_number",
                                Integer.parseInt(stringObjectLinkedHashMap.get("gznumber") + ""));
                    }

                    //stringObjectLinkedHashMap_JK.put("material_number",1);


                    stringObjectLinkedHashMap_JK.put("broove_1", 0);
                    stringObjectLinkedHashMap_JK.put("broove_2", 0);
                    stringObjectLinkedHashMap_JK.put("splicing", stringObjectLinkedHashMap.get("splicestyle"));
                    stringObjectLinkedHashMap_JK.put("priority", null);
                    jk_list.add(stringObjectLinkedHashMap_JK);
                }
                conn.commit();
                Map<String, Object> returnValues = new HashMap<>();
                returnValues.put("jkjson1", cdpMap_Re);
                returnValues.put("listjson", zz_list);
                returnValues.put("jkjson2", jk_list);
                return AjaxResult.success("操作成功！", returnValues);
            }

            if (cztype != null && cztype == 1) {
                List<LinkedHashMap<String, Object>> jkjson2 = dgMomComponentBatchOrder.getJkjson2();
                if (true) {
                    //              //保存记录；
                    String bjids = dgMomComponentBatchOrder.getID();
                    DgMombjpcglcz dgMombjpcglcz = new DgMombjpcglcz();
                    dgMombjpcglcz.setID(UUID.randomUUID().toString());
                    dgMombjpcglcz.setMOMBY1(bjids);
                    dgMombjpcglcz.setMOMBY3("自动焊计划下发集控103");
                    dgMombjpcglcz.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
                    dgMombjpcglcz.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
                    dgMombjpcglcz.setMOMDATASTATE("0");
                    dgMombjpcglcz.setMOMPROSCHEDULPER(dgMombjpcglcz.getMOMCREATEEDIT_CREATEDBY());
                    dgMombjpcglcz.setMOMPROSCHEDULTIME(dgMombjpcglcz.getMOMCREATEEDIT_CREATEDON());
                    dgMombjpcglcz.setMOMPROSCHEDULSTATUE("0");
                    //保存
                    StringBuilder sql1 = PartSchedulingSql.saveDgMombjpcglcz();
                    int update111 = JDBCUtils.updatePlus(conn, sql1.toString(),
                            JSONUtils.map2Json(cdpMap_Re),
                            dgMombjpcglcz.getID(), dgMombjpcglcz.getMOMBY1(), dgMombjpcglcz.getMOMBY2(), dgMombjpcglcz.getMOMBY3(),
                            dgMombjpcglcz.getMOMCREATEEDIT_CREATEDBY(), dgMombjpcglcz.getMOMCREATEEDIT_CREATEDON(),
                            dgMombjpcglcz.getMOMDATASTATE(), dgMombjpcglcz.getMOMPROSCHEDULPER(), dgMombjpcglcz.getMOMPROSCHEDULTIME(),
                            dgMombjpcglcz.getMOMPROSCHEDULSTATUE());
                    if (update111 == 0) {
                        throwException("保存排产时SQL失败!!!", -1);
                    }
                    SimpleDateFormat timeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    //更新自动焊下发状态及时间；
                    dgMomComponentBatchOrder.setMOMBY7("1");
                    dgMomComponentBatchOrder.setMOMBY9(timeFormat.format(new Date()));

                    //ID可能来自自动焊表，也可能来自分批订单表，需先判断再更新
                    StringBuilder zdhExistsSql = AutomaticWeldingSql.findZdhIdExists(dgMomComponentBatchOrder);
                    DgMomFgmzdhewb zdhIdInfo = JDBCUtils.getInstance(conn, DgMomFgmzdhewb.class, zdhExistsSql.toString());
                    boolean hasZdhId = zdhIdInfo != null && StringUtils.isNotEmpty(zdhIdInfo.getID());

                    StringBuilder batchExistsSql = AutomaticWeldingSql.findBatchOrderIdExists(dgMomComponentBatchOrder);
                    DgMomComponentBatchOrder batchIdInfo = JDBCUtils.getInstance(conn, DgMomComponentBatchOrder.class, batchExistsSql.toString());
                    boolean hasBatchId = batchIdInfo != null && StringUtils.isNotEmpty(batchIdInfo.getID());

                    if (!hasZdhId && !hasBatchId) {
                        throwException("更新下发状态失败：ID在自动焊表和分批订单表均不存在!!!", -1);
                    }
                    if (hasZdhId) {
                        //如果ID是自动焊ID，更新自动焊
                        StringBuilder sql = AutomaticWeldingSql.updateZDHStatueJjKong(dgMomComponentBatchOrder);
                        int update = JDBCUtils.update(conn, sql.toString(),
                                dgMomComponentBatchOrder.getMOMBY7(), dgMomComponentBatchOrder.getMOMBY9());
                        if (update == 0) {
                            throwException("更新自动焊下发状态时SQL失败!!!", -1);
                        }
                    }
                    if (hasBatchId) {
                        //如果ID是分批订单ID，更新分批订单
                        StringBuilder sql = AutomaticWeldingSql.updateZDHStatueJjKong111(dgMomComponentBatchOrder);
                        int update = JDBCUtils.update(conn, sql.toString(),
                                dgMomComponentBatchOrder.getMOMBY7(), dgMomComponentBatchOrder.getMOMBY9());
                        if (update == 0) {
                            throwException("更新分批订单下发状态时SQL失败!!!", -1);
                        }
                    }

                    conn.commit();


                    //请求接口=====================================================
                    //请求集控系统接口;
                    RequestBody body = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), JSONUtils.map2Json(cdpMap_Re));

                    OkHttpClient client = new OkHttpClient.Builder()
                            .callTimeout(1000 * 60 * 5, TimeUnit.MILLISECONDS)
                            .connectTimeout(1000 * 60 * 5, TimeUnit.MILLISECONDS)
                            .readTimeout(1000 * 60 * 5, TimeUnit.MILLISECONDS)
                            .writeTimeout(1000 * 60 * 5, TimeUnit.MILLISECONDS)
                            .build();
                    Request request = new Request.Builder()
                            .url(ConstantAllocation.ESB_ZS + "/" + ConstantAllocation.POSTTUBESCREENORDER)
                            .method("POST", body)
                            .addHeader("Content-Type", "application/json")
                            .addHeader("ClientId", "com.dec.mfg.mom")
                            .addHeader("OperationCode", ConstantAllocation.POSTTUBESCREENORDER)
                            .build();
                    try {
                        Response response = client.newCall(request).execute();
                        String returnDate = response.body().string();
                        //System.out.println("====================返回结果"+returnDate);
                        syslog.info(">>>>>>>>>>>>>>>>>>>>>>返回结果:" + returnDate);
                        if (response.code() == 200) {
                            if (!returnDate.contains("100")) {
                                return AjaxResult.error("下发集控接口异常:" + returnDate);
                            }
                        } else {
                            return AjaxResult.error("下发集控接口异常:");
                        }
                    } catch (IOException e) {
                        return AjaxResult.error("下发集控接口异常:" + e.getMessage());
                    }
                }

                //请求接口=====================================================
                //请求转库接口;
                if (jkjson2 != null && jkjson2.size() > 0 && iszk) {
                    for (LinkedHashMap<String, Object> stringObjectLinkedHashMap : jkjson2) {
                        conn = JDBCUtils.getConnection();
                        conn.setAutoCommit(false);
                        //保存记录；
                        String bjids = dgMomComponentBatchOrder.getID();
                        DgMombjpcglcz dgMombjpcglcz = new DgMombjpcglcz();
                        dgMombjpcglcz.setID(UUID.randomUUID().toString());
                        dgMombjpcglcz.setMOMBY1(bjids);
                        dgMombjpcglcz.setMOMBY3("103转库");
                        dgMombjpcglcz.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
                        dgMombjpcglcz.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
                        dgMombjpcglcz.setMOMDATASTATE("0");
                        dgMombjpcglcz.setMOMPROSCHEDULPER(dgMombjpcglcz.getMOMCREATEEDIT_CREATEDBY());
                        dgMombjpcglcz.setMOMPROSCHEDULTIME(dgMombjpcglcz.getMOMCREATEEDIT_CREATEDON());
                        dgMombjpcglcz.setMOMPROSCHEDULSTATUE("0");
                        //保存
                        StringBuilder sql1 = PartSchedulingSql.saveDgMombjpcglcz();
                        int update111 = JDBCUtils.updatePlus(conn, sql1.toString(),
                                JSONUtils.map2Json(stringObjectLinkedHashMap),
                                dgMombjpcglcz.getID(), dgMombjpcglcz.getMOMBY1(), dgMombjpcglcz.getMOMBY2(), dgMombjpcglcz.getMOMBY3(),
                                dgMombjpcglcz.getMOMCREATEEDIT_CREATEDBY(), dgMombjpcglcz.getMOMCREATEEDIT_CREATEDON(),
                                dgMombjpcglcz.getMOMDATASTATE(), dgMombjpcglcz.getMOMPROSCHEDULPER(), dgMombjpcglcz.getMOMPROSCHEDULTIME(),
                                dgMombjpcglcz.getMOMPROSCHEDULSTATUE());
                        if (update111 == 0) {
                            throwException("保存转库时SQL失败!!!", -1);
                        }

                        conn.commit();

                        RequestBody body = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), JSONUtils.map2Json(stringObjectLinkedHashMap));
                        syslog.info(">>>>>>>>>>>>>>>>>>>>>>请求参数:" + JSONUtils.map2Json(stringObjectLinkedHashMap));
                        OkHttpClient client = new OkHttpClient.Builder()
                                .callTimeout(1000 * 60 * 5, TimeUnit.MILLISECONDS)
                                .connectTimeout(1000 * 60 * 5, TimeUnit.MILLISECONDS)
                                .readTimeout(1000 * 60 * 5, TimeUnit.MILLISECONDS)
                                .writeTimeout(1000 * 60 * 5, TimeUnit.MILLISECONDS)
                                .build();


                        Request request = new Request.Builder()
                                .url(ConstantAllocation.ESB_ZS + "/" + ConstantAllocation.POSTTRANSHIPPEDORDER)
                                .method("POST", body)
                                .addHeader("Content-Type", "application/json")
                                .addHeader("ClientId", "com.dec.mfg.mom")
                                .addHeader("OperationCode", ConstantAllocation.POSTTRANSHIPPEDORDER)
                                .build();
                        try {
                            Response response = client.newCall(request).execute();
                            String returnDate = response.body().string();
                            syslog.info(">>>>>>>>>>>>>>>>>>>>>>返回结果:" + returnDate);
                            if (response.code() == 200) {
                                if (!returnDate.contains("100")) {
                                    return AjaxResult.error("转库接口异常:" + returnDate);
                                }
                            } else {
                                return AjaxResult.error("转库接口异常:");
                            }
                        } catch (IOException e) {
                            return AjaxResult.error("转库接口异常:" + e.getMessage());
                        }
                    }
                }

            }


//            syslog.error("===========================自动焊任务下发 次大屏为主结束"+ dateFormat.format(new Date()));
//            syslog.error("===========================自动焊任务下发 次大屏为主结束"+ dateFormat.format(new Date()));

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
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {

//            syslog.error("===========================自动焊任务下发 次大屏为主结束"+ dateFormat.format(new Date()));
//            syslog.error("===========================自动焊任务下发 次大屏为主结束"+ dateFormat.format(new Date()));

            JDBCUtils.closeResource(conn, null, null);
        }
    }


//    public AjaxResult xfAutomaticWeldTask(DgMomComponentBatchOrder dgMomComponentBatchOrder,Integer cztype) {
//        Connection conn = null;
//        try {
//            conn = JDBCUtils.getConnection();
//            conn.setAutoCommit(false);
//            List<LinkedHashMap<String, Object>> requestParamList = new ArrayList<>();
//            List<LinkedHashMap<String, Object>> xxpList_temp = new ArrayList<>();
//            DgMomFgmzdhewb dgMomFgmzdhewb111 = new DgMomFgmzdhewb();
//            Boolean iszk = true;
//            //查询AB跨的次大屏数据;
//            StringBuilder findGpAutomaticWeldTaskSql = AutomaticWeldingSql.findGpAutomaticWeldTask(dgMomComponentBatchOrder);
//            List<DgMomFgmzdhewb> cdpList = JDBCUtils.getForList(conn, DgMomFgmzdhewb.class, findGpAutomaticWeldTaskSql.toString());
//            if (cdpList != null && cdpList.size() > 0) {
//                dgMomFgmzdhewb111 = cdpList.get(0);
//                String id = dgMomFgmzdhewb111.getID();
//                //查询接口表；
//                StringBuilder jkInfoSql = AutomaticWeldingSql.findJkInfo(id);
//                DgMombjpcglcz dgMombjpcglcz_temp = JDBCUtils.getInstance(conn,DgMombjpcglcz.class,jkInfoSql.toString());
//                if(dgMombjpcglcz_temp == null || dgMombjpcglcz_temp.getID() == null){
//                    iszk = true;
//                }else{
//                    iszk = false;
//                }
//                for (DgMomFgmzdhewb dgMomFgmzdhewb : cdpList) {
//                    LinkedHashMap<String, Object> cdpMap = new LinkedHashMap<>();
//                    //自动焊ID
//                    String zdhId = dgMomFgmzdhewb.getID();
//                    //解绑操作；
//                    //查询自动焊绑定的拼法数据；
//                    StringBuilder pfbXxSql = AutomaticWeldingSql.findZdhBdPf(zdhId);
//                    List<DgMomgllxwlglljpfbmx> bdOfPfbList = JDBCUtils.getForList(conn, DgMomgllxwlglljpfbmx.class, pfbXxSql.toString());
//                    if(bdOfPfbList == null || bdOfPfbList.size() == 0){
//                        //之前没有绑定过；
//                        //iscf = true;
//                    }else{
//                        //解绑操作；
//                        for (DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx : bdOfPfbList) {
//                            List ids = new ArrayList();
//                            String momby2 = dgMomgllxwlglljpfbmx.getMOMBY2();
//                            String[] split = momby2.split(",");
//                            for (String s : split) {
//                                if(!s.equals(zdhId)){
//                                    ids.add(s);
//                                }
//                            }
//                            if(ids == null || ids.size() == 0){
//                                StringBuilder updatePfbSql = AutomaticWeldingSql.updatePfbSql2(dgMomgllxwlglljpfbmx.getID());
//                                int update = JDBCUtils.update(conn, updatePfbSql.toString());
//                                if(update==0){
//                                    throwException("更新拼法解绑操作失败!!!", -1);
//                                }
//                            }else{
//                                StringBuilder updatePfbSql = AutomaticWeldingSql.updatePfbSql(ids,ids.size()+"",dgMomgllxwlglljpfbmx.getID());
//                                int update = JDBCUtils.update(conn, updatePfbSql.toString());
//                                if(update==0){
//                                    throwException("更新拼法解绑操作失败!!!", -1);
//                                }
//                            }
//                        }
//                    }
//                    String gz_length = null;
//                    if (StringUtils.isNotEmpty(dgMomFgmzdhewb.getMERGELENGTH())) {
//                        gz_length = dgMomFgmzdhewb.getMERGELENGTH();
//                    } else {
//                        gz_length = dgMomFgmzdhewb.getTUBELENGTH().toString();
//                    }
//                    //查询落料单自动焊表（工号，部件号，零件号，长度，拼屏形式）
//                    StringBuilder lldSql = AutomaticWeldingSql.findZdhLldSql(dgMomFgmzdhewb);
//                    DgMomgllxlldzdh lldInfo = JDBCUtils.getInstance(conn, DgMomgllxlldzdh.class, lldSql.toString());
//                    if (lldInfo == null || lldInfo.getID() == null) {
//                        throwException("查询不到落料单自动焊信息！！！", -1);
//                    }
//
//                    //查询拼法（工号，部件号，零件号，长度）
//                    StringBuilder pfbInfoSql = AutomaticWeldingSql.findPfbInfo(dgMomFgmzdhewb);
//                    DgMomgllxwlglljpfbmx fbb = JDBCUtils.getInstance(conn, DgMomgllxwlglljpfbmx.class, pfbInfoSql.toString());
//
//                    //查询拼法（工号，部件号，零件号，长度）
//                    StringBuilder pfbInfoSql222 = AutomaticWeldingSql.findPfbInfoList(dgMomFgmzdhewb);
//                    List<DgMomgllxwlglljpfbmx> fbblist = JDBCUtils.getForList(conn, DgMomgllxwlglljpfbmx.class, pfbInfoSql222.toString());
//
//
//                    //查询次大屏下的扁钢
//                    StringBuilder findNextBGSql = AutomaticWeldingSql.findNextBGSql(dgMomFgmzdhewb.getCOMPONENTGID());
//                    List<DgMomgllxwlglljpfbmx> bgList = JDBCUtils.getForList(conn, DgMomgllxwlglljpfbmx.class, findNextBGSql.toString());
//                    if (bgList == null || bgList.size() == 0) {
//                        throwException("找不到扁钢信息！！！", -1);
//                    }
//                    List<Double> bgkdlist = new ArrayList<>();
//                    for (DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx : bgList) {
//                        if(dgMomgllxwlglljpfbmx.getSSBJGUID().contains("MX-")){
//                            //一体化部件
//                            String momspecification = dgMomgllxwlglljpfbmx.getMOMSPECIFICATION();
//                            String bgkd = momspecification.split(";")[0].split("×")[1];
//                            try {
//                                Double i = Double.parseDouble(bgkd);
//                                bgkdlist.add(i);
//                            } catch (NumberFormatException e) {
//                                throwException("扁钢外径解析异常:" + dgMomgllxwlglljpfbmx.getCOMPNAME(), -1);
//                            }
//                        }else{
//                            //CAPP部件
//                            String compcode = dgMomgllxwlglljpfbmx.getCOMPCODE();
//                            String compname = dgMomgllxwlglljpfbmx.getCOMPNAME();
//                            compname = compname.replace(compcode, "");
//                            compname = compname.replace("[]", "");
//                            String bgkd = compname.split(";")[0].split("×")[1];
//                            try {
//                                Double i = Double.parseDouble(bgkd);
//                                bgkdlist.add(i);
//                            } catch (NumberFormatException e) {
//                                throwException("扁钢外径解析异常:" + dgMomgllxwlglljpfbmx.getCOMPNAME(), -1);
//                            }
//                        }
//                    }
//                    Optional<Double> max = bgkdlist.stream().max(Comparator.naturalOrder());
//
//                    Double bghd = 0.0;
//                    for (DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx : bgList) {
//                        if (dgMomgllxwlglljpfbmx.getSSBJGUID().contains("MX-")) {
//                            //一体化部件
//                            String momspecification = dgMomgllxwlglljpfbmx.getMOMSPECIFICATION();
//                            int v = (int) Double.parseDouble(max.get().toString());
//                            if (momspecification.split(";")[0].contains(v + "")) {
//                                bghd = Double.parseDouble(momspecification.split(";")[0].split("×")[0]);
//                                continue;
//                            }
//                        } else {
//                            String compcode = dgMomgllxwlglljpfbmx.getCOMPCODE();
//                            String compname = dgMomgllxwlglljpfbmx.getCOMPNAME();
//                            compname = compname.replace(compcode, "");
//                            compname = compname.replace("[]", "");
//                            int v = (int) Double.parseDouble(max.get().toString());
//                            if (compname.split(";")[0].contains(v + "")) {
//                                bghd = Double.parseDouble(compname.split(";")[0].split("×")[0].replace("扁钢", ""));
//                                continue;
//                            }
//                        }
//                    }
//
//
//                    //设备ID(目前没有)
//                    cdpMap.put("MachineId", null);
//                    //计划ID（唯一标识）(班计划表次大屏主键ID)
//                    cdpMap.put("plan_id", dgMomFgmzdhewb.getID());
//                    //任务ID号(班计划表次大屏主键ID)
//                    cdpMap.put("plan_task_id", dgMomFgmzdhewb.getID());
//                    //工号
//                    cdpMap.put("part_no", dgMomFgmzdhewb.getJOBNUMBER());
//                    //部件图号
//                    cdpMap.put("part_drawing_no", dgMomFgmzdhewb.getPARTSDRAWINGNUMBER());
//                    //零件图号
//                    cdpMap.put("component_no", dgMomFgmzdhewb.getCOMPONENTDRAWINGNUMBER());
//                    //产线ID
//                    cdpMap.put("line_id", "f1e0b7df-c8b6-441c-88b0-1ee4a06dfd9b");
//                    //产线名称
//                    cdpMap.put("line_name", "MPM自动生产线");
//                    //管屏ID(次大屏零件订单id)
//                    cdpMap.put("TubeScreenId", dgMomFgmzdhewb.getCOMPONENTORDERID());
//
//
//                    //原材料材质（自动焊落料单表）
//                    cdpMap.put("material_quality", lldInfo.getMOMMATERIAL());
//                    //原材料外径mm（自动焊落料单表） φ38.1×8
//                    cdpMap.put("outside_diameter", Double.parseDouble(lldInfo.getMOMSPECIFICATION().replace("φ", "").split("×")[0]));
//                    //原材料壁厚mm（自动焊落料单表）
//                    cdpMap.put("wall_thickness", Double.parseDouble(lldInfo.getMOMSPECIFICATION().replace("φ", "").split("×")[1]));
//                    //原材料长度mm（零件订单：管子长度字段）
//                    cdpMap.put("material_length", Double.parseDouble(gz_length));
//                    //原材料数量零件订单：管子根数字段）
//                    cdpMap.put("material_number", dgMomFgmzdhewb.getTUBENUM().doubleValue());
//                    //成屏的形式(5+5+5+4)（零件订单表：MOMBY10）
//                    cdpMap.put("TubeScreenStyle", dgMomFgmzdhewb.getMOMBY10());
//                    //成屏的长（零件订单：管子长度字段）
//                    cdpMap.put("TubeScreenLong", Double.parseDouble(gz_length));
//                    //成屏的宽（次大屏的管子根数*外径+次大屏管子根数-1*最大扁钢宽度）
//                    int tubenum1 = dgMomFgmzdhewb.getTUBENUM().intValue();
//                    BigDecimal wj = new BigDecimal(lldInfo.getMOMSPECIFICATION().replace("φ", "").split("×")[0]);
//                    int tubenum2 = dgMomFgmzdhewb.getTUBENUM().intValue() - 1;
//                    Double bgMaxVal = max.get();
//                    //运算；
//                    Double aDouble1 = MathUtil.multiply_2(tubenum1, wj, 2);
//                    Double aDouble2 = MathUtil.multiply_2(tubenum2, bgMaxVal, 2);
//                    Double aDouble = MathUtil.addPlus(aDouble1, aDouble2, 2);
//                    cdpMap.put("TubeScreenWidth", aDouble);
//                    //斜率
//                    cdpMap.put("Slope", lldInfo.getMOMSLOPE().doubleValue());
//                    //钢管焊接左边距(MOMWELDINGPOSITION1)
//                    cdpMap.put("TubeLeftMargin", lldInfo.getMOMFLATSTEELPOSITION1());
//                    //钢管焊接右边距(MOMWELDINGPOSITION2)
//                    cdpMap.put("TubeRightMargin", lldInfo.getMOMFLATSTEELPOSITION2());
//                    //扁钢焊接左边距(MOMWELDINGPOSITION1)
//                    cdpMap.put("FlatSteelLeftMargin", lldInfo.getMOMFLATSTEELPOSITION1());
//                    //扁钢焊接右边距(MOMWELDINGPOSITION2)
//                    cdpMap.put("FlatSteelRightMargin", lldInfo.getMOMFLATSTEELPOSITION2());
//                    //跑屏所需要的接长管数量（部件计划id+零件图号+长度去零件拼法表查询）
//                    if (fbb == null) {
//                        cdpMap.put("SplicedTubeNum", new BigDecimal("0"));
//                    } else {
//                        cdpMap.put("SplicedTubeNum", fbb.getMOMROOTNUMBER());
//                    }
//
//                    //给定焊接电压
//                    cdpMap.put("WeldingV", null);
//                    //给定焊接电流
//                    cdpMap.put("WeldingC", null);
//                    //焊材牌号
//                    cdpMap.put("WeldMaterial_qualitySpec", null);
//                    //焊材规格（mm）
//                    cdpMap.put("WeldMaterial_qualitySize", null);
//                    //焊接速度（m/h）
//                    cdpMap.put("WeldingSpeed", null);
//                    //计划开始时间
//                    cdpMap.put("plan_start_time", dgMomFgmzdhewb.getMOMPLANSTARTTIME());
//                    //计划结束时间
//                    cdpMap.put("plan_end_time", dgMomFgmzdhewb.getMOMLEADTIME());
//                    //======================================================================================================
//                    //封装小屏;
//                    //查询次大管屏下的小屏订单;
//                    StringBuilder xpInfoList = AutomaticWeldingSql.findXpZdhListSql(dgMomFgmzdhewb);
//                    List<DgMomFgmzdhewb> xpList = JDBCUtils.getForList(conn, DgMomFgmzdhewb.class, xpInfoList.toString());
//                    if (xpList == null || xpList.size() == 0) {
//                        throwException("找不到次大屏下的小屏信息！！！", -1);
//                    }
//                    List<LinkedHashMap<String, Object>> smalltubescreen = new ArrayList<>();
//
//                    //斜率赋值
//                    //次大屏下如果只有一个小屏，斜率为正，即不做处理
//                    //次大屏下如果多个小屏，小屏长度不同，斜率为正，即不做处理
//                    //次大屏下如果多个小屏，小屏长度相同，斜率奇数为正，偶数为负；即特殊处理
//                    //次大屏下如果小屏小屏斜率为0，即不做处理
//                    boolean is_ts_cl = false;
//                    if(xpList.size() > 1){
//                        List<BigDecimal> tubelengthList = xpList.stream().map(DgMomFgmzdhewb::getTUBELENGTH).distinct().collect(Collectors.toList());
//                        if(tubelengthList.size() == 1){
//                            //次大屏下如果多个小屏，小屏长度相同，斜率奇数为正，偶数为负；即特殊处理
//                            is_ts_cl = true; //即特殊处理
//                        }
//                    }
//
//                    int iii = 1;
//                    for (DgMomFgmzdhewb momFgmzdhewb : xpList) {
//                        LinkedHashMap<String, Object> xpMap = new LinkedHashMap<>();
//                        xpMap.put("Slope", lldInfo.getMOMSLOPE());
//                        if(is_ts_cl && lldInfo.getMOMSLOPE().doubleValue() > 0){
//                            if(iii % 2 == 0){
//                                //偶数
//                                //斜率
//                                xpMap.put("Slope", -lldInfo.getMOMSLOPE().doubleValue());
//                            }
//                        }
//                        iii++;
//                        //查询落料单自动焊表（工号，部件号，零件号，长度）
//                        StringBuilder xplldSql = AutomaticWeldingSql.findZdhLldSql(momFgmzdhewb);
//                        DgMomgllxlldzdh xplldInfo = JDBCUtils.getInstance(conn, DgMomgllxlldzdh.class, xplldSql.toString());
//                        if (xplldInfo == null || xplldInfo.getID() == null) {
//                            throwException("查询不到落料单自动焊信息！！！", -1);
//                        }
////                        //任务ID(零件订单id)
////                        xpMap.put("TaskID", momFgmzdhewb.getCOMPONENTORDERID());
////                        //小屏编码(自动焊任务ID)
////                        xpMap.put("STSCode", momFgmzdhewb.getID());
//
//
//                        //任务ID(零件订单id)
//                        xpMap.put("TaskID", UUID.randomUUID().toString());
//                        //小屏编码(自动焊任务ID)
//                        xpMap.put("STSCode", momFgmzdhewb.getCOMPONENTORDERID());
//
//
//                        //钢管数量
//                        xpMap.put("TubeNum", momFgmzdhewb.getTUBENUM());
//                        //扁钢数量
//                        xpMap.put("FlatSteelNum", momFgmzdhewb.getTUBENUM().intValue() - 1);
//
//                        //左节距,单位：mm（空）
//                        xpMap.put("TubeIntervalLeft", null);
//                        //右节距,单位：mm（空）
//                        xpMap.put("TubeIntervalRight", null);
//                        //圆管焊接左边距
//                        xpMap.put("TubeLeftMargin", lldInfo.getMOMFLATSTEELPOSITION1());
//                        //圆管焊接右边距
//                        xpMap.put("TubeRightMargin", lldInfo.getMOMFLATSTEELPOSITION2());
//                        //扁钢焊接左边距
//                        xpMap.put("FlatSteelLeftMargin", lldInfo.getMOMFLATSTEELPOSITION1());
//                        //扁钢焊接右边距
//                        xpMap.put("FlatSteelRightMargin", lldInfo.getMOMFLATSTEELPOSITION2());
//
//                        String gzx_length = null;
//                        if (StringUtils.isNotEmpty(momFgmzdhewb.getMERGELENGTH())) {
//                            gzx_length = momFgmzdhewb.getMERGELENGTH();
//                        } else {
//                            gzx_length = momFgmzdhewb.getTUBELENGTH().toString();
//                        }
//
//                        //小屏长mm
//                        xpMap.put("SmallScreenLong", Double.parseDouble(momFgmzdhewb.getTUBELENGTH().toString()));  //小屏订单的管子长度
//
//                        //小屏的宽（小屏的管子根数*外径+小屏管子根数-1*最大扁钢宽度）
//                        int tubenum222 = momFgmzdhewb.getTUBENUM().intValue();
//                        Double wj222 = Double.parseDouble(xplldInfo.getMOMSPECIFICATION().replace("φ", "").split("×")[0]);
//                        int tubenum333 = momFgmzdhewb.getTUBENUM().intValue() - 1;
//                        Double bgMaxVal222 = max.get();
//                        //运算；
//                        Double aDouble222 = MathUtil.multiply_2(tubenum222, wj222, 2);
//                        Double aDouble333 = MathUtil.multiply_2(tubenum333, bgMaxVal222, 2);
//                        Double aDouble444 = MathUtil.addPlus(aDouble222, aDouble333, 2);
//                        //小屏宽mm
//                        xpMap.put("SmallScreenWidth", aDouble444);
//
//
//                        Double aDoublejj = MathUtil.addPlus(bgMaxVal222, wj222, 2);
//                        //节距扁钢的宽度+管子的外径
//                        xpMap.put("TubuInterval", aDoublejj);
//
//
//
//
//                        List<LinkedHashMap<String, Object>> xxpList = new ArrayList<>();
//                        //==================================================================================================
//                        //小屏详情
//                        int i = momFgmzdhewb.getTUBENUM().intValue();
//
//                        //管子数量;
//                        BigDecimal tubenum = dgMomFgmzdhewb.getTUBENUM();
//                        BigDecimal momrootnumber_temp = new BigDecimal("-10");
//
//                        for (int j = 1; j <= (i * 2 - 1); j++) {
//
//                            LinkedHashMap<String, Object> xxpMap = new LinkedHashMap<>();
//
//                            //材质
//                            xxpMap.put("material_quality", xplldInfo.getMOMMATERIAL());
//                            //外径mm
//                            xxpMap.put("outside_diameter", Double.parseDouble(xplldInfo.getMOMSPECIFICATION().replace("φ", "").split("×")[0]));
//                            //壁厚mm
//                            xxpMap.put("wall_thickness", Double.parseDouble(xplldInfo.getMOMSPECIFICATION().replace("φ", "").split("×")[1]));
//                            //圆管长度mm
//                            xxpMap.put("material_length", Double.parseDouble(gzx_length));
//                            //扁钢长度mm
//                            xxpMap.put("flatsteel_long", xplldInfo.getMOMREQUIREDLENGTH()); //扁钢长度
//
//                            //成排弯端
//                            if (lldInfo.getMOMBENDINGEND() != null && !lldInfo.getMOMBENDINGEND().equals("")) {
//                                if (lldInfo.getMOMBENDINGEND().contains("左")) {
//                                    BigDecimal momflatsteellength = xplldInfo.getMOMREQUIREDLENGTH();
//                                    BigDecimal momflatsteelposition2 = xplldInfo.getMOMFLATSTEELPOSITION2();
//                                    Double aDouble3 = MathUtil.subtractPlus(momflatsteellength, momflatsteelposition2, 2) + 100.00;
//                                    //扁钢长度mm
//                                    xxpMap.put("flatsteel_long", aDouble3); //扁钢长度
//                                }
//                                if (lldInfo.getMOMBENDINGEND().contains("右")) {
//                                    BigDecimal momflatsteellength = xplldInfo.getMOMREQUIREDLENGTH();
//                                    BigDecimal momflatsteelposition1 = xplldInfo.getMOMFLATSTEELPOSITION1();
//                                    Double aDouble3 = MathUtil.subtractPlus(momflatsteellength, momflatsteelposition1, 2) + 100.00;
//                                    //扁钢长度mm
//                                    xxpMap.put("flatsteel_long", aDouble3); //扁钢长度
//                                }
//                                xpMap.put("WeldingLR", lldInfo.getMOMBENDINGEND());
//                                cdpMap.put("WeldingLR", lldInfo.getMOMBENDINGEND());
//
//                            }else{
//                                //基准端
//                                if (lldInfo.getMOMDATUMTERMINAL() != null && !lldInfo.getMOMDATUMTERMINAL().equals("")) {
//                                    if (lldInfo.getMOMDATUMTERMINAL().contains("左")) {
//                                        BigDecimal momflatsteellength = xplldInfo.getMOMREQUIREDLENGTH();
//                                        BigDecimal momflatsteelposition2 = xplldInfo.getMOMFLATSTEELPOSITION2();
//                                        Double aDouble3 = MathUtil.subtractPlus(momflatsteellength, momflatsteelposition2, 2) + 100.00;
//                                        //扁钢长度mm
//                                        xxpMap.put("flatsteel_long", aDouble3); //扁钢长度
//                                    }
//                                    if (lldInfo.getMOMDATUMTERMINAL().contains("右")) {
//                                        BigDecimal momflatsteellength = xplldInfo.getMOMREQUIREDLENGTH();
//                                        BigDecimal momflatsteelposition1 = xplldInfo.getMOMFLATSTEELPOSITION1();
//                                        Double aDouble3 = MathUtil.subtractPlus(momflatsteellength, momflatsteelposition1, 2) + 100.00;
//                                        //扁钢长度mm
//                                        xxpMap.put("flatsteel_long", aDouble3); //扁钢长度
//                                    }
//                                }
//                                xpMap.put("WeldingLR", lldInfo.getMOMDATUMTERMINAL());
//                                cdpMap.put("WeldingLR", lldInfo.getMOMDATUMTERMINAL());
//                            }
//
//                            //扁钢宽度mm
//                            xxpMap.put("flatsteel_width", bgMaxVal);
//                            //厚度
//                            xxpMap.put("flatsteel_thickness", bghd);
//
//                            //顺序号（出料）
//                            xxpMap.put("index", j);
//
//                            if (j % 2 == 1) {
//                                //奇数   管子
//                                //(1是管子，2是扁钢)
//                                xxpMap.put("type", 1);
//                            } else {
//                                //偶数   扁钢
//                                //(1是管子，2是扁钢)
//                                xxpMap.put("type", 2);
//                                if (fbblist != null && fbblist.size() > 0) {
//                                    for (DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx : fbblist) {
//                                        BigDecimal momrootnumber = dgMomgllxwlglljpfbmx.getMOMROOTNUMBER();
//                                        if (momrootnumber.intValue() > 0) {
//                                            dgMomgllxwlglljpfbmx.setMOMROOTNUMBER(new BigDecimal(momrootnumber.intValue() - 1));
//                                            break;
//                                        }
//                                    }
//                                }
//                            }
//
//                            //接长形式（8000+4000）
//                            xxpMap.put("splicestyle", "");
//                            if(xxpMap.get("type").toString().equals("1")){
//                                //管子
//                                if (fbblist != null && fbblist.size() > 0) {
//                                    for (DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx : fbblist) {
//                                        List<String> zyList = new ArrayList();
//                                        //判断该拼法是否有效；查询该拼法的占用情况;
//                                        StringBuilder pfzyListSql = AutomaticWeldingSql.findPfzyList(dgMomgllxwlglljpfbmx.getID());
//                                        DgMomgllxwlglljpfbmx dgmomgllxwlglljpfbmx_dq = JDBCUtils.getInstance(conn,DgMomgllxwlglljpfbmx.class,pfzyListSql.toString());
//                                        if(dgmomgllxwlglljpfbmx_dq.getMOMROOTNUMBER().intValue()
//                                                == new BigDecimal(dgmomgllxwlglljpfbmx_dq.getMOMBY3()).intValue()){
//                                            //已全部占用；
//                                            continue;
//                                        }
//                                        //数据可用;
//                                        //做一次占用；
//                                        String momby2 = dgmomgllxwlglljpfbmx_dq.getMOMBY2();
//                                        if(momby2 == null || momby2.equals("")){
//                                            zyList.add(zdhId);
//                                            String momby3 = "1";
//                                            //更新拼法表；
//                                            StringBuilder updatePfbSql = AutomaticWeldingSql.updatePfbSql(zyList,momby3,dgMomgllxwlglljpfbmx.getID());
//                                            int update = JDBCUtils.update(conn, updatePfbSql.toString());
//                                            if(update==0){
//                                                throwException("更新拼法占用失败!!!", -1);
//                                            }
//                                        }else{
//                                            //多次占用；
//                                            zyList.addAll(Arrays.asList(momby2.split(",")));
//                                            zyList.add(zdhId);
//                                            String momby3 = zyList.size()+"";
//                                            //更新拼法表；
//                                            StringBuilder updatePfbSql = AutomaticWeldingSql.updatePfbSql(zyList,momby3,dgMomgllxwlglljpfbmx.getID());
//                                            int update = JDBCUtils.update(conn, updatePfbSql.toString());
//                                            if(update==0){
//                                                throwException("更新拼法占用失败!!!", -1);
//                                            }
//                                        }
//                                        BigDecimal momrootnumber = dgMomgllxwlglljpfbmx.getMOMROOTNUMBER();
//                                        if (momrootnumber.intValue() > 0) {
//                                            if(momrootnumber_temp.intValue() ==  -10){
//                                                momrootnumber_temp = momrootnumber;
//                                                momrootnumber_temp = new BigDecimal(momrootnumber_temp.intValue() - 1);
//                                                //已赋值
//                                                //可取值；
//                                                //查询拼法明细；
//                                                StringBuilder pfbMxInfoSql555 = AutomaticWeldingSql.findPfMxbInfo(dgMomgllxwlglljpfbmx);
//                                                List<DgMomgllxwlglljpfbmx> fbbMxList555 = JDBCUtils.getForList(conn, DgMomgllxwlglljpfbmx.class, pfbMxInfoSql555.toString());
//                                                if (fbbMxList555 == null || fbbMxList555.size() == 0) {
//                                                    throwException("找不到拼法明细信息！！！", -1);
//                                                }
//                                                StringBuilder pfbMxInfoSql666 = AutomaticWeldingSql.findPfMxbJzdInfo(dgMomgllxwlglljpfbmx);
//                                                List<DgMomgllxwlglljpfbmx> fbbMxList666 = JDBCUtils.getForList(conn, DgMomgllxwlglljpfbmx.class, pfbMxInfoSql666.toString());
//                                                if (fbbMxList666 == null || fbbMxList666.size() == 0) {
//                                                    StringBuilder jcxx = new StringBuilder("");
//                                                    for (DgMomgllxwlglljpfbmx momgllxwlglljpfbmx : fbbMxList555) {
//                                                        jcxx.append(momgllxwlglljpfbmx.getMOMLENGTH().intValue() + "+");
//                                                    }
//                                                    xxpMap.put("splicestyle", jcxx.substring(0, jcxx.length() - 1));
//                                                }else{
//                                                    StringBuilder jcxx = new StringBuilder("");
//                                                    for (DgMomgllxwlglljpfbmx momgllxwlglljpfbmx : fbbMxList555) {
//                                                        jcxx.append(momgllxwlglljpfbmx.getMOMLENGTH().intValue() + "+");
//                                                    }
//                                                    if (fbbMxList666.get(0).getMOMORIENTATION().contains("左")) {
//                                                        xxpMap.put("splicestyle", "左" + jcxx.substring(0, jcxx.length() - 1));
//                                                    }
//                                                    if (fbbMxList666.get(0).getMOMORIENTATION().contains("右")) {
//                                                        xxpMap.put("splicestyle", jcxx.substring(0, jcxx.length() - 1) + "右");
//                                                    }
//                                                }
//                                                break;
//                                            }else if(momrootnumber_temp.intValue() > 0){
//                                                momrootnumber_temp = new BigDecimal(momrootnumber_temp.intValue() - 1);
//                                                //可取值；
//                                                //查询拼法明细；
//                                                StringBuilder pfbMxInfoSql555 = AutomaticWeldingSql.findPfMxbInfo(dgMomgllxwlglljpfbmx);
//                                                List<DgMomgllxwlglljpfbmx> fbbMxList555 = JDBCUtils.getForList(conn, DgMomgllxwlglljpfbmx.class, pfbMxInfoSql555.toString());
//                                                if (fbbMxList555 == null || fbbMxList555.size() == 0) {
//                                                    throwException("找不到拼法明细信息！！！", -1);
//                                                }
//                                                StringBuilder pfbMxInfoSql666 = AutomaticWeldingSql.findPfMxbJzdInfo(dgMomgllxwlglljpfbmx);
//                                                List<DgMomgllxwlglljpfbmx> fbbMxList666 = JDBCUtils.getForList(conn, DgMomgllxwlglljpfbmx.class, pfbMxInfoSql666.toString());
//                                                if (fbbMxList666 == null || fbbMxList666.size() == 0) {
//                                                    StringBuilder jcxx = new StringBuilder("");
//                                                    for (DgMomgllxwlglljpfbmx momgllxwlglljpfbmx : fbbMxList555) {
//                                                        jcxx.append(momgllxwlglljpfbmx.getMOMLENGTH().intValue() + "+");
//                                                    }
//                                                    xxpMap.put("splicestyle", jcxx.substring(0, jcxx.length() - 1));
//                                                }else{
//                                                    StringBuilder jcxx = new StringBuilder("");
//                                                    for (DgMomgllxwlglljpfbmx momgllxwlglljpfbmx : fbbMxList555) {
//                                                        jcxx.append(momgllxwlglljpfbmx.getMOMLENGTH().intValue() + "+");
//                                                    }
//                                                    if (fbbMxList666.get(0).getMOMORIENTATION().contains("左")) {
//                                                        xxpMap.put("splicestyle", "左" + jcxx.substring(0, jcxx.length() - 1));
//                                                    }
//                                                    if (fbbMxList666.get(0).getMOMORIENTATION().contains("右")) {
//                                                        xxpMap.put("splicestyle", jcxx.substring(0, jcxx.length() - 1) + "右");
//                                                    }
//                                                }
//                                                break;
//                                            }
//                                        }
//                                    }
//                                }
//                            }
//
//                            xxpList.add(xxpMap);
//                        }
//                        xpMap.put("TubeScreen", xxpList);  //小屏详情
//
//                        xxpList_temp.addAll(xxpList);
//
//                        smalltubescreen.add(xpMap);
//                    }
//                    cdpMap.put("SmallTubeScreen", smalltubescreen);
//                    requestParamList.add(cdpMap);
//                }
//            }
//
//            LinkedHashMap<String, Object> cdpMap_Re = new LinkedHashMap<>();
//            cdpMap_Re.put("TubeScreens",requestParamList);
//
//            syslog.info(">>>>>>>>>>>>>>>>>>>>>>请求参数:" + JSONUtils.map2Json(cdpMap_Re));
//
////            throwException("---------------------------手动异常---------------------------", -1);
//
//
////            if(cztype!=null && cztype == 0){
////                List<LinkedHashMap<String, Object>> xxpList_temp_gz = new ArrayList<>();
////                //数据预览展示；
////                //数据过滤;把扁钢过滤掉；
////                for (LinkedHashMap<String, Object> stringObjectLinkedHashMap : xxpList_temp) {
////                    //(1是管子，2是扁钢)
////                    String type = stringObjectLinkedHashMap.get("type").toString();
////                    if(type.equals("1")){
////                        //材质
////                        String material_quality = NullValues(stringObjectLinkedHashMap.get("material_quality"));
////                        //长度
////                        String material_length = NullValues(stringObjectLinkedHashMap.get("material_length"));
////                        //外径mm
////                        String outside_diameter = NullValues(stringObjectLinkedHashMap.get("outside_diameter"));
////                        //壁厚mm
////                        String wall_thickness = NullValues(stringObjectLinkedHashMap.get("wall_thickness"));
////                        //接长形式
////                        String splicestyle = NullValues(stringObjectLinkedHashMap.get("splicestyle"));
////
////                        stringObjectLinkedHashMap.put("hbzd",material_quality+","+material_length+","
////                                +outside_diameter+","+wall_thickness+","+splicestyle);
////                        stringObjectLinkedHashMap.put("jobnumber",dgMomFgmzdhewb111.getJOBNUMBER());
////                        stringObjectLinkedHashMap.put("partsdrawingnumber",dgMomFgmzdhewb111.getPARTSDRAWINGNUMBER());
////                        xxpList_temp_gz.add(stringObjectLinkedHashMap);
////                    }
////                }
////                List<LinkedHashMap<String, Object>> zz_list = new ArrayList<>();
////                List<LinkedHashMap<String, Object>> jk_list = new ArrayList<>();
////                //数据合并;按照材质，规格，长度，接长形式数据合并；
////                Map<String, List<LinkedHashMap<String, Object>>> hbzdMap = xxpList_temp_gz.stream().collect(Collectors.groupingBy(map -> map.get("hbzd").toString()));
////                for (String o : hbzdMap.keySet()) {
////                    List<LinkedHashMap<String, Object>> linkedHashMaps = hbzdMap.get(o);
////                    LinkedHashMap<String, Object> stringObjectLinkedHashMap = linkedHashMaps.get(0);
////                    stringObjectLinkedHashMap.put("gznumber",linkedHashMaps.size());
////                    Integer fjkkc = findKc(stringObjectLinkedHashMap,"1872213051931889665","1");
////                    Integer bdkc = findKc(stringObjectLinkedHashMap,"1872185896766279682","41");
////                    stringObjectLinkedHashMap.put("fjkkc",fjkkc);
////                    stringObjectLinkedHashMap.put("bdkc",bdkc);
////
////                    zz_list.add(stringObjectLinkedHashMap);
////                    //====================================
////                    LinkedHashMap<String, Object> stringObjectLinkedHashMap_JK = new LinkedHashMap();
////                    stringObjectLinkedHashMap_JK.put("WorkCenterID","LK");
////                    stringObjectLinkedHashMap_JK.put("TaskId",UUID.randomUUID().toString());
////
////                    stringObjectLinkedHashMap_JK.put("SourceWarehouseID","3");
////                    stringObjectLinkedHashMap_JK.put("DestWarehouseID","4");
////                    stringObjectLinkedHashMap_JK.put("RackID",null);
////
////                    stringObjectLinkedHashMap_JK.put("part_no",dgMomFgmzdhewb111.getJOBNUMBER());
////                    stringObjectLinkedHashMap_JK.put("part_drawing_no",dgMomFgmzdhewb111.getPARTSDRAWINGNUMBER());
////                    stringObjectLinkedHashMap_JK.put("component_no",null);
////
////                    stringObjectLinkedHashMap_JK.put("material_quality",stringObjectLinkedHashMap.get("material_quality"));
////                    stringObjectLinkedHashMap_JK.put("outside_diameter",stringObjectLinkedHashMap.get("outside_diameter")+"");
////                    stringObjectLinkedHashMap_JK.put("wall_thickness",stringObjectLinkedHashMap.get("wall_thickness")+"");
////
////                    stringObjectLinkedHashMap_JK.put("material_length",stringObjectLinkedHashMap.get("material_length"));
////
////                    //===========需求数-分拣库
////                    if(fjkkc != null && fjkkc > 0
////                            && fjkkc >= Integer.parseInt(stringObjectLinkedHashMap.get("gznumber")+"")){
////                        //无需转库
////                        continue;
////                    }
////                    if(fjkkc != null && fjkkc > 0
////                            && fjkkc < Integer.parseInt(stringObjectLinkedHashMap.get("gznumber")+"")){
////                        //需转库
////                        stringObjectLinkedHashMap_JK.put("material_number",
////                                Integer.parseInt(stringObjectLinkedHashMap.get("gznumber")+"") - fjkkc);
////                    }
////                    if(fjkkc == null || fjkkc == 0 ){
////                        //需转库
////                        stringObjectLinkedHashMap_JK.put("material_number",
////                                Integer.parseInt(stringObjectLinkedHashMap.get("gznumber")+""));
////                    }
////
////                    //stringObjectLinkedHashMap_JK.put("material_number",1);
////
////
////                    stringObjectLinkedHashMap_JK.put("broove_1",0);
////                    stringObjectLinkedHashMap_JK.put("broove_2",0);
////                    stringObjectLinkedHashMap_JK.put("splicing",stringObjectLinkedHashMap.get("splicestyle"));
////                    stringObjectLinkedHashMap_JK.put("priority",null);
////                    jk_list.add(stringObjectLinkedHashMap_JK);
////                }
////                conn.commit();
////                Map<String,Object> returnValues = new HashMap<>();
////                returnValues.put("jkjson1",cdpMap_Re);
////                returnValues.put("listjson",zz_list);
////                returnValues.put("jkjson2",jk_list);
////                return AjaxResult.success("操作成功！",returnValues);
////            }
////
////            if(cztype!=null && cztype == 1) {
////                List<LinkedHashMap<String, Object>> jkjson2 = dgMomComponentBatchOrder.getJkjson2();
////                if(true){
////                    //              //保存记录；
////                    String bjids = dgMomComponentBatchOrder.getID();
////                    DgMombjpcglcz dgMombjpcglcz = new DgMombjpcglcz();
////                    dgMombjpcglcz.setID(UUID.randomUUID().toString());
////                    dgMombjpcglcz.setMOMBY1(bjids);
////                    dgMombjpcglcz.setMOMBY3("自动焊计划下发集控103");
////                    dgMombjpcglcz.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
////                    dgMombjpcglcz.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
////                    dgMombjpcglcz.setMOMDATASTATE("0");
////                    dgMombjpcglcz.setMOMPROSCHEDULPER(dgMombjpcglcz.getMOMCREATEEDIT_CREATEDBY());
////                    dgMombjpcglcz.setMOMPROSCHEDULTIME(dgMombjpcglcz.getMOMCREATEEDIT_CREATEDON());
////                    dgMombjpcglcz.setMOMPROSCHEDULSTATUE("0");
////                    //保存
////                    StringBuilder sql1 = PartSchedulingSql.saveDgMombjpcglcz();
////                    int update111 = JDBCUtils.updatePlus(conn, sql1.toString(),
////                            JSONUtils.map2Json(cdpMap_Re),
////                            dgMombjpcglcz.getID(), dgMombjpcglcz.getMOMBY1(), dgMombjpcglcz.getMOMBY2(), dgMombjpcglcz.getMOMBY3(),
////                            dgMombjpcglcz.getMOMCREATEEDIT_CREATEDBY(), dgMombjpcglcz.getMOMCREATEEDIT_CREATEDON(),
////                            dgMombjpcglcz.getMOMDATASTATE(), dgMombjpcglcz.getMOMPROSCHEDULPER(), dgMombjpcglcz.getMOMPROSCHEDULTIME(),
////                            dgMombjpcglcz.getMOMPROSCHEDULSTATUE());
////                    if (update111 == 0) {
////                        throwException("保存排产时SQL失败!!!", -1);
////                    }
////                    SimpleDateFormat timeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
////                    //更新自动焊下发状态及时间；
////                    dgMomComponentBatchOrder.setMOMBY7("1");
////                    dgMomComponentBatchOrder.setMOMBY9(timeFormat.format(new Date()));
////                    //更新自动焊的下发状态；
////                    StringBuilder sql = AutomaticWeldingSql.updateZDHStatueJjKong(dgMomComponentBatchOrder);
////                    int update = JDBCUtils.update(conn, sql.toString(),
////                            dgMomComponentBatchOrder.getMOMBY7(), dgMomComponentBatchOrder.getMOMBY9());
////
////                    if (update == 0) {
////                        throwException("更新下发状态时SQL失败!!!", -1);
////                    }
////
////                    conn.commit();
////
////                    //请求接口=====================================================
////                    //请求集控系统接口;
////                    RequestBody body = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), JSONUtils.map2Json(cdpMap_Re));
////
////                    OkHttpClient client = new OkHttpClient.Builder()
////                            .callTimeout(1000 * 60 * 5, TimeUnit.MILLISECONDS)
////                            .connectTimeout(1000 * 60 * 5, TimeUnit.MILLISECONDS)
////                            .readTimeout(1000 * 60 * 5, TimeUnit.MILLISECONDS)
////                            .writeTimeout(1000 * 60 * 5, TimeUnit.MILLISECONDS)
////                            .build();
////
////
////                    Request request = new Request.Builder()
////                            .url(ConstantAllocation.ESB + "/com.dec.mfg.mdc.103.PostTubeScreenOrder")
////                            .method("POST", body)
////                            .addHeader("Content-Type", "application/json")
////                            .addHeader("ClientId", "com.dec.mfg.mom")
////                            .addHeader("OperationCode", "com.dec.mfg.mdc.103.PostTubeScreenOrder")
////                            .build();
////                    try {
////                        Response response = client.newCall(request).execute();
////                        String returnDate = response.body().string();
////                        //System.out.println("====================返回结果"+returnDate);
////                        syslog.info(">>>>>>>>>>>>>>>>>>>>>>返回结果:" + returnDate);
////                        if (response.code() == 200) {
////                            if (!returnDate.contains("100")) {
////                                return AjaxResult.error("下发集控接口异常:" + returnDate);
////                            }
////                        } else {
////                            return AjaxResult.error("下发集控接口异常:");
////                        }
////                    } catch (IOException e) {
////                        return AjaxResult.error("下发集控接口异常:" + e.getMessage());
////                    }
////                }
////
////                //请求接口=====================================================
////                //请求转库接口;
////                if (jkjson2 != null && jkjson2.size() > 0 && iszk) {
////                    for (LinkedHashMap<String, Object> stringObjectLinkedHashMap : jkjson2) {
////                        conn = JDBCUtils.getConnection();
////                        conn.setAutoCommit(false);
////                        //保存记录；
////                        String bjids = dgMomComponentBatchOrder.getID();
////                        DgMombjpcglcz dgMombjpcglcz = new DgMombjpcglcz();
////                        dgMombjpcglcz.setID(UUID.randomUUID().toString());
////                        dgMombjpcglcz.setMOMBY1(bjids);
////                        dgMombjpcglcz.setMOMBY3("103转库");
////                        dgMombjpcglcz.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
////                        dgMombjpcglcz.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
////                        dgMombjpcglcz.setMOMDATASTATE("0");
////                        dgMombjpcglcz.setMOMPROSCHEDULPER(dgMombjpcglcz.getMOMCREATEEDIT_CREATEDBY());
////                        dgMombjpcglcz.setMOMPROSCHEDULTIME(dgMombjpcglcz.getMOMCREATEEDIT_CREATEDON());
////                        dgMombjpcglcz.setMOMPROSCHEDULSTATUE("0");
////                        //保存
////                        StringBuilder sql1 = PartSchedulingSql.saveDgMombjpcglcz();
////                        int update111 = JDBCUtils.updatePlus(conn, sql1.toString(),
////                                JSONUtils.map2Json(stringObjectLinkedHashMap),
////                                dgMombjpcglcz.getID(), dgMombjpcglcz.getMOMBY1(), dgMombjpcglcz.getMOMBY2(), dgMombjpcglcz.getMOMBY3(),
////                                dgMombjpcglcz.getMOMCREATEEDIT_CREATEDBY(), dgMombjpcglcz.getMOMCREATEEDIT_CREATEDON(),
////                                dgMombjpcglcz.getMOMDATASTATE(), dgMombjpcglcz.getMOMPROSCHEDULPER(), dgMombjpcglcz.getMOMPROSCHEDULTIME(),
////                                dgMombjpcglcz.getMOMPROSCHEDULSTATUE());
////                        if (update111 == 0) {
////                            throwException("保存转库时SQL失败!!!", -1);
////                        }
////
////                        conn.commit();
////
////                        RequestBody body = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), JSONUtils.map2Json(stringObjectLinkedHashMap));
////                        syslog.info(">>>>>>>>>>>>>>>>>>>>>>请求参数:" + JSONUtils.map2Json(stringObjectLinkedHashMap));
////                        OkHttpClient client = new OkHttpClient.Builder()
////                                .callTimeout(1000 * 60 * 5, TimeUnit.MILLISECONDS)
////                                .connectTimeout(1000 * 60 * 5, TimeUnit.MILLISECONDS)
////                                .readTimeout(1000 * 60 * 5, TimeUnit.MILLISECONDS)
////                                .writeTimeout(1000 * 60 * 5, TimeUnit.MILLISECONDS)
////                                .build();
////
////
////                        Request request = new Request.Builder()
////                                .url(ConstantAllocation.ESB + "/com.dec.mfg.mdc.103.PostTranshippedOrder")
////                                .method("POST", body)
////                                .addHeader("Content-Type", "application/json")
////                                .addHeader("ClientId", "com.dec.mfg.mom")
////                                .addHeader("OperationCode", "com.dec.mfg.mdc.103.PostTranshippedOrder")
////                                .build();
////                        try {
////                            Response response = client.newCall(request).execute();
////                            String returnDate = response.body().string();
////                            syslog.info(">>>>>>>>>>>>>>>>>>>>>>返回结果:" + returnDate);
////                            if (response.code() == 200) {
////                                if (!returnDate.contains("100")) {
////                                    return AjaxResult.error("转库接口异常:" + returnDate);
////                                }
////                            } else {
////                                return AjaxResult.error("转库接口异常:");
////                            }
////                        } catch (IOException e) {
////                            return AjaxResult.error("转库接口异常:" + e.getMessage());
////                        }
////                    }
////                }
////
////            }
//
//            return AjaxResult.success("操作成功！");
//        } catch (BaseRuntimeException e) {
//            e.printStackTrace();
//            //异常时数据回滚
//            JDBCUtils.dataRollback(conn);
//            return AjaxResult.error(e.getAlterErrMessage());
//        } catch (Exception e) {
//            e.printStackTrace();
//            //异常时数据回滚
//            JDBCUtils.dataRollback(conn);
//            return AjaxResult.error(e.getLocalizedMessage());
//        } finally {
//            JDBCUtils.closeResource(conn, null, null);
//        }
//    }


    private Integer findKc(LinkedHashMap<String, Object> stringObjectLinkedHashMap,
                           String api_id, String warehouseid) {

        Integer kc_number = 0;
        LinkedHashMap<String, Object> map = new LinkedHashMap<>();
        LinkedHashMap<String, Object> zmap = new LinkedHashMap<>();
        map.put("api_id", api_id);
        zmap.put("WarehouseID", warehouseid);
        zmap.put("part_no", stringObjectLinkedHashMap.get("jobnumber"));
        zmap.put("part_drawing_no", stringObjectLinkedHashMap.get("partsdrawingnumber"));
        zmap.put("component_no", null);
        zmap.put("material_quality", stringObjectLinkedHashMap.get("material_quality"));
        zmap.put("outside_diameter", stringObjectLinkedHashMap.get("outside_diameter"));
        zmap.put("wall_thickness", stringObjectLinkedHashMap.get("wall_thickness"));
        zmap.put("material_length", stringObjectLinkedHashMap.get("material_length"));
        if (stringObjectLinkedHashMap.get("splicestyle") == null || stringObjectLinkedHashMap.get("splicestyle").equals("")) {
            zmap.put("splicing", "1");
        } else {
            zmap.put("splicing", stringObjectLinkedHashMap.get("splicestyle"));
        }
        map.put("parameter", zmap);
        RequestBody body = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), JSONUtils.map2Json(map));
        syslog.info(">>>>>>>>>>>>>>>>>>>>>>查询库存，请求参数:" + JSONUtils.map2Json(map));
        OkHttpClient client = new OkHttpClient.Builder()
                .callTimeout(1000 * 60 * 5, TimeUnit.MILLISECONDS)
                .connectTimeout(1000 * 60 * 5, TimeUnit.MILLISECONDS)
                .readTimeout(1000 * 60 * 5, TimeUnit.MILLISECONDS)
                .writeTimeout(1000 * 60 * 5, TimeUnit.MILLISECONDS)
                .build();
        Request request = new Request.Builder()
                .url(ConstantAllocation.ESB + "/com.dec.mfg.mdc.103.bwPublicQueryAPI")
                .method("POST", body)
                .addHeader("Content-Type", "application/json")
                .addHeader("ClientId", "com.dec.mfg.mom")
                .addHeader("OperationCode", "com.dec.mfg.mdc.103.bwPublicQueryAPI")
                .build();
        try {
            Response response = client.newCall(request).execute();
            String returnDate = response.body().string();
            syslog.info(">>>>>>>>>>>>>>>>>>>>>>返回结果:" + returnDate);
            if (response.code() == 200) {
                if (returnDate.contains("100")) {
                    //解析库存
                    Map map111 = JSONUtils.readJson2Object(returnDate, Map.class);
                    List<Map<String, Object>> llll = (List<Map<String, Object>>) map111.get("data");
                    for (Map<String, Object> stringObjectMap : llll) {
                        Integer material_number = (Integer) stringObjectMap.get("Material_Number");
                        kc_number += material_number;
                    }
                }
            }
        } catch (Exception e) {
            return kc_number;
        }
        return kc_number;
    }

    private String NullValues(Object valuess) {
        if (valuess != null && !valuess.toString().equals("")) {
            return valuess.toString();
        } else {
            return "空";
        }
    }

    private BigDecimal NullValuesP(BigDecimal valuess) {
        if (valuess != null) {
            return valuess;
        } else {
            return new BigDecimal("0");
        }
    }


    /**
     * 以部件订单维度，统计AB跨已下发的管屏数
     * 集控下发
     */
    public AjaxResult xfAutomaticWeldTaskList(DgMomScgl dgmomscgl, Integer limitlength, Integer startpage) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            Integer totality = 0;

            Map<String, List<DgMomComponentBatchOrder>> cdpMap = new HashMap<>();
            String momby17 = "AB";
            StringBuilder findpartplanlistsql = AutomaticWeldingSql.findPartPlanListSql111(dgmomscgl, momby17);
            List<DgMomScgl> forList = JDBCUtils.getForList(conn, DgMomScgl.class,
                    StringUtils.getPageSqlByOracle(findpartplanlistsql.toString(), limitlength, startpage).toString());
            if (forList != null && forList.size() > 0) {
                //获取部件订单id
                String partorderplanids = forList.stream().map(DgMomScgl::getID).collect(Collectors.joining(","));
                StringBuilder findGpOrderListSql_222 = AutomaticWeldingSql.findGpOrderListSqlYHAll_111(partorderplanids);

                //查询次大屏数;
                StringBuilder findGpOrderListSql_CDP = AutomaticWeldingSql.findGpOrderListSql_CDP(partorderplanids);
                List<DgMomComponentBatchOrder> zdhListall_cdp = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, findGpOrderListSql_CDP.toString());


                //根据部件订单的id，查询管屏的零件订单
                List<DgMomComponentBatchOrder> zdhListall_111 = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, findGpOrderListSql_222.toString());
                if (zdhListall_111 != null && zdhListall_111.size() > 0) {
                    //根据零件订单的id，查询管屏的分批零件订单
                    String orderids = zdhListall_111.stream().map(DgMomComponentBatchOrder::getID).collect(Collectors.joining(","));
                    StringBuilder findGpOrderListSql = AutomaticWeldingSql.findGpOrderListSqlYHAll(orderids);
                    List<DgMomComponentBatchOrder> zdhListall = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, findGpOrderListSql.toString());
                    if (zdhListall != null && zdhListall.size() > 0) {
                        Map<String, List<DgMomComponentBatchOrder>> collect = zdhListall.stream().collect(Collectors.groupingBy(DgMomComponentBatchOrder::getPARTORDERPLANID));
                        if (zdhListall_cdp != null && zdhListall_cdp.size() > 0) {
                            cdpMap = zdhListall_cdp.stream().collect(Collectors.groupingBy(DgMomComponentBatchOrder::getPARTORDERPLANID));
                        }
                        for (DgMomScgl dgMomScgl : forList) {
                            List<DgMomComponentBatchOrder> zdhList = collect.get(dgMomScgl.getID());
                            if (zdhList != null && zdhList.size() > 0) {
                                dgMomScgl.setZPSNUMBER(new BigDecimal(zdhList.size()));
                                Integer yxfnumber = 0;
                                for (DgMomComponentBatchOrder dgMomComponentBatchOrder : zdhList) {
                                    String momby10 = dgMomComponentBatchOrder.getMOMBY10();
                                    if (momby10 != null && momby10.equals("AB")) {
                                        yxfnumber++;
                                    }
                                }
                                dgMomScgl.setYXFNUMBER(new BigDecimal(yxfnumber));
                                List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList = cdpMap.get(dgMomScgl.getID());
                                if (dgMomComponentBatchOrderList != null && dgMomComponentBatchOrderList.size() > 0) {
                                    dgMomScgl.setCDPSL(dgMomComponentBatchOrderList.get(0).getCDPSL());
                                } else {
                                    dgMomScgl.setCDPSL(new BigDecimal("0"));
                                }
                            }
                        }
                    }
                }
                List<DgMomScgl> forList1 = JDBCUtils.getForList(conn, DgMomScgl.class, findpartplanlistsql.toString());
                totality = forList1.size();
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
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    public AjaxResult xfAutomaticWeldTaskCdpList(DgMomScgl dgmomscgl) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<DgMomComponentBatchOrder> forList = new ArrayList<>();
            //查询管屏下的次大屏(AB)
            StringBuilder cdpSql = AutomaticWeldingSql.findCdpOrderLisByPartIDtSql(dgmomscgl);
            forList = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, cdpSql.toString());
            if (forList != null && forList.size() > 0) {
                for (DgMomComponentBatchOrder dgMomComponentBatchOrder : forList) {
                    //从自动焊落料单表中获取 节距 扁钢宽度 斜率
                    //查询落料单自动焊表（工号，部件号，零件号，长度，拼屏形式）
                    StringBuilder lldSql = AutomaticWeldingSql.findZdhLldSql222(dgMomComponentBatchOrder);
                    DgMomgllxlldzdh lldInfo = JDBCUtils.getInstance(conn, DgMomgllxlldzdh.class, lldSql.toString());
                    if (lldInfo != null && lldInfo.getID() != null) {
                        //节距
                        BigDecimal momsectiondistance = NullValuesP(lldInfo.getMOMSECTIONDISTANCE());
                        //扁钢宽度
                        BigDecimal momflatsteelwidth = NullValuesP(lldInfo.getMOMFLATSTEELWIDTH());
                        //斜率
                        BigDecimal momslope = NullValuesP(lldInfo.getMOMSLOPE());

                        dgMomComponentBatchOrder.setMOMSECTIONDISTANCE(momsectiondistance);
                        dgMomComponentBatchOrder.setMOMFLATSTEELWIDTH(momflatsteelwidth);
                        dgMomComponentBatchOrder.setMOMSLOPE(momslope);


                    }
                }
            }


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
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }


    public AjaxResult xfAutomaticWeldTaskCdpList_ZDH(DgMomScgl dgmomscgl) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<DgMomComponentBatchOrder> forList = new ArrayList<>();
            //查询管屏下的次大屏(AB)
            StringBuilder cdpSql = AutomaticWeldingSql.findCdpOrderLisByPartIDtSql_ZDH(dgmomscgl);
            forList = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, cdpSql.toString());
            if (forList != null && forList.size() > 0) {
                for (DgMomComponentBatchOrder dgMomComponentBatchOrder : forList) {
                    //从自动焊落料单表中获取 节距 扁钢宽度 斜率
                    //查询落料单自动焊表（工号，部件号，零件号，长度，拼屏形式）
                    StringBuilder lldSql = AutomaticWeldingSql.findZdhLldSql222(dgMomComponentBatchOrder);
                    DgMomgllxlldzdh lldInfo = JDBCUtils.getInstance(conn, DgMomgllxlldzdh.class, lldSql.toString());
                    if (lldInfo != null && lldInfo.getID() != null) {
                        //节距
                        BigDecimal momsectiondistance = NullValuesP(lldInfo.getMOMSECTIONDISTANCE());
                        //扁钢宽度
                        BigDecimal momflatsteelwidth = NullValuesP(lldInfo.getMOMFLATSTEELWIDTH());
                        //斜率
                        BigDecimal momslope = NullValuesP(lldInfo.getMOMSLOPE());

                        dgMomComponentBatchOrder.setMOMSECTIONDISTANCE(momsectiondistance);
                        dgMomComponentBatchOrder.setMOMFLATSTEELWIDTH(momflatsteelwidth);
                        dgMomComponentBatchOrder.setMOMSLOPE(momslope);
                    }
                }
            }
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
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }


    public AjaxResult xfAutomaticWeldTaskXpList(DgMomScgl dgmomscgl) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<DgMomComponentBatchOrder> forList = new ArrayList<>();
            List<DgMomComponentBatchOrder> xpForList = new ArrayList<>();
            //查询管屏下的次大屏(AB)
            StringBuilder xpSql = AutomaticWeldingSql.findXpOrderLisByCdpIDSql(dgmomscgl);
            forList = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, xpSql.toString());
            if (forList != null && forList.size() > 0) {
                //按照长度进行分组，汇总需求数量及接长信息并查询库存量；
                Map<BigDecimal, List<DgMomComponentBatchOrder>> collect = forList.stream().collect(Collectors.groupingBy(DgMomComponentBatchOrder::getLENGTHNUM));
                for (BigDecimal bigDecimal : collect.keySet()) {
                    Integer sumGZ = 0;
                    List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList = collect.get(bigDecimal);
                    for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList) {
                        BigDecimal qty1 = dgMomComponentBatchOrder.getTUBENUM();
                        BigDecimal qty2 = dgMomComponentBatchOrder.getQTY();
                        Double qty = MathUtil.multiply_2(qty1, qty2, 2);
                        if (qty != null) {
                            sumGZ += qty.intValue();
                        }
                    }
                    DgMomComponentBatchOrder dgmomcomponentbatchorder = new DgMomComponentBatchOrder();
                    dgmomcomponentbatchorder.setLENGTHNUM(bigDecimal);
                    dgmomcomponentbatchorder.setMATERIAL(dgMomComponentBatchOrderList.get(0).getMATERIAL());
                    dgmomcomponentbatchorder.setSPECIFICATION(dgMomComponentBatchOrderList.get(0).getSPECIFICATION());
                    dgmomcomponentbatchorder.setQTY(new BigDecimal(sumGZ));
                    //根据工号，部件号，零件号，长度，查询接长形式;
                    DgMomFgmzdhewb dgMomFgmzdhewb = new DgMomFgmzdhewb();
                    dgMomFgmzdhewb.setJOBNUMBER(dgMomComponentBatchOrderList.get(0).getMOMJOBNUMBER());
                    dgMomFgmzdhewb.setPARTSDRAWINGNUMBER(dgMomComponentBatchOrderList.get(0).getMOMPARTSDRAWINGNUMBER());
                    dgMomFgmzdhewb.setCOMPONENTDRAWINGNUMBER(dgMomComponentBatchOrderList.get(0).getDRAWING());
                    dgMomFgmzdhewb.setTUBELENGTH(dgMomComponentBatchOrderList.get(0).getLENGTHNUM());
                    //查询落料单自动焊表（工号，部件号，零件号，长度）
                    StringBuilder lldSql = AutomaticWeldingSql.findZdhLldSql(dgMomFgmzdhewb);
                    DgMomgllxlldzdh lldInfo = JDBCUtils.getInstance(conn, DgMomgllxlldzdh.class, lldSql.toString());
                    //查询拼法（工号，部件号，零件号，长度）
                    StringBuilder pfbInfoSql = AutomaticWeldingSql.findPfbInfo(dgMomFgmzdhewb);
                    DgMomgllxwlglljpfbmx fbb = JDBCUtils.getInstance(conn, DgMomgllxwlglljpfbmx.class, pfbInfoSql.toString());
                    if (fbb != null && fbb.getID() != null) {
                        //查询拼法明细；
                        StringBuilder pfbMxInfoSql = AutomaticWeldingSql.findPfMxbInfo(fbb);
                        List<DgMomgllxwlglljpfbmx> fbbMxList555 = JDBCUtils.getForList(conn, DgMomgllxwlglljpfbmx.class, pfbMxInfoSql.toString());
                        if (fbbMxList555 != null && fbbMxList555.size() > 0) {
                            StringBuilder jcxx = new StringBuilder("");
                            for (DgMomgllxwlglljpfbmx momgllxwlglljpfbmx : fbbMxList555) {
                                jcxx.append(momgllxwlglljpfbmx.getMOMLENGTH().intValue() + "+");
                            }
                            StringBuilder pfbMxInfoSql666 = AutomaticWeldingSql.findPfMxbJzdInfo(fbb);
                            List<DgMomgllxwlglljpfbmx> fbbMxList666 = JDBCUtils.getForList(conn, DgMomgllxwlglljpfbmx.class, pfbMxInfoSql666.toString());
                            if (fbbMxList666 == null || fbbMxList666.size() == 0) {
                                dgmomcomponentbatchorder.setJCXS(jcxx.substring(0, jcxx.length() - 1));
                            } else {
                                if (fbbMxList666.get(0).getMOMORIENTATION().contains("左")) {
                                    dgmomcomponentbatchorder.setJCXS("左" + jcxx.substring(0, jcxx.length() - 1));
                                }
                                if (fbbMxList666.get(0).getMOMORIENTATION().contains("右")) {
                                    dgmomcomponentbatchorder.setJCXS(jcxx.substring(0, jcxx.length() - 1) + "右");
                                }
                            }

                        }
                    }
                    xpForList.add(dgmomcomponentbatchorder);
                }
            }
            conn.commit();
            return AjaxResult.success("查询成功！", xpForList);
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


    public AjaxResult xfAutomaticWeldTaskXpListNotCdp(DgMomScgl dgmomscgl) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<DgMomComponentBatchOrder> forList = new ArrayList<>();
            //List<DgMomComponentBatchOrder> xpForList = new ArrayList<>();
            //查询管屏下的小屏(AB)
            StringBuilder xpSql = AutomaticWeldingSql.findXpOrderLisByXpIDSql(dgmomscgl);
            forList = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, xpSql.toString());
            if (forList != null && forList.size() > 0) {

                for (DgMomComponentBatchOrder dgMomComponentBatchOrder : forList) {
                    //从自动焊落料单表中获取 节距 扁钢宽度 斜率
                    //查询落料单自动焊表（工号，部件号，零件号，长度，拼屏形式）
                    StringBuilder lldSql = AutomaticWeldingSql.findZdhLldSql222(dgMomComponentBatchOrder);
                    DgMomgllxlldzdh lldInfo = JDBCUtils.getInstance(conn, DgMomgllxlldzdh.class, lldSql.toString());
                    if (lldInfo != null && lldInfo.getID() != null) {
                        //节距
                        BigDecimal momsectiondistance = NullValuesP(lldInfo.getMOMSECTIONDISTANCE());
                        //扁钢宽度
                        BigDecimal momflatsteelwidth = NullValuesP(lldInfo.getMOMFLATSTEELWIDTH());
                        //斜率
                        BigDecimal momslope = NullValuesP(lldInfo.getMOMSLOPE());

                        dgMomComponentBatchOrder.setMOMSECTIONDISTANCE(momsectiondistance);
                        dgMomComponentBatchOrder.setMOMFLATSTEELWIDTH(momflatsteelwidth);
                        dgMomComponentBatchOrder.setMOMSLOPE(momslope);
                    }
                }


                //按照长度进行分组，汇总需求数量及接长信息并查询库存量；
//                Map<BigDecimal, List<DgMomComponentBatchOrder>> collect = forList.stream().collect(Collectors.groupingBy(DgMomComponentBatchOrder::getLENGTHNUM));
//                for (BigDecimal bigDecimal : collect.keySet()) {
//                    Integer sumGZ = 0;
//                    List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList = collect.get(bigDecimal);
//                    for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList) {
//                        BigDecimal qty1 = dgMomComponentBatchOrder.getTUBENUM();
//                        BigDecimal qty2 = dgMomComponentBatchOrder.getQTY();
//                        Double qty = MathUtil.multiply_2(qty1, qty2, 2);
//                        if(qty!=null){
//                            sumGZ += qty.intValue();
//                        }
//                    }
//                    DgMomComponentBatchOrder dgmomcomponentbatchorder = new DgMomComponentBatchOrder();
//                    dgmomcomponentbatchorder.setLENGTHNUM(bigDecimal);
//                    dgmomcomponentbatchorder.setMATERIAL(dgMomComponentBatchOrderList.get(0).getMATERIAL());
//                    dgmomcomponentbatchorder.setSPECIFICATION(dgMomComponentBatchOrderList.get(0).getSPECIFICATION());
//                    dgmomcomponentbatchorder.setQTY(new BigDecimal(sumGZ));
//                    //根据工号，部件号，零件号，长度，查询接长形式;
//                    DgMomFgmzdhewb dgMomFgmzdhewb = new DgMomFgmzdhewb();
//                    dgMomFgmzdhewb.setJOBNUMBER(dgMomComponentBatchOrderList.get(0).getMOMJOBNUMBER());
//                    dgMomFgmzdhewb.setPARTSDRAWINGNUMBER(dgMomComponentBatchOrderList.get(0).getMOMPARTSDRAWINGNUMBER());
//                    dgMomFgmzdhewb.setCOMPONENTDRAWINGNUMBER(dgMomComponentBatchOrderList.get(0).getDRAWING());
//                    dgMomFgmzdhewb.setTUBELENGTH(dgMomComponentBatchOrderList.get(0).getLENGTHNUM());
//                    //查询落料单自动焊表（工号，部件号，零件号，长度）
//                    StringBuilder lldSql = AutomaticWeldingSql.findZdhLldSql(dgMomFgmzdhewb);
//                    DgMomgllxlldzdh lldInfo = JDBCUtils.getInstance(conn, DgMomgllxlldzdh.class, lldSql.toString());
//                    //查询拼法（工号，部件号，零件号，长度）
//                    StringBuilder pfbInfoSql = AutomaticWeldingSql.findPfbInfo(dgMomFgmzdhewb);
//                    DgMomgllxwlglljpfbmx fbb = JDBCUtils.getInstance(conn, DgMomgllxwlglljpfbmx.class, pfbInfoSql.toString());
//                    if(fbb != null && fbb.getID() != null) {
//                        //查询拼法明细；
//                        StringBuilder pfbMxInfoSql = AutomaticWeldingSql.findPfMxbInfo(fbb);
//                        List<DgMomgllxwlglljpfbmx> fbbMxList555 = JDBCUtils.getForList(conn, DgMomgllxwlglljpfbmx.class, pfbMxInfoSql.toString());
//                        if (fbbMxList555 != null && fbbMxList555.size() > 0) {
//                            StringBuilder jcxx = new StringBuilder("");
//                            for (DgMomgllxwlglljpfbmx momgllxwlglljpfbmx : fbbMxList555) {
//                                jcxx.append(momgllxwlglljpfbmx.getMOMLENGTH().doubleValue()+"+");
//                            }
//                            if(lldInfo != null && lldInfo.getMOMDATUMTERMINAL() != null && !lldInfo.getMOMDATUMTERMINAL().equals("")){
//                                if(lldInfo.getMOMDATUMTERMINAL().contains("左")){
//                                    dgmomcomponentbatchorder.setJCXS("左"+jcxx.substring(0,jcxx.length()-1));
//                                }
//                                if(lldInfo.getMOMDATUMTERMINAL().contains("右")){
//                                    dgmomcomponentbatchorder.setJCXS(jcxx.substring(0,jcxx.length()-1)+"右");
//                                }
//                            }else{
//                                dgmomcomponentbatchorder.setJCXS(jcxx.substring(0,jcxx.length()-1));
//                            }
//                        }
//                    }
//                    xpForList.add(dgmomcomponentbatchorder);
//                }
            }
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
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }


    public AjaxResult xfAutomaticWeldTaskXpListNotCdp_ZDH(DgMomScgl dgmomscgl) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<DgMomComponentBatchOrder> forList = new ArrayList<>();
            //查询管屏下的小屏(AB)
            StringBuilder xpSql = AutomaticWeldingSql.findXpOrderLisByXpIDSql_ZDH(dgmomscgl);
            forList = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, xpSql.toString());
            if (forList != null && forList.size() > 0) {
                for (DgMomComponentBatchOrder dgMomComponentBatchOrder : forList) {
                    //从自动焊落料单表中获取 节距 扁钢宽度 斜率
                    //查询落料单自动焊表（工号，部件号，零件号，长度，拼屏形式）
                    StringBuilder lldSql = AutomaticWeldingSql.findZdhLldSql222(dgMomComponentBatchOrder);
                    DgMomgllxlldzdh lldInfo = JDBCUtils.getInstance(conn, DgMomgllxlldzdh.class, lldSql.toString());
                    if (lldInfo != null && lldInfo.getID() != null) {
                        //节距
                        BigDecimal momsectiondistance = NullValuesP(lldInfo.getMOMSECTIONDISTANCE());
                        //扁钢宽度
                        BigDecimal momflatsteelwidth = NullValuesP(lldInfo.getMOMFLATSTEELWIDTH());
                        //斜率
                        BigDecimal momslope = NullValuesP(lldInfo.getMOMSLOPE());

                        dgMomComponentBatchOrder.setMOMSECTIONDISTANCE(momsectiondistance);
                        dgMomComponentBatchOrder.setMOMFLATSTEELWIDTH(momflatsteelwidth);
                        dgMomComponentBatchOrder.setMOMSLOPE(momslope);
                    }
                }
            }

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
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }


    public AjaxResult xfAutomaticWeldTaskXp(DgMomComponentBatchOrder dgMomComponentBatchOrder, Integer cztype) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<LinkedHashMap<String, Object>> requestParamList = new ArrayList<>();
            List<LinkedHashMap<String, Object>> xxpList_temp = new ArrayList<>();
            DgMomFgmzdhewb dgMomFgmzdhewb111 = new DgMomFgmzdhewb();
            Boolean iszk = true;
            //查询AB跨的小屏数据;
            StringBuilder findGpAutomaticWeldTaskSql = AutomaticWeldingSql.findXPAutomaticWeldTask(dgMomComponentBatchOrder);
            List<DgMomFgmzdhewb> cdpList = JDBCUtils.getForList(conn, DgMomFgmzdhewb.class, findGpAutomaticWeldTaskSql.toString());
            if (cdpList != null && cdpList.size() > 0) {
                dgMomFgmzdhewb111 = cdpList.get(0);
                String id = dgMomFgmzdhewb111.getID();
                //查询接口表；
                StringBuilder jkInfoSql = AutomaticWeldingSql.findJkInfo(id);
                DgMombjpcglcz dgMombjpcglcz_temp = JDBCUtils.getInstance(conn, DgMombjpcglcz.class, jkInfoSql.toString());
                if (dgMombjpcglcz_temp == null || dgMombjpcglcz_temp.getID() == null) {
                    iszk = true;
                } else {
                    iszk = false;
                }
                for (DgMomFgmzdhewb dgMomFgmzdhewb : cdpList) {
                    LinkedHashMap<String, Object> cdpMap = new LinkedHashMap<>();
                    //自动焊ID
                    String zdhId = dgMomFgmzdhewb.getID();
                    //解绑操作；
                    //查询自动焊绑定的拼法数据；
                    StringBuilder pfbXxSql = AutomaticWeldingSql.findZdhBdPf(zdhId);
                    List<DgMomgllxwlglljpfbmx> bdOfPfbList = JDBCUtils.getForList(conn, DgMomgllxwlglljpfbmx.class, pfbXxSql.toString());
                    if (bdOfPfbList == null || bdOfPfbList.size() == 0) {
                        //之前没有绑定过；
                        //iscf = true;
                    } else {
                        //解绑操作；
                        for (DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx : bdOfPfbList) {
                            List ids = new ArrayList();
                            String momby2 = dgMomgllxwlglljpfbmx.getMOMBY2();
                            String[] split = momby2.split(",");
                            for (String s : split) {
                                if (!s.equals(zdhId)) {
                                    ids.add(s);
                                }
                            }
                            if (ids == null || ids.size() == 0) {
                                StringBuilder updatePfbSql = AutomaticWeldingSql.updatePfbSql2(dgMomgllxwlglljpfbmx.getID());
                                int update = JDBCUtils.update(conn, updatePfbSql.toString());
                                if (update == 0) {
                                    throwException("更新拼法解绑操作失败!!!", -1);
                                }
                            } else {
                                StringBuilder updatePfbSql = AutomaticWeldingSql.updatePfbSql(ids, ids.size() + "", dgMomgllxwlglljpfbmx.getID());
                                int update = JDBCUtils.update(conn, updatePfbSql.toString());
                                if (update == 0) {
                                    throwException("更新拼法解绑操作失败!!!", -1);
                                }
                            }
                        }
                    }


                    String gz_length = null;
                    if (StringUtils.isNotEmpty(dgMomFgmzdhewb.getMERGELENGTH())) {
                        gz_length = dgMomFgmzdhewb.getMERGELENGTH();
                    } else {
                        gz_length = dgMomFgmzdhewb.getTUBELENGTH().toString();
                    }


                    //查询落料单自动焊表（工号，部件号，零件号，长度）
                    StringBuilder lldSql = AutomaticWeldingSql.findZdhLldSql(dgMomFgmzdhewb);
                    DgMomgllxlldzdh lldInfo = JDBCUtils.getInstance(conn, DgMomgllxlldzdh.class, lldSql.toString());
                    if (lldInfo == null || lldInfo.getID() == null) {
                        throwException("查询不到落料单自动焊信息！！！", -1);
                    }

                    //查询拼法（工号，部件号，零件号，长度）
                    StringBuilder pfbInfoSql = AutomaticWeldingSql.findPfbInfo(dgMomFgmzdhewb);
                    DgMomgllxwlglljpfbmx fbb = JDBCUtils.getInstance(conn, DgMomgllxwlglljpfbmx.class, pfbInfoSql.toString());

                    //查询拼法（工号，部件号，零件号，长度）
                    StringBuilder pfbInfoSql222 = AutomaticWeldingSql.findPfbInfoList(dgMomFgmzdhewb);
                    List<DgMomgllxwlglljpfbmx> fbblist = JDBCUtils.getForList(conn, DgMomgllxwlglljpfbmx.class, pfbInfoSql222.toString());

                    Double bgMaxVal = 0.0;
                    //节距
                    BigDecimal momsectiondistance = lldInfo.getMOMSECTIONDISTANCE();
                    //扁钢宽度
                    BigDecimal momflatsteelwidth = lldInfo.getMOMFLATSTEELWIDTH();

                    //查询次大屏下的扁钢
                    StringBuilder findNextBGSql = AutomaticWeldingSql.findNextBGSql(dgMomFgmzdhewb.getCOMPONENTGID());
                    List<DgMomgllxwlglljpfbmx> bgList = JDBCUtils.getForList(conn, DgMomgllxwlglljpfbmx.class, findNextBGSql.toString());
                    if (bgList == null || bgList.size() == 0) {
                        throwException("找不到扁钢信息！！！", -1);
                    }

                    if (momsectiondistance == null || momflatsteelwidth == null) {

                        List<Double> bgkdlist = new ArrayList<>();
                        for (DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx : bgList) {
                            if (dgMomgllxwlglljpfbmx.getSSBJGUID().contains("MX-")) {
                                //一体化部件
                                String momspecification = dgMomgllxwlglljpfbmx.getMOMSPECIFICATION();
                                String bgkd = momspecification.split(";")[0].split("×")[1];
                                try {
                                    Double i = Double.parseDouble(bgkd);
                                    bgkdlist.add(i);
                                } catch (NumberFormatException e) {
                                    throwException("扁钢外径解析异常:" + dgMomgllxwlglljpfbmx.getCOMPNAME(), -1);
                                }
                            } else {
                                //CAPP部件
                                String compcode = dgMomgllxwlglljpfbmx.getCOMPCODE();
                                String compname = dgMomgllxwlglljpfbmx.getCOMPNAME();
                                compname = compname.replace(compcode, "");
                                compname = compname.replace("[]", "");
                                String bgkd = compname.split(";")[0].split("×")[1];
                                try {
                                    Double i = Double.parseDouble(bgkd);
                                    bgkdlist.add(i);
                                } catch (NumberFormatException e) {
                                    throwException("扁钢外径解析异常:" + dgMomgllxwlglljpfbmx.getCOMPNAME(), -1);
                                }
                            }
                        }


                        Optional<Double> max = bgkdlist.stream().max(Comparator.naturalOrder());
                        bgMaxVal = max.get();

                    } else {
                        bgMaxVal = momflatsteelwidth.doubleValue();
                    }


                    Double bghd = 0.0;
                    for (DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx : bgList) {
                        if (dgMomgllxwlglljpfbmx.getSSBJGUID().contains("MX-")) {
                            //一体化部件
                            String momspecification = dgMomgllxwlglljpfbmx.getMOMSPECIFICATION();
                            int v = (int) Double.parseDouble(bgMaxVal.toString());
                            if (momspecification.split(";")[0].contains(v + "")) {
                                bghd = Double.parseDouble(momspecification.split(";")[0].split("×")[0]);
                                continue;
                            }
                        } else {
                            String compcode = dgMomgllxwlglljpfbmx.getCOMPCODE();
                            String compname = dgMomgllxwlglljpfbmx.getCOMPNAME();
                            compname = compname.replace(compcode, "");
                            compname = compname.replace("[]", "");
                            int v = (int) Double.parseDouble(bgMaxVal.toString());
                            if (compname.split(";")[0].contains(v + "")) {
                                bghd = Double.parseDouble(compname.split(";")[0].split("×")[0].replace("扁钢", ""));
                                continue;
                            }
                        }
                    }


                    //设备ID(目前没有)
                    cdpMap.put("MachineId", null);
                    //计划ID（唯一标识）(班计划表次大屏主键ID) 自动焊任务ID
                    cdpMap.put("plan_id", dgMomFgmzdhewb.getID());
                    //任务ID号(班计划表次大屏主键ID) 自动焊任务ID
                    cdpMap.put("plan_task_id", dgMomFgmzdhewb.getID());
                    //工号
                    cdpMap.put("part_no", dgMomFgmzdhewb.getJOBNUMBER());
                    //部件图号
                    cdpMap.put("part_drawing_no", dgMomFgmzdhewb.getPARTSDRAWINGNUMBER());
                    //零件图号
                    cdpMap.put("component_no", dgMomFgmzdhewb.getCOMPONENTDRAWINGNUMBER());
                    //产线ID
                    cdpMap.put("line_id", "f1e0b7df-c8b6-441c-88b0-1ee4a06dfd9b");
                    //产线名称
                    cdpMap.put("line_name", "MPM自动生产线");
                    //管屏ID(次大屏零件订单id)
                    cdpMap.put("TubeScreenId", dgMomFgmzdhewb.getCOMPONENTORDERID());
                    //定向(自动焊落料单表：MOMDATUMTERMINAL)
                    //cdpMap.put("WeldingLR", lldInfo.getMOMDATUMTERMINAL());

//                if(lldInfo.getMOMDATUMTERMINAL() != null && !lldInfo.getMOMDATUMTERMINAL().equals("")){
//                    if(lldInfo.getMOMDATUMTERMINAL().contains("左")){
//                        cdpMap.put("WeldingLR","L");
//                    }
//                    if(lldInfo.getMOMDATUMTERMINAL().contains("右")){
//                        cdpMap.put("WeldingLR","R");
//                    }
//                }

                    //原材料材质（自动焊落料单表）
                    cdpMap.put("material_quality", lldInfo.getMOMMATERIAL());
                    //原材料外径mm（自动焊落料单表） φ38.1×8
                    cdpMap.put("outside_diameter", Double.parseDouble(lldInfo.getMOMSPECIFICATION().replace("φ", "").split("×")[0]));
                    //原材料壁厚mm（自动焊落料单表）
                    cdpMap.put("wall_thickness", Double.parseDouble(lldInfo.getMOMSPECIFICATION().replace("φ", "").split("×")[1]));
                    //原材料长度mm（零件订单：管子长度字段）
                    cdpMap.put("material_length", Double.parseDouble(gz_length));


                    //原材料数量零件订单：管子根数字段）
                    //cdpMap.put("material_number", dgMomFgmzdhewb.getTUBENUM().doubleValue());
                    BigDecimal tubenum3 = dgMomFgmzdhewb.getTUBENUM();
                    //单根管控
                    BigDecimal qty = new BigDecimal("1");
                    cdpMap.put("material_number", MathUtil.multiply_2(tubenum3, qty, 2).intValue());

                    //成屏的形式(5+5+5+4)（零件订单表：MOMBY10）
                    cdpMap.put("TubeScreenStyle", dgMomFgmzdhewb.getMOMBY10());
                    //成屏的长（零件订单：管子长度字段）
                    cdpMap.put("TubeScreenLong", Double.parseDouble(gz_length));
                    //成屏的宽（次大屏的管子根数*外径+次大屏管子根数-1*最大扁钢宽度）
                    int tubenum1 = dgMomFgmzdhewb.getTUBENUM().intValue();
                    BigDecimal wj = new BigDecimal(lldInfo.getMOMSPECIFICATION().replace("φ", "").split("×")[0]);
                    int tubenum2 = dgMomFgmzdhewb.getTUBENUM().intValue() - 1;
                    //运算；
                    Double aDouble1 = MathUtil.multiply_2(tubenum1, wj, 2);
                    Double aDouble2 = MathUtil.multiply_2(tubenum2, bgMaxVal, 2);
                    Double aDouble = MathUtil.addPlus(aDouble1, aDouble2, 2);
                    cdpMap.put("TubeScreenWidth", aDouble);
                    //斜率
                    cdpMap.put("Slope", lldInfo.getMOMSLOPE());
                    //钢管焊接左边距(MOMWELDINGPOSITION1)
                    cdpMap.put("TubeLeftMargin", lldInfo.getMOMFLATSTEELPOSITION1());
                    //钢管焊接右边距(MOMWELDINGPOSITION2)
                    cdpMap.put("TubeRightMargin", lldInfo.getMOMFLATSTEELPOSITION2());
                    //扁钢焊接左边距(MOMWELDINGPOSITION1)
                    cdpMap.put("FlatSteelLeftMargin", lldInfo.getMOMFLATSTEELPOSITION1());
                    //扁钢焊接右边距(MOMWELDINGPOSITION2)
                    cdpMap.put("FlatSteelRightMargin", lldInfo.getMOMFLATSTEELPOSITION2());
                    //跑屏所需要的接长管数量（部件计划id+零件图号+长度去零件拼法表查询）
                    if (fbb == null) {
                        cdpMap.put("SplicedTubeNum", new BigDecimal("0"));
                    } else {
                        cdpMap.put("SplicedTubeNum", fbb.getMOMROOTNUMBER());
                    }

                    //给定焊接电压
                    cdpMap.put("WeldingV", null);
                    //给定焊接电流
                    cdpMap.put("WeldingC", null);
                    //焊材牌号
                    cdpMap.put("WeldMaterial_qualitySpec", null);
                    //焊材规格（mm）
                    cdpMap.put("WeldMaterial_qualitySize", null);
                    //焊接速度（m/h）
                    cdpMap.put("WeldingSpeed", null);
                    //计划开始时间
                    cdpMap.put("plan_start_time", dgMomFgmzdhewb.getMOMPLANSTARTTIME());
                    //计划结束时间
                    cdpMap.put("plan_end_time", dgMomFgmzdhewb.getMOMLEADTIME());


                    //节距扁钢的宽度+管子的外径
                    cdpMap.put("TubuInterval", null);


                    //======================================================================================================
                    //封装小屏;
                    //查询小屏订单（本身）;
                    StringBuilder xpInfoList = AutomaticWeldingSql.findXpBsZdhListSql(dgMomFgmzdhewb);
                    List<DgMomFgmzdhewb> xpList = JDBCUtils.getForList(conn, DgMomFgmzdhewb.class, xpInfoList.toString());
                    if (xpList == null || xpList.size() == 0) {
                        throwException("找不到小屏信息！！！", -1);
                    }
                    List<LinkedHashMap<String, Object>> smalltubescreen = new ArrayList<>();
                    for (DgMomFgmzdhewb momFgmzdhewb : xpList) {
                        LinkedHashMap<String, Object> xpMap = new LinkedHashMap<>();
                        //查询落料单自动焊表（工号，部件号，零件号，长度）
                        StringBuilder xplldSql = AutomaticWeldingSql.findZdhLldSql(momFgmzdhewb);
                        DgMomgllxlldzdh xplldInfo = JDBCUtils.getInstance(conn, DgMomgllxlldzdh.class, xplldSql.toString());
                        if (xplldInfo == null || xplldInfo.getID() == null) {
                            throwException("查询不到落料单自动焊信息！！！", -1);
                        }
//                        //任务ID(零件订单id)
//                        xpMap.put("TaskID", momFgmzdhewb.getCOMPONENTORDERID());
//                        //小屏编码(自动焊任务ID)
//                        xpMap.put("STSCode", momFgmzdhewb.getID());

                        //任务ID(零件订单id)
                        xpMap.put("TaskID", UUID.randomUUID().toString());
                        //小屏编码(自动焊任务ID)
                        xpMap.put("STSCode", momFgmzdhewb.getCOMPONENTORDERID());


                        //钢管数量
                        xpMap.put("TubeNum", momFgmzdhewb.getTUBENUM());

                        //扁钢数量
                        xpMap.put("FlatSteelNum", momFgmzdhewb.getTUBENUM().intValue() - 1);
                        //斜率
                        xpMap.put("Slope", xplldInfo.getMOMSLOPE());
                        //左节距,单位：mm（空）
                        xpMap.put("TubeIntervalLeft", null);
                        //右节距,单位：mm（空）
                        xpMap.put("TubeIntervalRight", null);


                        //圆管焊接左边距
                        xpMap.put("TubeLeftMargin", lldInfo.getMOMFLATSTEELPOSITION1());
                        //圆管焊接右边距
                        xpMap.put("TubeRightMargin", lldInfo.getMOMFLATSTEELPOSITION2());
                        //扁钢焊接左边距
                        xpMap.put("FlatSteelLeftMargin", lldInfo.getMOMFLATSTEELPOSITION1());
                        //扁钢焊接右边距
                        xpMap.put("FlatSteelRightMargin", lldInfo.getMOMFLATSTEELPOSITION2());


                        String gzx_length = null;
                        if (StringUtils.isNotEmpty(momFgmzdhewb.getMERGELENGTH())) {
                            gzx_length = momFgmzdhewb.getMERGELENGTH();
                        } else {
                            gzx_length = momFgmzdhewb.getTUBELENGTH().toString();
                        }


                        //小屏长mm
                        xpMap.put("SmallScreenLong", Double.parseDouble(momFgmzdhewb.getTUBELENGTH().toString()));  //小屏订单的管子长度

                        //小屏的宽（小屏的管子根数*外径+小屏管子根数-1*最大扁钢宽度）
                        int tubenum222 = momFgmzdhewb.getTUBENUM().intValue();
                        Double wj222 = Double.parseDouble(xplldInfo.getMOMSPECIFICATION().replace("φ", "").split("×")[0]);
                        int tubenum333 = momFgmzdhewb.getTUBENUM().intValue() - 1;
                        Double bgMaxVal222 = bgMaxVal;
                        //运算；
                        Double aDouble222 = MathUtil.multiply_2(tubenum222, wj222, 2);
                        Double aDouble333 = MathUtil.multiply_2(tubenum333, bgMaxVal222, 2);
                        Double aDouble444 = MathUtil.addPlus(aDouble222, aDouble333, 2);


                        //小屏宽mm
                        xpMap.put("SmallScreenWidth", aDouble444);
                        Double aDoublejj = MathUtil.addPlus(bgMaxVal222, wj222, 2);


//                        //节距扁钢的宽度+管子的外径
//                        xpMap.put("TubuInterval", aDoublejj);
//                        //节距扁钢的宽度+管子的外径
//                        cdpMap.put("TubuInterval", aDoublejj);
                        //TubuInterval  的计算逻辑，如果DGMOMPTDGMOMGLLXLLDZDH中
                        //MOMSECTIONDISTANCE节距和MOMFLATSTEELWIDTH扁钢宽度存在,取MOMSECTIONDISTANCE节距
                        if (momsectiondistance == null) {
                            //节距扁钢的宽度+管子的外径
                            xpMap.put("TubuInterval", aDoublejj);
                            cdpMap.put("TubuInterval", aDoublejj);
                        } else {
                            //节距
                            xpMap.put("TubuInterval", momsectiondistance);
                            cdpMap.put("TubuInterval", momsectiondistance);
                        }
                        //xpMap.put("WeldingLR", lldInfo.getMOMDATUMTERMINAL());


                        List<LinkedHashMap<String, Object>> xxpList = new ArrayList<>();
                        //==================================================================================================
                        //小屏详情
                        int i = momFgmzdhewb.getTUBENUM().intValue();

                        //管子数量;
                        BigDecimal tubenum = dgMomFgmzdhewb.getTUBENUM();

                        BigDecimal momrootnumber_temp = new BigDecimal("-10");

                        for (int j = 1; j <= (i * 2 - 1); j++) {
                            LinkedHashMap<String, Object> xxpMap = new LinkedHashMap<>();

                            //材质
                            xxpMap.put("material_quality", xplldInfo.getMOMMATERIAL());
                            //外径mm
                            xxpMap.put("outside_diameter", Double.parseDouble(xplldInfo.getMOMSPECIFICATION().replace("φ", "").split("×")[0]));
                            //壁厚mm
                            xxpMap.put("wall_thickness", Double.parseDouble(xplldInfo.getMOMSPECIFICATION().replace("φ", "").split("×")[1]));
                            //圆管长度mm
                            xxpMap.put("material_length", Double.parseDouble(gzx_length));
                            //扁钢长度mm
                            xxpMap.put("flatsteel_long", xplldInfo.getMOMREQUIREDLENGTH()); //扁钢长度


                            //==========================================================================================
                            xxpMap.put("xn_gps", momFgmzdhewb.getQTY());
                            //==========================================================================================


//                            if (lldInfo.getMOMDATUMTERMINAL() != null && !lldInfo.getMOMDATUMTERMINAL().equals("")) {
//                                if (lldInfo.getMOMDATUMTERMINAL().contains("左")) {
//                                    BigDecimal momflatsteellength = xplldInfo.getMOMFLATSTEELLENGTH();
//                                    BigDecimal momflatsteelposition1 = xplldInfo.getMOMFLATSTEELPOSITION1();
//                                    Double aDouble3 = MathUtil.addPlus(momflatsteellength, momflatsteelposition1, 2) + 100.00;
//                                    //扁钢长度mm
//                                    xxpMap.put("flatsteel_long", aDouble3); //扁钢长度
//                                }
//                                if (lldInfo.getMOMDATUMTERMINAL().contains("右")) {
//                                    BigDecimal momflatsteellength = xplldInfo.getMOMFLATSTEELLENGTH();
//                                    BigDecimal momflatsteelposition2 = xplldInfo.getMOMFLATSTEELPOSITION2();
//                                    Double aDouble3 = MathUtil.addPlus(momflatsteellength, momflatsteelposition2, 2) + 100.00;
//                                    //扁钢长度mm
//                                    xxpMap.put("flatsteel_long", aDouble3); //扁钢长度
//                                }
//                            }


                            //成排弯端
                            if (lldInfo.getMOMBENDINGEND() != null && !lldInfo.getMOMBENDINGEND().equals("")) {
                                if (lldInfo.getMOMBENDINGEND().contains("左")) {
                                    BigDecimal momflatsteellength = xplldInfo.getMOMREQUIREDLENGTH();
                                    BigDecimal momflatsteelposition2 = xplldInfo.getMOMFLATSTEELPOSITION2();
                                    Double aDouble3 = MathUtil.subtractPlus(momflatsteellength, momflatsteelposition2, 2) + 100.00;
                                    //扁钢长度mm
                                    xxpMap.put("flatsteel_long", aDouble3); //扁钢长度
                                }
                                if (lldInfo.getMOMBENDINGEND().contains("右")) {
                                    BigDecimal momflatsteellength = xplldInfo.getMOMREQUIREDLENGTH();
                                    BigDecimal momflatsteelposition1 = xplldInfo.getMOMFLATSTEELPOSITION1();
                                    Double aDouble3 = MathUtil.subtractPlus(momflatsteellength, momflatsteelposition1, 2) + 100.00;
                                    //扁钢长度mm
                                    xxpMap.put("flatsteel_long", aDouble3); //扁钢长度
                                }

                                xpMap.put("WeldingLR", lldInfo.getMOMBENDINGEND());
                                cdpMap.put("WeldingLR", lldInfo.getMOMBENDINGEND());

                            } else {
                                //基准端
                                if (lldInfo.getMOMDATUMTERMINAL() != null && !lldInfo.getMOMDATUMTERMINAL().equals("")) {
                                    if (lldInfo.getMOMDATUMTERMINAL().contains("左")) {
                                        BigDecimal momflatsteellength = xplldInfo.getMOMREQUIREDLENGTH();
                                        BigDecimal momflatsteelposition2 = xplldInfo.getMOMFLATSTEELPOSITION2();
                                        Double aDouble3 = MathUtil.subtractPlus(momflatsteellength, momflatsteelposition2, 2) + 100.00;
                                        //扁钢长度mm
                                        xxpMap.put("flatsteel_long", aDouble3); //扁钢长度
                                    }
                                    if (lldInfo.getMOMDATUMTERMINAL().contains("右")) {
                                        BigDecimal momflatsteellength = xplldInfo.getMOMREQUIREDLENGTH();
                                        BigDecimal momflatsteelposition1 = xplldInfo.getMOMFLATSTEELPOSITION1();
                                        Double aDouble3 = MathUtil.subtractPlus(momflatsteellength, momflatsteelposition1, 2) + 100.00;
                                        //扁钢长度mm
                                        xxpMap.put("flatsteel_long", aDouble3); //扁钢长度
                                    }
                                }
                                xpMap.put("WeldingLR", lldInfo.getMOMDATUMTERMINAL());
                                cdpMap.put("WeldingLR", lldInfo.getMOMDATUMTERMINAL());
                            }


                            //扁钢宽度mm
                            xxpMap.put("flatsteel_width", bgMaxVal);
                            //厚度
                            xxpMap.put("flatsteel_thickness", bghd);

                            //接长形式（8000+4000）
                            xxpMap.put("splicestyle", "");

                            //顺序号（出料）
                            xxpMap.put("index", j);
                            if (j % 2 == 1) {
                                //奇数   管子
                                //(1是管子，2是扁钢)
                                xxpMap.put("type", 1);
                            } else {
                                //偶数   扁钢
                                //(1是管子，2是扁钢)
                                xxpMap.put("type", 2);
                                if (fbblist != null && fbblist.size() > 0) {
                                    for (DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx : fbblist) {
                                        BigDecimal momrootnumber = dgMomgllxwlglljpfbmx.getMOMROOTNUMBER();
                                        if (momrootnumber.intValue() > 0) {
                                            dgMomgllxwlglljpfbmx.setMOMROOTNUMBER(new BigDecimal(momrootnumber.intValue() - 1));
                                            break;
                                        }
                                    }
                                }
                            }


                            if (xxpMap.get("type").toString().equals("1")) {
                                //管子
                                if (fbblist != null && fbblist.size() > 0) {
                                    for (DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx : fbblist) {
                                        List<String> zyList = new ArrayList();
                                        //判断该拼法是否有效；查询该拼法的占用情况;
                                        StringBuilder pfzyListSql = AutomaticWeldingSql.findPfzyList(dgMomgllxwlglljpfbmx.getID());
                                        DgMomgllxwlglljpfbmx dgmomgllxwlglljpfbmx_dq = JDBCUtils.getInstance(conn, DgMomgllxwlglljpfbmx.class, pfzyListSql.toString());
                                        if (dgmomgllxwlglljpfbmx_dq.getMOMROOTNUMBER().intValue()
                                                == new BigDecimal(dgmomgllxwlglljpfbmx_dq.getMOMBY3()).intValue()) {
                                            //已全部占用；
                                            continue;
                                        }
                                        //数据可用;
                                        //做一次占用；
                                        String momby2 = dgmomgllxwlglljpfbmx_dq.getMOMBY2();
                                        if (momby2 == null || momby2.equals("")) {
                                            zyList.add(zdhId);
                                            String momby3 = "1";
                                            //更新拼法表；
                                            StringBuilder updatePfbSql = AutomaticWeldingSql.updatePfbSql(zyList, momby3, dgMomgllxwlglljpfbmx.getID());
                                            int update = JDBCUtils.update(conn, updatePfbSql.toString());
                                            if (update == 0) {
                                                throwException("更新拼法占用失败!!!", -1);
                                            }
                                        } else {
                                            //多次占用；
                                            zyList.addAll(Arrays.asList(momby2.split(",")));
                                            zyList.add(zdhId);
                                            String momby3 = zyList.size() + "";
                                            //更新拼法表；
                                            StringBuilder updatePfbSql = AutomaticWeldingSql.updatePfbSql(zyList, momby3, dgMomgllxwlglljpfbmx.getID());
                                            int update = JDBCUtils.update(conn, updatePfbSql.toString());
                                            if (update == 0) {
                                                throwException("更新拼法占用失败!!!", -1);
                                            }
                                        }
                                        BigDecimal momrootnumber = dgMomgllxwlglljpfbmx.getMOMROOTNUMBER();
                                        if (momrootnumber.intValue() > 0) {
                                            if (momrootnumber_temp.intValue() == -10) {
                                                momrootnumber_temp = momrootnumber;
                                                momrootnumber_temp = new BigDecimal(momrootnumber_temp.intValue() - 1);
                                                //已赋值
                                                //可取值；
                                                //查询拼法明细；
                                                StringBuilder pfbMxInfoSql555 = AutomaticWeldingSql.findPfMxbInfo(dgMomgllxwlglljpfbmx);
                                                List<DgMomgllxwlglljpfbmx> fbbMxList555 = JDBCUtils.getForList(conn, DgMomgllxwlglljpfbmx.class, pfbMxInfoSql555.toString());
                                                if (fbbMxList555 == null || fbbMxList555.size() == 0) {
                                                    throwException("找不到拼法明细信息！！！", -1);
                                                }
                                                StringBuilder pfbMxInfoSql666 = AutomaticWeldingSql.findPfMxbJzdInfo(dgMomgllxwlglljpfbmx);
                                                List<DgMomgllxwlglljpfbmx> fbbMxList666 = JDBCUtils.getForList(conn, DgMomgllxwlglljpfbmx.class, pfbMxInfoSql666.toString());
                                                if (fbbMxList666 == null || fbbMxList666.size() == 0) {
                                                    StringBuilder jcxx = new StringBuilder("");
                                                    for (DgMomgllxwlglljpfbmx momgllxwlglljpfbmx : fbbMxList555) {
                                                        jcxx.append(momgllxwlglljpfbmx.getMOMLENGTH().intValue() + "+");
                                                    }
                                                    xxpMap.put("splicestyle", jcxx.substring(0, jcxx.length() - 1));
                                                } else {
                                                    StringBuilder jcxx = new StringBuilder("");
                                                    for (DgMomgllxwlglljpfbmx momgllxwlglljpfbmx : fbbMxList555) {
                                                        jcxx.append(momgllxwlglljpfbmx.getMOMLENGTH().intValue() + "+");
                                                    }
                                                    if (fbbMxList666.get(0).getMOMORIENTATION().contains("左")) {
                                                        xxpMap.put("splicestyle", "左" + jcxx.substring(0, jcxx.length() - 1));
                                                    }
                                                    if (fbbMxList666.get(0).getMOMORIENTATION().contains("右")) {
                                                        xxpMap.put("splicestyle", jcxx.substring(0, jcxx.length() - 1) + "右");
                                                    }
                                                }
                                                break;
                                            } else if (momrootnumber_temp.intValue() > 0) {
                                                momrootnumber_temp = new BigDecimal(momrootnumber_temp.intValue() - 1);
                                                //可取值；
                                                //查询拼法明细；
                                                StringBuilder pfbMxInfoSql555 = AutomaticWeldingSql.findPfMxbInfo(dgMomgllxwlglljpfbmx);
                                                List<DgMomgllxwlglljpfbmx> fbbMxList555 = JDBCUtils.getForList(conn, DgMomgllxwlglljpfbmx.class, pfbMxInfoSql555.toString());
                                                if (fbbMxList555 == null || fbbMxList555.size() == 0) {
                                                    throwException("找不到拼法明细信息！！！", -1);
                                                }
                                                StringBuilder pfbMxInfoSql666 = AutomaticWeldingSql.findPfMxbJzdInfo(dgMomgllxwlglljpfbmx);
                                                List<DgMomgllxwlglljpfbmx> fbbMxList666 = JDBCUtils.getForList(conn, DgMomgllxwlglljpfbmx.class, pfbMxInfoSql666.toString());
                                                if (fbbMxList666 == null || fbbMxList666.size() == 0) {
                                                    StringBuilder jcxx = new StringBuilder("");
                                                    for (DgMomgllxwlglljpfbmx momgllxwlglljpfbmx : fbbMxList555) {
                                                        jcxx.append(momgllxwlglljpfbmx.getMOMLENGTH().intValue() + "+");
                                                    }
                                                    xxpMap.put("splicestyle", jcxx.substring(0, jcxx.length() - 1));
                                                } else {
                                                    StringBuilder jcxx = new StringBuilder("");
                                                    for (DgMomgllxwlglljpfbmx momgllxwlglljpfbmx : fbbMxList555) {
                                                        jcxx.append(momgllxwlglljpfbmx.getMOMLENGTH().intValue() + "+");
                                                    }
                                                    if (fbbMxList666.get(0).getMOMORIENTATION().contains("左")) {
                                                        xxpMap.put("splicestyle", "左" + jcxx.substring(0, jcxx.length() - 1));
                                                    }
                                                    if (fbbMxList666.get(0).getMOMORIENTATION().contains("右")) {
                                                        xxpMap.put("splicestyle", jcxx.substring(0, jcxx.length() - 1) + "右");
                                                    }
                                                }
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                            xxpList.add(xxpMap);
                        }
                        xpMap.put("TubeScreen", xxpList);  //小屏详情

                        if (qty.intValue() == 1) {
                            smalltubescreen.add(xpMap);
                        } else {
                            String taskID = xpMap.get("TaskID").toString();
                            for (int m = 1; m <= qty.intValue(); m++) {
                                LinkedHashMap<String, Object> xp_map_temp = new LinkedHashMap<>();
                                xp_map_temp.putAll(xpMap);
                                xp_map_temp.put("TaskID", taskID + m);
                                smalltubescreen.add(xp_map_temp);
                            }
                        }
                        xxpList_temp.addAll(xxpList);
                    }
                    cdpMap.put("SmallTubeScreen", smalltubescreen);
                    requestParamList.add(cdpMap);
                }
            }

            LinkedHashMap<String, Object> cdpMap_Re = new LinkedHashMap<>();
            cdpMap_Re.put("TubeScreens", requestParamList);
            syslog.info(">>>>>>>>>>>>>>>>>>>>>>请求参数:" + JSONUtils.map2Json(cdpMap_Re));

            if (cztype != null && cztype == 0) {
                List<LinkedHashMap<String, Object>> xxpList_temp_gz = new ArrayList<>();
                //数据预览展示；
                //数据过滤;把扁钢过滤掉；
                for (LinkedHashMap<String, Object> stringObjectLinkedHashMap : xxpList_temp) {
                    //(1是管子，2是扁钢)
                    String type = stringObjectLinkedHashMap.get("type").toString();
                    if (type.equals("1")) {
                        //材质
                        String material_quality = NullValues(stringObjectLinkedHashMap.get("material_quality"));
                        //长度
                        String material_length = NullValues(stringObjectLinkedHashMap.get("material_length"));
                        //外径mm
                        String outside_diameter = NullValues(stringObjectLinkedHashMap.get("outside_diameter"));
                        //壁厚mm
                        String wall_thickness = NullValues(stringObjectLinkedHashMap.get("wall_thickness"));
                        //接长形式
                        String splicestyle = NullValues(stringObjectLinkedHashMap.get("splicestyle"));

                        stringObjectLinkedHashMap.put("hbzd", material_quality + "," + material_length + ","
                                + outside_diameter + "," + wall_thickness + "," + splicestyle);
                        stringObjectLinkedHashMap.put("jobnumber", dgMomFgmzdhewb111.getJOBNUMBER());
                        stringObjectLinkedHashMap.put("partsdrawingnumber", dgMomFgmzdhewb111.getPARTSDRAWINGNUMBER());


                        stringObjectLinkedHashMap.put("xn_gps", NullValues(stringObjectLinkedHashMap.get("xn_gps")));

                        xxpList_temp_gz.add(stringObjectLinkedHashMap);
                    }
                }
                List<LinkedHashMap<String, Object>> zz_list = new ArrayList<>();
                List<LinkedHashMap<String, Object>> jk_list = new ArrayList<>();
                //数据合并;按照材质，规格，长度，接长形式数据合并；
                Map<String, List<LinkedHashMap<String, Object>>> hbzdMap = xxpList_temp_gz.stream().collect(Collectors.groupingBy(map -> map.get("hbzd").toString()));
                for (String o : hbzdMap.keySet()) {

                    List<LinkedHashMap<String, Object>> linkedHashMaps = hbzdMap.get(o);
                    LinkedHashMap<String, Object> stringObjectLinkedHashMap = linkedHashMaps.get(0);
                    stringObjectLinkedHashMap.put("gznumber",
                            linkedHashMaps.size() * Integer.parseInt(stringObjectLinkedHashMap.get("xn_gps").toString()));

                    Integer fjkkc = findKc(stringObjectLinkedHashMap, "1872213051931889665", "1");
                    Integer bdkc = findKc(stringObjectLinkedHashMap, "1872185896766279682", "41");
                    stringObjectLinkedHashMap.put("fjkkc", fjkkc);
                    stringObjectLinkedHashMap.put("bdkc", bdkc);

                    zz_list.add(stringObjectLinkedHashMap);
                    //====================================
                    LinkedHashMap<String, Object> stringObjectLinkedHashMap_JK = new LinkedHashMap();
                    stringObjectLinkedHashMap_JK.put("WorkCenterID", "LK");
                    stringObjectLinkedHashMap_JK.put("TaskId", UUID.randomUUID().toString());

                    stringObjectLinkedHashMap_JK.put("SourceWarehouseID", "3");
                    stringObjectLinkedHashMap_JK.put("DestWarehouseID", "4");
                    stringObjectLinkedHashMap_JK.put("RackID", null);

                    stringObjectLinkedHashMap_JK.put("part_no", dgMomFgmzdhewb111.getJOBNUMBER());
                    stringObjectLinkedHashMap_JK.put("part_drawing_no", dgMomFgmzdhewb111.getPARTSDRAWINGNUMBER());
                    stringObjectLinkedHashMap_JK.put("component_no", null);

                    stringObjectLinkedHashMap_JK.put("material_quality", stringObjectLinkedHashMap.get("material_quality"));
                    stringObjectLinkedHashMap_JK.put("outside_diameter", stringObjectLinkedHashMap.get("outside_diameter") + "");
                    stringObjectLinkedHashMap_JK.put("wall_thickness", stringObjectLinkedHashMap.get("wall_thickness") + "");

                    stringObjectLinkedHashMap_JK.put("material_length", stringObjectLinkedHashMap.get("material_length"));

                    //===========需求数-分拣库
                    if (fjkkc != null && fjkkc > 0
                            && fjkkc >= Integer.parseInt(stringObjectLinkedHashMap.get("gznumber") + "")) {
                        //无需转库
                        continue;
                    }
                    if (fjkkc != null && fjkkc > 0
                            && fjkkc < Integer.parseInt(stringObjectLinkedHashMap.get("gznumber") + "")) {
                        //需转库
                        stringObjectLinkedHashMap_JK.put("material_number",
                                Integer.parseInt(stringObjectLinkedHashMap.get("gznumber") + "") - fjkkc);
                    }
                    if (fjkkc == null || fjkkc == 0) {
                        //需转库
                        stringObjectLinkedHashMap_JK.put("material_number",
                                Integer.parseInt(stringObjectLinkedHashMap.get("gznumber") + ""));
                    }

                    //stringObjectLinkedHashMap_JK.put("material_number",1);


                    stringObjectLinkedHashMap_JK.put("broove_1", 0);
                    stringObjectLinkedHashMap_JK.put("broove_2", 0);
                    stringObjectLinkedHashMap_JK.put("splicing", stringObjectLinkedHashMap.get("splicestyle"));
                    stringObjectLinkedHashMap_JK.put("priority", null);
                    jk_list.add(stringObjectLinkedHashMap_JK);
                }
                conn.commit();
                Map<String, Object> returnValues = new HashMap<>();
                returnValues.put("jkjson1", cdpMap_Re);
                returnValues.put("listjson", zz_list);
                returnValues.put("jkjson2", jk_list);
                return AjaxResult.success("操作成功！", returnValues);
            }


            if (cztype != null && cztype == 1) {
                List<LinkedHashMap<String, Object>> jkjson2 = dgMomComponentBatchOrder.getJkjson2();
                if (true) {
                    //              //保存记录；
                    String bjids = dgMomComponentBatchOrder.getID();
                    DgMombjpcglcz dgMombjpcglcz = new DgMombjpcglcz();
                    dgMombjpcglcz.setID(UUID.randomUUID().toString());
                    dgMombjpcglcz.setMOMBY1(bjids);
                    dgMombjpcglcz.setMOMBY3("自动焊计划下发集控103");
                    dgMombjpcglcz.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
                    dgMombjpcglcz.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
                    dgMombjpcglcz.setMOMDATASTATE("0");
                    dgMombjpcglcz.setMOMPROSCHEDULPER(dgMombjpcglcz.getMOMCREATEEDIT_CREATEDBY());
                    dgMombjpcglcz.setMOMPROSCHEDULTIME(dgMombjpcglcz.getMOMCREATEEDIT_CREATEDON());
                    dgMombjpcglcz.setMOMPROSCHEDULSTATUE("0");
                    //保存
                    StringBuilder sql1 = PartSchedulingSql.saveDgMombjpcglcz();
                    int update111 = JDBCUtils.updatePlus(conn, sql1.toString(),
                            JSONUtils.map2Json(cdpMap_Re),
                            dgMombjpcglcz.getID(), dgMombjpcglcz.getMOMBY1(), dgMombjpcglcz.getMOMBY2(), dgMombjpcglcz.getMOMBY3(),
                            dgMombjpcglcz.getMOMCREATEEDIT_CREATEDBY(), dgMombjpcglcz.getMOMCREATEEDIT_CREATEDON(),
                            dgMombjpcglcz.getMOMDATASTATE(), dgMombjpcglcz.getMOMPROSCHEDULPER(), dgMombjpcglcz.getMOMPROSCHEDULTIME(),
                            dgMombjpcglcz.getMOMPROSCHEDULSTATUE());
                    if (update111 == 0) {
                        throwException("保存排产时SQL失败!!!", -1);
                    }
                    SimpleDateFormat timeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    //更新自动焊下发状态及时间；
                    dgMomComponentBatchOrder.setMOMBY7("1");
                    dgMomComponentBatchOrder.setMOMBY9(timeFormat.format(new Date()));


                    //ID可能来自自动焊表，也可能来自分批订单表，需先判断再更新
                    StringBuilder zdhExistsSql = AutomaticWeldingSql.findZdhIdExists(dgMomComponentBatchOrder);
                    DgMomFgmzdhewb zdhIdInfo = JDBCUtils.getInstance(conn, DgMomFgmzdhewb.class, zdhExistsSql.toString());
                    boolean hasZdhId = zdhIdInfo != null && StringUtils.isNotEmpty(zdhIdInfo.getID());

                    StringBuilder batchExistsSql = AutomaticWeldingSql.findBatchOrderIdExists(dgMomComponentBatchOrder);
                    DgMomComponentBatchOrder batchIdInfo = JDBCUtils.getInstance(conn, DgMomComponentBatchOrder.class, batchExistsSql.toString());
                    boolean hasBatchId = batchIdInfo != null && StringUtils.isNotEmpty(batchIdInfo.getID());

                    if (!hasZdhId && !hasBatchId) {
                        throwException("更新下发状态失败：ID在自动焊表和分批订单表均不存在!!!", -1);
                    }
                    if (hasZdhId) {
                        //如果ID是自动焊ID，更新自动焊
                        StringBuilder sql = AutomaticWeldingSql.updateZDHStatueJjKong(dgMomComponentBatchOrder);
                        int update = JDBCUtils.update(conn, sql.toString(),
                                dgMomComponentBatchOrder.getMOMBY7(), dgMomComponentBatchOrder.getMOMBY9());
                        if (update == 0) {
                            throwException("更新自动焊下发状态时SQL失败!!!", -1);
                        }
                    }
                    if (hasBatchId) {
                        //如果ID是分批订单ID，更新分批订单
                        StringBuilder sql = AutomaticWeldingSql.updateZDHStatueJjKong111(dgMomComponentBatchOrder);
                        int update = JDBCUtils.update(conn, sql.toString(),
                                dgMomComponentBatchOrder.getMOMBY7(), dgMomComponentBatchOrder.getMOMBY9());
                        if (update == 0) {
                            throwException("更新分批订单下发状态时SQL失败!!!", -1);
                        }
                    }


                    conn.commit();

                    //请求接口=====================================================
                    //请求集控系统接口;
                    RequestBody body = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), JSONUtils.map2Json(cdpMap_Re));

                    OkHttpClient client = new OkHttpClient.Builder()
                            .callTimeout(1000 * 60 * 5, TimeUnit.MILLISECONDS)
                            .connectTimeout(1000 * 60 * 5, TimeUnit.MILLISECONDS)
                            .readTimeout(1000 * 60 * 5, TimeUnit.MILLISECONDS)
                            .writeTimeout(1000 * 60 * 5, TimeUnit.MILLISECONDS)
                            .build();


                    Request request = new Request.Builder()
                            .url(ConstantAllocation.ESB + "/com.dec.mfg.mdc.103.PostTubeScreenOrder")
                            .method("POST", body)
                            .addHeader("Content-Type", "application/json")
                            .addHeader("ClientId", "com.dec.mfg.mom")
                            .addHeader("OperationCode", "com.dec.mfg.mdc.103.PostTubeScreenOrder")
                            .build();
                    try {
                        Response response = client.newCall(request).execute();
                        String returnDate = response.body().string();
                        //System.out.println("====================返回结果"+returnDate);
                        syslog.info(">>>>>>>>>>>>>>>>>>>>>>返回结果:" + returnDate);
                        if (response.code() == 200) {
                            if (!returnDate.contains("100")) {
                                return AjaxResult.error("下发集控接口异常:" + returnDate);
                            }
                        } else {
                            return AjaxResult.error("下发集控接口异常:");
                        }
                    } catch (IOException e) {
                        return AjaxResult.error("下发集控接口异常:" + e.getMessage());
                    }
                }

                //请求接口=====================================================
                //请求转库接口;
                if (jkjson2 != null && jkjson2.size() > 0 && iszk) {
                    for (LinkedHashMap<String, Object> stringObjectLinkedHashMap : jkjson2) {


                        conn = JDBCUtils.getConnection();
                        conn.setAutoCommit(false);
                        //保存记录；
                        String bjids = dgMomComponentBatchOrder.getID();
                        DgMombjpcglcz dgMombjpcglcz = new DgMombjpcglcz();
                        dgMombjpcglcz.setID(UUID.randomUUID().toString());
                        dgMombjpcglcz.setMOMBY1(bjids);
                        dgMombjpcglcz.setMOMBY3("103转库");
                        dgMombjpcglcz.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
                        dgMombjpcglcz.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
                        dgMombjpcglcz.setMOMDATASTATE("0");
                        dgMombjpcglcz.setMOMPROSCHEDULPER(dgMombjpcglcz.getMOMCREATEEDIT_CREATEDBY());
                        dgMombjpcglcz.setMOMPROSCHEDULTIME(dgMombjpcglcz.getMOMCREATEEDIT_CREATEDON());
                        dgMombjpcglcz.setMOMPROSCHEDULSTATUE("0");
                        //保存
                        StringBuilder sql1 = PartSchedulingSql.saveDgMombjpcglcz();
                        int update111 = JDBCUtils.updatePlus(conn, sql1.toString(),
                                JSONUtils.map2Json(stringObjectLinkedHashMap),
                                dgMombjpcglcz.getID(), dgMombjpcglcz.getMOMBY1(), dgMombjpcglcz.getMOMBY2(), dgMombjpcglcz.getMOMBY3(),
                                dgMombjpcglcz.getMOMCREATEEDIT_CREATEDBY(), dgMombjpcglcz.getMOMCREATEEDIT_CREATEDON(),
                                dgMombjpcglcz.getMOMDATASTATE(), dgMombjpcglcz.getMOMPROSCHEDULPER(), dgMombjpcglcz.getMOMPROSCHEDULTIME(),
                                dgMombjpcglcz.getMOMPROSCHEDULSTATUE());
                        if (update111 == 0) {
                            throwException("保存转库时SQL失败!!!", -1);
                        }

                        conn.commit();


                        RequestBody body = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), JSONUtils.map2Json(stringObjectLinkedHashMap));
                        syslog.info(">>>>>>>>>>>>>>>>>>>>>>请求参数:" + JSONUtils.map2Json(stringObjectLinkedHashMap));
                        OkHttpClient client = new OkHttpClient.Builder()
                                .callTimeout(1000 * 60 * 5, TimeUnit.MILLISECONDS)
                                .connectTimeout(1000 * 60 * 5, TimeUnit.MILLISECONDS)
                                .readTimeout(1000 * 60 * 5, TimeUnit.MILLISECONDS)
                                .writeTimeout(1000 * 60 * 5, TimeUnit.MILLISECONDS)
                                .build();


                        Request request = new Request.Builder()
                                .url(ConstantAllocation.ESB + "/com.dec.mfg.mdc.103.PostTranshippedOrder")
                                .method("POST", body)
                                .addHeader("Content-Type", "application/json")
                                .addHeader("ClientId", "com.dec.mfg.mom")
                                .addHeader("OperationCode", "com.dec.mfg.mdc.103.PostTranshippedOrder")
                                .build();
                        try {
                            Response response = client.newCall(request).execute();
                            String returnDate = response.body().string();
                            syslog.info(">>>>>>>>>>>>>>>>>>>>>>返回结果:" + returnDate);
                            if (response.code() == 200) {
                                if (!returnDate.contains("100")) {
                                    return AjaxResult.error("转库接口异常:" + returnDate);
                                }
                            } else {
                                return AjaxResult.error("转库接口异常:");
                            }
                        } catch (IOException e) {
                            return AjaxResult.error("转库接口异常:" + e.getMessage());
                        }
                    }
                }

            }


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
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }


    public AjaxResult xpWlXq(DgMomComponentBatchOrder dgMomComponentBatchOrder111) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);


            String caf_web_session = "";
            ServletRequestAttributes servletRequestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            HttpServletRequest request = servletRequestAttributes.getRequest();
            javax.servlet.http.Cookie[] cookies = request.getCookies();
            if (cookies != null && cookies.length > 0) {
                for (Cookie value : cookies) {
                    if ("caf_web_session".equals(value.getName())) {
                        caf_web_session = value.getValue();
                    }
                }
            }

            List<DgMomComponentBatchOrder> forList = new ArrayList<>();

            List<DgMomComponentBatchOrder> xpforList = new ArrayList<>();


            //查询次大屏下的小屏(AB)
            StringBuilder xpSql = AutomaticWeldingSql.findXpOrderLisByCdpIDSqlIDs(dgMomComponentBatchOrder111);
            forList = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, xpSql.toString());
            if (forList != null && forList.size() > 0) {
                for (DgMomComponentBatchOrder dgMomComponentBatchOrder : forList) {
                    //根据工号，部件号，零件号，长度，查询接长形式;
                    DgMomFgmzdhewb dgMomFgmzdhewb = new DgMomFgmzdhewb();
                    dgMomFgmzdhewb.setJOBNUMBER(dgMomComponentBatchOrder.getMOMJOBNUMBER());
                    dgMomFgmzdhewb.setPARTSDRAWINGNUMBER(dgMomComponentBatchOrder.getMOMPARTSDRAWINGNUMBER());
                    dgMomFgmzdhewb.setCOMPONENTDRAWINGNUMBER(dgMomComponentBatchOrder.getDRAWING());

                    if (StringUtils.isNotEmpty(dgMomComponentBatchOrder.getMERGELENGTH())) {
                        dgMomComponentBatchOrder.setLENGTHNUM(new BigDecimal(dgMomComponentBatchOrder.getMERGELENGTH()));
                    }

                    dgMomFgmzdhewb.setTUBELENGTH(dgMomComponentBatchOrder.getLENGTHNUM());
                    //查询落料单自动焊表（工号，部件号，零件号，长度）
                    StringBuilder lldSql = AutomaticWeldingSql.findZdhLldSql(dgMomFgmzdhewb);
                    DgMomgllxlldzdh lldInfo = JDBCUtils.getInstance(conn, DgMomgllxlldzdh.class, lldSql.toString());
                    //查询拼法（工号，部件号，零件号，长度）
                    StringBuilder pfbInfoSql = AutomaticWeldingSql.findPfbInfo(dgMomFgmzdhewb);
                    DgMomgllxwlglljpfbmx fbb = JDBCUtils.getInstance(conn, DgMomgllxwlglljpfbmx.class, pfbInfoSql.toString());
                    if (fbb != null && fbb.getID() != null) {
                        //查询拼法明细；
                        StringBuilder pfbMxInfoSql = AutomaticWeldingSql.findPfMxbInfo(fbb);
                        List<DgMomgllxwlglljpfbmx> fbbMxList555 = JDBCUtils.getForList(conn, DgMomgllxwlglljpfbmx.class, pfbMxInfoSql.toString());
                        if (fbbMxList555 != null && fbbMxList555.size() > 0) {
                            StringBuilder jcxx = new StringBuilder("");
                            for (DgMomgllxwlglljpfbmx momgllxwlglljpfbmx : fbbMxList555) {
                                jcxx.append(momgllxwlglljpfbmx.getMOMLENGTH().intValue() + "+");
                            }
                            if (lldInfo != null && lldInfo.getMOMDATUMTERMINAL() != null && !lldInfo.getMOMDATUMTERMINAL().equals("")) {
                                if (lldInfo.getMOMDATUMTERMINAL().contains("左")) {
                                    dgMomComponentBatchOrder.setJCXS("左" + jcxx.substring(0, jcxx.length() - 1));
                                }
                                if (lldInfo.getMOMDATUMTERMINAL().contains("右")) {
                                    dgMomComponentBatchOrder.setJCXS(jcxx.substring(0, jcxx.length() - 1) + "右");
                                }
                            } else {
                                dgMomComponentBatchOrder.setJCXS(jcxx.substring(0, jcxx.length() - 1));
                            }
                        }
                    }

                }
                //按照材质，规格，长度，接长形式分组;
                for (DgMomComponentBatchOrder dgMomComponentBatchOrder : forList) {
                    StringBuilder zfcfz = new StringBuilder("");

                    if (dgMomComponentBatchOrder.getLENGTHNUM() == null) {
                        zfcfz.append("-");
                    } else {
                        zfcfz.append(dgMomComponentBatchOrder.getLENGTHNUM().toString());
                    }
                    if (StringUtils.isEmpty(dgMomComponentBatchOrder.getMATERIAL())) {
                        zfcfz.append("-");
                    } else {
                        zfcfz.append(dgMomComponentBatchOrder.getMATERIAL());
                    }
                    if (StringUtils.isEmpty(dgMomComponentBatchOrder.getSPECIFICATION())) {
                        zfcfz.append("-");
                    } else {
                        zfcfz.append(dgMomComponentBatchOrder.getSPECIFICATION());
                    }
                    if (StringUtils.isEmpty(dgMomComponentBatchOrder.getJCXS())) {
                        zfcfz.append("-");
                    } else {
                        zfcfz.append(dgMomComponentBatchOrder.getJCXS());
                    }
                    dgMomComponentBatchOrder.setZFCFZ(zfcfz.toString());
                }
                Map<String, List<DgMomComponentBatchOrder>> collect = forList.stream().collect(Collectors.groupingBy(DgMomComponentBatchOrder::getZFCFZ));
                for (String s : collect.keySet()) {
                    Integer sumGZ = 0;
                    List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList = collect.get(s);
                    for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList) {
                        BigDecimal qty1 = dgMomComponentBatchOrder.getTUBENUM();
                        BigDecimal qty2 = dgMomComponentBatchOrder.getQTY();
                        Double qty = MathUtil.multiply_2(qty1, qty2, 2);
                        if (qty != null) {
                            sumGZ += qty.intValue();
                        }
                    }
                    DgMomComponentBatchOrder dgmomcomponentbatchorder = new DgMomComponentBatchOrder();
                    dgmomcomponentbatchorder.setLENGTHNUM(dgMomComponentBatchOrderList.get(0).getLENGTHNUM());
                    dgmomcomponentbatchorder.setMATERIAL(dgMomComponentBatchOrderList.get(0).getMATERIAL());
                    dgmomcomponentbatchorder.setSPECIFICATION(dgMomComponentBatchOrderList.get(0).getSPECIFICATION());
                    dgmomcomponentbatchorder.setQTY(new BigDecimal(sumGZ));
                    dgmomcomponentbatchorder.setMOMJOBNUMBER(dgMomComponentBatchOrderList.get(0).getMOMJOBNUMBER());
                    dgmomcomponentbatchorder.setMOMPARTSDRAWINGNUMBER(dgMomComponentBatchOrderList.get(0).getMOMPARTSDRAWINGNUMBER());
                    dgmomcomponentbatchorder.setJCXS(dgMomComponentBatchOrderList.get(0).getJCXS());

                    Map<String, Object> requestMap = new HashMap<>();
                    requestMap.put("warehouseID", "");
                    requestMap.put("RackID", "");
                    requestMap.put("part_no", dgmomcomponentbatchorder.getMOMJOBNUMBER());
                    requestMap.put("part_drawing_no", dgmomcomponentbatchorder.getMOMPARTSDRAWINGNUMBER());
                    requestMap.put("component_no", "");
                    requestMap.put("material_quality", dgmomcomponentbatchorder.getMATERIAL());

                    requestMap.put("outside_diameter", Double.parseDouble(dgmomcomponentbatchorder.getSPECIFICATION().replace("φ", "").split("×")[0]));
                    requestMap.put("wall_thickness", Double.parseDouble(dgmomcomponentbatchorder.getSPECIFICATION().replace("φ", "").split("×")[1]));
                    requestMap.put("material_length", dgmomcomponentbatchorder.getLENGTHNUM().toString());
                    requestMap.put("material_reallength", "");
                    requestMap.put("splicing", "");
                    requestMap.put("pageSize", 10000);
                    requestMap.put("currentPage", 1);


                    //请求小蔓接口；
                    OkHttpClient client111 = new OkHttpClient().newBuilder().build();
                    MediaType mediaType111 = MediaType.parse("application/json");
                    RequestBody body111 = RequestBody.create(mediaType111, JSONUtils.map2Json(requestMap));
                    Request request111 = new Request.Builder()
                            .url(ConstantAllocation.JKADDRESS + "/api/dgmompt/dgmomgl/v1.0/systemIntegration/systemIntegrationService/getLKMainDataList")
                            .method("POST", body111)
                            .addHeader("Content-Type", "application/json")
                            .addHeader("Cookie", ConstantAllocation.CAF_WEB_SESSION)
//                            .addHeader("Cookie", "caf_web_session="+caf_web_session)
                            .build();
                    Response response111 = client111.newCall(request111).execute();
                    syslog.info(">>>>>>>>>>>>>>>>>>>>>>接口返回信息");
                    syslog.info(">>>>>>>>>>>>>>>>>>>>>>" + response111.toString());
                    if (response111.code() != 200) {
                        String returnDate = response111.body().string() + "";
                        //请求失败；
                        Map map = JSONUtils.readJson2Object(returnDate, Map.class);
                        //throwException("接口问题:查询立库库存失败！,详细原因："+map.get("info"), -1);
                    } else {
                        String returnDate = response111.body().string() + "";
                        Map map = JSONUtils.readJson2Object(returnDate, Map.class);
                        if (!map.get("code").toString().equals("200")) {
                            //throwException("接口问题:查询立库库存失败！,详细原因："+map.get("info"), -1);
                        } else {
                            if (map.get("materialNumber") != null) {
                                dgmomcomponentbatchorder.setLKKC(map.get("materialNumber").toString());
                            }
                        }
                    }

                    xpforList.add(dgmomcomponentbatchorder);
                }
            }
            conn.commit();
            return AjaxResult.success("查询成功！", xpforList);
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


//    public AjaxResult xpWlXq(DgMomComponentBatchOrder dgMomComponentBatchOrder111) {
//        Connection conn = null;
//        try {
//            conn = JDBCUtils.getConnection();
//            conn.setAutoCommit(false);
//
////            String caf_web_session = "";
////            ServletRequestAttributes servletRequestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
////            HttpServletRequest request = servletRequestAttributes.getRequest();
////            javax.servlet.http.Cookie[] cookies = request.getCookies();
////            if (cookies != null && cookies.length > 0) {
////                for (Cookie value : cookies) {
////                    if ("caf_web_session".equals(value.getName())) {
////                        caf_web_session = value.getValue();
////                    }
////                }
////            }
//
//            List<DgMomComponentBatchOrder> forList = new ArrayList<>();
//            List<DgMomComponentBatchOrder> xpforList = new ArrayList<>();
//            //查询次大屏下的小屏(AB)
//            StringBuilder xpSql =  AutomaticWeldingSql.findXpOrderLisByCdpIDSqlIDs(dgMomComponentBatchOrder111);
//            forList = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, xpSql.toString());
//            if(forList!=null && forList.size() > 0){
//                for (DgMomComponentBatchOrder dgMomComponentBatchOrder : forList) {
//                    //根据工号，部件号，零件号，长度，查询接长形式;
//                    DgMomFgmzdhewb dgMomFgmzdhewb = new DgMomFgmzdhewb();
//                    dgMomFgmzdhewb.setJOBNUMBER(dgMomComponentBatchOrder.getMOMJOBNUMBER());
//                    dgMomFgmzdhewb.setPARTSDRAWINGNUMBER(dgMomComponentBatchOrder.getMOMPARTSDRAWINGNUMBER());
//                    dgMomFgmzdhewb.setCOMPONENTDRAWINGNUMBER(dgMomComponentBatchOrder.getDRAWING());
//                    if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getMERGELENGTH())){
//                        dgMomComponentBatchOrder.setLENGTHNUM(new BigDecimal(dgMomComponentBatchOrder.getMERGELENGTH()));
//                    }
//
//                    dgMomFgmzdhewb.setTUBELENGTH(dgMomComponentBatchOrder.getLENGTHNUM());
//                    //查询落料单自动焊表（工号，部件号，零件号，长度）
//                    StringBuilder lldSql = AutomaticWeldingSql.findZdhLldSql(dgMomFgmzdhewb);
//                    DgMomgllxlldzdh lldInfo = JDBCUtils.getInstance(conn, DgMomgllxlldzdh.class, lldSql.toString());
//                    //查询拼法（工号，部件号，零件号，长度）
//                    StringBuilder pfbInfoSql = AutomaticWeldingSql.findPfbInfo(dgMomFgmzdhewb);
//                    DgMomgllxwlglljpfbmx fbb = JDBCUtils.getInstance(conn, DgMomgllxwlglljpfbmx.class, pfbInfoSql.toString());
//                    if(fbb != null && fbb.getID() != null) {
//                        //查询拼法明细；
//                        StringBuilder pfbMxInfoSql = AutomaticWeldingSql.findPfMxbInfo(fbb);
//                        List<DgMomgllxwlglljpfbmx> fbbMxList555 = JDBCUtils.getForList(conn, DgMomgllxwlglljpfbmx.class, pfbMxInfoSql.toString());
//                        if (fbbMxList555 != null && fbbMxList555.size() > 0) {
//                            StringBuilder jcxx = new StringBuilder("");
//                            for (DgMomgllxwlglljpfbmx momgllxwlglljpfbmx : fbbMxList555) {
//                                jcxx.append(momgllxwlglljpfbmx.getMOMLENGTH().intValue()+"+");
//                            }
//                            if(lldInfo != null && lldInfo.getMOMDATUMTERMINAL() != null && !lldInfo.getMOMDATUMTERMINAL().equals("")){
//                                if(lldInfo.getMOMDATUMTERMINAL().contains("左")){
//                                    dgMomComponentBatchOrder.setJCXS("左"+jcxx.substring(0,jcxx.length()-1));
//                                }
//                                if(lldInfo.getMOMDATUMTERMINAL().contains("右")){
//                                    dgMomComponentBatchOrder.setJCXS(jcxx.substring(0,jcxx.length()-1)+"右");
//                                }
//                            }else{
//                                dgMomComponentBatchOrder.setJCXS(jcxx.substring(0,jcxx.length()-1));
//                            }
//                        }
//                    }
//
//                }
//                //按照材质，规格，长度，接长形式分组;
//                for (DgMomComponentBatchOrder dgMomComponentBatchOrder : forList) {
//                    StringBuilder zfcfz = new StringBuilder("");
//
//                    if(dgMomComponentBatchOrder.getLENGTHNUM() == null){
//                        zfcfz.append("-");
//                    }else{
//                        zfcfz.append(dgMomComponentBatchOrder.getLENGTHNUM().toString());
//                    }
//                    if(StringUtils.isEmpty(dgMomComponentBatchOrder.getMATERIAL())){
//                        zfcfz.append("-");
//                    }else{
//                        zfcfz.append(dgMomComponentBatchOrder.getMATERIAL());
//                    }
//                    if(StringUtils.isEmpty(dgMomComponentBatchOrder.getSPECIFICATION())){
//                        zfcfz.append("-");
//                    }else{
//                        zfcfz.append(dgMomComponentBatchOrder.getSPECIFICATION());
//                    }
//                    if(StringUtils.isEmpty(dgMomComponentBatchOrder.getJCXS())){
//                        zfcfz.append("-");
//                    }else{
//                        zfcfz.append(dgMomComponentBatchOrder.getJCXS());
//                    }
//                    dgMomComponentBatchOrder.setZFCFZ(zfcfz.toString());
//                }
//                Map<String, List<DgMomComponentBatchOrder>> collect = forList.stream().collect(Collectors.groupingBy(DgMomComponentBatchOrder::getZFCFZ));
//                for (String s : collect.keySet()) {
//                    Integer sumGZ = 0;
//                    List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList = collect.get(s);
//                    for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList) {
//                        BigDecimal qty1 = dgMomComponentBatchOrder.getTUBENUM();
//                        BigDecimal qty2 = dgMomComponentBatchOrder.getQTY();
//                        Double qty = MathUtil.multiply_2(qty1, qty2, 2);
//                        if(qty!=null){
//                            sumGZ += qty.intValue();
//                        }
//                    }
//                    DgMomComponentBatchOrder dgmomcomponentbatchorder = new DgMomComponentBatchOrder();
//                    dgmomcomponentbatchorder.setLENGTHNUM(dgMomComponentBatchOrderList.get(0).getLENGTHNUM());
//                    dgmomcomponentbatchorder.setMATERIAL(dgMomComponentBatchOrderList.get(0).getMATERIAL());
//                    dgmomcomponentbatchorder.setSPECIFICATION(dgMomComponentBatchOrderList.get(0).getSPECIFICATION());
//                    dgmomcomponentbatchorder.setQTY(new BigDecimal(sumGZ));
//                    dgmomcomponentbatchorder.setMOMJOBNUMBER(dgMomComponentBatchOrderList.get(0).getMOMJOBNUMBER());
//                    dgmomcomponentbatchorder.setMOMPARTSDRAWINGNUMBER(dgMomComponentBatchOrderList.get(0).getMOMPARTSDRAWINGNUMBER());
//                    dgmomcomponentbatchorder.setJCXS(dgMomComponentBatchOrderList.get(0).getJCXS());
//
//                    Map<String,Object> requestMap = new HashMap<>();
//                    requestMap.put("warehouseID","");
//                    requestMap.put("RackID","");
//                    requestMap.put("part_no",dgmomcomponentbatchorder.getMOMJOBNUMBER());
//                    requestMap.put("part_drawing_no",dgmomcomponentbatchorder.getMOMPARTSDRAWINGNUMBER());
//                    requestMap.put("component_no","");
//                    requestMap.put("material_quality",dgmomcomponentbatchorder.getMATERIAL());
//
//                    requestMap.put("outside_diameter",Double.parseDouble(dgmomcomponentbatchorder.getSPECIFICATION().replace("φ", "").split("×")[0]));
//                    requestMap.put("wall_thickness",Double.parseDouble(dgmomcomponentbatchorder.getSPECIFICATION().replace("φ", "").split("×")[1]));
//                    requestMap.put("material_length",dgmomcomponentbatchorder.getLENGTHNUM().toString());
//                    requestMap.put("material_reallength","");
//                    requestMap.put("splicing","");
//                    requestMap.put("pageSize",10000);
//                    requestMap.put("currentPage",1);
//
//
//
//                    //请求小蔓接口；
//                    OkHttpClient client111 = new OkHttpClient().newBuilder().build();
//                    MediaType mediaType111 = MediaType.parse("application/json");
//                    RequestBody body111 = RequestBody.create(mediaType111, JSONUtils.map2Json(requestMap));
//                    Request request111 = new Request.Builder()
//                            .url(ConstantAllocation.JKADDRESS +"/api/dgmompt/dgmomgl/v1.0/systemIntegration/systemIntegrationService/getLKMainDataList")
//                            .method("POST", body111)
//                            .addHeader("Content-Type", "application/json")
//                          .addHeader("Cookie", ConstantAllocation.CAF_WEB_SESSION)
////                    .addHeader("Cookie", "caf_web_session="+caf_web_session)
//                            .build();
//                    Response response111 = client111.newCall(request111).execute();
//                    syslog.info(">>>>>>>>>>>>>>>>>>>>>>接口返回信息");
//                    syslog.info(">>>>>>>>>>>>>>>>>>>>>>"+response111.toString());
//                    if(response111.code()!=200){
//                        String returnDate = response111.body().string() + "";
//                        //请求失败；
//                        Map map = JSONUtils.readJson2Object(returnDate, Map.class);
//                        //throwException("接口问题:查询立库库存失败！,详细原因："+map.get("info"), -1);
//                    }else{
//                        String returnDate = response111.body().string() + "";
//                        Map map = JSONUtils.readJson2Object(returnDate, Map.class);
//                        if(!map.get("code").toString().equals("200")){
//                            //throwException("接口问题:查询立库库存失败！,详细原因："+map.get("info"), -1);
//                        }else{
//                            if(map.get("materialNumber")!=null){
//                                dgmomcomponentbatchorder.setLKKC(map.get("materialNumber").toString());
//                            }
//                        }
//                    }
//
//                    xpforList.add(dgmomcomponentbatchorder);
//                }
//            }
//            conn.commit();
//            return AjaxResult.success("查询成功！",xpforList);
//        } catch (BaseRuntimeException e) {
//            e.printStackTrace();
//            //异常时数据回滚
//            JDBCUtils.dataRollback(conn);
//            return AjaxResult.error(e.getAlterErrMessage());
//        } catch (Exception e) {
//            e.printStackTrace();
//            //异常时数据回滚
//            JDBCUtils.dataRollback(conn);
//            return AjaxResult.error(e.getLocalizedMessage());
//        } finally {
//            JDBCUtils.closeResource(conn, null, null);
//        }
//    }


    public AjaxResult zxpWlXq(DgMomComponentBatchOrder dgMomComponentBatchOrder111) {


        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            String caf_web_session = "";
            ServletRequestAttributes servletRequestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            HttpServletRequest request = servletRequestAttributes.getRequest();
            javax.servlet.http.Cookie[] cookies = request.getCookies();
            if (cookies != null && cookies.length > 0) {
                for (Cookie value : cookies) {
                    if ("caf_web_session".equals(value.getName())) {
                        caf_web_session = value.getValue();
                    }
                }
            }

            List<DgMomComponentBatchOrder> forList = new ArrayList<>();
            List<DgMomComponentBatchOrder> xpforList = new ArrayList<>();
            //查询指定小屏(AB)
            StringBuilder xpSql = AutomaticWeldingSql.findXpOrderLisByXpIDSqlIDs(dgMomComponentBatchOrder111);
            forList = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, xpSql.toString());
            if (forList != null && forList.size() > 0) {
                for (DgMomComponentBatchOrder dgMomComponentBatchOrder : forList) {
                    //根据工号，部件号，零件号，长度，查询接长形式;
                    DgMomFgmzdhewb dgMomFgmzdhewb = new DgMomFgmzdhewb();
                    dgMomFgmzdhewb.setJOBNUMBER(dgMomComponentBatchOrder.getMOMJOBNUMBER());
                    dgMomFgmzdhewb.setPARTSDRAWINGNUMBER(dgMomComponentBatchOrder.getMOMPARTSDRAWINGNUMBER());
                    dgMomFgmzdhewb.setCOMPONENTDRAWINGNUMBER(dgMomComponentBatchOrder.getDRAWING());

                    if (StringUtils.isNotEmpty(dgMomComponentBatchOrder.getMERGELENGTH())) {
                        dgMomComponentBatchOrder.setLENGTHNUM(new BigDecimal(dgMomComponentBatchOrder.getMERGELENGTH()));
                    }


                    dgMomFgmzdhewb.setTUBELENGTH(dgMomComponentBatchOrder.getLENGTHNUM());
                    //查询落料单自动焊表（工号，部件号，零件号，长度）
                    StringBuilder lldSql = AutomaticWeldingSql.findZdhLldSql(dgMomFgmzdhewb);
                    DgMomgllxlldzdh lldInfo = JDBCUtils.getInstance(conn, DgMomgllxlldzdh.class, lldSql.toString());
                    //查询拼法（工号，部件号，零件号，长度）
                    StringBuilder pfbInfoSql = AutomaticWeldingSql.findPfbInfo(dgMomFgmzdhewb);
                    DgMomgllxwlglljpfbmx fbb = JDBCUtils.getInstance(conn, DgMomgllxwlglljpfbmx.class, pfbInfoSql.toString());
                    if (fbb != null && fbb.getID() != null) {
                        //查询拼法明细；
                        StringBuilder pfbMxInfoSql = AutomaticWeldingSql.findPfMxbInfo(fbb);
                        List<DgMomgllxwlglljpfbmx> fbbMxList555 = JDBCUtils.getForList(conn, DgMomgllxwlglljpfbmx.class, pfbMxInfoSql.toString());
                        if (fbbMxList555 != null && fbbMxList555.size() > 0) {
                            StringBuilder jcxx = new StringBuilder("");
                            for (DgMomgllxwlglljpfbmx momgllxwlglljpfbmx : fbbMxList555) {
                                jcxx.append(momgllxwlglljpfbmx.getMOMLENGTH().intValue() + "+");
                            }
                            if (lldInfo != null && lldInfo.getMOMDATUMTERMINAL() != null && !lldInfo.getMOMDATUMTERMINAL().equals("")) {
                                if (lldInfo.getMOMDATUMTERMINAL().contains("左")) {
                                    dgMomComponentBatchOrder.setJCXS("左" + jcxx.substring(0, jcxx.length() - 1));
                                }
                                if (lldInfo.getMOMDATUMTERMINAL().contains("右")) {
                                    dgMomComponentBatchOrder.setJCXS(jcxx.substring(0, jcxx.length() - 1) + "右");
                                }
                            } else {
                                dgMomComponentBatchOrder.setJCXS(jcxx.substring(0, jcxx.length() - 1));
                            }
                        }
                    }

                }
                //按照材质，规格，长度，接长形式分组;
                for (DgMomComponentBatchOrder dgMomComponentBatchOrder : forList) {
                    StringBuilder zfcfz = new StringBuilder("");

                    if (dgMomComponentBatchOrder.getLENGTHNUM() == null) {
                        zfcfz.append("-");
                    } else {
                        zfcfz.append(dgMomComponentBatchOrder.getLENGTHNUM().toString());
                    }
                    if (StringUtils.isEmpty(dgMomComponentBatchOrder.getMATERIAL())) {
                        zfcfz.append("-");
                    } else {
                        zfcfz.append(dgMomComponentBatchOrder.getMATERIAL());
                    }
                    if (StringUtils.isEmpty(dgMomComponentBatchOrder.getSPECIFICATION())) {
                        zfcfz.append("-");
                    } else {
                        zfcfz.append(dgMomComponentBatchOrder.getSPECIFICATION());
                    }
                    if (StringUtils.isEmpty(dgMomComponentBatchOrder.getJCXS())) {
                        zfcfz.append("-");
                    } else {
                        zfcfz.append(dgMomComponentBatchOrder.getJCXS());
                    }
                    dgMomComponentBatchOrder.setZFCFZ(zfcfz.toString());
                }
                Map<String, List<DgMomComponentBatchOrder>> collect = forList.stream().collect(Collectors.groupingBy(DgMomComponentBatchOrder::getZFCFZ));
                for (String s : collect.keySet()) {
                    Integer sumGZ = 0;
                    List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList = collect.get(s);
                    for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList) {
                        BigDecimal qty1 = dgMomComponentBatchOrder.getTUBENUM();
                        BigDecimal qty2 = dgMomComponentBatchOrder.getQTY();
                        Double qty = MathUtil.multiply_2(qty1, qty2, 2);
                        if (qty != null) {
                            sumGZ += qty.intValue();
                        }
                    }
                    DgMomComponentBatchOrder dgmomcomponentbatchorder = new DgMomComponentBatchOrder();
                    dgmomcomponentbatchorder.setLENGTHNUM(dgMomComponentBatchOrderList.get(0).getLENGTHNUM());
                    dgmomcomponentbatchorder.setMATERIAL(dgMomComponentBatchOrderList.get(0).getMATERIAL());
                    dgmomcomponentbatchorder.setSPECIFICATION(dgMomComponentBatchOrderList.get(0).getSPECIFICATION());
                    dgmomcomponentbatchorder.setQTY(new BigDecimal(sumGZ));
                    dgmomcomponentbatchorder.setMOMJOBNUMBER(dgMomComponentBatchOrderList.get(0).getMOMJOBNUMBER());
                    dgmomcomponentbatchorder.setMOMPARTSDRAWINGNUMBER(dgMomComponentBatchOrderList.get(0).getMOMPARTSDRAWINGNUMBER());
                    dgmomcomponentbatchorder.setJCXS(dgMomComponentBatchOrderList.get(0).getJCXS());

                    Map<String, Object> requestMap = new HashMap<>();
                    requestMap.put("warehouseID", "");
                    requestMap.put("RackID", "");
                    requestMap.put("part_no", dgmomcomponentbatchorder.getMOMJOBNUMBER());
                    requestMap.put("part_drawing_no", dgmomcomponentbatchorder.getMOMPARTSDRAWINGNUMBER());
                    requestMap.put("component_no", "");
                    requestMap.put("material_quality", dgmomcomponentbatchorder.getMATERIAL());

                    requestMap.put("outside_diameter", Double.parseDouble(dgmomcomponentbatchorder.getSPECIFICATION().replace("φ", "").split("×")[0]));
                    requestMap.put("wall_thickness", Double.parseDouble(dgmomcomponentbatchorder.getSPECIFICATION().replace("φ", "").split("×")[1]));
                    requestMap.put("material_length", dgmomcomponentbatchorder.getLENGTHNUM().toString());
                    requestMap.put("material_reallength", "");
                    requestMap.put("splicing", "");
                    requestMap.put("pageSize", 10000);
                    requestMap.put("currentPage", 1);


                    //请求小蔓接口；
                    OkHttpClient client111 = new OkHttpClient().newBuilder().build();
                    MediaType mediaType111 = MediaType.parse("application/json");
                    RequestBody body111 = RequestBody.create(mediaType111, JSONUtils.map2Json(requestMap));
                    Request request111 = new Request.Builder()
                            .url(ConstantAllocation.JKADDRESS + "/api/dgmompt/dgmomgl/v1.0/systemIntegration/systemIntegrationService/getLKMainDataList")
                            .method("POST", body111)
                            .addHeader("Content-Type", "application/json")
//                          .addHeader("Cookie", ConstantAllocation.CAF_WEB_SESSION)
                            .addHeader("Cookie", "caf_web_session=" + caf_web_session)
                            .build();
                    Response response111 = client111.newCall(request111).execute();
                    syslog.info(">>>>>>>>>>>>>>>>>>>>>>接口返回信息");
                    syslog.info(">>>>>>>>>>>>>>>>>>>>>>" + response111.toString());
                    if (response111.code() != 200) {
                        String returnDate = response111.body().string() + "";
                        //请求失败；
                        Map map = JSONUtils.readJson2Object(returnDate, Map.class);
                        //throwException("接口问题:查询立库库存失败！,详细原因："+map.get("info"), -1);
                    } else {
                        String returnDate = response111.body().string() + "";
                        Map map = JSONUtils.readJson2Object(returnDate, Map.class);
                        if (!map.get("code").toString().equals("200")) {
                            //throwException("接口问题:查询立库库存失败！,详细原因："+map.get("info"), -1);
                        } else {
                            if (map.get("materialNumber") != null) {
                                dgmomcomponentbatchorder.setLKKC(map.get("materialNumber").toString());
                            }
                        }
                    }

                    xpforList.add(dgmomcomponentbatchorder);
                }
            }
            conn.commit();
            return AjaxResult.success("查询成功！", xpforList);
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


    public AjaxResult zTxpWlXq(DgMomComponentBatchOrder dgMomComponentBatchOrder111) {


        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            String caf_web_session = "";
            ServletRequestAttributes servletRequestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            HttpServletRequest request = servletRequestAttributes.getRequest();
            javax.servlet.http.Cookie[] cookies = request.getCookies();
            if (cookies != null && cookies.length > 0) {
                for (Cookie value : cookies) {
                    if ("caf_web_session".equals(value.getName())) {
                        caf_web_session = value.getValue();
                    }
                }
            }

            List<DgMomComponentBatchOrder> forList = new ArrayList<>();
            List<DgMomComponentBatchOrder> xpforList = new ArrayList<>();
            //查询指定小屏(AB)
            StringBuilder xpSql = AutomaticWeldingSql.findAllXpOrderLisByXpIDSqlIDs(dgMomComponentBatchOrder111);
            forList = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, xpSql.toString());
            if (forList != null && forList.size() > 0) {
                for (DgMomComponentBatchOrder dgMomComponentBatchOrder : forList) {
                    //根据工号，部件号，零件号，长度，查询接长形式;
                    DgMomFgmzdhewb dgMomFgmzdhewb = new DgMomFgmzdhewb();
                    dgMomFgmzdhewb.setJOBNUMBER(dgMomComponentBatchOrder.getMOMJOBNUMBER());
                    dgMomFgmzdhewb.setPARTSDRAWINGNUMBER(dgMomComponentBatchOrder.getMOMPARTSDRAWINGNUMBER());
                    dgMomFgmzdhewb.setCOMPONENTDRAWINGNUMBER(dgMomComponentBatchOrder.getDRAWING());

                    if (StringUtils.isNotEmpty(dgMomComponentBatchOrder.getMERGELENGTH())) {
                        dgMomComponentBatchOrder.setLENGTHNUM(new BigDecimal(dgMomComponentBatchOrder.getMERGELENGTH()));
                    }


                    dgMomFgmzdhewb.setTUBELENGTH(dgMomComponentBatchOrder.getLENGTHNUM());
                    //查询落料单自动焊表（工号，部件号，零件号，长度）
                    StringBuilder lldSql = AutomaticWeldingSql.findZdhLldSql(dgMomFgmzdhewb);
                    DgMomgllxlldzdh lldInfo = JDBCUtils.getInstance(conn, DgMomgllxlldzdh.class, lldSql.toString());
                    //查询拼法（工号，部件号，零件号，长度）
                    StringBuilder pfbInfoSql = AutomaticWeldingSql.findPfbInfo(dgMomFgmzdhewb);
                    DgMomgllxwlglljpfbmx fbb = JDBCUtils.getInstance(conn, DgMomgllxwlglljpfbmx.class, pfbInfoSql.toString());
                    if (fbb != null && fbb.getID() != null) {
                        //查询拼法明细；
                        StringBuilder pfbMxInfoSql = AutomaticWeldingSql.findPfMxbInfo(fbb);
                        List<DgMomgllxwlglljpfbmx> fbbMxList555 = JDBCUtils.getForList(conn, DgMomgllxwlglljpfbmx.class, pfbMxInfoSql.toString());
                        if (fbbMxList555 != null && fbbMxList555.size() > 0) {
                            StringBuilder jcxx = new StringBuilder("");
                            for (DgMomgllxwlglljpfbmx momgllxwlglljpfbmx : fbbMxList555) {
                                jcxx.append(momgllxwlglljpfbmx.getMOMLENGTH().doubleValue() + "+");
                            }
                            if (lldInfo != null && lldInfo.getMOMDATUMTERMINAL() != null && !lldInfo.getMOMDATUMTERMINAL().equals("")) {
                                if (lldInfo.getMOMDATUMTERMINAL().contains("左")) {
                                    dgMomComponentBatchOrder.setJCXS("左" + jcxx.substring(0, jcxx.length() - 1));
                                }
                                if (lldInfo.getMOMDATUMTERMINAL().contains("右")) {
                                    dgMomComponentBatchOrder.setJCXS(jcxx.substring(0, jcxx.length() - 1) + "右");
                                }
                            } else {
                                dgMomComponentBatchOrder.setJCXS(jcxx.substring(0, jcxx.length() - 1));
                            }
                        }
                    }

                }
                //按照材质，规格，长度，接长形式分组;
                for (DgMomComponentBatchOrder dgMomComponentBatchOrder : forList) {
                    StringBuilder zfcfz = new StringBuilder("");

                    if (dgMomComponentBatchOrder.getLENGTHNUM() == null) {
                        zfcfz.append("-");
                    } else {
                        zfcfz.append(dgMomComponentBatchOrder.getLENGTHNUM().toString());
                    }
                    if (StringUtils.isEmpty(dgMomComponentBatchOrder.getMATERIAL())) {
                        zfcfz.append("-");
                    } else {
                        zfcfz.append(dgMomComponentBatchOrder.getMATERIAL());
                    }
                    if (StringUtils.isEmpty(dgMomComponentBatchOrder.getSPECIFICATION())) {
                        zfcfz.append("-");
                    } else {
                        zfcfz.append(dgMomComponentBatchOrder.getSPECIFICATION());
                    }
                    if (StringUtils.isEmpty(dgMomComponentBatchOrder.getJCXS())) {
                        zfcfz.append("-");
                    } else {
                        zfcfz.append(dgMomComponentBatchOrder.getJCXS());
                    }
                    dgMomComponentBatchOrder.setZFCFZ(zfcfz.toString());
                }
                Map<String, List<DgMomComponentBatchOrder>> collect = forList.stream().collect(Collectors.groupingBy(DgMomComponentBatchOrder::getZFCFZ));
                for (String s : collect.keySet()) {
                    Integer sumGZ = 0;
                    List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList = collect.get(s);
                    for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList) {
                        BigDecimal qty1 = dgMomComponentBatchOrder.getTUBENUM();
                        BigDecimal qty2 = dgMomComponentBatchOrder.getQTY();
                        Double qty = MathUtil.multiply_2(qty1, qty2, 2);
                        if (qty != null) {
                            sumGZ += qty.intValue();
                        }
                    }
                    DgMomComponentBatchOrder dgmomcomponentbatchorder = new DgMomComponentBatchOrder();
                    dgmomcomponentbatchorder.setLENGTHNUM(dgMomComponentBatchOrderList.get(0).getLENGTHNUM());
                    dgmomcomponentbatchorder.setMATERIAL(dgMomComponentBatchOrderList.get(0).getMATERIAL());
                    dgmomcomponentbatchorder.setSPECIFICATION(dgMomComponentBatchOrderList.get(0).getSPECIFICATION());
                    dgmomcomponentbatchorder.setQTY(new BigDecimal(sumGZ));
                    dgmomcomponentbatchorder.setMOMJOBNUMBER(dgMomComponentBatchOrderList.get(0).getMOMJOBNUMBER());
                    dgmomcomponentbatchorder.setMOMPARTSDRAWINGNUMBER(dgMomComponentBatchOrderList.get(0).getMOMPARTSDRAWINGNUMBER());
                    dgmomcomponentbatchorder.setJCXS(dgMomComponentBatchOrderList.get(0).getJCXS());

                    Map<String, Object> requestMap = new HashMap<>();
                    requestMap.put("warehouseID", "");
                    requestMap.put("RackID", "");
                    requestMap.put("part_no", dgmomcomponentbatchorder.getMOMJOBNUMBER());
                    requestMap.put("part_drawing_no", dgmomcomponentbatchorder.getMOMPARTSDRAWINGNUMBER());
                    requestMap.put("component_no", "");
                    requestMap.put("material_quality", dgmomcomponentbatchorder.getMATERIAL());

                    requestMap.put("outside_diameter", Double.parseDouble(dgmomcomponentbatchorder.getSPECIFICATION().replace("φ", "").split("×")[0]));
                    requestMap.put("wall_thickness", Double.parseDouble(dgmomcomponentbatchorder.getSPECIFICATION().replace("φ", "").split("×")[1]));
                    requestMap.put("material_length", dgmomcomponentbatchorder.getLENGTHNUM().toString());
                    requestMap.put("material_reallength", "");
                    requestMap.put("splicing", "");
                    requestMap.put("pageSize", 10000);
                    requestMap.put("currentPage", 1);


                    //请求小蔓接口；
                    OkHttpClient client111 = new OkHttpClient().newBuilder().build();
                    MediaType mediaType111 = MediaType.parse("application/json");
                    RequestBody body111 = RequestBody.create(mediaType111, JSONUtils.map2Json(requestMap));
                    Request request111 = new Request.Builder()
                            .url(ConstantAllocation.JKADDRESS + "/api/dgmompt/dgmomgl/v1.0/systemIntegration/systemIntegrationService/getLKMainDataList")
                            .method("POST", body111)
                            .addHeader("Content-Type", "application/json")
//                          .addHeader("Cookie", ConstantAllocation.CAF_WEB_SESSION)
                            .addHeader("Cookie", "caf_web_session=" + caf_web_session)
                            .build();
                    Response response111 = client111.newCall(request111).execute();
                    syslog.info(">>>>>>>>>>>>>>>>>>>>>>接口返回信息");
                    syslog.info(">>>>>>>>>>>>>>>>>>>>>>" + response111.toString());
                    if (response111.code() != 200) {
                        String returnDate = response111.body().string() + "";
                        //请求失败；
                        Map map = JSONUtils.readJson2Object(returnDate, Map.class);
                        //throwException("接口问题:查询立库库存失败！,详细原因："+map.get("info"), -1);
                    } else {
                        String returnDate = response111.body().string() + "";
                        Map map = JSONUtils.readJson2Object(returnDate, Map.class);
                        if (!map.get("code").toString().equals("200")) {
                            //throwException("接口问题:查询立库库存失败！,详细原因："+map.get("info"), -1);
                        } else {
                            if (map.get("materialNumber") != null) {
                                dgmomcomponentbatchorder.setLKKC(map.get("materialNumber").toString());
                            }
                        }
                    }

                    xpforList.add(dgmomcomponentbatchorder);
                }
            }
            conn.commit();
            return AjaxResult.success("查询成功！", xpforList);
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
     * 计划转跨
     * 将BC跨的数据转成AB跨数据
     */
    public AjaxResult automaticWeldingZk(List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //参数校验；
            if (dgMomComponentBatchOrderList == null || dgMomComponentBatchOrderList.size() == 0) {
                throwException("请求参数为空!!!", -1);
            }
            String kua = "AB";


            //更新下发情况；
            StringBuilder updateSCGL = AutomaticWeldingSql.updateSCGLSqlK(dgMomComponentBatchOrderList.get(0).getPARTORDERPLANID(), "2", kua);
            int update111 = JDBCUtils.update(conn, updateSCGL.toString());
            if (update111 == 0) {
                throwException("更新生产管理表SQL异常！", -1);
            }


            //执行更新操作;
            for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList) {
                dgMomComponentBatchOrder.setENDDATESTR(dgMomComponentBatchOrder.getENDDATE());
                //更新管屏=================
                StringBuilder updateSQL = AutomaticWeldingSql.updateScFpbSql111(dgMomComponentBatchOrder, kua);
                int update = JDBCUtils.update(conn, updateSQL.toString());
                if (update == 0) {
                    throwException("更新分批订单SQL异常！", -1);
                }
                //更新次大屏和次次大屏及小屏数据=================
                StringBuilder gpAndCdpAndXpOrderSql = AutomaticWeldingSql.findGpAndCdpAndXpOrderSqlAll111(dgMomComponentBatchOrder);
                List<DgMomComponentBatchOrder> zdhList = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, gpAndCdpAndXpOrderSql.toString());
                if (zdhList != null && zdhList.size() > 0) {
                    for (DgMomComponentBatchOrder momComponentBatchOrder : zdhList) {
                        momComponentBatchOrder.setENDDATESTR(dgMomComponentBatchOrder.getENDDATE());
                        StringBuilder updateSQL1 = AutomaticWeldingSql.updateScFpbSql111(momComponentBatchOrder, kua);
                        int update1 = JDBCUtils.update(conn, updateSQL1.toString());
                        if (update1 == 0) {
                            throwException("更新分批订单SQL异常！", -1);
                        }
                    }
                }
            }

            Map<String, List<String>> zdhTaskIdMap = new HashMap<>();



            //判断该任务是否做了BC跨的班计划，如果没有做，自动做班计划；
            //如果做了，把自动焊任务绑定的跨坐下更新；
            for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList) {
                List<String> gpAndXplist = new ArrayList<>();
                StringBuilder gpAndCdpAndXpOrderSql = AutomaticWeldingSql.findGpAndCdpAndXpOrderSqlAll111(dgMomComponentBatchOrder);
                List<DgMomComponentBatchOrder> zdhList = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class, gpAndCdpAndXpOrderSql.toString());
                if (zdhList != null && zdhList.size() > 0) {
                    List<String> collect = zdhList.stream().map(DgMomComponentBatchOrder::getID).collect(Collectors.toList());
                    gpAndXplist.addAll(collect);
                }
                //根据分批订单ID，查询自动焊任务；
                StringBuilder zdhFindByBatchOrderId = AutomaticWeldingSql.zdhFindByBatchOrderId(gpAndXplist);
                List<DgMomComponentBatchOrder> zdhList_temp = JDBCUtils.getForList(conn, DgMomComponentBatchOrder.class,
                        zdhFindByBatchOrderId.toString());
                if (zdhList_temp == null || zdhList_temp.size() == 0) {
                    //未做自动焊任务；
                    //系统走自动焊任务的生存逻辑
                    //生成自动任务;
                    List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList_clh = new ArrayList<>();

                    for (DgMomComponentBatchOrder dgMomComponentBatchOrderzzzz : zdhList) {
                        //开始时间
                        dgMomComponentBatchOrderzzzz.setBEGINDATE(timeFormat.format(new Date()));
                        if (dgMomComponentBatchOrderzzzz.getLJLB().equals("次大屏")) {
                            //次大屏一次只能下发1个；
                            int i = dgMomComponentBatchOrderzzzz.getQTY().intValue();
                            for (int j = 0; j < i; j++) {
                                DgMomComponentBatchOrder dgMomComponentBatchOrder_temp = new DgMomComponentBatchOrder();
                                BeanUtils.copyProperties(dgMomComponentBatchOrderzzzz, dgMomComponentBatchOrder_temp);
                                dgMomComponentBatchOrder_temp.setBCXFNUBER("1");
                                dgMomComponentBatchOrder_temp.setMOMBY6("" + j);
                                dgMomComponentBatchOrderList_clh.add(dgMomComponentBatchOrder_temp);
                            }
                        } else {

                            if (dgMomComponentBatchOrderzzzz.getLJLB().equals("小屏") && dgMomComponentBatchOrderzzzz.getMOMLEVELCODECJ().length() == 8) {
                                //小屏一次只能下发1个；
                                int i = dgMomComponentBatchOrderzzzz.getQTY().intValue();
                                for (int j = 0; j < i; j++) {
                                    DgMomComponentBatchOrder dgMomComponentBatchOrder_temp = new DgMomComponentBatchOrder();
                                    BeanUtils.copyProperties(dgMomComponentBatchOrderzzzz, dgMomComponentBatchOrder_temp);
                                    dgMomComponentBatchOrder_temp.setBCXFNUBER("1");
                                    dgMomComponentBatchOrder_temp.setMOMBY6("" + j);
                                    dgMomComponentBatchOrderList_clh.add(dgMomComponentBatchOrder_temp);
                                }
                            } else {

                                DgMomComponentBatchOrder dgMomComponentBatchOrder_temp = new DgMomComponentBatchOrder();
                                BeanUtils.copyProperties(dgMomComponentBatchOrderzzzz, dgMomComponentBatchOrder_temp);
                                dgMomComponentBatchOrder_temp.setBCXFNUBER(dgMomComponentBatchOrderzzzz.getQTY().toString());
                                dgMomComponentBatchOrder_temp.setMOMBY6("" + 0);
                                dgMomComponentBatchOrderList_clh.add(dgMomComponentBatchOrder_temp);

                            }
                        }

                    }


                    for (DgMomComponentBatchOrder dgMomComponentBatchOrder3333 : dgMomComponentBatchOrderList_clh) {
                        //生成自动焊任务=========
                        DgMomFgmzdhewb dgMomFgmzdhewb = new DgMomFgmzdhewb();
                        dgMomFgmzdhewb.setID(UUID.randomUUID().toString());
                        dgMomFgmzdhewb.setMOMCOMPONENTORDERID(dgMomComponentBatchOrder3333.getID());  //次大屏，小屏，订单分批id
                        dgMomFgmzdhewb.setMOMDATASTATE("0");
                        dgMomFgmzdhewb.setMOMDEMANDQTY(dgMomComponentBatchOrder3333.getBCXFNUBER());
                        dgMomFgmzdhewb.setMOMDISPATCHINGGROUP(dgMomComponentBatchOrder3333.getWORKGROUPID());
                        dgMomFgmzdhewb.setMOMLEADTIME(dgMomComponentBatchOrder3333.getENDDATESTR());
                        dgMomFgmzdhewb.setMOMPLANSTARTTIME(dgMomComponentBatchOrder3333.getBEGINDATE());
                        dgMomFgmzdhewb.setMOMPARTORDERID(dgMomComponentBatchOrder3333.getPARTORDERPLANID());
                        dgMomFgmzdhewb.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
                        dgMomFgmzdhewb.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
                        dgMomFgmzdhewb.setWORKCENTER("AB");
                        //下发设备
                        dgMomFgmzdhewb.setMOMBY10(dgMomComponentBatchOrder3333.getDEVICETYPEID());
                        dgMomFgmzdhewb.setMOMBY9(dgMomComponentBatchOrder3333.getLJLB());

                        dgMomFgmzdhewb.setMOMBY6(dgMomComponentBatchOrder.getMOMBY6());


                        dgMomFgmzdhewb.setMOMCOMPONENTORDERIDP(dgMomComponentBatchOrder3333.getCOMPONENTORDERID());


                        StringBuilder saveZdhSql = AutomaticWeldingSql.toSaveZdhSql(dgMomFgmzdhewb);
                        int update1 = JDBCUtils.update(conn, saveZdhSql.toString(),
                                dgMomFgmzdhewb.getID(), dgMomFgmzdhewb.getMOMCOMPONENTORDERID(), dgMomFgmzdhewb.getMOMDATASTATE(),
                                dgMomFgmzdhewb.getMOMDEMANDQTY(), dgMomFgmzdhewb.getMOMDISPATCHINGGROUP(), dgMomFgmzdhewb.getMOMLEADTIME(),
                                dgMomFgmzdhewb.getMOMPARTORDERID(), dgMomFgmzdhewb.getMOMPLANSTARTTIME(), dgMomFgmzdhewb.getMOMCREATEEDIT_CREATEDBY(),
                                dgMomFgmzdhewb.getMOMCREATEEDIT_CREATEDON(), dgMomFgmzdhewb.getMOMBY10(), dgMomFgmzdhewb.getMOMBY9(), dgMomFgmzdhewb.getWORKCENTER(), dgMomFgmzdhewb.getMOMCOMPONENTORDERIDP(), dgMomFgmzdhewb.getMOMBY6());
                        if (update1 == 0) {
                            throwException("生成自动焊任务生成失败,SQL异常！", -1);
                        }

                        //自动焊任务ID
                        dgMomComponentBatchOrder3333.setZDHTASKID(dgMomFgmzdhewb.getID());

//                        它的结构可以理解成这样：
//                        {
//                            "订单分批ID1": ["自动焊任务ID1", "自动焊任务ID2"],
//                            "订单分批ID2": ["自动焊任务ID3"]
//                        }
                        List<String> zdhTaskIdList = zdhTaskIdMap.computeIfAbsent(dgMomComponentBatchOrder3333.getID(), key -> new ArrayList<>());
                        zdhTaskIdList.add(dgMomFgmzdhewb.getID());



                        //更新订单分批数据（派发数量）
                        StringBuilder cdpAndXpSql = AutomaticWeldingSql.findCdpAndXpSql(dgMomComponentBatchOrder3333);
                        DgMomComponentBatchOrder dgMomComponentBatchOrder222 = JDBCUtils.getInstance(conn, DgMomComponentBatchOrder.class, cdpAndXpSql.toString());
                        String momby8 = dgMomComponentBatchOrder222.getMOMBY8();
                        int momby88 = Integer.parseInt(momby8) + Integer.parseInt(dgMomComponentBatchOrder3333.getBCXFNUBER());
                        if (dgMomComponentBatchOrder222.getQTY().intValue() < momby88) {
                            throwException("不可超额下发！！！", -1);
                        }
                        dgMomComponentBatchOrder222.setMOMBY8(momby88 + "");
                        //更新分批订单；
                        StringBuilder updateCdpSql = AutomaticWeldingSql.updateCdpSql();
                        int update222 = JDBCUtils.update(conn, updateCdpSql.toString(), dgMomComponentBatchOrder222.getMOMBY8(), dgMomComponentBatchOrder222.getID());
                        if (update222 == 0) {
                            throwException("更新累计下发数量SQL异常！", -1);
                        }
                    }

                } else if (gpAndXplist.size() == zdhList_temp.size()) {
                    //已全部做了自动焊班计划，需要更新自动焊任务的跨名；
                    StringBuilder updateZDHList = AutomaticWeldingSql.updateZDHList(zdhList_temp);
                    int update = JDBCUtils.update(conn, updateZDHList.toString());
                    if (update == 0) {
                        throwException("自动焊更新自动焊任务SQL异常！", -1);
                    }
                } else if (gpAndXplist.size() > zdhList_temp.size()) {
                    throwException("请将该管屏【" + dgMomComponentBatchOrder.getCOMDRAWING() + "】，手动编制完成其自动焊班计划", -1);
                }
            }


            /////////////////////////////////////////////////////////////////////////////////////////////////////////////
            //自动下发班计划;
            //查询次大屏和小屏订单；
            String sql_zd = "";
            for (DgMomComponentBatchOrder dgMomComponentBatchOrder : dgMomComponentBatchOrderList) {
                String momlevelcodecj = dgMomComponentBatchOrder.getMOMLEVELCODECJ();
                sql_zd += " batch.MOMLEVELCODECJ LIKE '" + momlevelcodecj + "%' or";
            }
            sql_zd = sql_zd.substring(0, sql_zd.length() - 2);
            StringBuilder sql = AutomaticWeldingSql.findGpAndCdpAndXpOrderSql222(dgMomComponentBatchOrderList.get(0).getPARTORDERPLANID(), sql_zd);
            List<DgMomComponentBatchOrder> forLists = JDBCUtils.getForLists(conn, DgMomComponentBatchOrder.class, sql.toString());
            if (forLists != null && forLists.size() > 0) {
                List<DgMomComponentBatchOrder> dgMomComponentBatchOrderList999 = new ArrayList<>();

                for (DgMomComponentBatchOrder dgMomComponentBatchOrderzzzz : forLists) {
                    //开始时间
                    dgMomComponentBatchOrderzzzz.setBEGINDATE(timeFormat.format(new Date()));
                    dgMomComponentBatchOrderzzzz.setBCXFNUBER(dgMomComponentBatchOrderzzzz.getQTY().toString());
                    dgMomComponentBatchOrderList999.add(dgMomComponentBatchOrderzzzz);
                }

                //数据去重；
                List<DispatchOrderSettleAccount> pgdList = new ArrayList<>();
                //List<String> collect = dgMomComponentBatchOrderList.stream().map(DgMomComponentBatchOrder::getID).collect(Collectors.toList());
                //根据分批生产订单ID，查询派工单;
                for (DgMomComponentBatchOrder dgmomcomponentbatchorder : dgMomComponentBatchOrderList999) {
                    String s = dgmomcomponentbatchorder.getID();
                    //信息校验
                    //============查询分批生产订单信息====================
                    StringBuilder scddfpSql = AutomaticWeldingSql.findFpScddOrderListSql(s);
                    DgMomComponentBatchOrder dgMomComponentBatchOrder_temp = JDBCUtils.getInstance(conn, DgMomComponentBatchOrder.class, scddfpSql.toString());
                    //判断该生产订单是否做过班计划;如果已做，跳过，否则向下执行;
                    StringBuilder sql1 = AssemblyPlanSql.findDispatchOrderByID();
                    List<DispatchOrderSettleAccount> forList111 = JDBCUtils.getForList(conn, DispatchOrderSettleAccount.class, sql1.toString(), s);
                    if (forList111 == null || forList111.size() == 0) {
                        //没有派工单；
                        throwException("工号:【" + dgMomComponentBatchOrder_temp.getMOMJOBNUMBER() + "】," +
                                "部件号：【" + dgMomComponentBatchOrder_temp.getMOMPARTSDRAWINGNUMBER() + "】," +
                                "零件图号：【" + dgMomComponentBatchOrder_temp.getDRAWING() + "】," +
                                "没有派工单，无法下发班计划", -1);
                    }
                    //封装派工单ID
                    for (DispatchOrderSettleAccount dispatchOrderSettleAccount : forList111) {
                        dispatchOrderSettleAccount.setBCXFNUBER(dgmomcomponentbatchorder.getBCXFNUBER());
                        dispatchOrderSettleAccount.setENDDATESTR(dgmomcomponentbatchorder.getENDDATESTR());
                        dispatchOrderSettleAccount.setBEGINDATE(dgmomcomponentbatchorder.getBEGINDATE());
                        dispatchOrderSettleAccount.setDEVICETYPEID(dgmomcomponentbatchorder.getDEVICETYPEID());
                        List<String> zdhTaskIdList = zdhTaskIdMap.get(dgmomcomponentbatchorder.getID());
                        if (zdhTaskIdList != null && zdhTaskIdList.size() > 0) {
                            dispatchOrderSettleAccount.setZDHTASKID(String.join(",", zdhTaskIdList));
                        }


                    }
                    pgdList.addAll(forList111);
                }
                //==========================================触发生成派工单明细===================================
                SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
                List<Map<String, Object>> reqparam = new ArrayList<>();
                for (DispatchOrderSettleAccount dispatchorder : pgdList) {
                    //查询派工单信息;
                    StringBuilder findPgdInfo = AutomaticWeldingSql.findPgdInfo(dispatchorder.getID());
                    DgMomDispatchOrder instance = JDBCUtils.getInstance(conn, DgMomDispatchOrder.class, findPgdInfo.toString());
                    Map<String, Object> dispatchOrder = new HashMap<>();
                    dispatchOrder.put("teamId", instance.getWORKGROUPID());                     //班组
                    dispatchOrder.put("planBeginDate", dispatchorder.getBEGINDATE().substring(0, 10));
                    dispatchOrder.put("planEndDate", dispatchorder.getENDDATESTR().substring(0, 10));
                    dispatchOrder.put("teamPlanQty", Integer.parseInt(dispatchorder.getBCXFNUBER()));
                    dispatchOrder.put("teamClassesId", "66a26732-4a49-4915-8374-a64808b1f677"); //班次
                    dispatchOrder.put("processRemark", "装配计划下发自动生成班计划");
                    dispatchOrder.put("devicetypeId", dispatchorder.getDEVICETYPEID());
                    dispatchOrder.put("zdhTaskId", dispatchorder.getZDHTASKID());
                    dispatchOrder.put("id", instance.getID());
                    Map<String, String> wl = new HashMap<>();
                    wl.put("materialId", instance.getMATERIALID());
                    dispatchOrder.put("materialSpecification", wl);
                    reqparam.add(dispatchOrder);
                }
                Map<String, Object> zzparam111 = new HashMap<>();
                zzparam111.put("finishTeamPlanReqData", reqparam);
                String list2Json111 = JSONUtils.map2Json(zzparam111);
                syslog.info(">>>>>>>>>>>>>>>>>>>>>>请求接口参数");
                syslog.info(">>>>>>>>>>>>>>>>>>>>>>" + list2Json111);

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
            return AjaxResult.error(e.getLocalizedMessage());
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }


    /**
     * 定时补绑历史派工单明细的自动焊任务ID。
     *
     * <p>历史数据中，装配计划下发自动生成的派工单明细可能存在 ZDHTASKID 为空的情况。
     * 这里通过派工单明细、派工单、生产订单分批表和自动焊任务表关联，直接查出派工单明细ID
     * 以及对应的自动焊任务ID，并将匹配到的自动焊任务ID回写到派工单明细表。</p>
     */
    //@Scheduled(cron = "0 */10 * * * ?")
    //@Scheduled(fixedRate = 1000 * 60 * 60 * 2)
    public void repairDispatchOrderDetailZdhTaskId() {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            // 直接查询需要补绑的派工单明细ID和对应的自动焊任务ID。
            StringBuilder findNeedRepairSql = AutomaticWeldingSql.findNeedRepairDispatchOrderDetailZdhTaskIdSql();
            List<DispatchOrderSettleAccount> dispatchOrderDetailList = JDBCUtils.getForList(conn, DispatchOrderSettleAccount.class, findNeedRepairSql.toString());
            if (dispatchOrderDetailList == null || dispatchOrderDetailList.size() == 0) {
                conn.commit();
                return;
            }

            Map<String, List<DispatchOrderSettleAccount>> dispatchOrderDetailMap = dispatchOrderDetailList.stream().collect(Collectors.groupingBy(DispatchOrderSettleAccount::getID));
            for (String dispatchOrderDetailId : dispatchOrderDetailMap.keySet()) {
                // 同一个派工单明细可能匹配多个自动焊任务，按逗号拼接后写入派工单明细。
                String zdhTaskIds = dispatchOrderDetailMap.get(dispatchOrderDetailId).stream()
                        .map(DispatchOrderSettleAccount::getZDHTASKID)
                        .collect(Collectors.joining(","));
                StringBuilder updateDispatchOrderDetailSql = AutomaticWeldingSql.updateDispatchOrderDetailZdhTaskIdSql();
                JDBCUtils.update(conn, updateDispatchOrderDetailSql.toString(), zdhTaskIds, dispatchOrderDetailId);
            }
            conn.commit();
        } catch (Exception e) {
            syslog.error("补绑派工单明细自动焊任务ID失败", e);
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(conn, null, null);
        }
    }

}
