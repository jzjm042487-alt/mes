package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.machiningReport106.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.machiningReport106.service.MachiningReportService106;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.machiningReport106.sql.MachiningReportSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationReportService106.entity.CompData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationReportService106.entity.dto.CompDataDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationReportService106.entity.dto.MaterialPreparationReportDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationReportService106.service.impl.MaterialPreparationReportServiceImpl106;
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
public class MachiningReportServiceImpl106 implements MachiningReportService106 {
    /**
     * 机加执行首页数据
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
                    throw new IllegalArgumentException("机加执行首页参数不能为空！");
                }

                log.info(">>>>>>>>>>>>>>>>>>>>>>查询机加执行首页数据开始,参数{}", dto);
                List<MaterialPreparationReportDto> list = JDBCUtils.getForList(conn, MaterialPreparationReportDto.class,
                        MaterialPreparationReportSql.query(MaterialPreparationReportSql.getMainDataSql, dto, Number.ZERO.getNumber()), Number.FIRST.getNumber());
                if (list != null && list.size() > 0){
                    list.forEach(object -> {
                        object.setStatus(dto.getStatus());
                        MaterialPreparationReportDto dto1=JDBCUtils.getInstance(conn, MaterialPreparationReportDto.class, MaterialPreparationReportSql.query(MaterialPreparationReportSql.getCompDataSql, object,Number.TWO.getNumber()), Number.FIRST.getNumber());
                        if(ObjectUtil.isNotEmpty(dto1)) {
                            object.setMomShortName(dto1.getMomShortName());
                            object.setMomPlanDate(dto1.getMomPlanDate());
                        }
                    });
                    list.sort(Comparator.comparing(MaterialPreparationReportDto::getMomPlanDate, Comparator.nullsLast(Comparator.naturalOrder())));
                }
                JS.put("data", ObjectUtil.isEmpty(list) ? new ArrayList<>() : list);
                JS.put("info", "查询数据成功!");
            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>查询机加执行首页数据结束");

            }
            return JS;
        });
    }

    /**
     * 零件列表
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
                        MaterialPreparationReportSql.query(MaterialPreparationReportSql.getCompDataSql, dto, Number.FIRST.getNumber()),
                        Number.FIRST.getNumber());
                JS.put("data", ObjectUtil.isEmpty(list) ? new ArrayList<>() : list);
                JS.put("info", "查询数据成功!");
            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>查询零件列表数据结束");
            }

            return JS;
        });
    }

    /**
     * 工序列表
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
     * 机加报工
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
                    throw new IllegalArgumentException("机加报工参数不能为空！");
                }
                log.info(">>>>>>>>>>>>>>>>>>>>>>机加报工开始,参数{}", dto);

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
                JS.put("info", "机加报工成功!");
                return JS;
            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>机加报工结束");
            }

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
            String status = MaterialPreparationReportServiceImpl106.getStatus(data, dispatchOrder);
            //更新旧派工单报工
            MaterialPreparationReportServiceImpl106.updateOldDispatchOrder(conn, data.getReportQuantity(), dispatchOrder, data.getId(),data.getMomPartOrderIds());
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
            MaterialPreparationReportServiceImpl106.insertZZP(data.getReportQuantity(), conn, data, Number.FIRST.getNumber());
        BigDecimal status = JDBCUtils.getValue(conn, MaterialPreparationReportSql.getStatusSql,
                data.getMomJobNumber(),
                data.getMomComponentDrawNo(),
                Number.TWO.getNumber()
        );
        if(status==null || status.compareTo(BigDecimal.ZERO)==0)
            //扣减库存
            MaterialPreparationReportServiceImpl106.deleteZZP(conn, data, data.getReportQuantity(), Number.ZERO.getNumber());
        else
            MaterialPreparationReportServiceImpl106.deleteZZP(conn, data, data.getReportQuantity(), Number.TWO.getNumber());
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
            //更新旧派工单报工
            MaterialPreparationReportServiceImpl106.updateOldDispatchOrder(conn, data.getReportQuantity(), dispatchOrder, data.getId(),data.getMomPartOrderIds());
            //更新派工单
            int result = JDBCUtils.update(conn, MaterialPreparationReportSql.updateDispatchOrderSql, data.getReportQuantity(), status, process.getId());
            if (result == 0) {
                throw new RuntimeException("更新派工单的下发数量和下发状态时发生了SQL异常!!!");
            }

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
                MaterialPreparationReportServiceImpl106.insertZZP(data.getReportQuantity(), conn, data, Number.FIRST.getNumber());
            //扣减库存
            MaterialPreparationReportServiceImpl106.deleteZZP(conn, data, data.getReportQuantity(), Number.ZERO.getNumber());
            //更新备料计划表
            Integer result1 = JDBCUtils.update(conn, MaterialPreparationReportSql.updateJHSql, data.getReportQuantity(), data.getId());
            if (result1 == 0)
                throw new RuntimeException("更新备料计划表失败!");
        }
    }

}
