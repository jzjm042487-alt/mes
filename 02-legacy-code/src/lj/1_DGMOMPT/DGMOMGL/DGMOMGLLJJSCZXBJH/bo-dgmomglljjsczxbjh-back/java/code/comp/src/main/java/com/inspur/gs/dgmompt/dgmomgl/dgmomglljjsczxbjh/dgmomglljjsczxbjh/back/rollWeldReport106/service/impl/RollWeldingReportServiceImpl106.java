package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.rollWeldReport106.service.impl;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.sql.PublicDataSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationPlan106New.entity.Process;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationReportService106.entity.CompData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationReportService106.entity.dto.CompDataDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationReportService106.service.impl.MaterialPreparationReportServiceImpl106;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationReportService106.sql.MaterialPreparationReportSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.rollWeldReport106.entity.ComponentReportData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.rollWeldReport106.entity.dto.ComponentDataReportDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.rollWeldReport106.service.RollWeldingReportService106;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.rollWeldReport106.sql.RollWeldingReportSql;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.Number;
import java.math.BigDecimal;
import java.sql.Connection;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author LJ
 * @date 2025/5/13$
 * @see
 */
@Service
@Slf4j
public class RollWeldingReportServiceImpl106 implements RollWeldingReportService106 {

    /**
     * 查询卷焊首页数据
     *
     * @param dto
     * @return
     */
    @Override
    public JSONObject getRollWeldingData(ComponentDataReportDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                log.info(">>>>>>>>>>>>>>>>>>>>>>查询卷焊报工首页数据开始");
                List<ComponentReportData> list = JDBCUtils.getForList(conn, ComponentReportData.class, PublicDataSql.pageDataSql(RollWeldingReportSql.getRollWeldingDataSql(RollWeldingReportSql.queryRollWeldingPartDataSql, dto, Number.FIRST.getNumber()), dto.getPageSize(), dto.getCurrentPage()));
                BigDecimal total = JDBCUtils.getValue(conn, PublicDataSql.countDataSql(RollWeldingReportSql.getRollWeldingDataSql(RollWeldingReportSql.queryRollWeldingPartDataSql, dto,Number.FIRST.getNumber())));
                JS.put("data", ObjectUtil.isEmpty(list) ? new ArrayList<>() : list);
                JS.put("total", ObjectUtil.isEmpty(list) ? 0 : total);
                JS.put("info", "查询卷焊计划首页数据成功!");
            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>查询卷焊报工首页数据结束");
            }
            return JS;
        });
    }
    /**
     * 查询卷焊明细数据
     *
     * @param dto
     * @return
     */
    @Override
    public JSONObject getRollWeldingDetailData(ComponentDataReportDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                log.info(">>>>>>>>>>>>>>>>>>>>>>查询卷焊报工明细数据开始");
                List<ComponentReportData> list = JDBCUtils.getForList(conn, ComponentReportData.class, PublicDataSql.pageDataSql(RollWeldingReportSql.getRollWeldingDataSql(RollWeldingReportSql.queryRollWeldingDataSql, dto, Number.ZERO.getNumber()), dto.getPageSize(), dto.getCurrentPage()));
                BigDecimal total = JDBCUtils.getValue(conn, PublicDataSql.countDataSql(RollWeldingReportSql.getRollWeldingDataSql(RollWeldingReportSql.queryRollWeldingDataSql, dto, Number.ZERO.getNumber())));
                JS.put("data", ObjectUtil.isEmpty(list) ? new ArrayList<>() : list);
                JS.put("total", ObjectUtil.isEmpty(list) ? 0 : total);
                JS.put("info", "查询卷焊计划明细数据成功!");

            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>查询卷焊报工明细数据结束");
            }
            return JS;
        });
    }
    /**
     * 卷焊报工
     *
     * @param dto
     * @return
     */
    @Override
    public JSONObject rollWeldingDataReport106(CompDataDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                LogUtil.error(">>>>>>>>>>>>>>>>>>>>>>卷焊数据报工开始,报工时间:{},报工参数:{}", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")), dto);
                String queryDispatchOrderSql = MaterialPreparationReportSql.selectDispatchOrderSql;
                for (CompData data : dto.getCompDataList()) {
                    data.setReportQuantity(dto.getReportQuantity());
                    processReport(conn, data, queryDispatchOrderSql, dto.getUserIds());
                    updateBGQty(conn, queryDispatchOrderSql, data);
                }
                JS.put("info", "卷焊数据报工成功!");
            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                LogUtil.error(">>>>>>>>>>>>>>>>>>>>>>卷焊数据报工结束,报工时间:{}", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            }
            return JS;
        });
    }
    private void compReport(Connection conn, CompData data, String queryDispatchOrderSql, List<String> userIds) throws Exception {
        queryDispatchOrderSql = queryDispatchOrderSql + " and MomBLId=?";
        List<Process> dispatchOrders = JDBCUtils.getForList(conn, Process.class, queryDispatchOrderSql, data.getId());
        if (ObjectUtil.isEmpty(dispatchOrders) && dispatchOrders.size() == 0)
            throw new RuntimeException("没有找到对应的派工单!");
        for (Process dispatchOrder : dispatchOrders) {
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
    //工序报工
    private void processReport(Connection conn, CompData data, String queryDispatchOrderSql, List<String> userIds) throws Exception {
        BigDecimal reQty = JDBCUtils.getValue(conn, MaterialPreparationReportSql.selectProcessQtySql, data.getId());
        for (Process process : data.getProcess()) {
            String queryDispatchOrderSqlNew = queryDispatchOrderSql + " and id=?";
            Process dispatchOrder = JDBCUtils.getInstance(conn, Process.class, queryDispatchOrderSqlNew, process.getId());
            //派工单状态
            String status = MaterialPreparationReportServiceImpl106.getStatus(data, dispatchOrder);
            //更新派工单
            int result = JDBCUtils.update(conn, MaterialPreparationReportSql.updateDispatchOrderSql, data.getReportQuantity(), status, process.getId());
            if (result == 0) {
                throw new RuntimeException("更新派工单的下发数量和下发状态时发生了SQL异常!!!");
            }
            //更新旧派工单报工
            MaterialPreparationReportServiceImpl106.updateOldDispatchOrder(conn, data.getReportQuantity(), dispatchOrder, data.getId(), data.getMomPartOrderIds());
            //更新报工记录
            MaterialPreparationReportServiceImpl106.updateBG(conn, data, dispatchOrder, userIds);
            //更新派工单下序状态
//            HttpUtil.updateNextOrderStatus(process.getId());
        }
        //工序报工数
        BigDecimal qty = JDBCUtils.getValue(conn, MaterialPreparationReportSql.selectProcessQtySql, data.getId());
        if (qty.subtract(reQty).compareTo(data.getReportQuantity()) == 0) {
            String zzpId = MaterialPreparationReportServiceImpl106.getZzpId(conn, data.getId());
            if (StringUtils.isNotEmpty(zzpId))
                MaterialPreparationReportServiceImpl106.updateZZPData(conn, data.getReportQuantity(), zzpId);
            else
                //新增在制品
                MaterialPreparationReportServiceImpl106.insertZZP(data.getReportQuantity(), conn, data, Number.TWO.getNumber());
            //扣减库存
            MaterialPreparationReportServiceImpl106.deleteZZP(conn, data, data.getReportQuantity(), Number.ZERO.getNumber());

            //更新备料计划表
            Integer result1 = JDBCUtils.update(conn, MaterialPreparationReportSql.updateJHSql, data.getReportQuantity(), data.getId());
            if (result1 == 0)
                throw new RuntimeException("更新备料计划表失败!");
        }
    }

    //卷板工单修改报工数 （厂家提供）
    private void updateBGQty(Connection conn, String queryDispatchOrderSql, CompData data) {
        queryDispatchOrderSql = queryDispatchOrderSql + " and MomBLId=?";
        List<Process> dispatchOrders = JDBCUtils.getForList(conn, Process.class, queryDispatchOrderSql, data.getId());
        if (ObjectUtil.isEmpty(dispatchOrders) && dispatchOrders.size() == 0)
            throw new RuntimeException("没有找到对应的派工单!");
        for (Process dispatchOrder : dispatchOrders) {
            Map<String, Object> map = new HashMap<>();
            map.put("taskNo", data.getId());
            map.put("reportType", dispatchOrder.getMomType());
            map.put("remainingQuantity", dispatchOrder.getTeamPlanFinishQty().subtract(dispatchOrder.getFinishedNum()).compareTo(BigDecimal.ZERO) == -1
                    ? BigDecimal.ZERO : dispatchOrder.getTeamPlanFinishQty().subtract(dispatchOrder.getFinishedNum()));
            String str = HttpRequest
                    .post(HttpUtil.ESB_ZS + "/" + HttpUtil.RemainingQuantityUpdate)
                    .header("X-Timestamp", String.valueOf(new java.util.Date().getTime() / 1000L))
                    .header("ClientId", HttpUtil.clientId)
                    .header("OperationCode", HttpUtil.RemainingQuantityUpdate)
                    .body(JSON.toJSONString(map), "application/json")
                    .execute().body();
            log.error("卷板工单修改报工数返回数据:{}", str);
//            JSONObject returnData = JSON.parseObject(str);
//            String code = returnData.getString("Code");
//            if (!"200".equals(code)) {
//                throw new RuntimeException("请求卷板工单修改报工数接口报错，"+returnData.get("Message").toString());
//            }
        }
    }
}
