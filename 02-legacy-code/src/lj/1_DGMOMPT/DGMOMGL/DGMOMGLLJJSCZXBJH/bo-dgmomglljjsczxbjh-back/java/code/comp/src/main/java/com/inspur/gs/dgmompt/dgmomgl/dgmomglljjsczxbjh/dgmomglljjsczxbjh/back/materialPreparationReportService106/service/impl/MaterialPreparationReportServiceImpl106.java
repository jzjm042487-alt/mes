package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationReportService106.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationPlan106New.sql.MaterialPreparationPlanService106NewSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationReportService106.entity.CompData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationReportService106.entity.MaterialInventory;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationReportService106.entity.dto.CompDataDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationReportService106.entity.dto.MaterialPreparationReportDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationReportService106.service.MaterialPreparationReportService106;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationReportService106.sql.MaterialPreparationReportSql;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationPlan106New.entity.Process;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.Number;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;

import java.util.*;


/**
 * @author LJ
 * @date 2025/3/19$
 * @see
 */
@Service
@Slf4j
public class MaterialPreparationReportServiceImpl106 implements MaterialPreparationReportService106 {
    /**
     * 查询备料执行首页数据
     *
     * @param dto
     * @return
     */
    @Override
    public JSONObject getMainData(MaterialPreparationReportDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                // 校验输入数据
                if (ObjectUtil.isEmpty(dto)) {
                    throw new IllegalArgumentException("备料执行首页参数不能为空！");
                }
                log.info(">>>>>>>>>>>>>>>>>>>>>>查询备料执行首页数据开始,参数{}", dto);
                List<MaterialPreparationReportDto> list = JDBCUtils.getForList(conn, MaterialPreparationReportDto.class,
                        MaterialPreparationReportSql.query(MaterialPreparationReportSql.getMainDataSql, dto, Number.ZERO.getNumber()), Number.ZERO.getNumber());
                if (list != null && list.size() > 0)
                    list.forEach(object -> {
                        object.setStatus(dto.getStatus());
                    });

                JS.put("data", ObjectUtil.isEmpty(list) ? new ArrayList<>() : list);
                JS.put("info", "查询数据成功!");

            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>查询备料执行首页数据结束");
            }

