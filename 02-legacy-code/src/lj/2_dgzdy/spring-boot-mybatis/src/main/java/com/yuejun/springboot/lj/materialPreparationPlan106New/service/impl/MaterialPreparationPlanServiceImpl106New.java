package com.yuejun.springboot.lj.materialPreparationPlan106New.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.fgmjk.util.HttpUtil;
import com.yuejun.springboot.fgmjk.util.JDBCUtils;
import com.yuejun.springboot.fgmjk.util.PuMethod;
import com.yuejun.springboot.fgmjk.util.StringUtils;
import com.yuejun.springboot.lj.entity.Number;
import com.yuejun.springboot.lj.machiningPlan106.service.impl.MachiningPlanServiceImpl106;
import com.yuejun.springboot.lj.materialPreparationPlan106New.entity.MaterialPreparationDetail;
import com.yuejun.springboot.lj.materialPreparationPlan106New.entity.PartOrder;
import com.yuejun.springboot.lj.materialPreparationPlan106New.entity.Process;
import com.yuejun.springboot.lj.materialPreparationPlan106New.entity.dto.ProcessDto;
import com.yuejun.springboot.lj.materialPreparationPlan106New.service.MaterialPreparationPlanService106New;
import com.yuejun.springboot.lj.materialPreparationPlan106New.sql.MaterialPreparationPlanService106NewSql;
import com.yuejun.springboot.lj.materialPreparationPlan106New.vo.PartOrderVo;
import com.yuejun.springboot.lj.rollWeldReport106.sql.RollWeldingReportSql;
import com.yuejun.springboot.lj.rollweldingplan106.entity.ComponentData;
import com.yuejun.springboot.lj.rollweldingplan106.service.impl.RollWeldingPlanServiceImpl106;
import com.yuejun.springboot.mapper.PublicDataSql;
import com.yuejun.springboot.mapper.UserData;
import jdk.nashorn.internal.scripts.JS;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.SerializationUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;


/**
 * 备料计划New106实现类
 *
 * @author LJ
 * @date 2025/2/6$
 * @see
 */
@Service
@Slf4j
public class MaterialPreparationPlanServiceImpl106New implements MaterialPreparationPlanService106New {

    /**
     * 查询工号数据
     *
     * @param vo
     * @return
     */
    @Override
    public JSONObject getJobNumberData(PartOrderVo vo) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();

            log.info(">>>>>>>>>>>>>>>>>>>>>>查询工号数据开始, 输入参数: {}", vo);
            List<Map<String, Object>> returnMap = new ArrayList<>();
            vo.setStatus("0");

            List<PartOrder> dates = JDBCUtils.getForList(conn, PartOrder.class, MaterialPreparationPlanService106NewSql.getPartOrderDataSql(vo, MaterialPreparationPlanService106NewSql.partOrderDateSql));
            if (dates != null && dates.size() > 0) {
                for (PartOrder date : dates) {
                    vo.setStartMonth(date.getPartDate().split("-")[1]);
                    vo.setStartYear(date.getPartDate().split("-")[0]);
                    vo.setStatus("1");
                    List<PartOrder> data = JDBCUtils.getForList(conn, PartOrder.class, MaterialPreparationPlanService106NewSql.getPartOrderDataSql(vo, MaterialPreparationPlanService106NewSql.partOrderSql));
                    Map<String, Object> map = new HashMap<>();
                    map.put("data", data);
                    map.put("date", date.getPartDate());
                    returnMap.add(map);
                }
            }
            JS.put("data", returnMap);
            JS.put("info", "查询工号数据成功!");
            return JS;
        });
    }

    /**
     * 查询计划主页数据
     *
     * @param partOrder
     * @return
     */
    @Override
    public JSONObject getMainData(PartOrder partOrder) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>开始查询计划主页数据, 输入参数: {}", partOrder);

            // 查询数据
            List<MaterialPreparationDetail> list = JDBCUtils.getForList(conn, MaterialPreparationDetail.class, MaterialPreparationPlanService106NewSql.queryComponentData + MaterialPreparationPlanService106NewSql.getJHData(MaterialPreparationPlanService106NewSql.SQL_GET_PROCESS_LIST, partOrder), partOrder.getMomJobNumber());

            // 查询总记录数
