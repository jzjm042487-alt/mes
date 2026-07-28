package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.machiningPlan106.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.sql.PublicDataSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.machiningPlan106.service.MachiningPlanService106;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.machiningPlan106.sql.MachiningPlanService106Sql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationPlan106New.entity.MaterialPreparationDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationPlan106New.entity.PartOrder;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationPlan106New.entity.Process;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationPlan106New.service.impl.MaterialPreparationPlanServiceImpl106New;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationPlan106New.sql.MaterialPreparationPlanService106NewSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationPlan106New.vo.PartOrderVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.PuMethod;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.UserData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.Number;

import java.math.BigDecimal;
import java.sql.Connection;

import java.sql.SQLException;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author LJ
 * @date 2025/2/6$
 * @see
 */
@Service
@Slf4j
public class MachiningPlanServiceImpl106 implements MachiningPlanService106 {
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
            try {
                log.info(">>>>>>>>>>>>>>>>>>>>>>开始查询计划主页数据, 输入参数: {}", partOrder);

                partOrder.setMomType("1");
                //查询任务配置
//                String wordStr = getPZ(conn);

                List<MaterialPreparationDetail> list = JDBCUtils.getForList(conn, MaterialPreparationDetail.class,
                        MachiningPlanService106Sql.queryComponentData + MaterialPreparationPlanService106NewSql.getJHData(MachiningPlanService106Sql.SQL_GET_PROCESS_LIST, partOrder), partOrder.getMomJobNumber());
                // 查询总记录数
//                BigDecimal total = JDBCUtils.getValue(conn,MachiningPlanService106Sql.queryComponentData+ PublicDataSql.countDataSql(MaterialPreparationPlanService106NewSql.getJHData(MachiningPlanService106Sql.SQL_GET_PROCESS_LIST,partOrder)),partOrder.getMomJobNumber());
                Integer total = 0;
                if (list != null && list.size() > 0) {
                    list.forEach(detail -> {
                        if (ObjectUtil.isEmpty(detail.getMomPlannedQuantity()))
                            detail.setMomPlannedQuantity(BigDecimal.ZERO);
                        detail.setProcessList(JDBCUtils.getForList(conn, Process.class, MachiningPlanService106Sql.getProcessListSql, detail.getMomBatchOrderId()));
                        detail.setMomShortName(JDBCUtils.getValue(conn, MachiningPlanService106Sql.getMomShortNameSql, detail.getMomBatchOrderId()));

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
                JS.put("data", list);
            } catch (Exception e) {
                throw new RuntimeException(e.getMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>结束查询计划主页数据");
            }

            return JS;
        });
    }

    /**
     * 获取配置
     *
     * @param conn
     * @return
     */
    private String getPZ(Connection conn) throws Exception {
        String wordStr = JDBCUtils.getValue(conn, MachiningPlanService106Sql.queryProcessSql);
        if (StringUtils.isEmpty(wordStr)) {
            throw new IllegalArgumentException("任务配置为空");
        }
        return wordStr;
    }

    /**
     * 查询明细数据
     *
     * @param partOrder
     * @return
     */
    @Override
    public JSONObject getDetailData(PartOrder partOrder) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                log.info(">>>>>>>>>>>>>>>>>>>>>>开始查询明细数据, 输入参数: {}", partOrder);
                //查询任务配置
                String wordStr = getPZ(conn);
                // 查询数据
                List<MaterialPreparationDetail> list = JDBCUtils.getForList(conn, MaterialPreparationDetail.class,
                        MachiningPlanService106Sql.queryComponentDetailData(partOrder), partOrder.getMomJobNumber(), partOrder.getMomComponentDrawNo());
                JS.put("data", list);
            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>结束查询明细数据");
            }

            return JS;
        });
    }

    /**
     * 保存机加计划数据
     *
     * @param details
     * @return
     */
    @Override
    public JSONObject savePlanData(List<MaterialPreparationDetail> details) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            // 校验输入数据
            if (details == null || details.isEmpty()) {
                throw new IllegalArgumentException("机加计划数据列表不能为空！");
            }
            log.info(">>>>>>>>>>>>>>>>>>>>>>保存机加计划数据开始");
            for (int i = 0; i < details.size(); i++) {
                MaterialPreparationDetail detail = details.get(i);
                if (ObjectUtil.isEmpty(detail.getMomPlanQuantity()))
                    throw new IllegalArgumentException("计划数不能为空！");
                // 更新机加计划
                BigDecimal momPlannedQuantity = JDBCUtils.getValue(conn, MaterialPreparationPlanService106NewSql.getMomPlannedQuantitySql, detail.getId());
                if (momPlannedQuantity != null) {
                    BigDecimal totalQuantity = momPlannedQuantity.add(detail.getMomPlanQuantity());
                    if (totalQuantity.compareTo(detail.getMomDesignQuantity()) > 0) {
                        throw new RuntimeException("第" + (i + 1) + "行数据计划量超出可下发计划量!");
                    }
                }
                detail.setId(UUID.randomUUID().toString());
                String specification = detail.getMomWallThickness();
                if (StringUtils.isNotEmpty(detail.getMomOutsideDiameter()) && StringUtils.isNotEmpty(detail.getMomWallThickness()))
                    specification = detail.getMomOutsideDiameter() + "x" + detail.getMomWallThickness();

                //新增机加计划
                int updateResult = JDBCUtils.update(conn, MaterialPreparationPlanService106NewSql.insertBLSql,
                        detail.getId(),
                        Number.FIRST.getNumber(),
                        null,
                        detail.getMomJobNumber(),
                        detail.getMomMaterialId(),
                        detail.getMomComponentDrawNo(),
                        detail.getMomComponentName(),
                        detail.getMomMaterial(),
                        specification,
                        detail.getMomPlanQuantity(),
                        UserData.getInstance().getUserData(),
                        new UserData().getNowTime().toString(),
                        null, null, null, null, detail.getMomShortName(), detail.getMomComponentNo(), detail.getMomCompCode(),
                        detail.getMomPartOrderIds(),
                        detail.getMomWeight()
                );
                if (updateResult == 0)
                    throw new RuntimeException("机加计划更新失败!");

                try {
                    //更新之前派工单的派工数量
                    MaterialPreparationPlanServiceImpl106New.updateOldDispatchOrder(conn, detail);
                    //新增派工单
                    MaterialPreparationPlanServiceImpl106New.insertDispatchOrder(conn, detail);
                } catch (SQLException e) {
                    log.error("插入派工单失败，备料id为{}", detail.getId(), e);
                    throw new RuntimeException("保存派工单失败!" + e.getMessage());
                }
            }
            JS.put("info", "保存机加计划数据成功!");
            return JS;
        });
    }

    /**
     * 查询工序列表数据
     *
     * @param momBatchOrderId
     * @throws Exception
     */
    @Override
    public JSONObject getProcessList(String momBatchOrderId) {

        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                log.info(">>>>>>>>>>>>>>>>>>>>>>查询工序列表数据开始");
                //查询任务配置
//                String wordStr = getPZ(conn);
                List<Process> list = JDBCUtils.getForList(conn, Process.class, MachiningPlanService106Sql.getProcessListSql, momBatchOrderId);
                JS.put("data", ObjectUtil.isEmpty(list) ? new ArrayList<>() : list);
                JS.put("info", "查询工序列表数据成功!");
            } catch (Exception e) {
                log.error("查询工序列表数据失败", e.getLocalizedMessage());
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>查询工序列表数据结束");
            }
            return JS;
        });

    }
}
