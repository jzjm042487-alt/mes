package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyReport106.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyPlan106.entity.dto.AssemblyPlanDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyReport106.entity.AssemblyReportData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyReport106.entity.StockData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyReport106.entity.dto.AssemblyReportDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyReport106.entity.dto.CompDataDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyReport106.entity.dto.ReportData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyReport106.service.AssemblyReportService106;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyReport106.sql.AssemblyReportSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.entity.ReportingWorker;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.entity.Process;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.Number;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;


import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.*;

import static com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.service.impl.MaterialPreparationPlanServiceImpl106.handleException;


/**
 * @author LJ
 * @date 2025/3/19$
 * @see
 */
@Service
@Slf4j
public class AssemblyReportServiceImpl106 implements AssemblyReportService106 {
    @Override
    public JSONObject getMainData(AssemblyReportDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                // 校验输入数据
                if (ObjectUtil.isEmpty(dto)) {
                    throw new IllegalArgumentException("装配执行首页参数不能为空！");
                }
                log.info(">>>>>>>>>>>>>>>>>>>>>>查询装配执行首页数据开始,参数{}", dto);
                List<AssemblyReportData> list = JDBCUtils.getForList(conn, AssemblyReportData.class, AssemblyReportSql.getAssemblyReportData(dto, AssemblyReportSql.queryAssemblyReportSql));
                JS.put("data", ObjectUtil.isEmpty(list) ? new ArrayList<>() : list);
                JS.put("info", "查询数据成功!");
            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>查询装配执行首页数据结束");
            }

