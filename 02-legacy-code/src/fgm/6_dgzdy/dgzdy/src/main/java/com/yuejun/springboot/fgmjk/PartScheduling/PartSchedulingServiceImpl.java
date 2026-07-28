package com.yuejun.springboot.fgmjk.PartScheduling;

import com.yuejun.springboot.fgmjk.ConstantAllocation;
import com.yuejun.springboot.fgmjk.layoutApprove.DgMomPtLxwlglljpfb;
import com.yuejun.springboot.fgmjk.layoutApprove.DgMomPtLxwlglljpfbmx;
import com.yuejun.springboot.fgmjk.layoutApprove.LayoutApprove;
import com.yuejun.springboot.fgmjk.util.*;
import com.yuejun.springboot.nettyserver.PushMsgService;
import okhttp3.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Service
public class PartSchedulingServiceImpl {


    private static final Logger syslog = LoggerFactory.getLogger(PartSchedulingServiceImpl.class);
    @Autowired
    private PushMsgService pushmsgservice;

    public AjaxResult queryJobNumber(LayoutApprove layoutApprove) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //查询工号；
            StringBuilder findPartPlanSql = PartSchedulingSql.findPardPlanSql();
            List<LayoutApprove> partPlanList = JDBCUtils.getForList(conn, LayoutApprove.class, findPartPlanSql.toString());
            conn.commit();
            return AjaxResult.success(partPlanList);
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


    public AjaxResult queryPartNumber(LayoutApprove layoutApprove) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //根据排料主表，查询工号；
            StringBuilder findPartPlanSql = PartSchedulingSql.findPardPlanInfoSql(layoutApprove.getMOMJOBNUMBER());
            List<LayoutApprove> partPlanList = JDBCUtils.getForList(conn, LayoutApprove.class, findPartPlanSql.toString());
            conn.commit();
            return AjaxResult.success(partPlanList);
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
     * 查询部件计划；
     */
    public AjaxResult findPartPlanList(DgMomPartPlanInfo dgMomPartPlanInfo) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = PartSchedulingSql.findPartPlanListSql(dgMomPartPlanInfo);
            List<DgMomPartPlanInfo> partPlanList = JDBCUtils.getForList(conn, DgMomPartPlanInfo.class, StringUtils.getPageSqlByOracle(sql.toString(), 80, 1).toString());
            if(partPlanList != null && partPlanList.size() > 0){
                for (DgMomPartPlanInfo momPartPlanInfo : partPlanList) {
                    //查询排料主表
                    StringBuilder plJlSql = PartSchedulingSql.findPlJlSql(momPartPlanInfo.getID());
                    DgMomPartPlanInfo instance = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, plJlSql.toString());
                    if(instance != null && instance.getID() != null){
                        String mompljlid = instance.getID();
                        //倒角头数 djnumber
                        int djnumber = 0;
                        //左倒角
                        StringBuilder zgjsSql = PartSchedulingSql.findZdjOrderListSql(mompljlid,"MOMLEFTCHAMFER");
                        DgMomPartPlanInfo instance1 = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, zgjsSql.toString());
                        if(instance1 != null && instance1.getQTY() != null){
                            djnumber += instance1.getQTY().intValue();
                        }
                        //右倒角
                        StringBuilder ygjsSql = PartSchedulingSql.findZdjOrderListSql(mompljlid,"MOMRIGHTCHAMFER");
                        DgMomPartPlanInfo instance2 = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, ygjsSql.toString());
                        if(instance2 != null && instance2.getQTY() != null){
                            djnumber += instance2.getQTY().intValue();
                        }
                        momPartPlanInfo.setDJNUMBER(new BigDecimal(djnumber));
                        //====================================================================================================
                        //磨光头数 mgnumber
                        int mgnumber = 0;
                        //左磨光
                        StringBuilder zmgsSql = PartSchedulingSql.findZdjOrderListSql(mompljlid,"MOMLEFTPOLISH");
                        DgMomPartPlanInfo instance3 = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, zmgsSql.toString());
                        if(instance3 != null && instance3.getQTY() != null){
                            mgnumber += instance3.getQTY().intValue();
                        }
                        //右磨光
                        StringBuilder ymgsSql = PartSchedulingSql.findZdjOrderListSql(mompljlid,"MOMRIGHTPOLISH");
                        DgMomPartPlanInfo instance4 = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, ymgsSql.toString());
                        if(instance4 != null && instance4.getQTY() != null){
                            mgnumber += instance4.getQTY().intValue();
                        }
                        momPartPlanInfo.setMGNUMBER(new BigDecimal(mgnumber));
                        //====================================================================================================
                        //机焊头数 jhnumber
                        int jhnumber = 0;
