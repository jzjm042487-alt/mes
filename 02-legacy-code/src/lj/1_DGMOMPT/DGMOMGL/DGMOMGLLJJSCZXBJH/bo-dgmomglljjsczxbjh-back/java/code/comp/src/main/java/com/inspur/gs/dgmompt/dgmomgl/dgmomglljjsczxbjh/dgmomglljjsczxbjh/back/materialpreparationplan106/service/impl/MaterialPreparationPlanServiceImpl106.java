package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.sql.PublicDataSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.entity.MaterialPreparationDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.entity.PartOrder;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.entity.Process;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.entity.dto.ProcessDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.service.MaterialPreparationPlanService106;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.sql.MaterialPreparationPlanService106Sql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.vo.PartOrderVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.vo.ProcessVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.UserData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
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
public class MaterialPreparationPlanServiceImpl106 implements MaterialPreparationPlanService106 {
    JDBCUtils jdbcUtils = new JDBCUtils();


    @Override
    public JSONObject getPartOrderData(PartOrderVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询部件订单数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询部件订单数据开始, 输入参数: {}", vo);
            List<Map<String, Object>> returnMap = new ArrayList<>();
            vo.setStatus("0");
            List<PartOrder> dates = jdbcUtils.getForList(conn, PartOrder.class, MaterialPreparationPlanService106Sql.getPartOrderDataSql(vo, MaterialPreparationPlanService106Sql.partOrderDateSql));
            if (dates != null && dates.size() > 0) {
                for (PartOrder date : dates) {
                    vo.setStartMonth(date.getPartDate().split("-")[1]);
                    vo.setStartYear(date.getPartDate().split("-")[0]);
                    vo.setStatus("1");
                    List<PartOrder> data = jdbcUtils.getForList(conn, PartOrder.class, MaterialPreparationPlanService106Sql.getPartOrderDataSql(vo, MaterialPreparationPlanService106Sql.partOrderSql));
                    Map<String, Object> map = new HashMap<>();
                    map.put("data", data);
                    map.put("date", date.getPartDate());
                    returnMap.add(map);
                }
            }
            JS.put("data", returnMap);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询部件订单数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

//    @Override
//    public JSONObject getPartOrderData(PartOrderVo vo) {
//        JSONObject JS = new JSONObject();
//        JS.put("info", "查询部件订单信息成功!");
//        JS.put("status", 200);
//        Connection conn = null;
//        try {
//            conn = jdbcUtils.getConnection();
//            conn.setAutoCommit(false);
//            log.info(">>>>>>>>>>>>>>>>>>>>>>查询部件订单信息开始");
//            List<PartOrder> data = jdbcUtils.getForList(conn, PartOrder.class, MaterialPreparationPlanService106Sql.getPartOrderDataSql(vo, MaterialPreparationPlanService106Sql.partOrderSql));
//            JS.put("data", data);
//            conn.commit();
//        } catch (RuntimeException e) {
//            JS.put("info", e.getLocalizedMessage());
//            JS.put("status", 510);
//            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
////            e.printStackTrace();
//            //异常时数据回滚
//            JDBCUtils.dataRollback(conn);
//        } catch (Exception e) {
//            JS.put("info", e.getLocalizedMessage());
//            JS.put("status", 510);
////            e.printStackTrace();
//            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
//            //异常时数据回滚
//            JDBCUtils.dataRollback(conn);
//        } finally {
//            log.info(">>>>>>>>>>>>>>>>>>>>>>查询部件订单信息结束");
//            JDBCUtils.closeResource(conn, null, null);
//        }
//        return JS;
//    }

    @Override
    public JSONObject getMainData(PartOrder partOrder) {
        JSONObject JS = new JSONObject();
        Connection conn = null;

        try {
            // 获取数据库连接并开启事务
            conn = jdbcUtils.getConnection();
            if (conn == null) {
                throw new SQLException("无法获取数据库连接");
            }
            conn.setAutoCommit(false);

            log.info(">>>>>>>>>>>>>>>>>>>>>>开始查询计划主页数据, 输入参数: {}", partOrder);

            partOrder.setMomType("0");
            // 查询是否存在备料计划
            BigDecimal count = jdbcUtils.getValue(conn, MaterialPreparationPlanService106Sql.queryExistSql, partOrder.getId(), partOrder.getMomType());

            // 查询组件数据
            List<MaterialPreparationDetail> list = jdbcUtils.getForList(conn, MaterialPreparationDetail.class, MaterialPreparationPlanService106Sql.queryComponentData, partOrder.getSsbjid(),partOrder.getId());

            // 插入主表和子表
            if (count == null || count.compareTo(BigDecimal.ZERO) == 0) {
                if (list != null && list.size() > 0) {

                    insertMainAndSubTable(conn, list, partOrder);
                }
            }

            // 查询分页数据
            List<MaterialPreparationDetail> data = queryPageData(conn, partOrder, list);
            if (data != null && data.size() > 0)
                data = data.stream().map(obj -> {
                    obj.setMomPartOrderId(partOrder.getId());
                    return obj;
                }).collect(Collectors.toList());
            // 查询总记录数
            BigDecimal total = jdbcUtils.getValue(conn, PublicDataSql.countDataSql(MaterialPreparationPlanService106Sql.getJHData(MaterialPreparationPlanService106Sql.queryJhDetailSql,partOrder)), partOrder.getId(), partOrder.getMomType());

            // 构建返回结果
            JS.put("info", "查询计划主页数据成功!");
            JS.put("status", 200);
            JS.put("total", total);
            JS.put("data", data);

            // 提交事务
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>结束查询计划主页数据");
            JDBCUtils.closeResource(conn, null, null); // 关闭资源
        }

        return JS;
    }

    private void insertMainAndSubTable(Connection conn, List<MaterialPreparationDetail> list, PartOrder partOrder) throws SQLException {
        String mainId = UUID.randomUUID().toString();
        PreparedStatement ps = null;
        PreparedStatement ps1 = null;


        ps = conn.prepareStatement(MaterialPreparationPlanService106Sql.insertMainSql);
        ps.setObject(1, mainId);
        ps.setObject(2, UserData.getInstance().getUserData());
        ps.setObject(3, UserData.getInstance().getNowTime());
        ps.setObject(4, 0);
        ps.setObject(5, partOrder.getId());
        ps.setObject(6, UserData.getInstance().getNowTime());
        ps.setObject(7, partOrder.getMomType());
        ps.addBatch();

        if (list != null && !list.isEmpty()) {

            ps1 = conn.prepareStatement(MaterialPreparationPlanService106Sql.insertMxSql);
            for (MaterialPreparationDetail detail : list) {
                ps1.setObject(1, UUID.randomUUID().toString());
                ps1.setObject(2, detail.getMomComponentDrawNo());
                ps1.setObject(3, detail.getMomComponentName());
                ps1.setObject(4, detail.getMomComponentNo());
                ps1.setObject(5, detail.getMomCuttingSize());
                ps1.setObject(6, detail.getMomDesignQuantity());
                ps1.setObject(7, detail.getMomInventory());
                ps1.setObject(8, detail.getMomMaterial());
                ps1.setObject(9, detail.getMomMatter());
                ps1.setObject(10, detail.getMomNetDemand());
                ps1.setObject(11, detail.getMomOutsideDiameter());
                ps1.setObject(12, detail.getMomPlannedQuantity());
                ps1.setObject(13, detail.getMomProcessRoute());
                ps1.setObject(14, detail.getMomWallThickness());
                ps1.setObject(15, detail.getMomWeight());
                ps1.setObject(16, mainId);
                ps1.setObject(17, detail.getMomComponentId());
                ps1.setObject(18, detail.getMomBatchOrderId());
                ps1.setObject(19, detail.getMomComponentOrderId());
                ps1.setObject(20, "0");
                ps1.addBatch();
            }
        }

        if (ps != null) ps.executeBatch();
        if (ps1 != null) ps1.executeBatch();
        ps.close();
        ps1.close();
    }

    private List<MaterialPreparationDetail> queryPageData(Connection conn, PartOrder partOrder, List<MaterialPreparationDetail> list) throws SQLException {
        List<MaterialPreparationDetail> data = jdbcUtils.getForList(
                conn,
                MaterialPreparationDetail.class,
                PublicDataSql.pageDataSql(MaterialPreparationPlanService106Sql.getJHData(MaterialPreparationPlanService106Sql.queryJhDetailSql,partOrder), partOrder.getPageSize(), partOrder.getCurrPage()),
                partOrder.getId(),
                partOrder.getMomType()
        );

        if (list != null && !list.isEmpty()) {
            Map<String, MaterialPreparationDetail> detailMap = list.stream()
                    .collect(Collectors.toMap(MaterialPreparationDetail::getMomComponentId, detail -> detail,(existing, replacement) -> existing));

            data = data.stream().map(obj -> {
                MaterialPreparationDetail detail = detailMap.get(obj.getMomComponentId());
                if (detail != null) {
                    obj.setMomProcedureName(detail.getMomProcedureName());
//                    obj.setMomBatchOrderId(detail.getMomBatchOrderId());
                }
                return obj;
            }).collect(Collectors.toList());
        }

        return data;
    }


    public static void handleException(Connection conn, JSONObject JS, Exception e, String messagePrefix) {
        JS.put("info", messagePrefix + ": " + e.getLocalizedMessage());
        JS.put("status", 510);
        log.error("{}: {}", messagePrefix, e.getMessage(), e);
        JDBCUtils.dataRollback(conn); // 回滚事务
    }


    @Override
    public JSONObject savePlanData(List<MaterialPreparationDetail> details) {
        JSONObject JS = new JSONObject();
        Connection conn = null;
        try {
            // 校验输入数据
            if (details == null || details.isEmpty()) {
                throw new IllegalArgumentException("备料计划参数列表不能为空！");

            }

            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);

            log.info(">>>>>>>>>>>>>>>>>>>>>>保存备料计划数据开始");

            for (int i = 0; i < details.size(); i++) {
                MaterialPreparationDetail detail = details.get(i);
                if (StringUtils.isEmpty(detail.getMomPlanQuantity()))
                    throw new IllegalArgumentException("计划数不能为空！");
                // 更新备料计划
                BigDecimal momPlannedQuantity = jdbcUtils.getValue(conn, MaterialPreparationPlanService106Sql.getMomPlannedQuantitySql, detail.getId());
                BigDecimal totalQuantity = momPlannedQuantity.add(new BigDecimal(detail.getMomPlanQuantity()));
                if (totalQuantity.compareTo(new BigDecimal(detail.getMomDesignQuantity())) > 0) {
                    throw new RuntimeException("第" + (i + 1) + "行数据计划量超出可下发计划量!");
                }
                int updateResult = jdbcUtils.update(conn, MaterialPreparationPlanService106Sql.updateMxSql, new BigDecimal(detail.getMomPlanQuantity()), detail.getMomPlanTime(), detail.getId());
                if (updateResult == 0) {
                    throw new RuntimeException("第" + (i + 1) + "行数据更新失败!");
                }
                //更新部件订单备料状态
                Integer result = jdbcUtils.update(conn, MaterialPreparationPlanService106Sql.updateMaterialPlanSql, detail.getMomPartOrderId());
                if (result == 0)
                    throw new RuntimeException("第" + (i + 1) + "行数据更新零件订单备料状态失败!");
                //更新分批订单数控状态
                jdbcUtils.update(conn, MaterialPreparationPlanService106Sql.updateBatchOrderSql, detail.getMomBatchOrderId());
                //更新部件订单数控状态
                jdbcUtils.update(conn, MaterialPreparationPlanService106Sql.updateBJDDSql, detail.getMomPartOrderId());
                // 更新派工单下发数及新增派工单明细
                List<MaterialPreparationDetail> list = jdbcUtils.getForList(conn, MaterialPreparationDetail.class, MaterialPreparationPlanService106Sql.selectDisOrderSql, detail.getMomBatchOrderId());
                if (ObjectUtil.isEmpty(list)) {
                    throw new RuntimeException("派工单不存在!");
                }

                processDispatchOrder(conn, detail, list);
            }

            conn.commit();
            JS.put("info", "保存备料计划数据成功!");
            JS.put("status", 200);

        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>保存备料计划数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }

        return JS;
    }

