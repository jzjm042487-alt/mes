package com.yuejun.springboot.lj.rollweldingplan106.service.impl;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.poi.excel.ExcelUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.fgmjk.util.*;
import com.yuejun.springboot.lj.entity.Number;
import com.yuejun.springboot.lj.materialPreparationPlan106New.entity.MaterialPreparationDetail;
import com.yuejun.springboot.lj.materialPreparationPlan106New.entity.Process;
import com.yuejun.springboot.lj.materialPreparationPlan106New.sql.MaterialPreparationPlanService106NewSql;
import com.yuejun.springboot.lj.materialPreparationReportService106.entity.CompData;
import com.yuejun.springboot.lj.materialPreparationReportService106.service.impl.MaterialPreparationReportServiceImpl106;
import com.yuejun.springboot.lj.materialPreparationReportService106.sql.MaterialPreparationReportSql;
import com.yuejun.springboot.lj.rollweldingplan106.entity.DgMomFgmJs;
import com.yuejun.springboot.lj.assemblyPlan106.entity.AssemblyPlan;
import com.yuejun.springboot.lj.materialpreparationplan106.sql.MaterialPreparationPlanService106Sql;
import com.yuejun.springboot.lj.numericalControlReport106.entity.NumericalControl;
import com.yuejun.springboot.lj.numericalControlReport106.entity.dto.NumericalControlDto;
import com.yuejun.springboot.lj.numericalControlReport106.sql.NumericalControlSql106;
import com.yuejun.springboot.lj.rollweldingplan106.entity.*;
import com.yuejun.springboot.lj.rollweldingplan106.entity.dto.ComponentDataDto;
import com.yuejun.springboot.lj.rollweldingplan106.service.RollWeldingPlanService106;
import com.yuejun.springboot.lj.rollweldingplan106.sql.RollWeldingPlanSql;
import com.yuejun.springboot.lj.rollweldingplan106.vo.RollWeldingPlanVo;
import com.yuejun.springboot.lj.util.PublicStatisticsMethods;
import com.yuejun.springboot.lj.weeklyPlanPreparation106.sql.WeeklyPlanPreparation106Sql;
import com.yuejun.springboot.mapper.PublicDataSql;
import com.yuejun.springboot.mapper.UserData;
import jdk.nashorn.internal.scripts.JS;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

import static com.yuejun.springboot.lj.materialpreparationplan106.service.impl.MaterialPreparationPlanServiceImpl106.handleException;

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
            List<ComponentData> list = jdbcUtils.getForList(conn, ComponentData.class, PublicDataSql.pageDataSql(RollWeldingPlanSql.getRollWeldingDataSql(RollWeldingPlanSql.queryRollWeldingDataSql, dto), dto.getPageSize(), dto.getCurrentPage()));
            BigDecimal total = jdbcUtils.getValue(conn, PublicDataSql.countDataSql(RollWeldingPlanSql.getRollWeldingDataSql(RollWeldingPlanSql.queryRollWeldingDataSql, dto)));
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
            Map<String, Object> data = modifyMessage(componentData);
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
    public JSONObject importData(MultipartFile file) throws IOException {
        JSONObject JS = new JSONObject();
        InputStream inputStream = file.getInputStream();
        List<User> list = EasyExcel.read(inputStream).head(User.class)
                .sheet()
                .doReadSync();
        JS.put("data", list);
        return JS ;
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
            for (ComponentData data : vo.getComponentDataList()) {
                ComponentData componentData = jdbcUtils.getInstance(conn, ComponentData.class, RollWeldingPlanSql.selectDisOrderSql, data.getId());
                processDispatchOrder(conn, data, componentData, vo);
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

    private void processDispatchOrder(Connection conn, ComponentData planData, ComponentData data, RollWeldingPlanVo vo) throws Exception {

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
        Map<String, Object> param = modifyMessage(planData);
        getResult(param);

    }

    private Map<String, Object> modifyMessage(ComponentData data) {
        Map<String, Object> map = new HashMap<>();
        map.put("taskNo", data.getId());
        map.put("productDate", data.getPlanDate());
        map.put("timestamp", new Date().getTime());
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
        String url = HttpUtil.ESB_ZS + "/" + HttpUtil.TaskManager;
        logger.error("url:" + url + "  param:" + JSONObject.toJSONString(postMap));
        String str = HttpRequest
                .post(url)
                .header("Content-Type", "application/json")
                .header("X-Timestamp", String.valueOf(timestamp))
                .header("ClientId", "com.dec.mfg.mdc")
                .header("OperationCode", HttpUtil.TaskManager)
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
                JS=compReport(conn, data, queryDispatchOrderSql, userIds, (Integer) paramMap.get("reportType"), JS);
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
}
