package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.weeklyPlanPreparation106.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.sql.PublicDataSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.sql.MaterialPreparationPlanService106Sql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.processDataExport.entity.ProcessData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.processDataExport.entity.dto.ProcessDataDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.weeklyPlanPreparation106.entity.WeeklyPlan;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.weeklyPlanPreparation106.entity.WeeklyPlanDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.weeklyPlanPreparation106.entity.dto.WeeklyPlanDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.weeklyPlanPreparation106.service.WeeklyPlanPreparationService106;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.weeklyPlanPreparation106.sql.WeeklyPlanPreparation106Sql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.weeklyPlanPreparation106.vo.WeeklyPlanVo;
import jdk.nashorn.internal.scripts.JS;
import lombok.extern.slf4j.Slf4j;
import org.apache.cxf.jaxrs.ext.multipart.Attachment;
import org.apache.cxf.jaxrs.ext.multipart.MultipartBody;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;

import javax.activation.DataHandler;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.temporal.WeekFields;
import java.util.*;

import static com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.service.impl.MaterialPreparationPlanServiceImpl106.handleException;

/**
 * @author LJ
 * @date 2025/2/6$
 * @see
 */
@Service
@Slf4j
public class WeeklyPlanPreparationServiceImpl106 implements WeeklyPlanPreparationService106 {
    @Override
    public JSONObject getWeeklyPlanData(WeeklyPlanDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {

                log.info(">>>>>>>>>>>>>>>>>>>>>>获取计划编制数据开始, 输入参数: {}", dto);
                List<WeeklyPlan> dates = JDBCUtils.getForList(conn, WeeklyPlan.class, WeeklyPlanPreparation106Sql.getWeeklyPlanData(dto, WeeklyPlanPreparation106Sql.getWeeklyPlanSql, 0));
                JS.put("data", dates);
                JS.put("info", "获取计划编制数据成功!");
            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>获取计划编制数据结束");
            }
            return JS;
        });
    }

    @Override
    public JSONObject getWeeklyPlanIndexData(WeeklyPlanDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                log.info(">>>>>>>>>>>>>>>>>>>>>>查询计划编制数据开始, 输入参数: {}", dto);
                List<WeeklyPlan> data = JDBCUtils.getForList(conn, WeeklyPlan.class, PublicDataSql.pageDataSql(WeeklyPlanPreparation106Sql.getWeeklyPlanData(dto, WeeklyPlanPreparation106Sql.queryWeeklyPlanSql, 1), dto.getPageSize(), dto.getCurrentPage()));
                BigDecimal total = JDBCUtils.getValue(conn, PublicDataSql.countDataSql(WeeklyPlanPreparation106Sql.getWeeklyPlanData(dto, WeeklyPlanPreparation106Sql.queryWeeklyPlanSql, 1)));
                if (data != null && data.size() > 0)
                    for (WeeklyPlan plan : data) {
                        WeeklyPlan QtyAndCompQty = JDBCUtils.getInstance(conn, WeeklyPlan.class, WeeklyPlanPreparation106Sql.queryCompQtyAndCompQty, plan.getMomPartOrderId());
                        plan.setMomPartQty(QtyAndCompQty.getMomPartQty());
                        plan.setMomPartCompleteQty(QtyAndCompQty.getMomPartCompleteQty());
                    }
                JS.put("info", "查询计划编制数据成功!");
                JS.put("data", data);
                JS.put("total", total == null ? new BigDecimal("0") : total);

            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>查询计划编制数据结束");
            }
            return JS;
        });
    }

    @Override
    public JSONObject getWeeklyPlanDetailData(WeeklyPlanDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {
                log.info(">>>>>>>>>>>>>>>>>>>>>>查询计划编制明细数据开始, 输入参数: {}", dto);
                List<WeeklyPlanDetail> dates = JDBCUtils.getForList(conn, WeeklyPlanDetail.class, WeeklyPlanPreparation106Sql.queryWeeklyPlanDetail(dto, WeeklyPlanPreparation106Sql.queryWeeklyPlanDetailSql), dto.getId());
                JS.put("data", dates);
                JS.put("info", "查询计划编制明细数据成功!");
            } catch (Exception e) {
                handleException(conn, JS, e, "系统异常,异常信息");
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>查询计划编制明细数据结束");

            }
            return JS;
        });
    }

    @Override
    public JSONObject saveWeeklyPlanData(WeeklyPlanVo weeklyPlanVo) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();

            try {
                log.info(">>>>>>>>>>>>>>>>>>>>>>保存计划编制数据开始, 输入参数: {}", weeklyPlanVo);
                PreparedStatement ps = null;
                ps = conn.prepareStatement(WeeklyPlanPreparation106Sql.insertBZSql);
                int i = 1;
                for (WeeklyPlan plan : weeklyPlanVo.getWeeklyPlans()) {
                    if (plan.getMomPlanEndTime() == null || plan.getMomPlanEndTime().isEmpty()) {
                        throw new IllegalArgumentException("计划编制数据中,第" + i + "条数据计划出产时间不能为空");
                    }
                    plan.setId(UUID.randomUUID().toString());
                    LocalDate date = LocalDate.parse(plan.getMomPlanEndTime());
                    int momWeek = date.get(WeekFields.of(Locale.getDefault()).weekOfMonth());
                    ps.setObject(1, plan.getId());
                    ps.setObject(2, plan.getMomPartOrderId());
                    ps.setObject(3, UserData.getInstance().getUserData());
                    ps.setObject(4, UserData.getInstance().getNowTime().toString());
                    ps.setObject(5, UserData.getInstance().getUserData());
                    ps.setObject(6, UserData.getInstance().getNowTime().toString());
                    ps.setObject(7, "0");
                    ps.setObject(8, plan.getMomJobNumber());
                    ps.setObject(9, "0");
                    ps.setObject(10, plan.getMomPartDrawNo());
                    ps.setObject(11, plan.getMomPartName());
                    ps.setObject(12, plan.getMomIssuedQtyNew());
                    ps.setObject(13, plan.getMomPlanEndTime());
                    ps.setObject(14, momWeek);
                    ps.setObject(15, UserData.getInstance().getNowTime().toString());
                    ps.setObject(16, plan.getMomWorkShopId());
                    ps.setObject(17, plan.getMomTeam());
                    ps.setObject(18, plan.getMomPlanContent());
                    ps.setObject(19, plan.getMomSerialNumber());
                    ps.setObject(20, plan.getMomSumWeight());
                    ps.setObject(21, plan.getMomRemark());
                    ps.setObject(22, plan.getMomCompleteQty());
                    ps.addBatch();
                    i++;
                }
                ps.executeBatch();
                ps.close();

                JS.put("info", "保存计划编制数据成功!");
            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>保存计划编制数据结束");
            }
            return JS;
        });
    }

    @Override
    public JSONObject deleteWeeklyPlan(String ids) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {

                log.info(">>>>>>>>>>>>>>>>>>>>>>删除周计划开始, 输入参数: {}", ids);
                if (ids == null || ids.isEmpty())
                    throw new IllegalArgumentException("删除周计划数据失败,请选择要删除的数据");
                String[] idsArr = ids.split(",");
                for (int i = 0; i < idsArr.length; i++) {
                    Integer updateResult = JDBCUtils.update(conn, WeeklyPlanPreparation106Sql.deleteBZSql, idsArr[i]);
                    if (updateResult <= 0) {
                        throw new RuntimeException("删除周计划数据失败!!");
                    }
                }
                JS.put("info", "删除周计划数据成功!");
            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>删除周计划结束");
            }
            return JS;
        });
    }

    @Override
    public JSONObject updateWeeklyPlan(WeeklyPlanVo weeklyPlanVo) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            try {

                log.info(">>>>>>>>>>>>>>>>>>>>>>修改周计划开始, 输入参数: {}", weeklyPlanVo);
                if (ObjectUtil.isEmpty(weeklyPlanVo))
                    throw new IllegalArgumentException("修改周计划数据失败,请选择要修改的数据");
                List<WeeklyPlan> weeklyPlans = weeklyPlanVo.getWeeklyPlans();
                for (int i = 0; i < weeklyPlans.size(); i++) {
                    Integer updateResult = JDBCUtils.update(conn, WeeklyPlanPreparation106Sql.updateBZSql,
                            weeklyPlans.get(i).getMomPlanContent(),
                            weeklyPlans.get(i).getMomSerialNumber(),
                            weeklyPlans.get(i).getId());
                    if (updateResult <= 0) {
                        throw new RuntimeException("删除周计划数据失败!!");
                    }
                }
                JS.put("info", "删除周计划数据成功!");
            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>删除周计划结束");
            }
            return JS;
        });
    }

    @Override
    public JSONObject importWeeklyPlan(MultipartBody file) {
        JSONObject JS = new JSONObject();
        try {
            log.info(">>>>>>>>>>>>>>>>>>>>>>导入数据开始");
            List<WeeklyPlan> weeklyPlans = getData(file);
            JS.put("data", weeklyPlans);
            JS.put("status", 200);
            JS.put("info", "导入数据成功!");
        } catch (Exception e) {
            log.error("导入数据异常:{}", e.getMessage());
            throw new RuntimeException(e.getLocalizedMessage());
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>导入数据结束");

        }
        return JS;
    }

    @NotNull
    private List<WeeklyPlan> getData(MultipartBody file) throws IOException {

        List<WeeklyPlan> weeklyPlans = new ArrayList<>();
        List<Attachment> attachments = file.getAllAttachments();
        for (Attachment attachment : attachments) {
            DataHandler dataHandler = attachment.getDataHandler();
            InputStream inputStream = dataHandler.getInputStream();
            //文件名称
            String fileName = dataHandler.getDataSource().getName();
            //文件类型
            String fileType = fileName.substring(fileName.lastIndexOf(".") + 1);
            // 处理上传的文件
            Workbook workbook;
            if ("xls".equals(fileType)) {
                workbook = new HSSFWorkbook(inputStream);
            } else if ("xlsx".equals(fileType)) {
                workbook = new XSSFWorkbook(inputStream);
            } else {
                throw new RuntimeException("请选择,文件后缀（xls/xlsx）文件!");
            }

            Map<Object, List<List<Object>>> listValuesMap = ExcelUtil.readDataFromExcels(workbook, 0);
            if (StringUtil.isEmpty(listValuesMap) || listValuesMap.size() > 1) {
                throw new RuntimeException("上传的文件sheet页不能大于1个");
            }
            List<List<Object>> list = listValuesMap.get(0);
            int i = 0;
            for (List<Object> columnValue : list) {
                if (i > 1) {
                    WeeklyPlan data = new WeeklyPlan();
                    data.setMomProjectName(ObjectUtil.isEmpty(columnValue.get(1)) ? null : columnValue.get(1).toString());
                    data.setMomJobNumber(ObjectUtil.isEmpty(columnValue.get(2)) ? null : columnValue.get(2).toString());
                    data.setMomPartDrawNo(ObjectUtil.isEmpty(columnValue.get(3)) ? null : columnValue.get(3).toString());
                    data.setMomPartName(ObjectUtil.isEmpty(columnValue.get(4)) ? null : columnValue.get(4).toString());
                    data.setMomPlanQty(ObjectUtil.isEmpty(columnValue.get(5)) ? null : new BigDecimal((String) columnValue.get(5)));
                    data.setMomSumWeight(ObjectUtil.isEmpty(columnValue.get(6)) ? null : columnValue.get(6).toString());
                    data.setMomPlanContent(ObjectUtil.isEmpty(columnValue.get(7)) ? null : columnValue.get(7).toString());
                    data.setMomSerialNumber(ObjectUtil.isEmpty(columnValue.get(8)) ? null : columnValue.get(8).toString());
                    data.setMomPlanEndTime(ObjectUtil.isEmpty(columnValue.get(9)) ? null : columnValue.get(9).toString());
                    data.setMomWorkShopId("3192aa47-9441-44ad-b494-87a3d17d3c9a");
                    weeklyPlans.add(data);
                }
                i++;
            }
        }

        return weeklyPlans;
    }
}