            return JS;
        });
    }


    @Override
    public JSONObject getProcessData(Process process) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                // 校验输入数据
                if (ObjectUtil.isEmpty(process)) {
                    throw new IllegalArgumentException("工序列表参数不能为空！");
                }
                log.info(">>>>>>>>>>>>>>>>>>>>>>查询工序列表数据开始,参数{}", process);
                StringBuilder sql = new StringBuilder(AssemblyReportSql.getProcessListSql);
                if (StringUtils.isNotEmpty(process.getStatus())) {
                    if (Number.ZERO.getNumber().equals(process.getStatus()))
                        sql.append(" AND FINISHEDNUM<TEAMPLANFINISHQTY");
                    else if (Number.FIRST.getNumber().equals(process.getStatus()))
                        sql.append(" AND FINISHEDNUM=TEAMPLANFINISHQTY");
                }
                List<Process> list = JDBCUtils.getForList(conn, Process.class, AssemblyReportSql.getProcessListDataSql(process, sql), process.getMomBatchOrderId());
                JS.put("data", ObjectUtil.isEmpty(list) ? new ArrayList<>() : list);
                JS.put("info", "查询数据成功!");
            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>查询工序列表数据结束");
            }

            return JS;
        });
    }

    @Override
    public JSONObject saveReportData(CompDataDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                // 校验输入数据
                if (ObjectUtil.isEmpty(dto)) {
                    throw new IllegalArgumentException("装配报工参数不能为空！");
                }

                log.info(">>>>>>>>>>>>>>>>>>>>>>装配报工开始,参数{}", dto);
                for (AssemblyReportData data : dto.getAssemblyReportData()) {
                    String queryDispatchOrderSql = AssemblyReportSql.selectDispatchOrderSql;
//                    //工序报工
                    processReport(dto, conn, data, queryDispatchOrderSql);
                }
                JS.put("info", "装配报工成功!");
            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>装配报工结束");
            }

            return JS;
        });
    }

    @Override
    public JSONObject getReportData(AssemblyPlanDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                // 校验输入数据
                if (ObjectUtil.isEmpty(dto)) {
                    throw new IllegalArgumentException("获取报工记录参数不能为空！");
                }
                if (StringUtils.isEmpty(dto.getId()))
                    throw new IllegalArgumentException("获取装配计划id参数不能为空！");
                log.info(">>>>>>>>>>>>>>>>>>>>>>获取装配报工记录开始,参数{}", dto);
                List<ReportData> reportData = JDBCUtils.getForList(conn, ReportData.class, AssemblyReportSql.getReportDataSql, dto.getId());
                JS.put("data", reportData);
                JS.put("info", "获取装配报工记录成功!");

            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>获取装配报工记录结束");
            }

            return JS;
        });
    }

    @Override
    public JSONObject withdrawReportData(AssemblyReportData data) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            //修改装配计划
            int res = JDBCUtils.update(conn, AssemblyReportSql.updateAssemblyPlanSql, data.getId());
            if (res <= 0) {
                throw new RuntimeException("修改装配计划失败！");
            }
            //修改派工单数据
            int res1 = JDBCUtils.update(conn, AssemblyReportSql.updateSubDispatchOrderSql, data.getMomCompleteQty(), data.getMomBatchOrderId());
            if (res1 <= 0) {
                throw new RuntimeException("修改派工单数据失败！");
            }
            //修改派工单明细数据
            int res2 = JDBCUtils.update(conn, AssemblyReportSql.updateSubDispatchOrderDetailSql, data.getId());
            if (res2 <= 0) {
                throw new RuntimeException("修改派工单明细数据失败！");
            }
            //修改报工记录
            JDBCUtils.update(conn, AssemblyReportSql.updateReportDataSql, data.getId());
            //修改报工明细数据
            JDBCUtils.update(conn, AssemblyReportSql.updateReportDataDetailSql, data.getId());

            //更新分批订单数据
            JDBCUtils.update(conn, AssemblyReportSql.updateSubBatchOrderSql,data.getMomCompleteQty(), data.getMomBatchOrderId());
            //更新在制品数据
            JDBCUtils.update(conn, AssemblyReportSql.updateInProcessSql, data.getMomCompleteQty(), data.getMomBatchOrderId());
            JS.put("info", "撤回成功!");
            return JS;
        });
    }


    //工序报工
    private void processReport(CompDataDto dto, Connection conn, AssemblyReportData data, String queryDispatchOrderSql) throws Exception {
        BigDecimal reQty = JDBCUtils.getValue(conn, AssemblyReportSql.selectProcessQtySql, data.getMomBatchOrderId());
        for (Process process : data.getProcess()) {
            String queryDispatchOrderSqlNew = queryDispatchOrderSql + " and id=?";
            Process dispatchOrder = JDBCUtils.getInstance(conn, Process.class, queryDispatchOrderSqlNew, process.getId());
            //派工单状态
            String status = getStatus(dto, dispatchOrder);
            //更新派工单
            int result = JDBCUtils.update(conn, AssemblyReportSql.updateDispatchOrderSql, dto.getReportQuantity(), status, process.getId());
            updateDisPUsers(conn, process.getId(), UserData.getNowTimeFormat(), UserData.getInstance().getUserData());
            if (result == 0) {
                throw new RuntimeException("更新派工单的下发数量和下发状态时发生了SQL异常!!!");
            }
            //更新派工单明细
            List<Process> details = JDBCUtils.getForList(conn, Process.class, AssemblyReportSql.selectDispatchDetailOrderSql, process.getId());
            if (ObjectUtil.isEmpty(details))
                throw new RuntimeException("未找到派工单明细!!!");
            Map<String, BigDecimal> returnDetailMap = updateDispatchDetailOrder(dto, conn, details, dispatchOrder);
            //更新报工记录
            updateBG(dto, conn, data, returnDetailMap, dispatchOrder);
            //更新派工单下序状态
            HttpUtil.updateNextOrderStatus(process.getId());
        }

        //工序报工数
        BigDecimal qty = JDBCUtils.getValue(conn, AssemblyReportSql.selectProcessQtySql, data.getMomBatchOrderId());
        if (qty.subtract(reQty).compareTo(dto.getReportQuantity()) == 0) {
            String zzpId = getZzpId(conn, data);
            if (StringUtils.isNotEmpty(zzpId))
                updateZZPData(conn, dto.getReportQuantity(), zzpId);
            else
                //新增在制品
                insertZZP(dto.getReportQuantity(), conn, data);
            if (data.getMomCompSerialNumber().contains("/")) {
                //判断是否是外委、外协、外购
                BigDecimal isRoute = JDBCUtils.getValue(conn, AssemblyReportSql.selectIsRouteSql, data.getMomCompSerialNumber(), data.getMomCompOrderId());
                if (isRoute.compareTo(BigDecimal.ZERO) == 0)
                    //扣减库存
                    substrateStock(conn, data, dto.getReportQuantity());
            }

            //更新分批订单完成数量
            Integer result2 = JDBCUtils.update(conn, AssemblyReportSql.updateBatchOrderSql, dto.getReportQuantity(), data.getMomBatchOrderId());
            if (result2 == 0)
                throw new RuntimeException("更新分批订单完成数量失败!");
            //更新分批订单订单状态
            JDBCUtils.update(conn, AssemblyReportSql.updateBatchOrderStatusSql, data.getMomBatchOrderId());

            //更新seqNo为0的分批订单订单状态
            JDBCUtils.update(conn, AssemblyReportSql.updateBatchOrderStatusSql2, data.getMomBatchOrderId(),data.getMomBatchOrderId());

            //更新装配计划表
            Integer result1 = JDBCUtils.update(conn, AssemblyReportSql.updateZPJHSql, dto.getReportQuantity(), data.getId());
            if (result1 == 0)
                throw new RuntimeException("更新装配计划表失败!");


        }
        //判断分批订单的orderStatus字段是否全部为已完工，则更新部件订单状态为已完工
        BigDecimal orderStatus = JDBCUtils.getValue(conn,AssemblyReportSql.queryOrderStatusSql,data.getId());
        if(orderStatus!=null&&orderStatus.compareTo(BigDecimal.ONE)==0)
            JDBCUtils.update(conn,AssemblyReportSql.updateBJOrderStatusSql,data.getId());

    }

    private void substrateStock(Connection conn, AssemblyReportData data, BigDecimal reportQuantity) throws Exception {
        // 参数校验
        if (conn == null || data == null || reportQuantity == null) {
            throw new IllegalArgumentException("参数不能为空");
        }

        BigDecimal remainingQty = reportQuantity;

        // 判断是否有机加库存
        BigDecimal hasMachiningStock = JDBCUtils.getValue(conn, AssemblyReportSql.hasJHSql, Number.FIRST.getNumber(),
                data.getMomJobNumber(), data.getMomCompSerialNumber(), data.getMomCompOrderId(), data.getMomCompSerialNumber());

        if (hasMachiningStock != null && hasMachiningStock.compareTo(BigDecimal.ZERO) > 0) {
            // 处理机加库存
            processStockDeduction(conn, data, reportQuantity, remainingQty, Number.FIRST.getNumber(), "机加");
        } else {
            // 判断是否有备料库存
            BigDecimal hasMaterialStock = JDBCUtils.getValue(conn, AssemblyReportSql.hasJHSql, Number.ZERO.getNumber(),
                    data.getMomJobNumber(), data.getMomCompSerialNumber(), data.getMomCompOrderId(), data.getMomCompSerialNumber());

            if (hasMaterialStock != null && hasMaterialStock.compareTo(reportQuantity) >= 0) {
                // 处理备料库存
                processStockDeduction(conn, data, reportQuantity, remainingQty, Number.ZERO.getNumber(), "备料");
            } else {
                BigDecimal materialStockQty = JDBCUtils.getValue(conn, AssemblyReportSql.selectStockSql,
                        Number.ZERO.getNumber(), data.getMomJobNumber(), data.getMomCompSerialNumber(), data.getMomCompOrderId(), data.getMomCompSerialNumber());
                if (materialStockQty == null || materialStockQty.compareTo(reportQuantity) < 0) {
//                    throw new RuntimeException("库存不足!");
                }
            }
        }
    }

    /**
     * 公共库存扣减逻辑
     */
    private void processStockDeduction(Connection conn, AssemblyReportData data, BigDecimal reportQuantity,
                                       BigDecimal remainingQty, String stockType, String stockTypeName) throws Exception {
        BigDecimal stockQty = JDBCUtils.getValue(conn, AssemblyReportSql.selectStockSql, stockType,
                data.getMomJobNumber(), data.getMomCompSerialNumber(), data.getMomCompOrderId(), data.getMomCompSerialNumber());

        if (stockQty == null || stockQty.compareTo(reportQuantity) < 0) {
//            throw new RuntimeException(stockTypeName + "库存不足!");
        }

        List<StockData> stockList = JDBCUtils.getForList(conn, StockData.class, AssemblyReportSql.selectStockListSql,
                stockType, data.getMomJobNumber(), data.getMomCompSerialNumber(), data.getMomCompOrderId(), data.getMomCompSerialNumber());

        if (stockList == null || stockList.isEmpty()) {
//            throw new RuntimeException(stockTypeName + "库存不足!");
        }
        String compNo = "";
        for (StockData stockData : stockList) {
            if (stockData.getMomQty().subtract(remainingQty).compareTo(BigDecimal.ZERO) == -1)
                compNo = compNo + stockData.getMomCompDrawNo() + ",";
            JDBCUtils.update(conn, AssemblyReportSql.updateXBKQtySql, stockData.getMomQty(), stockData.getId());
        }
        if (StringUtils.isNotEmpty(compNo) && compNo.contains(",")) {
//            throw new RuntimeException("零件图号为:" + compNo + stockTypeName + "库存不足!");
        }
    }


    private String getZzpId(Connection conn, AssemblyReportData data) {
        return JDBCUtils.getValue(conn, AssemblyReportSql.selectZZPIdSql, data.getMomBatchOrderId());
    }

    //新增装配在制品
    private void insertZZP(BigDecimal reportQuantity, Connection conn, AssemblyReportData data) throws Exception {
        //获取车间
        String workShop = JDBCUtils.getValue(conn, UserData.getInstance().getPartWokShopIdSql(), data.getMomJobNumber(), data.getMomPartDrawNo());
        Integer insertZZP = JDBCUtils.update(conn, AssemblyReportSql.insertZZP,
                UUID.randomUUID().toString(),
                UserData.getInstance().getUserData(),
                UserData.getInstance().getNowTime().toString(),
                UserData.getInstance().getUserData(),
                UserData.getInstance().getNowTime().toString(),
                data.getMomJobNumber(),
                0,
                reportQuantity,
                "装配",
                "1",
//                data.getMomMaterial(),
                "",
                data.getMomPartDrawNo(),
                data.getMomCompDrawNo(),
//                data.getMomSpecification(),
                "",
                workShop,
                data.getMomBatchOrderId(),
                "2"
        );
        if (insertZZP == 0)
            throw new RuntimeException("新增备料在制品时发生了SQL异常!!!");
    }

    //更新在制品
    private void updateZZPData(Connection conn, BigDecimal reportQuantity, String id) throws Exception {
        Integer result = JDBCUtils.update(conn, AssemblyReportSql.updateZZPData, reportQuantity, UserData.getInstance().getUserData(),
                UserData.getInstance().getNowTime().toString()
                , id);
        if (result == 0)
            throw new RuntimeException("更新备料在制品时发生了SQL异常!!!");
    }

    //报工记录
    private void updateBG(CompDataDto dto, Connection conn, AssemblyReportData data, Map<String, BigDecimal> returnDetailMap, Process dispatchOrder) throws Exception {
        for (Map.Entry<String, BigDecimal> detail : returnDetailMap.entrySet()) {
            //更新报工记录主表
            String mId = UUID.randomUUID().toString();
            Integer result = JDBCUtils.update(conn, AssemblyReportSql.updateBGMainSql,
                    mId,
                    dispatchOrder.getId(),
                    detail.getKey(),
                    detail.getValue(),
                    UserData.getInstance().getUserData(),
                    UserData.getInstance().getNowTime().toString(),
                    "0",
                    UserData.getInstance().getNowTime().toString(),
                    data.getMomBatchOrderId(),
                    data.getId());
            if (result == 0)
                throw new RuntimeException("更新报工记录主表时发生了SQL异常!!!");
            for (String userId : dto.getUserIds()) {
                //更新报工记录明细
                Integer result2 = JDBCUtils.update(conn, AssemblyReportSql.updateBGDetailSql,
                        UUID.randomUUID().toString(),
                        mId,
                        detail.getValue(),
                        UserData.getInstance().getUserData(),
                        UserData.getInstance().getNowTime().toString(),
                        "0",
                        userId);
                if (result2 == 0)
                    throw new RuntimeException("更新报工记录明细时发生了SQL异常!!!");
            }
        }

    }

    //更新派工单以及派工单明细
    private Map<String, BigDecimal> updateDispatchDetailOrder(CompDataDto dto, Connection conn, List<Process> details, Process dispatchOrder) throws Exception {
        Map<String, BigDecimal> map = new HashMap<>();
        BigDecimal total = dto.getReportQuantity();
        for (Process detail : details) {
            Integer result2 = 1;
            if (detail.getTeamPlanFinishQty().compareTo(total) == -1) {
                result2 = JDBCUtils.update(conn, AssemblyReportSql.updateDispatchDetailOrderSql, detail.getTeamPlanFinishQty(), "2", detail.getId());
                total = total.subtract(detail.getTeamPlanFinishQty());
                map.put(detail.getId(), detail.getTeamPlanFinishQty());
            } else if (detail.getTeamPlanFinishQty().compareTo(total) == 0 || detail.getTeamPlanFinishQty().compareTo(total) == 1) {
                result2 = JDBCUtils.update(conn, AssemblyReportSql.updateDispatchDetailOrderSql, total,
                        (detail.getTeamPlanFinishQty().compareTo(total) == 0 ? "2" : "1"),
                        detail.getId());
                map.put(detail.getId(), total);
                total = new BigDecimal(0);
            }
            if (result2 == 0)
                throw new RuntimeException("更新派工单明细的下发数量时发生了SQL异常!!!");

            if (total.compareTo(new BigDecimal(0)) == 0)
                break;
        }
        return map;
    }

    //派工单状态
    private String getStatus(CompDataDto dto, Process dispatchOrder) {
        String status = "0";
        if (ObjectUtil.isNotEmpty(dispatchOrder) && dispatchOrder.getFinishedNum().add(dto.getReportQuantity()).compareTo(dispatchOrder.getTeamPlanFinishQty()) == 1)
            throw new RuntimeException("报工完成数量不能大于计划数量");
        else if (ObjectUtil.isNotEmpty(dispatchOrder) && dispatchOrder.getFinishedNum().add(dto.getReportQuantity()).compareTo(dispatchOrder.getTeamPlanFinishQty()) == -1)
            status = "1";
        else if (ObjectUtil.isNotEmpty(dispatchOrder) && dispatchOrder.getFinishedNum().add(dto.getReportQuantity()).compareTo(dispatchOrder.getTeamPlanFinishQty()) == 0)
            status = "2";
        return status;
    }

    /**
     * 更新派工单新增报工人统计
     *
     * @param conn
     * @param momDispatchOrderId
     * @param date
     * @param workers
     * @throws Exception
     */
    private void updateDisPUsers(Connection conn, String momDispatchOrderId, String date, String workers) throws Exception {
        String getReportingWorker = " SELECT REPORTINGWORKER FROM DGMOMPTDISPATCHORDER WHERE ID=?";
        ReportingWorker reportingWorker = JDBCUtils.getInstance(conn, ReportingWorker.class, getReportingWorker, momDispatchOrderId);
        String workerStr = reportingWorker.getReportingworker();
        if (workerStr != null && StringUtils.isNotEmpty(workerStr)) {
            if (!workerStr.contains(workers + "," + date)) {
                workerStr += ";" + workers + "," + date;
            }
        } else {
            workerStr = workers + "," + date;
        }
        String sql = " UPDATE DGMOMPTDISPATCHORDER SET REPORTINGWORKER = '" + workerStr + "'" +
//                ",BALANCESTATUS='2',QCPOINTTYPE='1' " +
                " WHERE ID = '" + momDispatchOrderId + "'";
        Integer res = JDBCUtils.update(conn, sql);
        if (res == 0) {
            throw new Exception("更新派工单报工记录数据失败！");
        }
    }
}