    private void processDispatchOrder(Connection conn, MaterialPreparationDetail detail, List<MaterialPreparationDetail> list) throws Exception {
        for (MaterialPreparationDetail item : list) {
            String status = "1";
            if (Integer.parseInt(item.getMomDesignQuantity()) ==
                    (Integer.parseInt(item.getMomPlanQuantity()) + Integer.parseInt(detail.getMomPlanQuantity()))) {
                status = "2";
            }

            int updateResult = jdbcUtils.update(conn, MaterialPreparationPlanService106Sql.updateDisOrderSql,
                    new BigDecimal(detail.getMomPlanQuantity()),
                    status,
                    new UserData().getUserData(),
                    new UserData().getNowTime().toString(),
                    item.getId());

            int insertResult = jdbcUtils.update(conn, MaterialPreparationPlanService106Sql.insertDispDetailSql,
                    UUID.randomUUID().toString(),
                    new BigDecimal(detail.getMomPlanQuantity()),
                    item.getId(),
                    "0",
                    "",
                    new UserData().getUserData(),
                    new UserData().getNowTime().toString(),
                    new UserData().getNowTime().toString(),
                    0);

            if (updateResult == 0) {
                throw new RuntimeException("派工单更新失败!");
            }
            if (insertResult == 0) {
                throw new RuntimeException("派工单明细新增失败!");
            }
        }
    }