            return JS;
        });
    }

    /**
     * 获取零件信息
     *
     * @param dto
     * @return
     */
    @Override
    public JSONObject getCompOrderData(MaterialPreparationReportDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {

                // 校验输入数据
                if (ObjectUtil.isEmpty(dto)) {
                    throw new IllegalArgumentException("零件列表参数不能为空！");
                }
                log.info(">>>>>>>>>>>>>>>>>>>>>>查询零件列表数据开始,参数{}", dto);
                List<CompData> list = JDBCUtils.getForList(conn, CompData.class,
                        MaterialPreparationReportSql.query(MaterialPreparationReportSql.getCompDataSql, dto, Number.FIRST.getNumber()), Number.ZERO.getNumber());
                JS.put("data", ObjectUtil.isEmpty(list) ? new ArrayList<>() : list);
                JS.put("info", "查询数据成功!");
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>查询零件列表数据结束");
            }
            return JS;
        });
    }

    /**
     * 获取工序信息
     *
     * @param process
     * @return
     */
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
                List<Process> list = JDBCUtils.getForList(conn, Process.class, MaterialPreparationReportSql.queryProcess(process));
                JS.put("data", ObjectUtil.isEmpty(list) ? new ArrayList<>() : list);
                JS.put("info", "查询数据成功!");

            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>查询工序列表数据结束");
            }

            return JS;
        });
    }

    /**
     * 报工
     *
     * @param dto
     * @return
     */
    @Override
    public synchronized JSONObject saveReportData(CompDataDto dto) {
        return PuMethod.method(conn -> {

            JSONObject JS = new JSONObject();
            try {
                // 校验输入数据
                if (ObjectUtil.isEmpty(dto)) {
                    throw new IllegalArgumentException("备料报工参数不能为空！");
                }
                log.info(">>>>>>>>>>>>>>>>>>>>>>备料报工开始,参数{}", dto);

                for (CompData data : dto.getCompDataList()) {
                    String queryDispatchOrderSql = MaterialPreparationReportSql.selectDispatchOrderSql;
                    //判断工序报工还是零件报工
                    if (data.getProcess() == null || data.getProcess().size() == 0) {
                        //零件报工
                        compReport(conn, data, queryDispatchOrderSql, dto.getUserIds());
                    } else {
                        data.setReportQuantity(dto.getReportQuantity());
                        //工序报工
                        processReport(conn, data, queryDispatchOrderSql, dto.getUserIds());
                    }

                }

                JS.put("info", "备料报工成功!");
                return JS;
            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>备料报工结束");
            }

        });
    }

    /**
     * 更新计划状态
     *
     * @param dto
     * @return
     */
    @Override
    public JSONObject updatePlanStatus(MaterialPreparationReportDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>更新计划状态开始,参数{}", dto);
            try {
                Integer count = JDBCUtils.update(conn, MaterialPreparationReportSql.updatePlanStatusSql, dto.getStatus(), dto.getJId());
                if (count == 0)
                    throw new RuntimeException("更新计划状态失败!");
                JS.put("info", "更新计划状态成功!");

            } catch (Exception e) {
                throw new RuntimeException(e.getMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>更新计划状态结束");
            }
            return JS;
        });
    }

    @Override
    public JSONObject withdrawReportData(CompData compData, String momType) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>撤回开始,参数{}", compData);
            if (ObjectUtil.isEmpty(compData) || ObjectUtil.isEmpty(compData.getId()) || ObjectUtil.isEmpty(momType))
                throw new IllegalArgumentException("撤回参数不能为空！");
            //修改计划表数据
            Integer res = JDBCUtils.update(conn, MaterialPreparationReportSql.updateBLDataSql, compData.getId());
            if (res == 0)
                throw new RuntimeException("修改计划表数据失败!");
            //修改派工单表数据
            Integer res1 = JDBCUtils.update(conn, MaterialPreparationReportSql.updateBLDispatchOrderDataSql, compData.getId());
            if (res1 == 0)
                throw new RuntimeException("修改派工单表数据失败!");
            //修改报工记录表数据
            JDBCUtils.update(conn, MaterialPreparationPlanService106NewSql.deleteBGBSql, compData.getId());
            //修改在制品表数据
            JDBCUtils.update(conn, MaterialPreparationPlanService106NewSql.deleteZZPSql, compData.getId(), compData.getMomCompleteQuantity());
            List<Process> dispatchOrders = JDBCUtils.getForList(conn, Process.class, MaterialPreparationReportSql.selectDispatchOrderSql + " and MomBLId=?", compData.getId());
            for (Process dispatchOrder : dispatchOrders) {
                //更新旧派工单
                updateSubOldDispatchOrder(conn, compData.getMomCompleteQuantity(), dispatchOrder, compData.getId(), compData.getMomPartOrderIds());
            }

            JS.put("info", "撤回成功!");
            return JS;
        });
    }

    //零件报工
    private void compReport(Connection conn, CompData data, String queryDispatchOrderSql, List<String> userIds) throws Exception {
        queryDispatchOrderSql = queryDispatchOrderSql + " and MomBLId=?";
        List<Process> dispatchOrders = JDBCUtils.getForList(conn, Process.class, queryDispatchOrderSql, data.getId());
        if (ObjectUtil.isEmpty(dispatchOrders) && dispatchOrders.size() == 0)
            throw new RuntimeException("没有找到对应的派工单!");
        for (Process dispatchOrder : dispatchOrders) {
            //派工单状态
            String status = getStatus(data, dispatchOrder);
            //更新派工单
            int result = JDBCUtils.update(conn, MaterialPreparationReportSql.updateDispatchOrderSql, data.getReportQuantity(), status, dispatchOrder.getId());
            if (result == 0) {
                throw new RuntimeException("更新派工单的下发数量和下发状态时发生了SQL异常!!!");
            }
            //更新旧派工单报工
            updateOldDispatchOrder(conn, data.getReportQuantity(), dispatchOrder, data.getId(), data.getMomPartOrderIds());
            //更新报工记录
            updateBG(conn, data, dispatchOrder, userIds);
            //更新派工单下序状态
//            HttpUtil.updateNextOrderStatus(dispatchOrder.getId());
        }
        String zzpId = getZzpId(conn, data.getId());
        if (StringUtils.isNotEmpty(zzpId))
            updateZZPData(conn, data.getReportQuantity(), zzpId);
        else
            //新增在制品
            insertZZP(data.getReportQuantity(), conn, data, Number.ZERO.getNumber());
        //更新备料计划表
        Integer result = JDBCUtils.update(conn, MaterialPreparationReportSql.updateJHSql, data.getReportQuantity(), data.getId());
        if (result == 0)
            throw new RuntimeException("更新备料计划表失败!");
    }

    //工序报工
    private void processReport(Connection conn, CompData data, String queryDispatchOrderSql, List<String> userIds) throws Exception {
        BigDecimal reQty = JDBCUtils.getValue(conn, MaterialPreparationReportSql.selectProcessQtySql, data.getId());
        for (Process process : data.getProcess()) {
            String queryDispatchOrderSqlNew = queryDispatchOrderSql + " and id=?";
            Process dispatchOrder = JDBCUtils.getInstance(conn, Process.class, queryDispatchOrderSqlNew, process.getId());
            //派工单状态
            String status = getStatus(data, dispatchOrder);
            //更新派工单
            int result = JDBCUtils.update(conn, MaterialPreparationReportSql.updateDispatchOrderSql, data.getReportQuantity(), status, process.getId());
            if (result == 0) {
                throw new RuntimeException("更新派工单的下发数量和下发状态时发生了SQL异常!!!");
            }
            //更新旧派工单报工
            updateOldDispatchOrder(conn, data.getReportQuantity(), dispatchOrder, data.getId(), data.getMomPartOrderIds());
            //更新报工记录
            updateBG(conn, data, dispatchOrder, userIds);
            //更新派工单下序状态
//            HttpUtil.updateNextOrderStatus(process.getId());
        }
        //工序报工数
        BigDecimal qty = JDBCUtils.getValue(conn, MaterialPreparationReportSql.selectProcessQtySql, data.getId());
        if (qty.subtract(reQty).compareTo(data.getReportQuantity()) == 0) {
            String zzpId = getZzpId(conn, data.getId());
            if (StringUtils.isNotEmpty(zzpId))
                updateZZPData(conn, data.getReportQuantity(), zzpId);
            else
                //新增在制品
                insertZZP(data.getReportQuantity(), conn, data, Number.ZERO.getNumber());
            //更新备料计划表
            Integer result1 = JDBCUtils.update(conn, MaterialPreparationReportSql.updateJHSql, data.getReportQuantity(), data.getId());
            if (result1 == 0)
                throw new RuntimeException("更新备料计划表失败!");
        }
    }

    public static String getZzpId(Connection conn, String id) {
        return JDBCUtils.getValue(conn, MaterialPreparationReportSql.selectZZPIdSql, id);
    }

    //新增备料在制品
    public static void insertZZP(BigDecimal reportQuantity, Connection conn, CompData data, String materialForm) throws Exception {
        String id = UUID.randomUUID().toString();
        Integer insertZZP = JDBCUtils.update(conn, MaterialPreparationReportSql.insertZZP,
                id,
                UserData.getInstance().getUserData(),
                UserData.getInstance().getNowTime().toString(),
                data.getId(),
                data.getMomMaterialId(),
                data.getMomJobNumber(),
                data.getMomComponentDrawNo(),
                data.getMomComponentName(),
                data.getMomMaterial(),
                data.getMomSpecification(),
                UserData.getInstance().getNowTime().toString(),
                reportQuantity,
                materialForm,
                data.getMomJobNumber()
        );
        if (insertZZP == 0)
            throw new RuntimeException("新增备料在制品时发生了SQL异常!!!");
    }

    //扣减在制品
    public static void deleteZZP(Connection conn, CompData data, BigDecimal reportQuantity, String materialForm) throws Exception {

        List<MaterialInventory> materialInventoryList = JDBCUtils.getForList(conn, MaterialInventory.class,
                MaterialPreparationReportSql.selectMaterialInventorySql,
                data.getMomJobNumber(),
                data.getMomMaterialId(),
                materialForm);
        if (CollectionUtil.isEmpty(materialInventoryList))
            return;
//            throw new RuntimeException("没有找到符合的在制品进行扣减!");
        for (MaterialInventory materialInventory : materialInventoryList) {
            Integer res = 0;
            if (materialInventory.getMomQty().compareTo(reportQuantity) > 0) {
                //扣减在制品
                res = JDBCUtils.update(conn, MaterialPreparationReportSql.deleteZZP,
                        reportQuantity,
                        UserData.getInstance().getUserData(),
                        UserData.getInstance().getNowTime().toString(),
                        materialInventory.getId());
                reportQuantity = reportQuantity.subtract(reportQuantity);
            } else {
                //扣减在制品
                res = JDBCUtils.update(conn, MaterialPreparationReportSql.deleteZZP,
                        materialInventory.getMomQty(),
                        UserData.getInstance().getUserData(),
                        UserData.getInstance().getNowTime().toString(),
                        materialInventory.getId());
                reportQuantity = reportQuantity.subtract(materialInventory.getMomQty());
            }
            if (res == 0)
                throw new RuntimeException("扣减在制品时发生了SQL异常!!!");
        }
//        if(reportQuantity.compareTo(BigDecimal.ZERO)==0)
//            return;
//        deleteZZP(conn, data, reportQuantity, Number.ZERO.getNumber());
    }

    //更新在制品
    public static void updateZZPData(Connection conn, BigDecimal reportQuantity, String id) throws Exception {
        Integer result = JDBCUtils.update(conn, MaterialPreparationReportSql.updateZZPData, reportQuantity, UserData.getInstance().getUserData(),
                UserData.getInstance().getNowTime().toString()
                , id);
        if (result == 0)
            throw new RuntimeException("更新备料在制品时发生了SQL异常!!!");
    }

    //报工记录
    public static void updateBG(Connection conn, CompData data, Process dispatchOrder, List<String> userIds) throws Exception {

        //更新报工记录主表
        String mId = UUID.randomUUID().toString();
        Integer result = JDBCUtils.update(conn, MaterialPreparationReportSql.updateBGMainSql,
                mId,
                dispatchOrder.getId(),
                data.getReportQuantity(),
                UserData.getInstance().getUserData(),
                UserData.getInstance().getNowTime().toString());
        if (result == 0)
            throw new RuntimeException("更新报工记录主表时发生了SQL异常!!!");
        for (String userId : userIds) {
            //更新报工记录明细
            Integer result2 = JDBCUtils.update(conn, MaterialPreparationReportSql.updateBGDetailSql,
                    UUID.randomUUID().toString(),
                    mId,
                    data.getReportQuantity(),
                    UserData.getInstance().getUserData(),
                    UserData.getInstance().getNowTime().toString(),
                    "0",
                    userId);
            if (result2 == 0)
                throw new RuntimeException("更新报工记录明细时发生了SQL异常!!!");
        }
    }


    //派工单状态
    public static String getStatus(CompData data, Process dispatchOrder) {
        String status = "0";
//        if (ObjectUtil.isNotEmpty(dispatchOrder) && dispatchOrder.getFinishedNum().add(dto.getReportQuantity()).compareTo(dispatchOrder.getTeamPlanFinishQty()) == 1)
//            throw new RuntimeException("报工完成数量不能大于计划数量");

        if (ObjectUtil.isNotEmpty(dispatchOrder) && dispatchOrder.getFinishedNum().add(data.getReportQuantity()).compareTo(dispatchOrder.getTeamPlanFinishQty()) == -1)
            status = "1";
        else if (ObjectUtil.isNotEmpty(dispatchOrder) && dispatchOrder.getFinishedNum().add(data.getReportQuantity()).compareTo(dispatchOrder.getTeamPlanFinishQty()) >= 0)
            status = "2";
        return status;
    }

    /**
     * 更新旧派工单报工数量
     */
    public static void updateOldDispatchOrder(Connection conn, BigDecimal reportQuantity, Process process, String blId, String momPartOrderIds) throws Exception {
        if (ObjectUtil.isNotEmpty(momPartOrderIds)) {
            List<Process> processList = JDBCUtils.getForList(conn, Process.class, MaterialPreparationReportSql.queryDispatchOrderSql, process.getProcessCode(), blId);
            Process processSum = JDBCUtils.getInstance(conn, Process.class, MaterialPreparationReportSql.queryDispatchOrderSqlSum, process.getProcessCode(), blId);
            if (ObjectUtil.isEmpty(processSum))
                throw new RuntimeException("没有找到符合的派工单进行更新!");
            if (CollectionUtil.isEmpty(processList)) {
                Process processUpdate = JDBCUtils.getInstance(conn, Process.class, MaterialPreparationReportSql.queryDispatchOrderSql1,
                        process.getProcessCode(), blId);
                if (processSum.getTeamPlanFinishQty().compareTo(processSum.getQty()) != 0)
                    throw new RuntimeException("报工数量超出派发量，请先下发计划!");
                JDBCUtils.update(conn, MaterialPreparationReportSql.updateOldDispatchOrderSql,
                        reportQuantity,
                        processUpdate.getId());
            } else {
                for (Process p : processList) {
                    if (reportQuantity.compareTo(BigDecimal.ZERO) == 0)
                        break;
                    if (p.getTeamPlanFinishQty().subtract(p.getFinishedNum()).compareTo(reportQuantity) <= 0) {
                        JDBCUtils.update(conn, MaterialPreparationReportSql.updateOldDispatchOrderSql,
                                p.getTeamPlanFinishQty().subtract(p.getFinishedNum()),
                                p.getId());
                        reportQuantity = reportQuantity.subtract(p.getTeamPlanFinishQty().subtract(p.getFinishedNum()));
                    } else if (p.getTeamPlanFinishQty().subtract(p.getFinishedNum()).compareTo(reportQuantity) > 0) {
                        JDBCUtils.update(conn, MaterialPreparationReportSql.updateOldDispatchOrderSql,
                                reportQuantity,
                                p.getId());
                        reportQuantity = reportQuantity.subtract(reportQuantity);
                    }

                }
                if (reportQuantity.compareTo(BigDecimal.ZERO) == 1) {
                    if (processSum.getTeamPlanFinishQty().compareTo(processSum.getQty()) != 0)
                        throw new RuntimeException("报工数量超出派发量，请先下发计划!");
                    JDBCUtils.update(conn, MaterialPreparationReportSql.updateOldDispatchOrderSql,
                            reportQuantity,
                            processList.get(0).getId());
                }
            }
        }
    }

    /**
     * 扣减旧派工单报工数量
     */
    public static void updateSubOldDispatchOrder(Connection conn, BigDecimal reportQuantity, Process process, String blId, String momPartOrderIds) throws RuntimeException {
        if (ObjectUtil.isNotEmpty(momPartOrderIds)) {
            List<Process> processList = JDBCUtils.getForList(conn, Process.class, MaterialPreparationReportSql.querySubDispatchOrderSql, process.getProcessCode(), blId);
            if (CollectionUtil.isEmpty(processList)) {
                return;
            } else {
                for (Process p : processList) {
                    if (reportQuantity.compareTo(BigDecimal.ZERO) == 0)
                        break;
                    if (reportQuantity.compareTo(p.getFinishedNum()) == 1) {
                        JDBCUtils.update(conn, MaterialPreparationReportSql.updateSubOldDispatchOrderSql,
                                p.getFinishedNum(),
                                p.getId());
                        reportQuantity = reportQuantity.subtract(p.getFinishedNum());
                    } else {
                        JDBCUtils.update(conn, MaterialPreparationReportSql.updateSubOldDispatchOrderSql,
                                reportQuantity,
                                p.getId());
                        reportQuantity = BigDecimal.ZERO;
                    }

                }
            }
        }
    }


}