//                        //左焊口
//                        StringBuilder zjhsSql = PartSchedulingSql.findZdjOrderListSql(mompljlid,"MOMLEFTWELD");
//                        DgMomPartPlanInfo instance5 = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, zjhsSql.toString());
//                        if(instance5 != null && instance5.getQTY() != null){
//                            jhnumber += instance5.getQTY().intValue();
//                        }
                        //右焊口
                        StringBuilder yjhsSql = PartSchedulingSql.findZdjOrderListSql(mompljlid,"MOMRIGHTWELD");
                        DgMomPartPlanInfo instance6 = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, yjhsSql.toString());
                        if(instance6 != null && instance6.getQTY() != null){
                            jhnumber += instance6.getQTY().intValue();
                        }
                        momPartPlanInfo.setJHNUMBER(new BigDecimal(jhnumber));

                        //切管头数 qgnumber
                        int qgnumber = 0;
                        StringBuilder qgsSql = PartSchedulingSql.findWgOrderListSql(mompljlid);
                        DgMomPartPlanInfo instance7 = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, qgsSql.toString());
                        if(instance7 != null && instance7.getQTY() != null){
                            qgnumber += instance7.getQTY().intValue();
                        }
                        momPartPlanInfo.setQGNUMBER(new BigDecimal(qgnumber));

                        //弯管头数 wgnumber
                        int wgnumber = 0;
                        StringBuilder wgtsSql = PartSchedulingSql.findWgtsOrderListSql(mompljlid);
                        DgMomPartPlanInfo instance8 = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, wgtsSql.toString());
                        if(instance8 != null && instance8.getQTY() != null){
                            wgnumber += instance8.getQTY().intValue();
                        }
                        momPartPlanInfo.setWGNUMBER(new BigDecimal(wgnumber));
                    }
                    //管屏数量 gpnumber
                    //查询生产订单表，获取管屏的数量;
                    StringBuilder gps = PartSchedulingSql.findGpOrderListSql(momPartPlanInfo.getID());
                    DgMomPartPlanInfo instance8 = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, gps.toString());
                    if(instance8 != null && instance8.getQTY() != null){
                        momPartPlanInfo.setGPNUMBER(instance8.getQTY());
                    }
                }
            }
            conn.commit();
            return AjaxResult.success("查询成功",partPlanList);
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
     * 排产保存；
     */
    public AjaxResult savePartPlanProductionScheduling(DgMomPartPlanPlus dgMomPartPlanPlus) {
        Connection conn = null;
        try {


            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            SimpleDateFormat sFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            //本次排产的部件信息
            List<DgMomPartPlanInfo> dgMomPartPlanInfoList = dgMomPartPlanPlus.getDgMomPartPlanInfoList();
            //本次排产的产线信息
            List<DgMomLineManagement> dgMomLineManagementList = dgMomPartPlanPlus.getDgMomLineManagementList();
            //参数校验;
            checkPartPlanProductionScheduling(dgMomPartPlanInfoList);
            checkPartPlanProductionSchedulingLineManagement(dgMomLineManagementList);

            //更新部件计划的滚动时间和产线名称
            for (DgMomPartPlanInfo dgMomPartPlanInfo : dgMomPartPlanInfoList) {
                String id = dgMomPartPlanInfo.getID();
                String strscrollplandate = dgMomPartPlanInfo.getSTRSCROLLPLANDATE()+" 00:00:00";
                String linename = dgMomPartPlanInfo.getLINENAME();
                Date parse = sFormat.parse(strscrollplandate);
                java.sql.Date date = new java.sql.Date(parse.getTime());
                StringBuilder sql1111 = PartSchedulingSql.updatePartPlanSql();
                int update1111 = JDBCUtils.update(conn, sql1111.toString(), date,linename, id);
                if(update1111 == 0){
                    throwException("更新部件的滚动时间SQL失败!!!", -1);
                }
            }

            //------------------------------------------------------------------------------------------------------------------------------
            pushmsgservice.pushMsgToOne(dgMomPartPlanPlus.getUID(),"数据处理启动开始............");
            pushmsgservice.pushMsgToOne(dgMomPartPlanPlus.getUID(),"一共有"+dgMomPartPlanInfoList.size()+"条任务............");
            //接口处理;
            Map<String,Object> paramMap = new HashMap<>();
            List<Object> momPartPlanInfoList = new ArrayList<>();
            StringBuilder momby2 = new StringBuilder("");
            //查询本次排产的部件计划;
            for (DgMomPartPlanInfo dgMomPartPlanInfo : dgMomPartPlanInfoList) {

                pushmsgservice.pushMsgToOne(dgMomPartPlanPlus.getUID(),"数据封装顺序............");
                pushmsgservice.pushMsgToOne(dgMomPartPlanPlus.getUID(),"管段业务............");
                pushmsgservice.pushMsgToOne(dgMomPartPlanPlus.getUID(),"管屏业务............");
                pushmsgservice.pushMsgToOne(dgMomPartPlanPlus.getUID(),"切法业务............");
                pushmsgservice.pushMsgToOne(dgMomPartPlanPlus.getUID(),"产线业务............");


                StringBuilder sql = PartSchedulingSql.findPardPlanInfoSqlByID(dgMomPartPlanInfo.getID());
                DgMomPartPlanInfo dgMomPartPlanInfo11 = JDBCUtils.getInstance(conn, DgMomPartPlanInfo.class, sql.toString());
                if(dgMomPartPlanInfo11 == null){
                    throwException("部件计划查询异常", -1);
                }
                Map<String,Object> partPlanInfoMap = new HashMap<>();
                //滚动计划创建人
                partPlanInfoMap.put("createBy",dgMomPartPlanInfo11.getMOMCREATEEDIT_CREATEDBY());
                //滚动计划创建时间
                partPlanInfoMap.put("createTime",dgMomPartPlanInfo11.getMOMCREATEEDIT_CREATEDONSTR());
                //车间ID
                partPlanInfoMap.put("orgCode",dgMomPartPlanInfo.getORGCODE());
                //滚动计划ID(部件订单ID)
                partPlanInfoMap.put("orderNumber",dgMomPartPlanInfo11.getID());
                //工号
                partPlanInfoMap.put("productNumber",dgMomPartPlanInfo11.getMOMJOBNUMBER());
                //部件图号
                partPlanInfoMap.put("componentNumber",dgMomPartPlanInfo11.getMOMPARTSDRAWINGNUMBER());
                momby2.append("【"+dgMomPartPlanInfo11.getMOMJOBNUMBER()+" : "+dgMomPartPlanInfo11.getMOMPARTSDRAWINGNUMBER()+"】,");
                //滚动计划的工作中心/作业组
                if(dgMomPartPlanInfo11.getMOMWORKCENTERNAME()==null){
                    dgMomPartPlanInfo11.setMOMWORKCENTERNAME("无");
                }
                //partPlanInfoMap.put("preparationUnit",dgMomPartPlanInfo11.getMOMWORKCENTERNAME().contains("7跨") ? 1 : 0);
                partPlanInfoMap.put("preparationUnit",1);
                //是否重点项目(默认为是)  1表示是  0表示否
                partPlanInfoMap.put("keynote",1);
                //优先级1-9（默认为9）
                partPlanInfoMap.put("priority",9);
                //交付日期(滚动计划时间yyyy-mm-dd)
                partPlanInfoMap.put("deliveryDate",dgMomPartPlanInfo11.getSCROLLPLANDATESTR());
                //备注
                partPlanInfoMap.put("notes",dgMomPartPlanInfo11.getMOMREMARK());
                //封装【管段】的生产订单分批;
                pushmsgservice.pushMsgToOne(dgMomPartPlanPlus.getUID(),"封装【管段】的生产订单分批............");
                pushmsgservice.pushMsgToOne(dgMomPartPlanPlus.getUID(),"封装【管段】的生产订单分批............");
                StringBuilder  findMomComponentBatchOrderListSql = PartSchedulingSql.findMomComponentBatchOrderListSql(dgMomPartPlanInfo.getID());
                List<DgMomComponentBatchOrderPlus> dgMomComponentBatchOrderList = JDBCUtils.getForList(conn,DgMomComponentBatchOrderPlus.class,findMomComponentBatchOrderListSql.toString());
                if(dgMomComponentBatchOrderList == null || dgMomComponentBatchOrderList.size() == 0){
                    throwException("工号："+dgMomPartPlanInfo.getMOMJOBNUMBER()+",部件号："+dgMomPartPlanInfo.getMOMPARTSDRAWINGNUMBER()+",该部件下【管段】的生产订单分批找不到!!!", -1);
                }
                List<Object> gpComponentBatchOrderList = new ArrayList<>();
                for (DgMomComponentBatchOrderPlus dgMomComponentBatchOrder : dgMomComponentBatchOrderList) {
                    pushmsgservice.pushMsgToOne(dgMomPartPlanPlus.getUID(),"正在封装【管段】的生产订单分批............");
                    Map<String,Object> gpComponentBatchOrder = new HashMap<>();
                    //零件图号
                    gpComponentBatchOrder.put("partDrawingNumber",dgMomComponentBatchOrder.getCOMPONENTDRAWINGNUMBER());
                    //零件订单分批ID
                    gpComponentBatchOrder.put("partsOrderCode",dgMomComponentBatchOrder.getID());
                    //直径
                    if(dgMomComponentBatchOrder.getDIAMETER()==null){
                        dgMomComponentBatchOrder.setDIAMETER(new BigDecimal("0"));
                    }
                    gpComponentBatchOrder.put("materialDiameter",dgMomComponentBatchOrder.getDIAMETER().doubleValue());
                    //壁厚
                    if(StringUtils.isNull(dgMomComponentBatchOrder.getWALLTHICK())){
                        dgMomComponentBatchOrder.setWALLTHICK(new BigDecimal("0"));
                    }
                    gpComponentBatchOrder.put("materialWallThickness",dgMomComponentBatchOrder.getWALLTHICK());
                    //材质
                    gpComponentBatchOrder.put("materialQuality",dgMomComponentBatchOrder.getPLMGUIGE());
                    //数量
                    gpComponentBatchOrder.put("quantityRequired",dgMomComponentBatchOrder.getQTY().intValue());
                    //长度(落料长度)================================待确认
                    gpComponentBatchOrder.put("Length",dgMomComponentBatchOrder.getLLLEN());
                    //弯管数量
                    gpComponentBatchOrder.put("bendNumber",1);
                    //落料长度
                    gpComponentBatchOrder.put("blankingLength",dgMomComponentBatchOrder.getLLLEN());
                    //备注
                    gpComponentBatchOrder.put("partsRequiredNotes","");
                    //零件加工类型Id(生产订单分批ID)
                    gpComponentBatchOrder.put("partProcessingTypeId",dgMomComponentBatchOrder.getID());
                    //左侧焊口
                    gpComponentBatchOrder.put("leftSideWeld",dgMomComponentBatchOrder.getLEFTWELD());
                    //左侧倒角形式
                    gpComponentBatchOrder.put("leftChamfer",dgMomComponentBatchOrder.getLEFTCHAMFER());
                    //左侧倒角角度
                    gpComponentBatchOrder.put("leftChamferAngle",dgMomComponentBatchOrder.getLEFTCHAMFERANGLE());
                    //左内镗
                    gpComponentBatchOrder.put("leftInsideBoring",dgMomComponentBatchOrder.getLEFTINSIDEBORING());
                    //左磨光
                    gpComponentBatchOrder.put("leftHandPolish",dgMomComponentBatchOrder.getLEFTPOLISH());
                    //左缩口
                    gpComponentBatchOrder.put("leftRetraction",dgMomComponentBatchOrder.getLEFTNECKING());
                    //右侧焊口
                    gpComponentBatchOrder.put("rightSideWeld",dgMomComponentBatchOrder.getRIGHTWELD());
                    //右侧倒角形式
                    gpComponentBatchOrder.put("rightChamfer",dgMomComponentBatchOrder.getRIGHTCHAMFER());
                    //右侧倒角角度
                    gpComponentBatchOrder.put("rightChamferAngle",dgMomComponentBatchOrder.getRIGHTCHAMFERANGLE());
                    //右内镗
                    gpComponentBatchOrder.put("rightInsideBoring",dgMomComponentBatchOrder.getRIGHTLNSIDEBORING());
                    //右磨光
                    gpComponentBatchOrder.put("rightHandPolish",dgMomComponentBatchOrder.getRIGHTPOLISH());
                    //右缩口
                    gpComponentBatchOrder.put("rightRetraction",dgMomComponentBatchOrder.getRIGHTNECKING());
                    //是否委外
                    //gpComponentBatchOrder.put("isOutsourcing ",0);
                    //查询该管段的派工单；
                    String id = dgMomComponentBatchOrder.getID();
                    StringBuilder gxpgd = PartSchedulingSql.findDispatchOrderSqlByScddID(id);
                    List<DgMomDispatchOrder> forList = JDBCUtils.getForList(conn, DgMomDispatchOrder.class, gxpgd.toString());
                    List<String> gxmcCollect = new ArrayList<>();
                    if(forList != null && forList.size() > 0){
                        for (DgMomDispatchOrder dgmomdispatchorder : forList) {
                            //根据工序的名称和车间，查询工序的ID；
                            StringBuilder gxidsql = PartSchedulingSql.findGxXxByID(dgmomdispatchorder.getPROCESSNAME());
                            DgMomDispatchOrder instance = JDBCUtils.getInstance(conn, DgMomDispatchOrder.class, gxidsql.toString());
                            if(instance!=null){
                                gxmcCollect.add(instance.getID());
                            }
                        }
                    }
                    gpComponentBatchOrder.put("procedureJsonList",gxmcCollect);
                    gpComponentBatchOrderList.add(gpComponentBatchOrder);
                }
                //部件下管段的生产订单分批
                partPlanInfoMap.put("partsRequired",gpComponentBatchOrderList);

                //封装部件下管屏的生产订单
                pushmsgservice.pushMsgToOne(dgMomPartPlanPlus.getUID(),"封装【管屏】的生产订单............");
                pushmsgservice.pushMsgToOne(dgMomPartPlanPlus.getUID(),"封装【管屏】的生产订单............");

                StringBuilder sql_gp = PartSchedulingSql.findMomComponentOrderPlusSql(dgMomPartPlanInfo.getID());
                List<DgMomComponentOrderPlus> forList = JDBCUtils.getForList(conn, DgMomComponentOrderPlus.class, sql_gp.toString());
                if(forList == null || forList.size() == 0){
                    throwException("工号："+dgMomPartPlanInfo.getMOMJOBNUMBER()+",部件号："+dgMomPartPlanInfo.getMOMPARTSDRAWINGNUMBER()+",该部件下【管屏】的生产订单找不到!!!", -1);
                }
                List<Object> gpMomComponentOrderList = new ArrayList<>();
                for (DgMomComponentOrderPlus dgMomComponentOrderPlus : forList) {
                    pushmsgservice.pushMsgToOne(dgMomPartPlanPlus.getUID(),"正在封装【管屏】的生产订单............");
                    Map<String,Object> gpInfoMap = new HashMap<>();
                    //生产订单ID
                    gpInfoMap.put("tubePanelNumber",dgMomComponentOrderPlus.getID());
                    //图号
                    gpInfoMap.put("drawingNumber",dgMomComponentOrderPlus.getCOMPONENTDRAWINGNUMBER());
                    //管屏数量
                    gpInfoMap.put("tubePanelQuantity",dgMomComponentOrderPlus.getQTY());
                    //管圈列表
                    //查询管屏下的管圈的生产订单信息；
                    StringBuilder sql_gq = PartSchedulingSql.findGqMomComponentOrderPlusSql(dgMomComponentOrderPlus.getID());
                    List<DgMomComponentOrderPlus> gqforList = JDBCUtils.getForList(conn, DgMomComponentOrderPlus.class, sql_gq.toString());
                    if(gqforList == null || gqforList.size() == 0){
                        throwException("工号："+dgMomPartPlanInfo.getMOMJOBNUMBER()+",部件号："+dgMomPartPlanInfo.getMOMPARTSDRAWINGNUMBER()+",该部件下【管圈】的生产订单找不到!!!", -1);
                    }
                    List<Object> gqMomComponentOrderList = new ArrayList<>();
                    for (DgMomComponentOrderPlus momComponentOrderPlus : gqforList) {
                        pushmsgservice.pushMsgToOne(dgMomPartPlanPlus.getUID(),"正在封装【管圈】的生产订单............");
                        Map<String,Object> gqMap = new HashMap<>();
                        ///////////////////////////////////////////////////////////////////////
//                        //查询管圈的生产订单，对应的派工单；
//                        //管圈的生产订单ID；
//                        List<String> collect = new ArrayList<>();
//                        collect.add(momComponentOrderPlus.getID());
//                        List<String> scddIdCollect = new ArrayList<>();
//                        //查询对应的分批表;
//                        for (String s : collect) {
//                            StringBuilder fpscdd = PartSchedulingSql.findMomComponentBatchOrderListSqlBScddID(s);
//                            List<DgMomComponentBatchOrderPlus> forList1 = JDBCUtils.getForList(conn, DgMomComponentBatchOrderPlus.class, fpscdd.toString());
//                            if(forList1 != null && forList1.size() > 0){
//                                for (DgMomComponentBatchOrderPlus dgMomComponentBatchOrderPlus : forList1) {
//                                    scddIdCollect.add(dgMomComponentBatchOrderPlus.getID());
//                                }
//                            }
//                        }
//                        ///////////////////////////////////////////////////////////////////////
//                        List<Object> gqPgdList = new ArrayList<>();
//                        if(scddIdCollect != null && scddIdCollect.size() > 0){
//                            //数据去重；
//                            scddIdCollect = scddIdCollect.stream().distinct().collect(Collectors.toList());
//                            for (String scddid : scddIdCollect) {
//                                //根据生产订单的ID，查询派工单
//                                //判断派工单是否在7跨生产;
//                                StringBuilder sql_pgd = PartSchedulingSql.findDispatchOrderSqlByPgdID(scddid);
//                                List<DgMomDispatchOrder> forList1 = JDBCUtils.getForList(conn, DgMomDispatchOrder.class, sql_pgd.toString());
//                                if(forList1 != null && forList1.size() > 0){
//                                    for (DgMomDispatchOrder dgMomDispatchOrder : forList1) {
//                                        Map<String,Object> pgdMap = new HashMap<>();
//                                        pgdMap.put("procedureId",dgMomDispatchOrder.getID());
//                                        pgdMap.put("isSevenCrossProduct",1);
//                                        gqPgdList.add(pgdMap);
//                                    }
//                                }
//                            }
//                        }
                        ///////////////////////////////////////////////////////////////////////
                        //管圈生产订单ID
                        gqMap.put("coilId",momComponentOrderPlus.getID());
                        //管圈图号
                        gqMap.put("coilNumber",momComponentOrderPlus.getCOMPONENTDRAWINGNUMBER());
                        //订单数量
                        gqMap.put("coilQuantity",momComponentOrderPlus.getQTY().intValue());

                        //取零件清单的 UDA8
                        String uda5C = momComponentOrderPlus.getUDA5C();
                        if(StringUtils.isEmpty(uda5C)){
                            uda5C = "0";
                        }
                        gqMap.put("coilSort",Integer.parseInt(uda5C));

                        //弯管数（暂无）
                        gqMap.put("bendNumber",0);





                        gqMap.put("isOuterRing",'0');

//                        //是否外圈（先写死，非外圈）0不是外圈 1外圈
//                        if(momComponentOrderPlus.getCOMPONENTDRAWINGNUMBER().contains("-1-1")){
//                            String[] split = momComponentOrderPlus.getCOMPONENTDRAWINGNUMBER().split("-");
//                            String s = split[split.length - 1];
//                            if(s.equals("1")){
//                                gqMap.put("isOuterRing",0);
//                            }else{
//                                gqMap.put("isOuterRing",0);
//                            }
//                        }else{
//                            gqMap.put("isOuterRing",0);
//                        }


                        //封装管圈下的拼法信息;(可按照相同拼法进行分组)
                        String componentdrawingnumber111 = momComponentOrderPlus.getCOMPONENTDRAWINGNUMBER();
                        //根据零件ID，查询Bom，获取相同的物料ID下所有的零件ID；
//                        StringBuilder liqd_sql = PartSchedulingSql.findFindBomList(componentgid);
//                        List<DgMomPtLxwlglljpfb> forList6 = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfb.class, liqd_sql.toString());
//                        List<String> ljqd_ids = new ArrayList<>();
//                        if(forList6 == null || forList6.size() == 0){
//                            throwException("工号："+dgMomPartPlanInfo.getMOMJOBNUMBER()+",部件号："+dgMomPartPlanInfo.getMOMPARTSDRAWINGNUMBER()+",零件清单查询异常!!!", -1);
//                        }
//                        for (DgMomPtLxwlglljpfb dgMomPtLxwlglljpfb : forList6) {
//                            if(!StringUtils.isNull(dgMomPtLxwlglljpfb.getID1())){
//                                ljqd_ids.add(dgMomPtLxwlglljpfb.getID1());
//                            }
//                            if(!StringUtils.isNull(dgMomPtLxwlglljpfb.getID2())){
//                                ljqd_ids.add(dgMomPtLxwlglljpfb.getID2());
//                            }
//                        }
//                        componentgid = ljqd_ids.stream().collect(Collectors.joining(","));


                        String partorderplanid = momComponentOrderPlus.getPARTORDERPLANID();
                        StringBuilder findPfZbSql = PartSchedulingSql.findPfZbList(componentdrawingnumber111,partorderplanid);
                        List<Object> pfList = new ArrayList<>();
                        List<DgMomPtLxwlglljpfb> forList1 = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfb.class, findPfZbSql.toString());
                        if(forList1 == null || forList1.size() == 0){
                            //没有拼法信息；
                            System.out.println("===============================");
                            continue;
                        }else{
                            if(forList1.get(0).getMOMISOUTERRING() != null  && forList1.get(0).getMOMISOUTERRING().equals("1")){
                                //外圈
                                gqMap.put("isOuterRing",'1');
                            }else{
                                //外圈
                                gqMap.put("isOuterRing",forList1.get(0).getMOMISINNERRING());
//                                if(forList1.get(0).getMOMISINNERRING() != null  && forList1.get(0).getMOMISINNERRING().equals("1")){
//                                    //内圈
//                                    gqMap.put("isOuterRing",2);
//                                }
                            }

                            //==============================================================================================
                            //生产订单图号-->生产分批订单图号 +（排料ID）+ 类别
                            String componentdrawingnumber = momComponentOrderPlus.getCOMPONENTDRAWINGNUMBER();
                            String momdischargeid = dgMomComponentBatchOrderList.get(0).getMOMDISCHARGEID();
                            String ljlb = "管圈";
                            StringBuilder findScDdFp = PartSchedulingSql.findScDdFp(componentdrawingnumber,momdischargeid,ljlb);
                            List<DgMomComponentOrderPlus> forList7 = JDBCUtils.getForList(conn, DgMomComponentOrderPlus.class, findScDdFp.toString());
                            if(forList7 == null || forList7.size() == 0){
                                throwException("工号："+dgMomPartPlanInfo.getMOMJOBNUMBER()+",部件号："+dgMomPartPlanInfo.getMOMPARTSDRAWINGNUMBER()+",管圈的生产订单分批查询异常!!!", -1);
                            }
                            List<String> scddIdCollect = new ArrayList<>();
                            for (DgMomComponentOrderPlus componentOrderPlus : forList7) {
                                scddIdCollect.add(componentOrderPlus.getID());
                            }
                            ///////////////////////////////////////////////////////////////////////
                            List<Object> gqPgdList = new ArrayList<>();
                            if(scddIdCollect != null && scddIdCollect.size() > 0){
                                //数据去重；
                                scddIdCollect = scddIdCollect.stream().distinct().collect(Collectors.toList());
                                for (String scddid : scddIdCollect) {
                                    //根据生产订单的ID，查询派工单
                                    //判断派工单是否在7跨生产;
                                    StringBuilder sql_pgd = PartSchedulingSql.findDispatchOrderSqlByPgdID(scddid);
                                    List<DgMomDispatchOrder> forList11 = JDBCUtils.getForList(conn, DgMomDispatchOrder.class, sql_pgd.toString());
                                    if(forList11 != null && forList11.size() > 0){
                                        for (DgMomDispatchOrder dgMomDispatchOrder : forList11) {
                                            //根据工序的名称和车间，查询工序的ID；
                                            StringBuilder gxidsql = PartSchedulingSql.findGxXxByID(dgMomDispatchOrder.getPROCESSNAME());
                                            DgMomDispatchOrder instance = JDBCUtils.getInstance(conn, DgMomDispatchOrder.class, gxidsql.toString());
                                            if(instance!=null){
                                                Map<String,Object> pgdMap = new HashMap<>();
                                                pgdMap.put("procedureId",instance.getID());
                                                pgdMap.put("isSevenCrossProduct",1);
                                                gqPgdList.add(pgdMap);
                                            }
                                        }
                                    }
                                }
                            }
                            gqMap.put("procedureJsonList",gqPgdList);
                            //存在拼法信息;
                            //先不考虑下料的数量问题；
                            for (DgMomPtLxwlglljpfb dgMomPtLxwlglljpfb : forList1) {
                                pushmsgservice.pushMsgToOne(dgMomPartPlanPlus.getUID(),"正在封装【管圈】的生产订单............");
                                boolean iscontinue = false;
                                Map<String,Object> pfbMap = new HashMap<>();
                                String momapsdischargeocupancy = dgMomPtLxwlglljpfb.getMOMAPSDISCHARGEOCUPANCY();
                                int jsq = 0;
                                if(!StringUtils.isNull(momapsdischargeocupancy)){
                                    jsq = Integer.parseInt(momapsdischargeocupancy);
                                }
                                if(dgMomPtLxwlglljpfb.getMOMROOTNUMBER().intValue() == jsq){
                                    //这个拼法被分配完了；
                                    continue;
                                }
                                if((dgMomPtLxwlglljpfb.getMOMROOTNUMBER().intValue() - jsq) >= momComponentOrderPlus.getQTY().intValue()){
                                    pfbMap.put("coilQuantity",momComponentOrderPlus.getQTY().intValue());
                                    jsq = jsq + momComponentOrderPlus.getQTY().intValue();
                                    StringBuilder sql_pfb = PartSchedulingSql.updatePfbSql(jsq,dgMomPtLxwlglljpfb.getID());
                                    int update = JDBCUtils.update(conn, sql_pfb.toString());
                                    if(update==0){
                                        throwException("更新APS排产占用量SQL异常", -1);
                                    }
                                    iscontinue = true;
                                }else{
                                    //一个拼法不够用；
                                    pfbMap.put("coilQuantity",dgMomPtLxwlglljpfb.getMOMROOTNUMBER().intValue() - jsq);
                                    StringBuilder sql_pfb = PartSchedulingSql.updatePfbSql(dgMomPtLxwlglljpfb.getMOMROOTNUMBER().intValue(),dgMomPtLxwlglljpfb.getID());
                                    int update = JDBCUtils.update(conn, sql_pfb.toString());
                                    if(update==0){
                                        throwException("更新APS排产占用量SQL异常", -1);
                                    }
                                    int ii = momComponentOrderPlus.getQTY().intValue() - (dgMomPtLxwlglljpfb.getMOMROOTNUMBER().intValue() - jsq);
                                    momComponentOrderPlus.setQTY(new BigDecimal(ii));
                                }
                                pfbMap.put("coilSpliceNo",dgMomPtLxwlglljpfb.getMOMNONUMBER());
                                //查询拼法明细；
                                StringBuilder pfmx_sql = PartSchedulingSql.findPfMxByID(dgMomPtLxwlglljpfb.getID());
                                List<DgMomPtLxwlglljpfbmx> forList5 = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfbmx.class, pfmx_sql.toString());
                                pfbMap.put("jointsNumber",0);//焊口数
                                if(forList5 != null && forList5.size() > 0){
                                    pfbMap.put("jointsNumber",forList5.size()-1);//焊口数
                                }
                                pfbMap.put("direction",0);
                                pfbMap.put("isNeedRequirePlan",0);
                                //封装

                                //管段弯管列表：sectionBendList
                                //查询有弯管信息的拼法明细数据
                                StringBuilder sql_wg = PartSchedulingSql.findWgPfMx(dgMomPtLxwlglljpfb.getID());
                                List<DgMomPtLxwlglljpfbmx> forlist_wg = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfbmx.class, sql_wg.toString());
                                List<Object> wglist = new ArrayList<>();
                                if(forlist_wg != null && forlist_wg.size() > 0){
                                    //存在弯管数据;
                                    for (DgMomPtLxwlglljpfbmx dgMomPtLxwlglljpfbmx : forlist_wg) {
                                        Map<String,Object> wgMap = new HashMap<>();
                                        //bendNumber
                                        if(dgMomPtLxwlglljpfbmx.getMOMBENDNUMBER() != null){
                                            wgMap.put("bendNumber",dgMomPtLxwlglljpfbmx.getMOMBENDNUMBER().toString());
                                        }else{
                                            wgMap.put("bendNumber","0");
                                        }
                                        //弯曲角度
                                        if(dgMomPtLxwlglljpfbmx.getMOMBENDRADIUS() != null){
                                            //wgMap.put("bendingAngle",Double.parseDouble(dgMomPtLxwlglljpfbmx.getMOMBENDRADIUS().replace("R","")));
                                            wgMap.put("bendingAngle",dgMomPtLxwlglljpfbmx.getMOMBENDRADIUS());
                                        }else{
                                            wgMap.put("bendingAngle","0.0");
                                        }
                                        //管段号
                                        wgMap.put("sectionNumber",dgMomPtLxwlglljpfbmx.getMOMSERIALNUMBER().toString());

                                        wglist.add(wgMap);
                                    }

                                }
                                pfbMap.put("sectionBendList",wglist);//弯管数据





                                //封装下级拼法原材料信息;
                                //查询拼法明细;
                                StringBuilder sql_PF = PartSchedulingSql.findPfMx(dgMomPtLxwlglljpfb.getID());
                                List<DgMomPtLxwlglljpfbmx> forList2 = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfbmx.class, sql_PF.toString());
                                List<Object> gdList = new ArrayList<>();
                                for (DgMomPtLxwlglljpfbmx dgMomPtLxwlglljpfbmx : forList2) {
                                    Map<String,Object> gdMap = new HashMap<>();
                                    //管段号
                                    gdMap.put("sectionNumber",dgMomPtLxwlglljpfbmx.getMOMSERIALNUMBER());
                                    String momspecifications = dgMomPtLxwlglljpfbmx.getMOMSPECIFICATION();
                                    //材料直径(mm)
                                    gdMap.put("materialDiameter",0.0);
                                    //材料壁厚(mm)
                                    gdMap.put("materialWallThickness",0.0);
                                    if(StringUtils.isNull(momspecifications)){
                                        //材料直径(mm)
                                        gdMap.put("materialDiameter",0.0);
                                        //材料壁厚(mm)
                                        gdMap.put("materialWallThickness",0.0);
                                    }else{
                                        if(momspecifications.contains("×")){
                                            momspecifications = momspecifications.replace("φ","");
                                            //材料直径(mm)
                                            gdMap.put("materialDiameter",new BigDecimal(momspecifications.split("×")[0]+"").doubleValue());
                                            //材料壁厚(mm)
                                            gdMap.put("materialWallThickness",new BigDecimal(momspecifications.split("×")[1]+"").doubleValue());
                                        }
                                    }
                                    //材质
                                    gdMap.put("materialQuality",dgMomPtLxwlglljpfbmx.getMOMMATERIAL());
                                    //长度
                                    gdMap.put("length",dgMomPtLxwlglljpfbmx.getMOMLENGTH());
                                    //查询
                                    String mompljlbid = dgMomPtLxwlglljpfbmx.getMOMPLJLBID();
                                    StringBuilder sql_scdd = PartSchedulingSql.findMomComponentBatchOrderListSqlBySx(
                                            mompljlbid,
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
                                    List<DgMomComponentBatchOrderPlus> forList3 = new ArrayList<>();
                                    forList3 = JDBCUtils.getForList(conn, DgMomComponentBatchOrderPlus.class,sql_scdd.toString());
                                    if(forList3 == null || forList3.size() == 0){
                                         //反着查询;
                                        StringBuilder sql_scdd_f = PartSchedulingSql.findMomComponentBatchOrderListSqlBySx(
                                                mompljlbid,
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
                                        forList3 = JDBCUtils.getForList(conn, DgMomComponentBatchOrderPlus.class,sql_scdd_f.toString());
                                        if(forList3 != null && forList3.size() > 1){
                                            throwException("查找到了多个管段的生产订单分批，查询异常！", -1);
                                        }
                                    }else if(forList3.size() > 1){
                                        throwException("查找到了多个管段的生产订单分批，查询异常！", -1);
                                    }

                                    gdMap.put("partProcessingTypeId","");
                                    gdMap.put("procedureJsonList",new ArrayList<>());
                                    if(forList3!=null && forList3.size() > 0){
                                        //零件加工类型Id（生产订单分批ID）
                                        gdMap.put("partProcessingTypeId",forList3.get(0).getID());
                                        StringBuilder gxpgd = PartSchedulingSql.findDispatchOrderSqlByScddID(forList3.get(0).getID());
                                        //根据生产订单分批的ID,查询派工单；
                                        List<DgMomDispatchOrder> forList4 = JDBCUtils.getForList(conn, DgMomDispatchOrder.class, gxpgd.toString());
                                        List<String> disPatchOrderList = new ArrayList<>();
                                        if(forList4 != null && forList4.size()>0){
                                            //5跨工序
                                            for (DgMomDispatchOrder dgMomDispatchOrder : forList4) {
                                                //根据工序的名称和车间，查询工序的ID；
                                                StringBuilder gxidsql = PartSchedulingSql.findGxXxByID(dgMomDispatchOrder.getPROCESSNAME());
                                                DgMomDispatchOrder instance = JDBCUtils.getInstance(conn, DgMomDispatchOrder.class, gxidsql.toString());
                                                if(instance!=null){
                                                    disPatchOrderList.add(instance.getID());
                                                }
                                            }
                                        }
                                        gdMap.put("procedureJsonList",disPatchOrderList);
                                    }
                                    gdList.add(gdMap);
                                }
                                pfbMap.put("tubeSectionList",gdList);
                                pfList.add(pfbMap);
                                if(iscontinue){
                                    break;
                                }
                            }
                        }

                        //管圈的半径类型有那些
                        //拼法的列表
                        //获取所有的拼法明细数据；
                        List<String> bj_list = new ArrayList<>();
                        String gq_pf_ids = forList1.stream().map(DgMomPtLxwlglljpfb::getID).collect(Collectors.joining(","));
                        StringBuilder sql_wg_bj = PartSchedulingSql.findWgBjMx(gq_pf_ids);
                        List<DgMomPtLxwlglljpfbmx> forlist_wg_bg = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfbmx.class, sql_wg_bj.toString());
                        if(forlist_wg_bg != null && forlist_wg_bg.size() > 0){
//                            for (DgMomPtLxwlglljpfbmx dgMomPtLxwlglljpfbmx : forlist_wg_bg) {
//                                dgMomPtLxwlglljpfbmx.setDOUB_MOMBENDRADIUS(Double.parseDouble(dgMomPtLxwlglljpfbmx.getMOMBENDRADIUS().replaceAll("R","")));
//                            }
                            bj_list = forlist_wg_bg.stream().map(DgMomPtLxwlglljpfbmx::getMOMBENDRADIUS).distinct().collect(Collectors.toList());
                            gqMap.put("coilRNumberList",bj_list);
                        }else{
                            gqMap.put("coilRNumberList",bj_list);
                        }
                        gqMap.put("coilRNumberList",bj_list);

                        gqMap.put("coilSpliceNoList",pfList);
                        gqMomComponentOrderList.add(gqMap);
                    }
                    gpInfoMap.put("coilList",gqMomComponentOrderList);
                    gpMomComponentOrderList.add(gpInfoMap);
                }
                //部件下的管屏列表
                partPlanInfoMap.put("tubePanelList",gpMomComponentOrderList);
                momPartPlanInfoList.add(partPlanInfoMap);
            }
            //滚动计划列表
            paramMap.put("componentOrderList",momPartPlanInfoList);
            //------------切法-----------------
            //------------切法-----------------
            pushmsgservice.pushMsgToOne(dgMomPartPlanPlus.getUID(),"封装【切法】信息............");
            pushmsgservice.pushMsgToOne(dgMomPartPlanPlus.getUID(),"封装【切法】信息............");
            List<Object> compnentOrderMaterials = new ArrayList<>();
            String plzbid = "";
            for (DgMomPartPlanInfo dgMomPartPlanInfo : dgMomPartPlanInfoList) {
                //查询排料主表；
                StringBuilder sql = PartSchedulingSql.findPlZbyPartID(dgMomPartPlanInfo.getID());
                List<DgMomPartPlanInfo> forList = JDBCUtils.getForList(conn, DgMomPartPlanInfo.class, sql.toString());
                if(forList == null || forList.size() == 0){
                    throwException("工号："+dgMomPartPlanInfo.getMOMJOBNUMBER()+",部件号："+dgMomPartPlanInfo.getMOMPARTSDRAWINGNUMBER()+",该部件没有进行排料操作!!!", -1);
                }
                plzbid += forList.stream().map(DgMomPartPlanInfo::getID).collect(Collectors.joining(","))+",";
            }
            plzbid = plzbid.substring(0,plzbid.length()-1);
            //记录的是排料主表ID
            String[] split = plzbid.split(",");
            //根据排料主表ID，查询切法表；
            StringBuilder qfb_sql = PartSchedulingSql.findQfbInfoSql(split);
            List<DgMomPtLxwlglljpfb> forList = JDBCUtils.getForList(conn, DgMomPtLxwlglljpfb.class, qfb_sql.toString());
            if(forList != null && forList.size() > 0){
                for (DgMomPtLxwlglljpfb dgMomPtLxwlglljpfb : forList) {
                    Map<String,Object> qfbMap = new HashMap<>();
                    //部件订单ID
                    qfbMap.put("orderIdList",Arrays.asList(dgMomPtLxwlglljpfb.getMOMPRODUCTIONORDERID().split(",")));
                    //识别码（切法主表ID）
                    qfbMap.put("identificationCode",dgMomPtLxwlglljpfb.getID());
                    //是否委外
                    qfbMap.put("isOutsourcing",0);
                    String momspecifications = dgMomPtLxwlglljpfb.getMOMSPECIFICATIONS();
                    //材料直径(mm)
                    qfbMap.put("materialDiameter",0.0);
                    //材料壁厚(mm)
                    qfbMap.put("materialWallThickness",0.0);
                    if(StringUtils.isNull(momspecifications)){
                        //材料直径(mm)
                        qfbMap.put("materialDiameter",0.0);
                        //材料壁厚(mm)
                        qfbMap.put("materialWallThickness",0.0);
                    }else{
                        if(momspecifications.contains("×")){
                            momspecifications = momspecifications.replace("φ","");
                            //材料直径(mm)
                            qfbMap.put("materialDiameter",new BigDecimal(momspecifications.split("×")[0]+"").doubleValue());
                            //材料壁厚(mm)
                            qfbMap.put("materialWallThickness",new BigDecimal(momspecifications.split("×")[1]+"").doubleValue());
                        }
                    }
                    //材质
                    qfbMap.put("materialQuality",dgMomPtLxwlglljpfb.getMOMMATERIALQUALITY());
                    //材料长度
                    qfbMap.put("materialQualityLength",Integer.parseInt(dgMomPtLxwlglljpfb.getMOMLENGTH()));
                    //材料根数
                    qfbMap.put("materialNumber",Integer.parseInt(dgMomPtLxwlglljpfb.getMOMNUMBER()));
                    //材料段（数组）
                    //根据切法主表ID，查询切法明细表信息;
                    StringBuilder sql_qf_mx = PartSchedulingSql.findQfMx(dgMomPtLxwlglljpfb.getID());
                    List<DgMomqfmxb> forList1 = JDBCUtils.getForList(conn, DgMomqfmxb.class, sql_qf_mx.toString());
                    List<Object> paragraphList = new ArrayList<>();
                    if(forList1 != null && forList1.size() > 0){
                        for (DgMomqfmxb dgMomqfmxb : forList1) {
                            Map<String,Object> cld = new HashMap<>();
                            //明细表长度
                            cld.put("materialLength",dgMomqfmxb.getMOMLENGTH().doubleValue());
                            //切法明细ID
                            cld.put("materialId",dgMomqfmxb.getID());
                            paragraphList.add(cld);
                        }
                    }
                    qfbMap.put("paragraphList",paragraphList);
                    compnentOrderMaterials.add(qfbMap);
                }
            }
            if(forList == null || forList.size() == 0){
                throwException("部分部件没有进行切法操作,请先做切法，再排产！！！", -1);
            }
            paramMap.put("compnentOrderMaterials",compnentOrderMaterials);