    @Override
    public JSONObject getProcessList(String momBatchOrderId) {
        JSONObject JS = new JSONObject();
        Connection conn = null;
        try {
            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询工序列表数据开始");
            List<Process> list = jdbcUtils.getForList(conn, Process.class, MaterialPreparationPlanService106Sql.getProcessListSql, momBatchOrderId);
            JS.put("data", ObjectUtil.isEmpty(list) ? new ArrayList<>() : list);
            JS.put("info", "查询工序列表数据成功!");
            JS.put("status", 200);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询工序列表数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject getStandardProcessData(ProcessDto dto) {
        JSONObject JS = new JSONObject();

        Connection conn = null;
        try {
            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询标准工序数据开始");
            StringBuilder sql = new StringBuilder(MaterialPreparationPlanService106Sql.getStandardProcessSql);
            sql.append(" AND es.MOMPROCESSCODE not in ( " + StringUtils.conversionDataForIn(dto.getProcessCodes()) + ")");
            List<Process> list = jdbcUtils.getForList(conn, Process.class, PublicDataSql.pageDataSql(sql.toString(), dto.getPageSize(), dto.getCurrentPage()));
            BigDecimal totality = jdbcUtils.getValue(conn, PublicDataSql.countDataSql(sql.toString()));
            JS.put("data", ObjectUtil.isEmpty(list) ? new ArrayList<>() : list);
            JS.put("totality", totality == null ? 0 : totality);
            JS.put("info", "查询标准工序数据成功!");
            JS.put("status", 200);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询标准工序数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject deleteDispatchOrder(ProcessDto dto) {
        JSONObject JS = new JSONObject();

        Connection conn = null;
        try {
            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>批量删除派工单数据开始");
            PreparedStatement ps = null;
            ps = conn.prepareStatement(MaterialPreparationPlanService106Sql.deleteDisOrderSql);
            PreparedStatement ps1 = null;
            ps1 = conn.prepareStatement(MaterialPreparationPlanService106Sql.deleteDisOrderDetailSql);

            for (String id : dto.getIds().split(",")) {
                ps.setObject(1, id);
                ps1.setObject(1, id);
                ps.addBatch();
                ps1.addBatch();
            }
            ps.executeBatch();
            ps1.executeBatch();
            JS.put("info", "批量删除派工单数据成功!");
            JS.put("status", 200);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>批量删除派工单数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }
    @Override
    public JSONObject insertDispatchOrder(ProcessVo vo) {
        JSONObject JS = new JSONObject();

        Connection conn = null;
        try {
            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>新增派工单数据开始");
            if  (vo.getProcessList() == null || vo.getProcessList().size() == 0) {
                throw new RuntimeException("请选择新增工序!");
            }
            if(StringUtils.isEmpty(vo.getMomBatchOrderId())){
                throw new RuntimeException("分批id不能为空!");
            }
            insertDispatchOrder(conn, vo);
            JS.put("info", "新增派工单数据成功!");
            JS.put("status", 200);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>新增派工单数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }
    private void insertDispatchOrder(Connection conn, ProcessVo vo) throws Exception{
        PreparedStatement ps = null;
        ps = conn.prepareStatement(MaterialPreparationPlanService106Sql.insertDisOrderSql);
        BigDecimal no=jdbcUtils.getValue(conn, MaterialPreparationPlanService106Sql.getNoSql, vo.getMomBatchOrderId());
        Integer noInt=no==null?0:no.intValue();
        for (Process process: vo.getProcessList()) {
            if(StringUtils.isEmpty(process.getId())){
                noInt++;
                ps.setObject(1, UUID.randomUUID().toString());
                ps.setObject(2, new UserData().getUserData());
                ps.setObject(3, new UserData().getUserData());
                ps.setObject(4, process.getProcessContent());
                ps.setObject(5, process.getProcessName());
                ps.setObject(6, process.getProcessCode());
                ps.setObject(7, noInt);
                ps.setObject(8, (process.getProcessHour()==null||process.getProcessHour().compareTo(new BigDecimal("0"))<=0)?new BigDecimal("1"):process.getProcessHour());
                ps.setObject(9, vo.getMomBatchOrderId());
                ps.addBatch();
            }
        }
        ps.executeBatch();
    }
}
