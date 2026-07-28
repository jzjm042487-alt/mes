package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.rollweldingplan106.service.impl;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.sql.PublicDataSql;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationPlan106New.entity.Process;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationReportService106.entity.CompData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationReportService106.service.impl.MaterialPreparationReportServiceImpl106;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationReportService106.sql.MaterialPreparationReportSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.rollweldingplan106.entity.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.sql.MaterialPreparationPlanService106Sql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.rollweldingplan106.entity.dto.ComponentDataDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.rollweldingplan106.service.RollWeldingPlanService106;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.rollweldingplan106.sql.RollWeldingPlanSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.rollweldingplan106.vo.RollWeldingPlanVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.*;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.core.session.CafSession;
import jdk.nashorn.internal.scripts.JS;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.Number;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

import static com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.service.impl.MaterialPreparationPlanServiceImpl106.handleException;

/**
 * @author LJ
 * @date 2025/5/13$
 * @see
 */
@Service
@Slf4j
public class RollWeldingPlanServiceImpl106 implements RollWeldingPlanService106 {

    private Logger logger = LoggerFactory.getLogger(RollWeldingPlanServiceImpl106.class);

    JDBCUtils jdbcUtils = new JDBCUtils();
    @Override
    public JSONObject getPartOrderData(PartOrder order) {
        JSONObject JS = new JSONObject();
        Connection conn = null;

        try {

            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询卷焊计划部件数据开始");
            List<PartOrder> list = jdbcUtils.getForList(conn, PartOrder.class, RollWeldingPlanSql.getPartOrderDataSql(RollWeldingPlanSql.partOrderDataSql, order));
            Map<String, List<PartOrder>> map = list.stream().collect(
                    Collectors.groupingBy(PartOrder::getProjectDate)
            );
            JS.put("data", ObjectUtil.isEmpty(map) ? new HashMap<String, List<PartOrder>>() : map);
            JS.put("info", "查询卷焊计划部件数据成功!");
            JS.put("status", 200);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询卷焊计划部件数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }
    @Override
    public JSONObject getCompData(PartOrder order) {
        JSONObject JS = new JSONObject();
        Connection conn = null;

        try {

            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询卷焊计划零件数据开始");
            List<ComponentData> list = jdbcUtils.getForList(conn, ComponentData.class, RollWeldingPlanSql.componentDataSql, order.getId());

            JS.put("data", ObjectUtil.isEmpty(list) ? new HashMap<String, List<PartOrder>>() : list);
            JS.put("info", "查询卷焊计划零件数据成功!");
            JS.put("status", 200);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询卷焊计划零件数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }
    @Override
    public JSONObject getRollWeldingData(ComponentDataDto dto) {
        JSONObject JS = new JSONObject();
        Connection conn = null;

        try {

            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询卷焊计划首页数据开始");
            List<ComponentData> list = jdbcUtils.getForList(conn, ComponentData.class, PublicDataSql.pageDataSql(RollWeldingPlanSql.getRollWeldingDataSql(RollWeldingPlanSql.queryRollWeldingDataSql,dto),  dto.getPageSize(),dto.getCurrentPage()));
            BigDecimal total = jdbcUtils.getValue(conn, PublicDataSql.countDataSql(RollWeldingPlanSql.getRollWeldingDataSql(RollWeldingPlanSql.queryRollWeldingDataSql,dto)));
            JS.put("data", ObjectUtil.isEmpty(list) ? new ArrayList<>() : list);
            JS.put("total", ObjectUtil.isEmpty(list) ? 0 : total);
            JS.put("info", "查询卷焊计划首页数据成功!");
            JS.put("status", 200);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询卷焊计划首页数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }
    @Override
    public JSONObject checkParam(ComponentData componentData) {
        JSONObject JS = new JSONObject();
        Connection conn = null;

        try {

            conn = jdbcUtils.getConnection();

            log.info(">>>>>>>>>>>>>>>>>>>>>>查询卷焊计划参数数据开始");
            Map<String,Object> data=modifyMessage(componentData);
            JS.put("data", ObjectUtil.isEmpty(data) ? new ArrayList<>() : data);

            JS.put("info", "查询卷焊计划参数数据成功!");
            JS.put("status", 200);

        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询卷焊计划参数数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }
    @Override
    public JSONObject getClassData106() {
        JSONObject JS = new JSONObject();
        Connection conn = null;

        try {

            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询106班组数据开始");
            List<ClassData> list = jdbcUtils.getForList(conn, ClassData.class, RollWeldingPlanSql.classDataSql1);

            JS.put("data", ObjectUtil.isEmpty(list) ? new HashMap<String, List<PartOrder>>() : list);
            JS.put("info", "查询106班组数据成功!");
            JS.put("status", 200);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询106班组数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }
    @Override
    public JSONObject saveRollWeldingPlanData106(RollWeldingPlanVo vo) {
        JSONObject JS = new JSONObject();
        Connection conn = null;

        try {

            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>保存卷焊数据开始, 输入参数: {}", vo);
            for (ComponentData data: vo.getComponentDataList()) {
            ComponentData componentData = jdbcUtils.getInstance(conn, ComponentData.class, RollWeldingPlanSql.selectDisOrderSql, data.getId());
                processDispatchOrder(conn, data, componentData,vo);
            }
            JS.put("info", "保存卷焊数据成功!");
            JS.put("status", 200);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>保存卷焊数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }
    private void processDispatchOrder(Connection conn, ComponentData planData,ComponentData data,RollWeldingPlanVo vo) throws Exception {

            String status = "1";
            if (data.getQty().intValue() ==
                    (data.getTeamPlanFinishQty().intValue() + planData.getCurrentDispatchNumber().intValue())) {
                status = "2";
            }

            int updateResult = jdbcUtils.update(conn, MaterialPreparationPlanService106Sql.updateDisOrderSql,
                    planData.getCurrentDispatchNumber(),
                    status,
                    new UserData().getUserData(),
                    new UserData().getNowTime().toString(),
                    data.getId());
            planData.setId(UUID.randomUUID().toString());
            int insertResult = jdbcUtils.update(conn, RollWeldingPlanSql.insertDispDetailSql,
                    planData.getId(),
                    planData.getCurrentDispatchNumber(),
                    data.getId(),
                    "0",
                    vo.getTeamId(),
                    new UserData().getUserData(),
                    new UserData().getNowTime().toString(),
                    new UserData().getNowTime().toString(),
                    0,
                    vo.getClassId(),
                    planData.getPlanDate());

            if (updateResult == 0) {
                throw new RuntimeException("派工单更新失败!");
            }
            if (insertResult == 0) {
                throw new RuntimeException("派工单明细新增失败!");
            }
        Map<String,Object> param = modifyMessage(planData);
        getResult(param);

    }

    private Map<String, Object> modifyMessage(ComponentData data) {
        Map<String, Object> map = new HashMap<>();
        map.put("taskNo",data.getId());
        map.put("productDate",data.getPlanDate());
        map.put("timestamp",  new Date().getTime());
        map.put("component_Number", data.getMomPartsDrawingNumber());
        map.put("work_Number", data.getMomJobNumber());
        map.put("part_Number", data.getComponentDrawingNumber());
        map.put("part_Name", data.getComponentDrawingName());
        map.put("part_Length", data.getLen());
        map.put("part_Width", data.getWidth());
        map.put("part_Thick", data.getWallThick());
        map.put("part_Material", data.getMrl());
        map.put("material_Type", data.getMomMaterialType());
        map.put("quantity", data.getCurrentDispatchNumber());
        return map;
    }

    public void getResult(Map<String, Object> postMap) throws RuntimeException {

        long timestamp = new java.util.Date().getTime() / 1000L;
        String url = "http://10.81.201.80:9292/com.dec.mfg.mdc.dg106.TaskManager";
        logger.error("url:" + url + "  param:" + JSONObject.toJSONString(postMap));
        String str = HttpRequest
                .post(url)
                .header("Content-Type", "application/json")
                .header("X-Timestamp", String.valueOf(timestamp))
                .header("ClientId", "com.dec.mfg.mdc")
                .header("OperationCode", "com.dec.mfg.mdc.dg106.TaskManager")
                .body(JSONObject.toJSONString(postMap))
                .execute().body();
        logger.error("result:" + str);
        JSONObject data = JSON.parseObject(str);
        String code = data.getString("Code");
        if (!"200".equals(code)) {
            throw new RuntimeException(data.getString("Message"));
        }
    }
    SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    public JSONObject addRollWeldingReport(Map paramMap) {
        return PuMethod.method(conn -> {

            JSONObject JS = new JSONObject();
            try {
                log.error(">>>>>>>>>>>>>>>>>>>>>>卷板工单报工开始, 输入参数: {}", paramMap);
                logger.error("===========================卷板工单报工开始" + format.format(new Date()));
                if (StringUtil.isEmpty(paramMap) || StringUtil.isEmpty(paramMap.get("taskNo")) || StringUtil.isEmpty(paramMap.get("reportTime"))
                        || StringUtil.isEmpty(paramMap.get("reportType"))) {
                    throw new RuntimeException("参数不能为空");
                }
//            {"taskNo":"202504290055","reportTime":"2025-4-29 02:10:12","reportType":2}
                CompData data = JDBCUtils.getInstance(conn, CompData.class,
                        RollWeldingPlanSql.queryBlDataSql, paramMap.get("taskNo"));
                if (data == null)
                    throw new RuntimeException("该卷焊id未找到计划");
                if (data.getMomPlannedQuantity().compareTo(data.getMomCompleteQuantity()) == 0)
                    throw new RuntimeException("该计划已报工完成");
                data.setReportQuantity(new BigDecimal(Number.FIRST.getNumber()));
                String queryDispatchOrderSql = MaterialPreparationReportSql.selectDispatchOrderSql;
                List<String> userIds = new ArrayList<>();
                userIds.add("664c4207-3ebe-4925-a775-82dcc5de4b64");
                JS=compReport(conn, data, queryDispatchOrderSql, userIds, (Integer) paramMap.get("reportType"),JS);
                logger.error("===========================卷板工单报工结束" + format.format(new Date()));
                JS.put("Code", 200);
                JS.put("Message", "报工成功!");
                } catch (Exception e) {
                JS.put("Code", 400);
                JS.put("RemainingQuantity",0);
                JS.put("Message", "报工失败,"+e.getLocalizedMessage());
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>卷板工单报工结束");
                return JS;
            }

        });
    }

    private JSONObject compReport(Connection conn, CompData data, String queryDispatchOrderSql, List<String> userIds, Integer reportType,JSONObject JS) throws Exception {
        queryDispatchOrderSql = queryDispatchOrderSql + " and MomBLId=? ";
        if (ObjectUtil.isNotEmpty(reportType))
            if (2==reportType)
                queryDispatchOrderSql = queryDispatchOrderSql + " and instr(MomProcessName,'焊')>0 ";
            else if (1==reportType)
                queryDispatchOrderSql = queryDispatchOrderSql + " and instr(MomProcessName,'卷')>0 ";
        List<Process> dispatchOrders = JDBCUtils.getForList(conn, Process.class, queryDispatchOrderSql, data.getId());
        if (ObjectUtil.isEmpty(dispatchOrders) && dispatchOrders.size() == 0)
            throw new RuntimeException("没有找到对应的派工单!");
        for (Process dispatchOrder : dispatchOrders) {
            JS.put("RemainingQuantity",dispatchOrder.getTeamPlanFinishQty().subtract(dispatchOrder.getFinishedNum().add(data.getReportQuantity())));
            //派工单状态
            String status = MaterialPreparationReportServiceImpl106.getStatus(data, dispatchOrder);
            //更新派工单
            int result = JDBCUtils.update(conn, MaterialPreparationReportSql.updateDispatchOrderSql, data.getReportQuantity(), status, dispatchOrder.getId());
            if (result == 0) {
                throw new RuntimeException("更新派工单的下发数量和下发状态时发生了SQL异常!!!");
            }

            //更新报工记录
            MaterialPreparationReportServiceImpl106.updateBG(conn, data, dispatchOrder, userIds);
            //更新派工单下序状态
//            HttpUtil.updateNextOrderStatus(dispatchOrder.getId());
        }
        if (reportType.equals(Number.TWO.getNumber())) {
            String zzpId = MaterialPreparationReportServiceImpl106.getZzpId(conn, data.getId());
            if (StringUtils.isNotEmpty(zzpId))
                MaterialPreparationReportServiceImpl106.updateZZPData(conn, data.getReportQuantity(), zzpId);
            else
                //新增在制品
                MaterialPreparationReportServiceImpl106.insertZZP(data.getReportQuantity(), conn, data, Number.TWO.getNumber());

            //扣减库存
            MaterialPreparationReportServiceImpl106.deleteZZP(conn, data, data.getReportQuantity(), Number.ZERO.getNumber());

            //更新备料计划明细表
            Integer result = JDBCUtils.update(conn, MaterialPreparationReportSql.updateJHSql, data.getReportQuantity(), data.getId());

            if (result == 0)
                throw new RuntimeException("更新备料计划明细表失败!");
        }
        return JS;
    }

//    public JSONObject addRollWeldingReport(Map paramMap) {
//        JSONObject JS = new JSONObject();
//        Connection conn = null;
//
//        try {
//            CafSession curSession = CAFContext.current.getCurrentSession();
//            conn = jdbcUtils.getConnection();
//            conn.setAutoCommit(false);
//            log.info(">>>>>>>>>>>>>>>>>>>>>>卷板工单报工开始, 输入参数: {}", paramMap);
//            logger.error("===========================卷板工单报工开始"+ format.format(new Date()));
//            if(StringUtil.isEmpty(paramMap) || StringUtil.isEmpty(paramMap.get("taskNo")) || StringUtil.isEmpty(paramMap.get("reportTime"))){
//                throw new RuntimeException("参数不能为空");
//            }
////            {"taskNo":"202504290055","reportTime":"2025-4-29 02:10:12","reportType":2}
//            //根据派工单明细id（taskNo）查询派工单信息
//            StringBuilder queryOrderDetailSql = new StringBuilder("select dd.ID,NVL(dd.REPORTQTY,0) as REPORTQTY,NVL(dd.DISPATCHNUMBER,0) as PLANNUMBER,dd.DISPATCHORDERID,d.BATCHCOMPONENTORDERID,d.PARTORDERPLANID,cbo.COMPONENTORDERID,dd.teamid,d.QTY," +
//                    "d.basetotalmanhour,NVL(d.finishednum,0) as finishednum,d.QTY,d.processserialnumber from  DGMOMPTDISPATCHORDERDETAIL dd");
//            queryOrderDetailSql.append(" INNER JOIN DGMOMPTDISPATCHORDER d on d.id = dd.DISPATCHORDERID ");
//            queryOrderDetailSql.append(" INNER JOIN DGMOMPTCOMPONENTBATCHORDER cbo on cbo.id =  d.BATCHCOMPONENTORDERID ");
//            queryOrderDetailSql.append(" where dd.id = '" + paramMap.get("taskNo") + "'");
//            DispatchOrderDetail detail = JDBCUtils.getInstance(conn, DispatchOrderDetail.class, queryOrderDetailSql.toString());
//
//            //生成报工记录和明细表
//            OrderReport orderReport = new OrderReport();
//            orderReport.setId(UUID.randomUUID().toString());
//            orderReport.setMomCompleteQuantno("1");
//            orderReport.setMomDispatchOrder(detail.getDispatchOrderId());
//            orderReport.setMomDispatchOrderDetail(detail.getId());
//            orderReport.setMomEndTime(new Timestamp(new Date().getTime()));
//            orderReport.setMomPartId(detail.getPartorderplanid());
//            orderReport.setMomPartOrder(detail.getBatchComponentorderId());
//            orderReport.setVersion(new Timestamp(new Date().getTime()));
//            orderReport.setMomlsabandon("0");
//            orderReport.setMomdatastate("0");
//            orderReport.setMomcreateedit_createdby(curSession.getUserName());
//            orderReport.setMomcreateedit_createdon(new Timestamp(new Date().getTime()));
//
//
//            //调用汇总报工人和报工时间接口
//            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
//            List<DgMomFgmJs> reportMapList = new ArrayList<>();
//
//            List<OrderReportDetail> reportDetailList = new ArrayList<>();
//            OrderReportDetail orderReportDetail = new OrderReportDetail();
//            orderReportDetail.setId(UUID.randomUUID().toString());
//            orderReportDetail.setParentid(orderReport.getId());
//            orderReportDetail.setMomCompleteQuantno("1");
//            orderReportDetail.setVersion(new Timestamp(new Date().getTime()));
//            orderReportDetail.setMomlsabandon("0");
//            orderReportDetail.setMomdatastate("0");
//            orderReportDetail.setMomcreateedit_createdby(curSession.getUserName());
//            orderReportDetail.setMomcreateedit_createdon(new Timestamp(new Date().getTime()));
////            orderReportDetail.setMomby10(String.valueOf(detail.getBasetotalmanhour()));
////                orderReportDetail.setMomEmployeeId(curSession.getUserId());
//
//            reportDetailList.add(orderReportDetail);
//
//            DgMomFgmJs js = new DgMomFgmJs();
//            js.setDISPATCHORDERID(detail.getDispatchOrderId());
//            js.setREPORTINGWORKER("jb");
//            if(StringUtil.isNotEmpty(paramMap.get("reportTime"))){
//                js.setREPORTWORKTIME(sdf.format(new Timestamp(sdf.parse((String) paramMap.get("reportTime")).getTime())));
//            }else{
//                js.setREPORTWORKTIME(sdf.format(new Date()));
//            }
//
//            reportMapList.add(js);
//
//            int count2 = jdbcUtils.update(conn, RollWeldingPlanSql.insertOrderReportSql, orderReport.getId(), orderReport.getMomCompleteQuantno(), orderReport.getMomDispatchOrder(),
//                    orderReport.getMomDispatchOrderDetail(), orderReport.getMomEndTime(), orderReport.getMomPartId(), orderReport.getMomPartOrder(),
//                    orderReport.getMomExtensionPlanId(), orderReport.getMomHeaderCode(), orderReport.getMomTailCode(), orderReport.getMomweldingdirection(),
//                    orderReport.getVersion(), orderReport.getMomdatastate(), orderReport.getMomlsabandon(), orderReport.getMomcreateedit_createdon(), orderReport.getMomcreateedit_createdby(),
//                    orderReport.getRemark(),orderReport.getAttachmentId(),orderReport.getInspectionNumber());
//            if (count2 == 0) {
//                throw new RuntimeException("生成班组报工Sql异常！");
//            }
//
//            PreparedStatement ps = null;
//            ps = conn.prepareStatement(RollWeldingPlanSql.insertOrderReportDetailSql);
//
//            for (OrderReportDetail insert : reportDetailList) {
//                ps.setObject(1, insert.getId());
//                ps.setObject(2, insert.getMomCompleteQuantno());
//                ps.setObject(3, insert.getParentid());
//                ps.setObject(4, insert.getMomEmployeeId());
//                ps.setObject(5, insert.getMomdatastate());
//                ps.setObject(6, insert.getMomlsabandon());
//                ps.setObject(7, insert.getMomcreateedit_createdon());
//                ps.setObject(8, insert.getMomcreateedit_createdby());
//                ps.setObject(9, insert.getMomteamgroup());
//                ps.setObject(10, insert.getMomby10());
//
//                ps.addBatch();
//            }
//            ps.executeBatch();
//
//            BigDecimal qty = new BigDecimal(1);
//
//            Order order = new Order();
//            order.setId(detail.getDispatchOrderId());
//            order.setFinishednum(detail.getFinishednum());
//            order.setQty(detail.getQty());
//            order.setProcessserialnumber(detail.getProcessserialnumber());
//            order.setBatchComponentorderId(detail.getBatchComponentorderId());
//
//            String reportstatus = "1";
//            String startstatus = "1";
//            BigDecimal reportqty = detail.getReportqty().add(qty);
//            if(reportqty.compareTo(detail.getPlannumber()) == 0){
//                reportstatus = "2";
//                startstatus = "2";
//            }
//            //派工单明细
//            String updateOrderDetailSqL = "update DGMOMPTDISPATCHORDERDETAIL set REPORTQTY=?,REPORTSTATUS=?,STARTSTATUS=? where ID=?";
//            JDBCUtils.update(conn, updateOrderDetailSqL, reportqty, reportstatus, startstatus,detail.getId());
//
//            order.setFinishednum(order.getFinishednum().add(new BigDecimal(1)));
//            if(order.getFinishednum().compareTo(order.getQty()) == 0){
//                order.setProductionstatus("2");
//            }else{
//                order.setProductionstatus("1");
//            }
//            //更新派工单状态
//            String updateDispatchOrderSql = "update DGMOMPTDISPATCHORDER set PRODUCTIONSTATUS =?,FINISHEDNUM =? where ID =? ";
//            int updateCount = JDBCUtils.update(conn, updateDispatchOrderSql, order.getProductionstatus(), order.getFinishednum(), order.getId());
//            if (updateCount == 0) {
//                throw new RuntimeException("更新派工单状态sql失败！！");
//            }
//
//            //根据派工单是否为完工，回写分批订单和零件订单数量
//            if ("2".equals(order.getProductionstatus())) {
//
//                //查询当前派工单信息
//                StringBuilder queryOrderSql = new StringBuilder("select dor.id,dor.PRODUCTIONSTATUS,NVL(dor.BASETOTALMANHOUR, 0) as BASETOTALMANHOUR,dor.PROCESSSERIALNUMBER" +
//                        ",dor.PARTORDERPLANID,dor.BATCHCOMPONENTORDERID,dor.qcTaskStatus,dor.QCPOINTTYPE " +
//                        " from DGMOMPTDISPATCHORDER dor where id = '" + order.getId() + "'");
//                Order resullt  = JDBCUtils.getInstance(conn,Order.class,queryOrderSql.toString());
//                if(StringUtil.isEmpty(resullt)){
//                    throw new RuntimeException("ID为'" + order.getId() + "'的派工单不存在！");
//                }
//                //当前派工单为生产质检或者质检任务，判断控制点  0是H点   1是W点 ,有控制点不管下序状态
//                if(StringUtil.isEmpty(resullt.getQcpointtype()) || (!"0".equals(resullt.getQcpointtype()) && !"1".equals(resullt.getQcpointtype()))){
//                    //判断修改下序派工单状态
//                    updateNextOrderStatus(order.getId(),conn);
//                }
//
//                String queryMaxSerialNumberSql = "select max(PROCESSSERIALNUMBER) from DGMOMPTDISPATCHORDER where BATCHCOMPONENTORDERID = ? ";
//                String maxSerialNumber = JDBCUtils.getValue(conn, queryMaxSerialNumberSql, order.getBatchComponentorderId());
//                if (order.getProcessserialnumber().equals(maxSerialNumber)) {
//                    //分批订单 COMPONETORDERQTY,QTY
//                    String queryBatchOrderSql = "select ID,QTY,NVL(FINISHQTY, 0) as FINISHQTY,ORDERSTATUS,STARTSTATUS,COMPONENTORDERID from DGMOMPTCOMPONENTBATCHORDER where ID=? ";
//                    ComponentBatchOrder batchOrder = JDBCUtils.getInstance(conn, ComponentBatchOrder.class, queryBatchOrderSql, order.getBatchComponentorderId());
//                    if (StringUtil.isNotEmpty(batchOrder)) {
//                        batchOrder.setFinishQty(batchOrder.getFinishQty().add(qty));
//                        if (batchOrder.getFinishQty().compareTo(batchOrder.getQty()) >= 0) {
//                            batchOrder.setOrderStatus("2");
//                        } else {
//                            batchOrder.setOrderStatus("1");
//                        }
//                        batchOrder.setStartStatus("1");
//                        String updateBatchOrderSqL = "update DGMOMPTCOMPONENTBATCHORDER set FINISHQTY=?,ORDERSTATUS=?,STARTSTATUS=? where ID=?";
//                        JDBCUtils.update(conn, updateBatchOrderSqL, batchOrder.getFinishQty(), batchOrder.getOrderStatus(), batchOrder.getStartStatus(), batchOrder.getId());
//
//                        //零件订单 QTY
//                        String queryComponentOrderSql = "select ID,QTY,NVL(FINISHQTY, 0) as FINISHQTY,ORDERSTATUS from DGMOMPTCOMPONENTORDER where ID=? ";
//                        ComponentOrder componentOrder = JDBCUtils.getInstance(conn, ComponentOrder.class, queryComponentOrderSql, batchOrder.getComponentOrderId());
//                        if (StringUtil.isNotEmpty(componentOrder)) {
//                            componentOrder.setFinishQty(componentOrder.getFinishQty().add(qty));
//                            if (componentOrder.getFinishQty().compareTo(componentOrder.getQty()) >= 0) {
//                                componentOrder.setOrderStatus("2");
//                            } else {
//                                componentOrder.setOrderStatus("1");
//                            }
//                            String updateComponentOrderSqL = "update DGMOMPTCOMPONENTORDER set FINISHQTY=?,ORDERSTATUS=? where ID=?";
//                            JDBCUtils.update(conn, updateComponentOrderSqL, batchOrder.getFinishQty(), batchOrder.getOrderStatus(), componentOrder.getId());
//                        }
//
//                    }
//                }
//
//            }
//
//            PublicStatisticsMethods.pushReportWorkDataToGM2(reportMapList,conn);
//
//            logger.error("===========================卷板工单报工结束"+ format.format(new Date()));
//
//            JS.put("info", "报工成功!");
//            JS.put("status", 200);
//            conn.commit();
//        } catch (SQLException e) {
//            handleException(conn, JS, e, "数据库操作失败");
//        } catch (IllegalArgumentException e) {
//            handleException(conn, JS, e, "参数校验失败");
//        } catch (Exception e) {
//            handleException(conn, JS, e, "系统异常,异常信息");
//        } finally {
//            log.info(">>>>>>>>>>>>>>>>>>>>>>卷板工单报工结束");
//            JDBCUtils.closeResource(conn, null, null);
//        }
//        return JS;
//    }
//
//    private void updateNextOrderStatus(String ids,Connection conn) throws Exception {
//        String[] idStr = ids.split(",");
//        for(String id:idStr){
//            //查询当前派工单信息
//            StringBuilder sql = new StringBuilder("select dor.id,dor.PRODUCTIONSTATUS,NVL(dor.BASETOTALMANHOUR, 0) as BASETOTALMANHOUR,dor.PROCESSSERIALNUMBER" +
//                    ",dor.PARTORDERPLANID,dor.BATCHCOMPONENTORDERID,dor.qcTaskStatus,dor.QCPOINTTYPE " +
//                    " from DGMOMPTDISPATCHORDER dor where id = '" + id + "'");
//            Order order  = JDBCUtils.getInstance(conn,Order.class,sql.toString());
//            if(StringUtil.isEmpty(order)){
//                throw new RuntimeException("ID为'" + id + "'的派工单不存在！");
//            }
//            //查询当前派工单的下序派工单
//            String sql2 = "select * from (select dor.id,dor.PRODUCTIONSTATUS,NVL(dor.BASETOTALMANHOUR, 0) as BASETOTALMANHOUR,dor.PROCESSSERIALNUMBER" +
//                    ",dor.PARTORDERPLANID,dor.BATCHCOMPONENTORDERID,dor.qcTaskStatus,dor.QCPOINTTYPE from DGMOMPTDISPATCHORDER dor " +
//                    "where HASDELETED = '0' and BALANCESTATUS = '2' " +
//                    " and BATCHCOMPONENTORDERID = '" + order.getBatchComponentorderId() + "' and PROCESSSERIALNUMBER > " + order.getProcessserialnumber() +
//                    " order by CAST(PROCESSSERIALNUMBER as int) asc ) WHERE ROWNUM = 1 ";
//            Order nextorder  = JDBCUtils.getInstance(conn,Order.class,sql2.toString());
//            if(StringUtil.isEmpty(nextorder)){
//                return;
//            }
//            //更新下序未可开工
//            StringBuilder updateStatusSql = new StringBuilder(" update DGMOMPTDISPATCHORDER set  canStartStatus = '1' ");
//            updateStatusSql.append(" where  ID=? ");
//            JDBCUtils.update(conn, updateStatusSql.toString(),
//                    nextorder.getId());
//        }
//    }
}