//          //------------产线-----------------------------产线-----------------
            //产线最早开始时间
            //查询所有的产线
//            StringBuilder cxSql = PartSchedulingSql.findLineManagementSql();
//            List<DgMomLineManagement> forList1 = JDBCUtils.getForList(conn, DgMomLineManagement.class, cxSql.toString());
//            if(forList1 == null || forList1.size() == 0){
//                throwException("查询产线列表数据异常!!!", -1);
//            }
//            List<Object> earliestStartTime = new ArrayList<>();
//            for (DgMomLineManagement dgMomLineManagement : forList1) {
//                  //查询产线上,最晚结束的时间;
//                StringBuilder dispatchOrderTime = PartSchedulingSql.findDispatchOrderTime(dgMomLineManagement.getID());
//                DgMomLineManagement instance = JDBCUtils.getInstance(conn, DgMomLineManagement.class, dispatchOrderTime.toString());
//                if(instance!=null && instance.getPLANENDDATESTR()!=null){
//                    Map<String,Object> cxMap = new HashMap<>();
//                    //产线ID
//                    cxMap.put("lineId",dgMomLineManagement.getID());
//                    //时间
//                    cxMap.put("time",instance.getPLANENDDATESTR());
//                    earliestStartTime.add(cxMap);
//                }
//            }
//            paramMap.put("earliestStartTime",earliestStartTime);
//            System.out.println("=====================请求参数："+JSONUtils.map2Json(paramMap));


            //------------产线-----------------------------产线-----------------
            pushmsgservice.pushMsgToOne(dgMomPartPlanPlus.getUID(),"封装【产线】信息............");
            pushmsgservice.pushMsgToOne(dgMomPartPlanPlus.getUID(),"封装【产线】信息............");
              //产线最早开始时间
            List<Object> earliestStartTime = new ArrayList<>();
            for (DgMomLineManagement dgMomLineManagement : dgMomLineManagementList) {
                Map<String,Object> cxMap = new HashMap<>();
                //产线ID
                cxMap.put("lineId",dgMomLineManagement.getID());
                //时间
                cxMap.put("time",dgMomLineManagement.getFREETIME());
                earliestStartTime.add(cxMap);
            }
            paramMap.put("earliestStartTime",earliestStartTime);
            System.out.println("=====================请求参数："+JSONUtils.map2Json(paramMap));
            //保存排产
            String bjids = dgMomPartPlanInfoList.stream().map(DgMomPartPlanInfo::getID).collect(Collectors.joining(","));
            DgMombjpcglcz dgMombjpcglcz = new DgMombjpcglcz();
            dgMombjpcglcz.setID(UUID.randomUUID().toString());
            dgMombjpcglcz.setMOMBY1(bjids);
            dgMombjpcglcz.setMOMBY2(momby2.toString());
            dgMombjpcglcz.setMOMBY3("部件排产接口日志");
            dgMombjpcglcz.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
            dgMombjpcglcz.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
            dgMombjpcglcz.setMOMDATASTATE("0");
            dgMombjpcglcz.setMOMPROSCHEDULPER(dgMombjpcglcz.getMOMCREATEEDIT_CREATEDBY());
            dgMombjpcglcz.setMOMPROSCHEDULTIME(dgMombjpcglcz.getMOMCREATEEDIT_CREATEDON());
            dgMombjpcglcz.setMOMPROSCHEDULSTATUE("0");

            pushmsgservice.pushMsgToOne(dgMomPartPlanPlus.getUID(),"保存排产记录............");
            pushmsgservice.pushMsgToOne(dgMomPartPlanPlus.getUID(),"保存排产记录............");
            //==========================================================================================================
            //部件排产下发后，不能重复下发；
            String bjjhIDs = dgMomPartPlanInfoList.stream().map(DgMomPartPlanInfo::getID).collect(Collectors.joining(","));
            StringBuilder updatePartPlanSql = PartSchedulingSql.updateApsPartPlanSql(bjjhIDs);
            int update = JDBCUtils.update(conn, updatePartPlanSql.toString());
            if(update == 0){
                throwException("部件计划的排产状态更新失败!!!", -1);
            }
            pushmsgservice.pushMsgToOne(dgMomPartPlanPlus.getUID(),"封装【请求APS接口】信息............");
            pushmsgservice.pushMsgToOne(dgMomPartPlanPlus.getUID(),"封装【请求APS接口】信息............");





            String returnDate = "";
            boolean flag = true;
            String momby5 = "";



            //请求APS接口;
            RequestBody body = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), JSONUtils.map2Json(paramMap));
            OkHttpClient client = new OkHttpClient.Builder()
                    .connectTimeout(60*5, TimeUnit.SECONDS)  //连接超时
                    .readTimeout(60*5, TimeUnit.SECONDS)     //读取超时
                    .writeTimeout(60*5, TimeUnit.SECONDS)    //写入超时
                    .build();
            Request request = new Request.Builder()
                    .url(ConstantAllocation.APS+"/zyw-aps/componentOrders/receiveMomData")
                    .method("POST", body)
                    .addHeader("Content-Type", "application/json")
                    .build();
            try {
                Response response = client.newCall(request).execute();
                returnDate = response.body().string();
                System.out.println("=====================返回结果："+returnDate);
                if(response.code() == 200){
                    Map map = JSONUtils.readJson2Object(returnDate, Map.class);
                    Boolean returnStaute = (Boolean) map.get("success");
                    if(!returnStaute){
                        flag = false; //接口失败
                    }else{
                        flag = true;  //接口成功
                    }
                }else{
                    flag = false; //接口失败
                }
            } catch (IOException e) {
                returnDate = e.getMessage();
                flag = false;     //接口失败
            }

            if(flag){
                //接口成功：
                momby5 = "接口成功";
                returnDate = "接口成功:"+returnDate;
            }else{
                //接口失败
                momby5 = "接口失败";
                returnDate = "接口失败:"+returnDate;
            }
            if(returnDate != null && !returnDate.equals("")){
                if(returnDate.length()>= 1000){
                    returnDate = returnDate.substring(0,1000);
                }
            }
            dgMombjpcglcz.setMOMBY4(returnDate);
            dgMombjpcglcz.setMOMBY5(momby5);
            //保存
            StringBuilder sql =  PartSchedulingSql.saveDgMombjpcglczPlus();
            int update111 = JDBCUtils.updatePlus(conn, sql.toString(),JSONUtils.map2Json(paramMap),
                    dgMombjpcglcz.getID(),dgMombjpcglcz.getMOMBY1(),dgMombjpcglcz.getMOMBY2(),dgMombjpcglcz.getMOMBY3(),
                    dgMombjpcglcz.getMOMBY4(),dgMombjpcglcz.getMOMBY5(),
                    dgMombjpcglcz.getMOMCREATEEDIT_CREATEDBY(),dgMombjpcglcz.getMOMCREATEEDIT_CREATEDON(),
                    dgMombjpcglcz.getMOMDATASTATE(),dgMombjpcglcz.getMOMPROSCHEDULPER(),dgMombjpcglcz.getMOMPROSCHEDULTIME(),
                    dgMombjpcglcz.getMOMPROSCHEDULSTATUE());

            if(update111 == 0){
                throwException("保存排产时SQL失败!!!", -1);
            }

            conn.commit();
            return AjaxResult.success("查询成功");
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
            pushmsgservice.pushMsgToOne(dgMomPartPlanPlus.getUID(),"数据处理最终结束............");
            pushmsgservice.pushMsgToOne(dgMomPartPlanPlus.getUID(),"数据处理最终结束............");
        }
    }

    private void checkPartPlanProductionSchedulingLineManagement(List<DgMomLineManagement> dgMomLineManagementList) throws BaseException {
        if (dgMomLineManagementList == null || dgMomLineManagementList.size() == 0) {
            throwException("排产发起的参数为空!!!", -1);
        }
        for (DgMomLineManagement dgMomLineManagement : dgMomLineManagementList) {
            //产线ID
            if (StringUtils.isNull(dgMomLineManagement.getID())) {
                throwException("产线ID参数为空!!!", -1);
            }
            //产线时间
            if (StringUtils.isNull(dgMomLineManagement.getFREETIME())) {
                throwException("产线时间参数为空!!!", -1);
            }
        }
    }

    private void checkPartPlanProductionScheduling(List<DgMomPartPlanInfo> dgMomPartPlanInfoList) throws BaseException {
        if(dgMomPartPlanInfoList == null || dgMomPartPlanInfoList.size() == 0){
            throwException("排产发起的参数为空!!!", -1);
        }
        for (DgMomPartPlanInfo dgMomPartPlanInfo : dgMomPartPlanInfoList) {
            //部件ID
            if(StringUtils.isNull(dgMomPartPlanInfo.getID())){
                throwException("部件ID参数为空!!!", -1);
            }
            //本次录入的计划时间
            if(StringUtils.isNull(dgMomPartPlanInfo.getSTRSCROLLPLANDATE())){
                throwException("本次录入的计划时间参数为空!!!", -1);
            }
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
     * 查询排产记录
     */
    public AjaxResult findPartPlanProductionSchedulingJL(DgMombjpcglcz dgMombjpcglcz,Integer limitLength,Integer startPage) {

        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            Integer totality = 0;
            dgMombjpcglcz.setMOMBY3("部件排产接口日志");
            StringBuilder sql = PartSchedulingSql.findPartPlanProductionSchedulingJL(dgMombjpcglcz);
            List<DgMombjpcglcz> forList = JDBCUtils.getForList(conn, DgMombjpcglcz.class,
                    StringUtils.getPageSqlByOracle(sql.toString(), limitLength, startPage).toString());
            if(forList!=null && forList.size()>0){
                List<DgMombjpcglcz> forList1 = JDBCUtils.getForList(conn, DgMombjpcglcz.class,sql.toString());
                totality = forList1.size();
            }
            conn.commit();
            return AjaxResult.success("查询成功",forList,totality);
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
     * 组装数据
     * 请求集控系统接口
     * 自动备料线
     */
    public AjaxResult momToJKPostProductionPlanBLX(DgMomPartPlanInfo dgMomPartPlanInfo) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List qfxf_list = new ArrayList();
            //查询派工单明细；
            StringBuilder sql = PartSchedulingSql.findDgMomptdispatchorderdetailListSql(null);
            List<DgMomptdispatchorderdetail> dgMomptdispatchorderdetailList = JDBCUtils.getForList(conn, DgMomptdispatchorderdetail.class, sql.toString());
            if(dgMomptdispatchorderdetailList != null && dgMomptdispatchorderdetailList.size() > 0) {

                for (DgMomptdispatchorderdetail dgMomptdispatchorderdetail : dgMomptdispatchorderdetailList) {
                    //查询切法信息；
                    String cuttingwayid = dgMomptdispatchorderdetail.getCUTTINGWAYID();
                    StringBuilder qf_sql = PartSchedulingSql.findQfInfoByIDSql(cuttingwayid);
                    Dgmomptmomglljwlglpljgqfb instance = JDBCUtils.getInstance(conn, Dgmomptmomglljwlglpljgqfb.class, qf_sql.toString());
                    if (instance == null) {
                        throwException("切法主表的数据为空!!!", -1);
                    }
                    //把切法的信息完善到派工单上；
                    dgMomptdispatchorderdetail.setQFBID(instance.getID());
                    dgMomptdispatchorderdetail.setQFBMOMLENGTH(instance.getMOMLENGTH());
                    dgMomptdispatchorderdetail.setQFBMOMMATERIALQUALITY(instance.getMOMMATERIALQUALITY());
                    dgMomptdispatchorderdetail.setQFBMOMNUMBER(instance.getMOMNUMBER());
                    dgMomptdispatchorderdetail.setQFBMOMPIPESECTION(instance.getMOMPIPESECTION());
                    dgMomptdispatchorderdetail.setQFBMOMPLJLBID(instance.getMOMPLJLBID());
                    dgMomptdispatchorderdetail.setQFBMOMSPECIFICATIONS(instance.getMOMSPECIFICATIONS());
                    dgMomptdispatchorderdetail.setQFBMOMPARTORDERPLANIDS(instance.getMOMPARTORDERPLANIDS());
                    dgMomptdispatchorderdetail.setQFBMOMRAWMATERIALID(instance.getMOMMATERIALID());
                    dgMomptdispatchorderdetail.setQFBMOMOUTSIDEDIAMETER(instance.getMOMOUTSIDEDIAMETER());
                    dgMomptdispatchorderdetail.setQFBMOMWALLTHICKNESS(instance.getMOMWALLTHICKNESS());

                    //分组使用
                    dgMomptdispatchorderdetail.setFZZD(dgMomptdispatchorderdetail.getQFBID()+
                            ","+dgMomptdispatchorderdetail.getPLANDATESTR()+
                            ","+dgMomptdispatchorderdetail.getPLANENDDATESTR()+
                            ","+dgMomptdispatchorderdetail.getGROUPNO()+
                            ","+dgMomptdispatchorderdetail.getMOMLINENAME());


                }
                //将派工单明细，按照（切法ID，计划开始时间，计划结束时间，分组号,产线的名称）进行分组;
                Map<String, List<DgMomptdispatchorderdetail>> collect = dgMomptdispatchorderdetailList.stream().collect(Collectors.groupingBy(DgMomptdispatchorderdetail::getFZZD));

                for (String s : collect.keySet()) {
                     List<DgMomptdispatchorderdetail> dgMomptdispatchorderdetailsList = collect.get(s);
                     DgMomptdispatchorderdetail dgMomptdispatchorderdetail = dgMomptdispatchorderdetailsList.get(0);
                     //封装参数；
                     Map<String,Object>  blxxxMap = new HashMap<>();
                     //计划ID（唯一标识）
                     blxxxMap.put("plan_id",dgMomptdispatchorderdetail.getFZZD());
                     //切法ID号
                     blxxxMap.put("plan_task_id",dgMomptdispatchorderdetail.getQFBID());
                     //查询部件图号；
                     StringBuilder partOrderIdSql = PartSchedulingSql.findPlZbById(dgMomptdispatchorderdetail.getQFBMOMPLJLBID());
                     DgMomGlljwlglpljlb instance1 = JDBCUtils.getInstance(conn, DgMomGlljwlglpljlb.class, partOrderIdSql.toString());
                     if(instance1==null){
                         throwException("排料主表的数据为空!!!", -1);
                     }
                     //查询部件计划表；
                     StringBuilder bjjh_sql = PartSchedulingSql.findPardPlanSqlByID(instance1.getMOMPRODUCTIONORDERID());
                     List<DgMomglclfscgl> forList = JDBCUtils.getForList(conn, DgMomglclfscgl.class, bjjh_sql.toString());
                     if(forList==null || forList.size() == 0){
                         throwException("查不到部件计划信息!!!", -1);
                     }
                     String mompartsdrawingnumbers = forList.stream().map(DgMomglclfscgl::getMOMPARTSDRAWINGNUMBER).collect(Collectors.joining(","));
                     //部件图号（多个）
                     //切法ID--》排料主表，获取排料主表中的部件图号
                     blxxxMap.put("part_drawing_no",mompartsdrawingnumbers);
                     //零件图号
                     blxxxMap.put("component_no",null);
                     //产线ID
                     //派工单明细表产线ID字段
                     blxxxMap.put("line_id",dgMomptdispatchorderdetail.getPRODUCTIONLINEID());
                     //产线名称
                     //关联产线表，获取产线名称
                     blxxxMap.put("line_name",dgMomptdispatchorderdetail.getMOMLINENAME());
                     //计划开始时间
                     //派工单明细表计划开始时间
                     blxxxMap.put("plan_start_time",dgMomptdispatchorderdetail.getPLANDATESTR());
                     //计划结束时间
                     //派工单明细表计划结束时间
                     blxxxMap.put("plan_end_time",dgMomptdispatchorderdetail.getPLANENDDATESTR());
                     //班次
                     //派工单明细表班次
                     blxxxMap.put("classes",dgMomptdispatchorderdetail.getMOMCLASSESNAME());
                     //分组号（计划生产顺序：A、B...）
                     //派工单明细表的分组号
                     blxxxMap.put("sequence_no",dgMomptdispatchorderdetail.getGROUPNO());
                     //零件所属工号（订单）
                     //切法ID--》排料主表ID--》工号
                     String momjobnumbers = forList.stream().map(DgMomglclfscgl::getMOMJOBNUMBER).collect(Collectors.joining(","));
                     blxxxMap.put("part_no",momjobnumbers);
                     //排料主表ID
                     blxxxMap.put("discharge_id",dgMomptdispatchorderdetail.getQFBMOMPLJLBID());
                     //原材料材质
                     //切法表
                     blxxxMap.put("materia_quality",dgMomptdispatchorderdetail.getQFBMOMMATERIALQUALITY());
                     //原材料外径
                     //切法表
                     blxxxMap.put("outside_diameter",dgMomptdispatchorderdetail.getQFBMOMOUTSIDEDIAMETER());
                     //原材料壁厚
                     //切法表
                     blxxxMap.put("wall_thickness",dgMomptdispatchorderdetail.getQFBMOMWALLTHICKNESS());
                     //原材料长度
                     //切法表
                     blxxxMap.put("material_length",dgMomptdispatchorderdetail.getQFBMOMLENGTH());
                     //原材料数量
                     //零件的数量/切法明细ID值
                     blxxxMap.put("material_number",0);//================待讨论==================
                     //切割段数
                    blxxxMap.put("cutting_segments_no",0);
                    //根据切法ID，查询切法明细；
                    String qfbid = dgMomptdispatchorderdetail.getQFBID();
                    StringBuilder findQfMxListSql = PartSchedulingSql.findQfMxListSql(qfbid);
                    List<DgMomqfmxb> forList2 = JDBCUtils.getForList(conn, DgMomqfmxb.class, findQfMxListSql.toString());
                    if(forList2 != null && forList2.size() > 0){
                        blxxxMap.put("cutting_segments_no",forList2.size());
                    }


                    //是否等距（0否1是）is_equidistant
                    blxxxMap.put("is_equidistant",0);
                     List<Integer> qFMxLength = new ArrayList<>();
                     for (DgMomptdispatchorderdetail momptdispatchorderdetail : dgMomptdispatchorderdetailsList) {
                         String momqfbmxids = momptdispatchorderdetail.getMOMQFBMXIDS();
                         qFMxLength.add(momqfbmxids.split(",").length);
                     }
                     Integer qFMxNumber = qFMxLength.stream().max(Integer::compareTo).get();
                     if(qFMxNumber == forList2.size()){
                         blxxxMap.put("is_equidistant",1);
                     }


                    //==================================加工详情========================
                     //对组内的元素进行二次分组;
                     List<DgMomptdispatchorderdetail> dgMomptdispatchorderdetailList1 = new ArrayList<>();
                     //多个切法明细
                     for (DgMomptdispatchorderdetail momptdispatchorderdetail : dgMomptdispatchorderdetailsList) {
                         //假如，派工单明细中的切法明细ID有多个，数据要拆开；
                        String momqfbmxids = momptdispatchorderdetail.getMOMQFBMXIDS();
                        if(momqfbmxids.contains(",")){
                            //存在多段
                            String[] split = momqfbmxids.split(",");
                            for (String s1 : split) {
                                DgMomptdispatchorderdetail momptdispatchorderdetail_new = new DgMomptdispatchorderdetail();
                                BeanUtils.copyProperties(momptdispatchorderdetail,momptdispatchorderdetail_new);
                                momptdispatchorderdetail_new.setMOMQFBMXID(s1);
                                dgMomptdispatchorderdetailList1.add(momptdispatchorderdetail_new);
                            }
                        }else{
                            momptdispatchorderdetail.setMOMQFBMXID(momptdispatchorderdetail.getMOMQFBMXIDS());
                            dgMomptdispatchorderdetailList1.add(momptdispatchorderdetail);
                        }
                     }
                     //对组内的元素进行二次分组;
                    for (DgMomptdispatchorderdetail momptdispatchorderdetail : dgMomptdispatchorderdetailList1) {
                        momptdispatchorderdetail.setERFZZD(momptdispatchorderdetail.getBATCHCOMPONENTORDERID()+"DG"+momptdispatchorderdetail.getMOMQFBMXID());
                    }
                    List<Object> task_details_list = new ArrayList<>();
                    Map<String, List<DgMomptdispatchorderdetail>> collect1 = dgMomptdispatchorderdetailList1.stream().collect(Collectors.groupingBy(DgMomptdispatchorderdetail::getERFZZD));
                    for (String s1 : collect1.keySet()) {
                         List<DgMomptdispatchorderdetail> dgMomptdispatchorderdetailsList111 = collect1.get(s1);
                         DgMomptdispatchorderdetail dgMomptdispatchorderdetail111 = dgMomptdispatchorderdetailsList111.get(0);
                         Map<String,Object> task_details_map = new HashMap<>();
                         //生产订单分批ID
                         task_details_map.put("task_id",dgMomptdispatchorderdetail111.getBATCHCOMPONENTORDERID());
//                         //是否切换产线0代表否1代表是
//                         //判断生产订单分批下，本次分组号下的所有派工单明细表绑定的产线是否相同，假如不同，则标志则为1，假如相同则0
//                         //根据生产订单分批的ID,查询订单下所有的派工单；判断派工单绑定的工作产线是否一致；
//                         StringBuilder findDisPatchOrderSql = PartSchedulingSql.findDisPatchOrderList(dgMomptdispatchorderdetail.getBATCHCOMPONENTORDERID());
//                         List<DgMomptdispatchorderdetail> forList1 = JDBCUtils.getForList(conn, DgMomptdispatchorderdetail.class, findDisPatchOrderSql.toString());
//                         if(forList1 == null || forList1.size() == 0){
//                             throwException("查询不到派工单明细信息!!!", -1);
//                         }
//                         //判断是否有多个产线；
//                         Map<String, List<DgMomptdispatchorderdetail>> collect2 = forList1.stream().collect(Collectors.groupingBy(DgMomptdispatchorderdetail::getPRODUCTIONLINEID));
//                         task_details_map.put("is_change",collect2.size() == 1 ? 0 : 1);
                         task_details_map.put("is_change",0);
                         //计划开始时间
                         //派工单明细表计划开始时间
                         task_details_map.put("start_time",dgMomptdispatchorderdetail111.getPLANDATESTR());
                         //计划结束时间
                         //派工单明细表计划结束时间
                         task_details_map.put("end_time",dgMomptdispatchorderdetail111.getPLANENDDATESTR());
                         //班次
                         task_details_map.put("classes",dgMomptdispatchorderdetail111.getMOMCLASSESNAME());
                         //查询切法明细表,获取当前切法的顺序号;
                         String momqfbmxid = dgMomptdispatchorderdetail111.getMOMQFBMXID();
                         StringBuilder qfbInfoSql = PartSchedulingSql.findQfMxInfoByIDSql(momqfbmxid);
                         DgMomqfmxb instance = JDBCUtils.getInstance(conn, DgMomqfmxb.class, qfbInfoSql.toString());
                         //顺序号(原材料内的顺序号)
                         task_details_map.put("sequence_no",instance.getMOMSEGMENTNUMBER().intValue());
                        //根据这些条件查询;
                        String plandatestr = dgMomptdispatchorderdetail111.getPLANDATESTR();
                        String planenddatestr = dgMomptdispatchorderdetail111.getPLANENDDATESTR();
                        String qfbid1 = dgMomptdispatchorderdetail.getQFBID();
                        String groupno = dgMomptdispatchorderdetail.getGROUPNO();
                        StringBuilder sqlTJ = PartSchedulingSql.findDgMomptdispatchorderdetailListSqlTJ(plandatestr,planenddatestr,qfbid1,groupno);
                        List<DgMomptdispatchorderdetail> forList1 = JDBCUtils.getForList(conn, DgMomptdispatchorderdetail.class, sqlTJ.toString());
                        if(forList1.size() == 1){
                            task_details_map.put("Loading_Position",0);
                        }else{
                            Set<String> collect2 = forList1.stream().map(DgMomptdispatchorderdetail::getMOMLINENAME).collect(Collectors.toSet());
                            String collect3 = collect2.stream().collect(Collectors.joining(","));
                            if(collect3.contains("三") && collect3.contains("二")){
                                task_details_map.put("loading_position",3);
                            }else{
                                task_details_map.put("loading_position",2);
                            }
                        }

                        //查询102的工序模版数据;
                        String cj = "102";
                        String ljlb = "管段";
                        StringBuilder gxmbSql = PartSchedulingSql.findGxmbSql(cj,ljlb);
                        List<DgMomPartPlanInfo> forList3 = JDBCUtils.getForList(conn, DgMomPartPlanInfo.class, gxmbSql.toString());
                        if(forList3 == null || forList3.size() == 0){
                            throwException("102车间的工序模版数据为空!!!", -1);
                        }
                        Map<String,Integer> gxMap = new HashMap<>();
                        for (DgMomPartPlanInfo momPartPlanInfo : forList3) {
                            gxMap.put(momPartPlanInfo.getMOMPROCESSNAME(),0);
                        }

                        //封装组内的派工单;
                        List<Object> pgd_task_order_list = new ArrayList<>();
                        for (DgMomptdispatchorderdetail momptdispatchorderdetail : dgMomptdispatchorderdetailsList111) {
                            Map<String,Object> pgdMap = new HashMap<>();
                            pgdMap.put("order_id",momptdispatchorderdetail.getID());
                            pgdMap.put("processes",momptdispatchorderdetail.getPROCESSNAME());
                            gxMap.put(momptdispatchorderdetail.getPROCESSNAME(),1);
                            //加工参数的封装；
                            toMachiningParameter(pgdMap,momptdispatchorderdetail.getPROCESSNAME(),momptdispatchorderdetail);
                            pgd_task_order_list.add(pgdMap);
                        }
                        //循环Map,判断未被占用的工序；
                        for (String s2 : gxMap.keySet()) {
                            if(gxMap.get(s2) == 0){
                                //该工序未被使用;
                                Map<String,Object> pgdMap = new HashMap<>();
                                pgdMap.put("order_id","0");
                                pgdMap.put("processes",s2);
                                //加工参数的封装；
                                toMachiningParameter(pgdMap,s2,null);
                                pgd_task_order_list.add(pgdMap);
                            }
                        }
                         task_details_map.put("task_order",pgd_task_order_list);
                         task_details_list.add(task_details_map);
                    }
                    blxxxMap.put("task_details",task_details_list);
                    qfxf_list.add(blxxxMap);
                }
            }else{
                throwException("没有要下发的派工单明细!!!", -1);
            }
            conn.commit();
            return AjaxResult.success("操作成功",qfxf_list);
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
     * 加工参数的封装；
     * @param pgdmap_p
     * @param processname
     */

    private void toMachiningParameter(Map<String, Object> pgdmap_p, String processname,DgMomptdispatchorderdetail momptdispatchorderdetail) {
        Map<String, Object> pgdMap = new HashMap<>();
        switch(processname){
            case "切管":
                if(momptdispatchorderdetail==null){
                    pgdMap.put("length",0);
                }else{
                    pgdMap.put("length",momptdispatchorderdetail.getLENGTHNUM());
                }
                break;
            case "左倒角":
                if(momptdispatchorderdetail==null){
                    pgdMap.put("broove_1",0);
                    pgdMap.put("DK_1","0");
                }else{
                    //左倒角
                    String leftchamfer = momptdispatchorderdetail.getLEFTCHAMFER();
                    if(StringUtils.isNull(leftchamfer)){
                        leftchamfer = "null";
                    }
                    //左内镗
                    String leftinsideboring = momptdispatchorderdetail.getLEFTINSIDEBORING();
                    if(StringUtils.isNull(leftinsideboring)){
                        leftinsideboring = "null";
                    }
                    if(leftchamfer.contains("U") &&  leftinsideboring.equals("null")){
                        pgdMap.put("broove_1",1);
                    }else if(leftchamfer.equals("null") &&  leftinsideboring.equals("null")){
                        pgdMap.put("broove_1",0);
                    }else if(leftchamfer.contains("V") &&  leftinsideboring.equals("null")){
                        pgdMap.put("broove_1",2);
                    }else if(leftchamfer.contains("V") &&  !leftinsideboring.equals("null")){
                        pgdMap.put("broove_1",3);
                    }
                    if(leftinsideboring.equals("null")){
                        pgdMap.put("DK_1","0");
                    }else{
                        pgdMap.put("DK_1",leftinsideboring);
                    }
                }
                break;
            case "右倒角":
                //右倒角
                if(momptdispatchorderdetail == null){
                    pgdMap.put("broove_2",0);
                    pgdMap.put("DK_2","0");
                }else{
                    String rightchamfer = momptdispatchorderdetail.getRIGHTCHAMFER();
                    if(StringUtils.isNull(rightchamfer)){
                        rightchamfer = "null";
                    }
                    //右内镗
                    String rightlnsideboring = momptdispatchorderdetail.getRIGHTLNSIDEBORING();
                    if(StringUtils.isNull(rightlnsideboring)){
                        rightlnsideboring = "null";
                    }
                    if(rightchamfer.contains("U") &&  rightlnsideboring.equals("null")){
                        pgdMap.put("broove_2",1);
                    }else if(rightchamfer.equals("null") &&  rightlnsideboring.equals("null")){
                        pgdMap.put("broove_2",0);
                    }else if(rightchamfer.contains("V") &&  rightlnsideboring.equals("null")){
                        pgdMap.put("broove_2",2);
                    }else if(rightchamfer.contains("V") &&  !rightlnsideboring.equals("null")){
                        pgdMap.put("broove_2",3);
                    }
                    if(rightlnsideboring.equals("null")){
                        pgdMap.put("DK_2","0");
                    }else{
                        pgdMap.put("DK_2",rightlnsideboring);
                    }
                }
                break;
            case "左磨光":
                if(momptdispatchorderdetail == null){
                    pgdMap.put("polish_1",0);
                }else{
                    String leftpolish = momptdispatchorderdetail.getLEFTPOLISH();
                    if(StringUtils.isNull(leftpolish)){
                        leftpolish = "null";
                    }
                    if(leftpolish.equals("null")){
                        pgdMap.put("polish_1",0);
                    }else{
                        pgdMap.put("polish_1",1);
                    }
                }
                break;
            case "右磨光":
                if(momptdispatchorderdetail == null){
                    pgdMap.put("polish_2",0);
                }else{
                    String rightpolish = momptdispatchorderdetail.getRIGHTPOLISH();
                    if(StringUtils.isNull(rightpolish)){
                        rightpolish = "null";
                    }
                    if(rightpolish.equals("null")){
                        pgdMap.put("polish_2",0);
                    }else{
                        pgdMap.put("polish_2",1);
                    }
                }
                break;
            default:
                pgdMap.put("DK",0);
                break;
        }
        pgdmap_p.put("machining",pgdMap);
    }

    /**
     * 弯管任务
     * 弯管计划下发（SCADA）
     */
    public AjaxResult bendingPlanToScada(DgMomLljjjhglwgjh dgmomlljjjhglwgjh,Integer kua) {
        syslog.info("[bendingPlanToScada] 方法入参：ID={}", dgmomlljjjhglwgjh == null ? "null" : dgmomlljjjhglwgjh.getID());
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //查询未同步的弯管任务；
            String wgids = dgmomlljjjhglwgjh.getID();
            List<Map<String,Object>> wgInformationList = new ArrayList<>();
            Set<String> bjxxSet = new HashSet<>();
            StringBuilder sql = PartSchedulingSql.findBendingPlanList(dgmomlljjjhglwgjh);
            syslog.info("[bendingPlanToScada] 查询弯管任务SQL：{}", sql);
            List<DgMomLljjjhglwgjh> forList = JDBCUtils.getForList(conn, DgMomLljjjhglwgjh.class, sql.toString());
            syslog.info("[bendingPlanToScada] 查询到弯管任务数量：{}", forList == null ? 0 : forList.size());
            if(forList != null && forList.size() > 0){

                pushmsgservice.pushMsgToOne(dgmomlljjjhglwgjh.getUID(), "数据处理启动开始............");
                pushmsgservice.pushMsgToOne(dgmomlljjjhglwgjh.getUID(), "一共有" + forList.size() + "条任务............");


                for (DgMomLljjjhglwgjh dgMomLljjjhglwgjh : forList) {
                    String jobnumber = dgMomLljjjhglwgjh.getJOBNUMBER();
                    String partsdrawingnumber = dgMomLljjjhglwgjh.getPARTSDRAWINGNUMBER();
                    String componentdrawingnumber = dgMomLljjjhglwgjh.getCOMPONENTDRAWINGNUMBER();
                    String bjxx = "【"+jobnumber+" : "+partsdrawingnumber+":"+componentdrawingnumber+"】";
                    bjxxSet.add(bjxx);
                }

                int ii = 0;

                for (DgMomLljjjhglwgjh dgMomLljjjhglwgjh : forList) {
                    ii++;
                    if(ii % 10 == 0){
                        pushmsgservice.pushMsgToOne(dgmomlljjjhglwgjh.getUID(), "处理第" + ii + "条任务开始............");
                        pushmsgservice.pushMsgToOne(dgmomlljjjhglwgjh.getUID(), "处理第" + ii + "条任务开始............");
                    }

                    Map<String,Object> wgjhMap = new HashMap<>();

                    if(StringUtils.isNotEmpty(dgMomLljjjhglwgjh.getCOILSORT())){
                        wgjhMap.put("sequence_no",Integer.parseInt(dgMomLljjjhglwgjh.getCOILSORT()));
                    }else{
                        wgjhMap.put("sequence_no",null);
                    }

                    if(StringUtils.isNotEmpty(dgMomLljjjhglwgjh.getISOUTRING())){
                        wgjhMap.put("isoutring",Integer.parseInt(dgMomLljjjhglwgjh.getISOUTRING()));
                        if(dgMomLljjjhglwgjh.getISOUTRING().equals("0")){
                            wgjhMap.put("panedrawing",dgMomLljjjhglwgjh.getPANEDRAWING());
                        }
                        if(dgMomLljjjhglwgjh.getISOUTRING().equals("1")){
                            wgjhMap.put("panedrawing","外圈");
                        }
                        if(dgMomLljjjhglwgjh.getISOUTRING().equals("2")){
                            wgjhMap.put("panedrawing","固溶热处理");
                        }
                    }else{
                        wgjhMap.put("isoutring",null);
                        wgjhMap.put("panedrawing",null);
                    }


                    //生产任务计划ID 弯管计划ID
                    wgjhMap.put("plan_id",dgMomLljjjhglwgjh.getID());
                    //产线ID
                    wgjhMap.put("line_id",dgMomLljjjhglwgjh.getPRODUCTIONLINEID());
                    //管圈生产订单分批ID
                    wgjhMap.put("task_id",dgMomLljjjhglwgjh.getBATCHCOMPONENTORDERID());
                    //派工单明细ID
                    wgjhMap.put("order_id",dgMomLljjjhglwgjh.getMOMDISPATCHINGDETAILORDERID());
                    //工号,项目名称
                    wgjhMap.put("Part_no",dgMomLljjjhglwgjh.getJOBNUMBER());

                    wgjhMap.put("projectname",dgMomLljjjhglwgjh.getPROJECTNAME());
                    //部件图号
                    wgjhMap.put("Part_drawing_no",dgMomLljjjhglwgjh.getPARTSDRAWINGNUMBER());
                    //零件图号
                    wgjhMap.put("DrawingNum",dgMomLljjjhglwgjh.getCOMPONENTDRAWINGNUMBER());
                    //需要完成的总数量
                    wgjhMap.put("NUM",dgMomLljjjhglwgjh.getMOMDEMANDQTY());
                    //开始时间
                    wgjhMap.put("StartTime",dgMomLljjjhglwgjh.getBEGINDATESTR());
                    //结束时间
                    wgjhMap.put("EndTime",dgMomLljjjhglwgjh.getENDDATESTR());
                    //顺序号
                    wgjhMap.put("Sequence_no",dgMomLljjjhglwgjh.getSEQUENCENO());

                    //管圈长度
                    wgjhMap.put("Length",dgMomLljjjhglwgjh.getMOMLENGTHNUMBER());
                    wgjhMap.put("bend_length",dgMomLljjjhglwgjh.getLENGTH());

                    String elbowcontent = dgMomLljjjhglwgjh.getELBOWCONTENT();
                    List<Map<String,Object>> bendingInformation = new ArrayList<>();
                    if(elbowcontent != null && !elbowcontent.equals("")){
                        elbowcontent = elbowcontent.replace("[","");
                        elbowcontent = elbowcontent.replace("]","");
                        elbowcontent = elbowcontent+",";
                        String[] split = elbowcontent.split("},");
                        for (String s : split) {
                            //起弯点//弯管长度//弯管角度
                            Map<String,Object> wgInfoMap = JSONUtils.readJson2Object(s+"}",Map.class);
                            bendingInformation.add(wgInfoMap);
                        }
                    }
                    wgjhMap.put("Bending_information",bendingInformation);
                    //弯管信息====================
                    wgInformationList.add(wgjhMap);
                    if(ii % 10 == 0) {
                        pushmsgservice.pushMsgToOne(dgmomlljjjhglwgjh.getUID(), "处理第" + ii + "条任务结束............");
                        pushmsgservice.pushMsgToOne(dgmomlljjjhglwgjh.getUID(), "处理第" + ii + "条任务结束............");
                    }

                }
                //更新弯管的下发状态；
                syslog.info("[bendingPlanToScada] 开始更新弯管下发状态，wgids={}", wgids);
                StringBuilder updateWgXfStaueSql = PartSchedulingSql.updateWgXfStaueSql(wgids);
                int update = JDBCUtils.update(conn, updateWgXfStaueSql.toString());
                if(update==0){
                    syslog.error("[bendingPlanToScada] 更新弯管下发状态失败，wgids={}", wgids);
                    throwException("更新弯管的下发状态失败!!!", -1);
                }
                syslog.info("[bendingPlanToScada] 更新弯管下发状态成功，影响行数={}", update);
                //操作记录；
                //保存排产
                String bjids = wgids;
                DgMombjpcglcz dgMombjpcglcz = new DgMombjpcglcz();
                dgMombjpcglcz.setID(UUID.randomUUID().toString());
                //dgMombjpcglcz.setMOMBY1(bjids);
                dgMombjpcglcz.setMOMBY2(bjxxSet.stream().collect(Collectors.joining(",")));
                dgMombjpcglcz.setMOMBY3("弯管任务接口日志");
                dgMombjpcglcz.setMOMCREATEEDIT_CREATEDBY(LoginPersonInfo.getLoginPersonInfo());
                dgMombjpcglcz.setMOMCREATEEDIT_CREATEDON(new java.sql.Date(new Date().getTime()));
                dgMombjpcglcz.setMOMDATASTATE("0");
                dgMombjpcglcz.setMOMPROSCHEDULPER(dgMombjpcglcz.getMOMCREATEEDIT_CREATEDBY());
                dgMombjpcglcz.setMOMPROSCHEDULTIME(dgMombjpcglcz.getMOMCREATEEDIT_CREATEDON());
                dgMombjpcglcz.setMOMPROSCHEDULSTATUE("0");
                //保存
                StringBuilder sql1 =  PartSchedulingSql.saveDgMombjpcglcz();




                //请求集控系统接口;
                String url = "";
                String operationcode = "";
                String params = "";

                if(kua == 7){
                    //如果是7跨
                    url = ConstantAllocation.ESB_ZS+"/com.dec.mfg.mdc.dg102.PostProductionPlanWGPT";
                    operationcode = "com.dec.mfg.mdc.dg102.PostProductionPlanWGPT";
                    params = JSONUtils.list2Json(wgInformationList);
                }else{
                    //如果是6跨
                    url = "https://gyesb.dbc.com.cn:443/com.dec.mfg.mdc.dg102.SubmitAPI";
                    operationcode = "com.dec.mfg.mdc.dg102.SubmitAPI";
                    Map<String,Object> mapParams = new HashMap<>();
                    mapParams.put("MineName","东锅孪生102");
                    mapParams.put("api_id","WGJHXF_EX");
                    mapParams.put("data",wgInformationList);
                    params = JSONUtils.map2Json(mapParams);
                }


                int update111 = JDBCUtils.updatePlus(conn, sql1.toString(),
                        params,
                        dgMombjpcglcz.getID(),dgMombjpcglcz.getMOMBY1(),dgMombjpcglcz.getMOMBY2(),dgMombjpcglcz.getMOMBY3(),
                        dgMombjpcglcz.getMOMCREATEEDIT_CREATEDBY(),dgMombjpcglcz.getMOMCREATEEDIT_CREATEDON(),
                        dgMombjpcglcz.getMOMDATASTATE(),dgMombjpcglcz.getMOMPROSCHEDULPER(),dgMombjpcglcz.getMOMPROSCHEDULTIME(),
                        dgMombjpcglcz.getMOMPROSCHEDULSTATUE());
                if(update111 == 0){
                    syslog.error("[bendingPlanToScada] 保存排产操作记录失败，操作记录ID={}", dgMombjpcglcz.getID());
                    throwException("保存排产时SQL失败!!!", -1);
                }
                syslog.info("[bendingPlanToScada] 保存排产操作记录成功，操作记录ID={}", dgMombjpcglcz.getID());
                pushmsgservice.pushMsgToOne(dgmomlljjjhglwgjh.getUID(),"保存排产记录............");
                pushmsgservice.pushMsgToOne(dgmomlljjjhglwgjh.getUID(),"保存排产记录............");
                //接口===================================================================================================
                System.out.println("===================请求参数：+"+JSONUtils.list2Json(wgInformationList));
                syslog.info("===================请求参数：+"+JSONUtils.list2Json(wgInformationList));




                RequestBody body = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), params);
                OkHttpClient client = new OkHttpClient.Builder()
                        .connectTimeout(60*5, TimeUnit.SECONDS)  //连接超时
                        .readTimeout(60*5, TimeUnit.SECONDS)     //读取超时
                        .writeTimeout(60*5, TimeUnit.SECONDS)    //写入超时
                        .build();



                Request request = new Request.Builder()
                        .url(url)
                        .method("POST", body)
                        .addHeader("Content-Type", "application/json")
                        .addHeader("ClientId", "com.dec.mfg.scada")
                        .addHeader("OperationCode", operationcode)
                        .build();

                try {
                    Response response = client.newCall(request).execute();
                    String returnDate = response.body().string();
                    System.out.println("===================返回结果：+"+returnDate);
                    syslog.info("===================返回结果：+"+returnDate);
                    syslog.info("[bendingPlanToScada] 集控系统接口响应码={}，响应体={}", response.code(), returnDate);
                    if(response.code() == 200){
                        Map map = JSONUtils.readJson2Object(returnDate, Map.class);
                        Boolean returnStaute = (Boolean) map.get("data");
                        if(!returnStaute){
                            syslog.error("[bendingPlanToScada] 集控系统接口返回业务失败，mesg={}", map.get("mesg"));
                            throwException(map.get("mesg")+"", -1);
                        }
                        syslog.info("[bendingPlanToScada] 集控系统接口调用成功");
                    }else{
                        syslog.error("[bendingPlanToScada] 集控系统接口HTTP异常，code={}", response.code());
                        throwException("集控系统接口异常", -1);
                    }
                } catch (IOException e) {
                    syslog.error("[bendingPlanToScada] 集控系统接口网络异常：{}", e.getMessage(), e);
                    throwException("集控系统接口异常:"+e.getMessage(), -1);
                }
            }
            conn.commit();
            syslog.info("[bendingPlanToScada] 事务提交成功，本次共处理弯管任务：{}条", wgInformationList.size());
            return AjaxResult.success("操作成功",wgInformationList);
        } catch (BaseRuntimeException e) {
            syslog.error("[bendingPlanToScada] 业务异常：{}", e.getAlterErrMessage(), e);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error(e.getAlterErrMessage());
        } catch (Exception e) {
            syslog.error("[bendingPlanToScada] 未知异常：{}", e.getMessage(), e);
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
            return AjaxResult.error("系统未知异常，联系管理员！！！");
        } finally {
            JDBCUtils.closeResource(conn, null, null);
            syslog.info("[bendingPlanToScada] 方法执行完毕");
            pushmsgservice.pushMsgToOne(dgmomlljjjhglwgjh.getUID(),"数据处理最终结束............");
            pushmsgservice.pushMsgToOne(dgmomlljjjhglwgjh.getUID(),"数据处理最终结束............");
        }


    }

    /**
     * 查询产线信息
     * 102
     */
    public AjaxResult findLineManagement(DgMomLineManagement dgmomlinemanagement) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //查询所有的产线
            StringBuilder cxSql = PartSchedulingSql.findLineManagementSql1(dgmomlinemanagement);
            List<DgMomLineManagement> forList1 = JDBCUtils.getForList(conn, DgMomLineManagement.class, cxSql.toString());
            if(forList1 == null || forList1.size() == 0){
                throwException("102产线列表数据异常!!!", -1);
            }
            //获取产线的最晚占用时间
            for (DgMomLineManagement dgMomLineManagement : forList1) {
                StringBuilder dispatchOrderTime = PartSchedulingSql.findDispatchOrderTime(dgMomLineManagement.getID());
                DgMomLineManagement instance = JDBCUtils.getInstance(conn, DgMomLineManagement.class, dispatchOrderTime.toString());
                if(instance != null && instance.getPLANENDDATESTR() != null){
                    dgMomLineManagement.setFREETIME(instance.getPLANENDDATESTR());
                }
            }
            conn.commit();
            return AjaxResult.success("操作成功",forList1);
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
     * 查看排产的参数和结果
     * @param dgMombjpcglcz
     * @return
     */
    public AjaxResult findPartSchedulingParamterAndResult(DgMombjpcglcz dgMombjpcglcz) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            Map resultValues = null;
            String id = dgMombjpcglcz.getID();
            /**
             * 参数类型
             * 1:查看请求参数
             * 2:查看返回结果
             */
            Integer paramtype = dgMombjpcglcz.getPARAMTYPE();
            if(paramtype==1){
                //查看请求参数
                StringBuilder sql = PartSchedulingSql.findPartSchedulingParamter(id);
                DgMombjpcglcz instance = JDBCUtils.getInstanceBlob(conn, DgMombjpcglcz.class,"MOMREQUESTPARAMETER",sql.toString());
                if(instance != null && instance.getMOMREQUESTPARAMETER()!=null){
                   String blobValues = instance.getMOMREQUESTPARAMETER();
                    if(!StringUtils.isNull(blobValues)){
                        resultValues = JSONUtils.readJson2Object(blobValues,Map.class);
                    }
                }
            }else{
                //查看请求参数
                StringBuilder sql = PartSchedulingSql.findPartSchedulingResult(id);
                DgMombjpcglcz instance = JDBCUtils.getInstanceBlob(conn, DgMombjpcglcz.class,"MOMRETURNRESULT",sql.toString());
                if(instance != null && instance.getMOMRETURNRESULT()!=null){
                    String blobValues = instance.getMOMRETURNRESULT();
                    if(!StringUtils.isNull(blobValues)){
                        resultValues = JSONUtils.readJson2Object(blobValues,Map.class);
                    }
                }
            }
            conn.commit();
            return AjaxResult.success("操作成功",resultValues);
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

    public AjaxResult findBendingPlanToScada(DgMomLljjjhglwgjh dgmomlljjjhglwgjh) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            //查询未同步的弯管任务；
            StringBuilder sql = PartSchedulingSql.findBendingPlanList(dgmomlljjjhglwgjh);
            List<DgMomLljjjhglwgjh> forList = JDBCUtils.getForList(conn, DgMomLljjjhglwgjh.class, sql.toString());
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
     * 部件下发排产系统;
     * 排产重发；
     */
    public AjaxResult retransmissionPartPlanProductionScheduling(DgMomPartPlanPlus dgMomPartPlanPlus) {
        Connection conn = null;
        String returnDate = "";
        boolean flag = true;
        String momby5 = "";
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            String id = dgMomPartPlanPlus.getID();
            String requestparameterbody = dgMomPartPlanPlus.getREQUESTPARAMETERBODY();
            //请求APS接口;
            RequestBody body = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), requestparameterbody);
            OkHttpClient client = new OkHttpClient();
            Request request = new Request.Builder()
                    .url(ConstantAllocation.APS+"/zyw-aps/componentOrders/receiveMomData")
                    .method("POST", body)
                    .addHeader("Content-Type", "application/json")
                    .build();
            try {
                Response response = client.newCall(request).execute();
                returnDate = response.body().string();
                if(response.code() == 200){
                    Map map = JSONUtils.readJson2Object(returnDate, Map.class);
                    Boolean returnStaute = (Boolean) map.get("success");
                    if(!returnStaute){
                        flag = false; //接口失败
                    }else{
                        flag = true;  //接口成功
                    }
                }else{
                    flag = false; //接口失败
                }
            } catch (IOException e) {
                returnDate = e.getMessage();
                flag = false;     //接口失败
            }

            if(flag){
                //接口成功：
                momby5 = "接口成功";
                returnDate = "接口成功:"+returnDate;
            }else{
                //接口失败
                momby5 = "接口失败";
                returnDate = "接口失败:"+returnDate;
            }
            //返回结果保存到记录中；
            StringBuilder sql = PartSchedulingSql.updatePartPlanPC();
            int update = JDBCUtils.update(conn, sql.toString(), returnDate,momby5, id);
            if(update==0){
                throwException("更新部件排产信息失败!!!", -1);
            }
            conn.commit();
            return AjaxResult.success("操作成功");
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
     * 部件下发排产系统;
     * 排产撤回；
     */

    public AjaxResult revocationPartPlanProductionScheduling(DgMomPartPlanPlus dgMomPartPlanPlus) {
        Connection conn = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            String id = dgMomPartPlanPlus.getID();
            String momby2 = dgMomPartPlanPlus.getMOMBY2();
            //【118361 : 194N211MX】,
            momby2 = momby2.replace(",","");
            momby2 = momby2.replace("【","");
            momby2 = momby2.replace("】","");
            String gh = momby2.split(" : ")[0];
            String bjh = momby2.split(" : ")[1];
            StringBuilder findBjjhSql = PartSchedulingSql.findBjjhSql(gh,bjh);
            DgMomPartPlanPlus instance = JDBCUtils.getInstance(conn, DgMomPartPlanPlus.class, findBjjhSql.toString());
            if(instance == null || instance.getID() == null){
                throwException("部件信息查询失败!!!", -1);
            }
            //更新部件计划的下发状态；
            StringBuilder updatePartXF = PartSchedulingSql.updatePartXF(instance.getID());
            int update111 = JDBCUtils.update(conn, updatePartXF.toString());
            if(update111==0){
                throwException("更新部件计划的下发状态失败!!!", -1);
            }
            //更新拼法主表的占用数量；
            StringBuilder updateQFB = PartSchedulingSql.updateQFB(instance.getID());
            int update222 = JDBCUtils.update(conn, updateQFB.toString());
            if(update222==0){
                throwException("更新拼法主表的占用数量失败!!!", -1);
            }
            //删除排料记录
            StringBuilder updateBJPC = PartSchedulingSql.updateBJPC(id);
            int update333 = JDBCUtils.update(conn, updateBJPC.toString());
            if(update333==0){
                throwException("删除排料记录失败!!!", -1);
            }
            conn.commit();
            return AjaxResult.success("操作成功");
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