//            BigDecimal total = JDBCUtils.getValue(conn, MaterialPreparationPlanService106NewSql.queryComponentData + PublicDataSql.countDataSql(MaterialPreparationPlanService106NewSql.getJHData(MaterialPreparationPlanService106NewSql.SQL_GET_PROCESS_LIST, partOrder)), partOrder.getMomJobNumber());
            Integer total = 0;
            if (list != null && list.size() > 0) {
                list.forEach(detail -> {
                    detail.setProcessList(JDBCUtils.getForList(conn, Process.class, MaterialPreparationPlanService106NewSql.getProcessListSql, detail.getMomBatchOrderId()));
                    detail.setMomShortName(JDBCUtils.getValue(conn, MaterialPreparationPlanService106NewSql.getMomShortNameSql, detail.getMomBatchOrderId()));
                    if (CollectionUtil.isNotEmpty(detail.getProcessList())) {
                        setProcedureName(detail);
                    }
                });
                if (StringUtils.isNotEmpty(partOrder.getMomProcedureName()))
                    list = list.stream().filter(detail -> StringUtils.isNotEmpty(detail.getMomProcedureName()) && detail.getMomProcedureName().contains(partOrder.getMomProcedureName())).collect(Collectors.toList());
                if (StringUtils.isNotEmpty(partOrder.getMomShortName()))
                    list = list.stream().filter(detail -> StringUtils.isNotEmpty(detail.getMomShortName()) && detail.getMomShortName().contains(partOrder.getMomShortName())).collect(Collectors.toList());
                total = list.size();
                list = list.stream().skip((partOrder.getCurrPage() - 1) * partOrder.getPageSize()).limit(partOrder.getPageSize()).collect(Collectors.toList());

            }
            // 构建返回结果
            JS.put("info", "查询计划主页数据成功!");
            JS.put("total", total);
            JS.put("data", list == null ? new ArrayList<>() : list);
            return JS;
        });
    }

    private void setProcedureName(MaterialPreparationDetail detail) {
        if (hasProcessWithName(detail.getProcessList(), "数控")) {
            detail.setMomProcedureName("数控");
        } else if (hasProcessWithName(detail.getProcessList(), "剪切")) {
            detail.setMomProcedureName("剪切");
        } else if (hasProcessWithName(detail.getProcessList(), "锯切")) {
            detail.setMomProcedureName("锯切");
        } else {
            detail.setMomProcedureName("");
        }
    }

    private boolean hasProcessWithName(List<Process> processes, String processName) {
        return processes.stream().anyMatch(process -> process.getProcessName().contains(processName));
    }

    @Override
    public JSONObject getDetailData(PartOrder partOrder) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>开始查询明细数据, 输入参数: {}", partOrder);
            // 查询数据
            List<MaterialPreparationDetail> list = JDBCUtils.getForList(conn, MaterialPreparationDetail.class, MaterialPreparationPlanService106NewSql.queryComponentDetailData(partOrder),
                    partOrder.getMomJobNumber(),
                    partOrder.getMomComponentDrawNo());

            JS.put("data", list);
            return JS;
        });
    }

    public static void handleException(Connection conn, JSONObject JS, Exception e, String messagePrefix) {
        JS.put("info", messagePrefix + ": " + e.getLocalizedMessage());
        JS.put("status", 510);
        log.error("{}: {}", messagePrefix, e.getMessage(), e);
        JDBCUtils.dataRollback(conn); // 回滚事务
    }

    /**
     * 保存计划数据
     *
     * @param details
     * @return
     */
    @Override
    public JSONObject savePlanData(List<MaterialPreparationDetail> details) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            List<MaterialPreparationDetail> returnData = new ArrayList<>();
            log.info(">>>>>>>>>>>>>>>>>>>>>>保存备料计划数据开始");
            try {
                for (int i = 0; i < details.size(); i++) {
                    MaterialPreparationDetail detail = details.get(i);
                    if (ObjectUtil.isEmpty(detail.getMomPlanQuantity()))
                        throw new IllegalArgumentException("计划数不能为空！");
                    // 更新备料计划
                    BigDecimal momPlannedQuantity = JDBCUtils.getValue(conn, MaterialPreparationPlanService106NewSql.getMomPlannedQuantitySql, detail.getId());
                    if (momPlannedQuantity != null) {
                        BigDecimal totalQuantity = momPlannedQuantity.add(detail.getMomPlanQuantity());
                        if (totalQuantity.compareTo(detail.getMomDesignQuantity()) > 0) {
                            throw new RuntimeException("第" + (i + 1) + "行数据计划量超出可下发计划量!");
                        }
                    }

                    String specification = detail.getMomWallThickness();
                    if (StringUtils.isNotEmpty(detail.getMomOutsideDiameter()) && StringUtils.isNotEmpty(detail.getMomWallThickness()))
                        specification = detail.getMomOutsideDiameter() + "x" + detail.getMomWallThickness();

                    if (CollectionUtil.isNotEmpty(detail.getProcessList())
                            && (hasProcessWithName(detail.getProcessList(), "卷")|| hasProcessWithName(detail.getProcessList(), "焊妥纵缝"))) {
                        MaterialPreparationDetail jhDetail = (MaterialPreparationDetail) SerializationUtils.clone(detail);
                        jhDetail.setId(UUID.randomUUID().toString());
                        insertJH(conn, specification, jhDetail);
                        returnData.add(jhDetail);
                    }
                    detail.setId(UUID.randomUUID().toString());
                    detail.setProcessList(detail.getProcessList().stream().filter(process -> (!process.getProcessName().contains("卷")&&!process.getProcessName().contains("焊妥纵缝"))).collect(Collectors.toList()));

                    //新增备料计划
                    int updateResult = JDBCUtils.update(conn, MaterialPreparationPlanService106NewSql.insertBLSql,
                            detail.getId(),
                            Number.ZERO.getNumber(),
                            "数控".equals(detail.getMomProcedureName()) ? "0" : "1",
                            detail.getMomJobNumber(),
                            detail.getMomMaterialId(),
                            detail.getMomComponentDrawNo(),
                            detail.getMomComponentName(),
                            detail.getMomMaterial(),
                            specification,
                            detail.getMomPlanQuantity(),
                            UserData.getInstance().getUserData(),
                            new UserData().getNowTime().toString(),
                            detail.getMomLength(),
                            detail.getMomWidth(),
                            detail.getMomWallThickness(),
                            detail.getMomMaterialType(),
                            detail.getMomShortName(),
                            detail.getMomComponentNo(),
                            detail.getMomCompCode(),
                            detail.getMomPartOrderIds(),
                            detail.getMomWeight()
                    );
                    if (updateResult == 0)
                        throw new RuntimeException("备料计划更新失败!");
                    //更新之前派工单的派工数量
                    updateOldDispatchOrder(conn, detail);
                    //新增派工单
                    insertDispatchOrder(conn, detail);
                }
                JS.put("info", "保存备料计划数据成功!");
                JS.put("data", returnData);
                return JS;
            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>保存备料计划数据结束");
            }
        });
    }

    private void insertJH(Connection conn, String specification, MaterialPreparationDetail jhDetail) throws Exception {

        jhDetail.setProcessList(jhDetail.getProcessList().stream().filter(process -> process.getProcessName().contains("卷")||process.getProcessName().contains("焊妥纵缝")).collect(Collectors.toList()));
        //新增卷焊计划
        int updateResult = JDBCUtils.update(conn, MaterialPreparationPlanService106NewSql.insertBLSql,
                jhDetail.getId(),
                Number.TWO.getNumber(),
                null,
                jhDetail.getMomJobNumber(),
                jhDetail.getMomMaterialId(),
                jhDetail.getMomComponentDrawNo(),
                jhDetail.getMomComponentName(),
                jhDetail.getMomMaterial(),
                specification,
                jhDetail.getMomPlanQuantity(),
                UserData.getInstance().getUserData(),
                new UserData().getNowTime().toString(),
                jhDetail.getMomLength(),
                jhDetail.getMomWidth(),
                jhDetail.getMomWallThickness(),
                jhDetail.getMomMaterialType(),
                jhDetail.getMomShortName(),
                jhDetail.getMomComponentNo(),
                jhDetail.getMomCompCode(),
                jhDetail.getMomPartOrderIds(),
                jhDetail.getMomWeight()
        );
        if (updateResult == 0)
            throw new RuntimeException("卷焊计划更新失败!");
        //更新之前派工单的派工数量
        updateOldDispatchOrder(conn, jhDetail);
        //新增派工单
        insertDispatchOrder(conn, jhDetail);
//        //下发设备
        getXFResult(modifyMessage(jhDetail));
//        if ("200".equals(code))
        JDBCUtils.update(conn, MaterialPreparationPlanService106NewSql.updateXFStatus, jhDetail.getId());
    }

    /**
     * 查询工序列表数据
     *
     * @param momBatchOrderId
     * @throws Exception
     */
    @Override
    public JSONObject getProcessList(String momBatchOrderId) {
        JSONObject JS = new JSONObject();
        return PuMethod.method(conn -> {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询工序列表数据开始");
            List<Process> list = JDBCUtils.getForList(conn, Process.class, MaterialPreparationPlanService106NewSql.getProcessListSql, momBatchOrderId);
            JS.put("data", ObjectUtil.isEmpty(list) ? new ArrayList<>() : list);
            JS.put("info", "查询工序列表数据成功!");
            return JS;
        });

    }

    /**
     * 查询标准工序数据
     *
     * @param dto
     * @return
     */
    @Override
    public JSONObject getStandardProcessData(ProcessDto dto) {
        JSONObject JS = new JSONObject();

        return PuMethod.method(conn -> {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询标准工序数据开始");
            StringBuilder sql = new StringBuilder(MaterialPreparationPlanService106NewSql.getStandardProcessSql);
            if (ObjectUtil.isNotEmpty(dto) && StringUtils.isNotEmpty(dto.getProcessCodes()))
                sql.append(" AND es.MOMPROCESSCODE not in ( " + StringUtils.conversionDataForIn(dto.getProcessCodes()) + ")");
            if (ObjectUtil.isNotEmpty(dto) && StringUtils.isNotEmpty(dto.getProcessName()))
                sql.append(" AND es.MOMPROCESSNAME like '%" + dto.getProcessName() + "%'");
            List<Process> list = JDBCUtils.getForList(conn, Process.class, PublicDataSql.pageDataSql(sql.toString(), dto.getPageSize(), dto.getCurrentPage()));
            BigDecimal totality = JDBCUtils.getValue(conn, PublicDataSql.countDataSql(sql.toString()));
            JS.put("data", ObjectUtil.isEmpty(list) ? new ArrayList<>() : list);
            JS.put("totality", totality == null ? 0 : totality);
            JS.put("info", "查询标准工序数据成功!");

            return JS;
        });

    }

    @Override
    public JSONObject getLastHistoryProcessData(PartOrder partOrder) {
        return PuMethod.method(conn -> {
            if (partOrder == null) {
                throw new IllegalArgumentException("参数partOrder不能为空!!");
            }
            if (StringUtils.isEmpty(partOrder.getMomJobNumber()) ||
                    StringUtils.isEmpty(partOrder.getMomComponentDrawNo()) ||
                    StringUtils.isEmpty(partOrder.getMomType())) {
                throw new IllegalArgumentException("关键参数不能为空: 工号[momJobNumber]、零件图号[momComponentDrawNo]、类型[momType]都必须提供!!");
            }
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询上次历史工序数据开始");

            List<Process> processList = JDBCUtils.getForList(conn, Process.class, MaterialPreparationPlanService106NewSql.getLastHistoryProcessSql,
                    partOrder.getMomJobNumber(),
                    partOrder.getMomComponentDrawNo(),
                    partOrder.getMomType());
            JS.put("data", CollectionUtil.isEmpty(processList) ? new ArrayList<>() : processList);
            JS.put("info", "查询上次历史工序数据成功!");
            return JS;
        });
    }

    @Override
    public JSONObject dispatchDevice(List<MaterialPreparationDetail> details) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            if (details == null || details.isEmpty()) {
                throw new IllegalArgumentException("下发设备数据不能为空！");
            }
            try {
                log.info(">>>>>>>>>>>>>>>>>>>>>>下发设备开始");
                for (int i = 0; i < details.size(); i++) {
                    MaterialPreparationDetail detail = details.get(i);
                    //下发设备
                    getXFResult(modifyMessage(detail));
                    JDBCUtils.update(conn, MaterialPreparationPlanService106NewSql.updateXFStatus, detail.getId());
                }
                JS.put("info", "下发设备成功");
            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>下发设备数据结束");
            }
            return JS;
        });
    }

    @Override
    public JSONObject getRollWeldingData(PartOrder partOrder) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                log.info(">>>>>>>>>>>>>>>>>>>>>>开始查询卷焊首页列表数据, 输入参数: {}", partOrder);
                List<MaterialPreparationDetail> list = JDBCUtils.getForList(conn, MaterialPreparationDetail.class, PublicDataSql.pageDataSql
                        (MaterialPreparationPlanService106NewSql.getJHData(MaterialPreparationPlanService106NewSql.queryBlDataSql, partOrder),
                                partOrder.getPageSize(), partOrder.getCurrPage()));
                BigDecimal total = JDBCUtils.getValue(conn, PublicDataSql.countDataSql
                        (MaterialPreparationPlanService106NewSql.getJHData(MaterialPreparationPlanService106NewSql.queryBlDataSql, partOrder)));
                JS.put("info", "查询计划主页数据成功!");
                JS.put("total", total);
                JS.put("data", list);
            } catch (Exception e) {
                throw new RuntimeException(e.getMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>查询卷焊首页列表结束");
            }
            return JS;
        });
    }

    /**
     * 查看参数
     *
     * @param detail
     * @return
     */
    @Override
    public JSONObject checkParam(MaterialPreparationDetail detail) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                log.info(">>>>>>>>>>>>>>>>>>>>>>开始查看参数数据, 输入参数: {}", detail);

                JS.put("info", "查看参数数据成功!");
                JS.put("data", modifyMessage(detail));
            } catch (Exception e) {
                throw new RuntimeException(e.getMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>查看参数结束");
            }
            return JS;
        });
    }

    @Override
    public JSONObject withdraw(List<MaterialPreparationDetail> details, String momType) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            if (details == null || details.isEmpty() || details.size() == 0 || StringUtils.isEmpty(momType)) {
                throw new IllegalArgumentException("参数不能为空！");
            }
            for (MaterialPreparationDetail detail : details) {
                StringBuilder sql = new StringBuilder(MaterialPreparationPlanService106NewSql.getPlanSql);
                if ("0".equals(momType))
                    sql.append("AND MOMTYPE in('0','2')");
                else if ("1".equals(momType))
                    sql.append("AND MOMTYPE ='1'");
                //查询计划表数据
                List<MaterialPreparationDetail> planDetails = JDBCUtils.getForList(conn, MaterialPreparationDetail.class,
                        sql.toString(),
                        detail.getMomJobNumber(), detail.getMomComponentDrawNo(), detail.getMomComponentNo());
                if (CollectionUtil.isEmpty(planDetails) || planDetails.size() == 0) {
                    throw new IllegalArgumentException("计划表数据不存在！");
                }
                for (MaterialPreparationDetail plan : planDetails) {
                    if (plan.getMomCompletedQty() != null && plan.getMomCompletedQty().compareTo(BigDecimal.ZERO) > 0) {
                        if ("0".equals(plan.getMomType()))
                            throw new IllegalArgumentException("该零件备料数据已报工！");
                        if ("1".equals(plan.getMomType()))
                            throw new IllegalArgumentException("该零件机加数据已报工！");
                        if ("2".equals(plan.getMomType()))
                            throw new IllegalArgumentException("该零件卷焊数据已报工！");
//                        //删除报工记录数据
//                        JDBCUtils.update(conn, MaterialPreparationPlanService106NewSql.deleteBGBSql, plan.getId());
//                        //删除在制品数据
//                        Integer res2 =JDBCUtils.update(conn, MaterialPreparationPlanService106NewSql.deleteZZPSql, plan.getId(), plan.getMomCompletedQty());
//                        if (res2 == 0)
//                            throw new RuntimeException("备料在制品不足！请查看是否已机加");
                    }
                    //删除计划表数据
                    Integer res = JDBCUtils.update(conn, MaterialPreparationPlanService106NewSql.deletePlanSql,
                            plan.getId());
                    if (res == 0)
                        throw new RuntimeException("删除计划表数据失败！");
                    //删除派工单数据
                    Integer res1 = JDBCUtils.update(conn, MaterialPreparationPlanService106NewSql.deleteDispatchOrderSql, plan.getId());
                    if (res1 == 0)
                        throw new RuntimeException("删除派工单数据失败！");

                }
                //修改旧派工单数据
                updateSubOldDispatchOrder(conn, detail);
            }
            return JS;
        });
    }

    /**
     * 新增派工单
     *
     * @param conn
     * @param detail
     * @throws SQLException
     */
    public static void insertDispatchOrder(Connection conn, MaterialPreparationDetail detail) throws SQLException {
        PreparedStatement ps = null;
        try {
            ps = conn.prepareStatement(MaterialPreparationPlanService106NewSql.insertDisOrderSql);
            if (ObjectUtil.isNotEmpty(detail.getProcessList())) {
                for (Process process : detail.getProcessList()) {
                    ps.setObject(1, UUID.randomUUID().toString());
                    ps.setObject(2, detail.getId());
                    ps.setObject(3, detail.getMomComponentDrawNo());
                    ps.setObject(4, detail.getMomComponentName());
                    ps.setObject(5, detail.getMomMaterialId());
                    ps.setObject(6, detail.getMomJobNumber());
                    ps.setObject(7, process.getProcessContent());
                    ps.setObject(8, process.getProcessName());
                    ps.setObject(9, process.getProcessCode());
                    ps.setObject(10, process.getProcessSerialnumber());
                    ps.setObject(11, detail.getMomPlanQuantity());
                    ps.setObject(12, UserData.getInstance().getUserData());
                    ps.setObject(13, new UserData().getNowTime().toString());
                    ps.setObject(14, process.getProcessHour());
                    ps.setObject(15, process.getSDDJHour());
                    ps.setObject(16, process.getSDHJHour());
                    ps.setObject(17, process.getSDZJHour());
                    ps.addBatch();
                }
                ps.executeBatch();
            }
        } finally {
            if (ps != null) ps.close();
        }

    }

    public static void updateOldDispatchOrder(Connection conn, MaterialPreparationDetail detail) {
        if (ObjectUtil.isNotEmpty(detail.getProcessList())) {
            for (Process process : detail.getProcessList()) {
                List<Process> processList = JDBCUtils.getForList(conn, Process.class,
                        MaterialPreparationPlanService106NewSql.queryOldDispatchOrderSql,
                        detail.getMomPartOrderIds(), process.getProcessCode(), detail.getMomComponentDrawNo());
                if (processList != null && processList.size() > 0) {
                    update(conn, detail.getMomPlanQuantity(), processList);
                }
            }
        }
    }

    private static void update(Connection conn, BigDecimal reQty, List<Process> processList) {
        for (Process process : processList) {
            if (reQty.add(process.getTeamPlanFinishQty()).compareTo(process.getQty()) == 1) {
                JDBCUtils.update(conn, MaterialPreparationPlanService106NewSql.updateOldDispatchOrderSql, process.getQty().subtract(process.getTeamPlanFinishQty()), process.getId());
                reQty = reQty.subtract(process.getQty().subtract(process.getTeamPlanFinishQty()));
            } else {
                JDBCUtils.update(conn, MaterialPreparationPlanService106NewSql.updateOldDispatchOrderSql, reQty, process.getId());
                reQty = BigDecimal.ZERO;
            }
        }
    }

    private static void subtract(Connection conn, BigDecimal reQty, List<Process> processList) {
        for (Process process : processList) {
            if (reQty.compareTo(process.getTeamPlanFinishQty()) == 1) {
                JDBCUtils.update(conn, MaterialPreparationPlanService106NewSql.updateSubOldDispatchOrderSql, process.getTeamPlanFinishQty(), process.getId());
                reQty = reQty.subtract(process.getTeamPlanFinishQty());
            } else {
                JDBCUtils.update(conn, MaterialPreparationPlanService106NewSql.updateSubOldDispatchOrderSql, reQty, process.getId());
                reQty = BigDecimal.ZERO;
            }
        }
    }

    public static void updateSubOldDispatchOrder(Connection conn, MaterialPreparationDetail detail) {
        if (ObjectUtil.isNotEmpty(detail.getProcessList())) {
            for (Process process : detail.getProcessList()) {
                List<Process> processList = JDBCUtils.getForList(conn, Process.class,
                        MaterialPreparationPlanService106NewSql.querySubOldDispatchOrderSql,
                        detail.getMomPartOrderIds(), process.getProcessCode(), detail.getMomComponentDrawNo());
                if (processList != null && processList.size() > 0) {
                    subtract(conn, detail.getMomPlannedQuantity(), processList);
                }
            }
        }
    }

    /**
     * 修改下发设备信息
     *
     * @param data
     * @return
     */
    private Map<String, Object> modifyMessage(MaterialPreparationDetail data) {
        Map<String, Object> map = new HashMap<>();
        map.put("taskNo", data.getId());
        map.put("productDate", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        map.put("timestamp", new Date().getTime());
        map.put("component_Number", "");
        map.put("work_Number", data.getMomJobNumber());
        map.put("part_Number", data.getMomComponentDrawNo());
        map.put("part_Name", data.getMomComponentDrawNo());
        map.put("part_Length", data.getMomLength());
        map.put("part_Width", data.getMomWidth());
        map.put("part_Thick", data.getMomWallThickness());
        map.put("part_Material", data.getMomMaterial());
        map.put("material_Type", data.getMomMaterialType());
        map.put("quantity", data.getMomPlanQuantity());
        return map;
    }

    public void getXFResult(Map<String, Object> postMap) throws RuntimeException {

        long timestamp = new java.util.Date().getTime() / 1000L;
        String url = HttpUtil.ESB_ZS + "/" + HttpUtil.TaskManager;
        log.error("url:" + url + "  param:" + JSONObject.toJSONString(postMap));
        String str = HttpRequest
                .post(url)
                .header("Content-Type", "application/json")
                .header("X-Timestamp", String.valueOf(timestamp))
                .header("ClientId", "com.dec.mfg.mdc")
                .header("OperationCode", HttpUtil.TaskManager)
                .body(JSONObject.toJSONString(postMap))
                .timeout(10000)
                .execute().body();
        log.error("result:" + str);
        JSONObject data = JSON.parseObject(str);
        String code = data.getString("Code");
        if (!"200".equals(code)) {
            throw new RuntimeException(data.getString("Message"));
        }
    }
}
