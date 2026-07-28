package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.problemLedger.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.write.style.column.LongestMatchColumnWidthStyleStrategy;
import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.sql.PublicDataSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.bidConfigure.service.impl.BidConfigureServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.entity.WorkShop;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.problemLedger.entity.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.problemLedger.entity.dto.ProblemLedgerDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.problemLedger.service.ProblemLedgerService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.problemLedger.sql.ProblemLedgerSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.PuMethod;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.UserData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * 问题台账
 */
@Service
@Slf4j
public class ProblemLedgerServiceImpl implements ProblemLedgerService {

    @Override
    public JSONObject queryData(ProblemLedgerDto dto) {
        final ProblemLedgerDto queryDto = dto == null ? new ProblemLedgerDto() : dto;
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询问题台账开始, 输入参数: {}", queryDto);
            String sql = ProblemLedgerSql.getQueryDataSql(queryDto);
            List<ProblemLedger> list = JDBCUtils.getForList(conn, ProblemLedger.class,
                    PublicDataSql.pageDataSql(sql, queryDto.getPageSize(), queryDto.getCurrentPage()));
            BigDecimal total = JDBCUtils.getValue(conn, PublicDataSql.countDataSql(sql));
            JS.put("total", total == null ? BigDecimal.ZERO : total);
            JS.put("data", ObjectUtil.isEmpty(list) ? new ArrayList<>() : list);
            JS.put("info", "查询问题台账成功!");
            return JS;
        });
    }

    @Override
    public JSONObject queryStatistics(ProblemLedgerDto dto) {
        final ProblemLedgerDto queryDto = dto == null ? new ProblemLedgerDto() : dto;
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询问题台账统计开始, 输入参数: {}", queryDto);
            ProblemLedgerStatistics statistics = JDBCUtils.getInstance(conn, ProblemLedgerStatistics.class,
                    ProblemLedgerSql.getStatisticsSql(queryDto));
            if (statistics == null) {
                statistics = new ProblemLedgerStatistics();
                statistics.setTotalCount(BigDecimal.ZERO);
                statistics.setPendingCount(BigDecimal.ZERO);
                statistics.setClosedCount(BigDecimal.ZERO);
            }
            JS.put("data", statistics);
            JS.put("info", "查询问题台账统计成功!");
            return JS;
        });
    }

    @Override
    public JSONObject queryDataById(ProblemLedgerDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>根据ID查询问题台账开始, 输入参数: {}", dto);
            if (dto == null || StringUtils.isEmpty(dto.getId())) {
                throw new IllegalArgumentException("id不能为空!");
            }
            ProblemLedger record = JDBCUtils.getInstance(conn, ProblemLedger.class,
                    ProblemLedgerSql.queryDataByIdSql, dto.getId());
            if (record == null) {
                throw new RuntimeException("未查询到问题数据!");
            }
            List<ProblemLedgerDetail> details = JDBCUtils.getForList(conn, ProblemLedgerDetail.class,
                    ProblemLedgerSql.queryAttachmentSql, dto.getId());
            if (ObjectUtil.isNotEmpty(details)) {
                record.setAttachmentIds(details.stream()
                        .map(ProblemLedgerDetail::getMomAttachmentId)
                        .filter(StringUtils::isNotEmpty)
                        .collect(Collectors.toList()));
            }
            JS.put("data", record);
            JS.put("info", "查询问题详情成功!");
            return JS;
        });
    }

    @Override
    public JSONObject saveData(ProblemLedger record) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>新增问题提报开始, 输入参数: {}", record);
            validateSaveRecord(record);
            insertRecord(conn, record);
            JS.put("data", record);
            JS.put("info", "新增问题提报成功!");
            return JS;
        });
    }

    @Override
    public JSONObject closeProblem(ProblemLedger record) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>关闭问题开始, 输入参数: {}", record);
            if (record == null || StringUtils.isEmpty(record.getId())) {
                throw new IllegalArgumentException("id不能为空!");
            }
            ProblemLedger exist = JDBCUtils.getInstance(conn, ProblemLedger.class,
                    ProblemLedgerSql.queryDataByIdSql, record.getId());
            if (exist == null) {
                throw new RuntimeException("未查询到问题数据!");
            }
            if (ProblemLedgerSql.STATUS_PROCESSED.equals(exist.getMomStatus())) {
                throw new RuntimeException("该问题已处理，请勿重复操作!");
            }
            String nowTime = UserData.getInstance().getNowTime().toString();
            String userName = UserData.getInstance().getUserData();
            String userId = UserData.getInstance().getUserIDData();
            ProblemLedgerTeam closeTeam = resolveUserTeam(conn, userId);

            Integer res = JDBCUtils.update(conn, ProblemLedgerSql.closeProblemSql,
                    ProblemLedgerSql.STATUS_PROCESSED,
                    nowTime,
                    userId,
                    userName,
                    closeTeam == null ? null : closeTeam.getId(),
                    closeTeam == null ? null : closeTeam.getMomTeamName(),
                    record.getMomCloseReason(),
                    userName,
                    userId,
                    nowTime,
                    nowTime,
                    record.getId());
            if (res == 0) {
                throw new RuntimeException("关闭问题失败!");
            }
            JS.put("info", "问题处理成功!");
            return JS;
        });
    }

    @Override
    public JSONObject deleteData(ProblemLedgerDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>删除问题台账开始, 输入参数: {}", dto);
            if (dto == null || StringUtils.isEmpty(dto.getIds())) {
                throw new IllegalArgumentException("请选择要删除的数据!");
            }
            Integer res = JDBCUtils.update(conn, ProblemLedgerSql.deleteDataSql(dto.getIds()));
            if (res == 0) {
                throw new RuntimeException("删除问题台账失败!");
            }
            JS.put("info", "删除问题台账成功!");
            return JS;
        });
    }

    @Override
    public void exportExcel(ProblemLedgerDto dto, HttpServletResponse response) {
        final ProblemLedgerDto queryDto = dto == null ? new ProblemLedgerDto() : dto;
        queryDto.setPageSize(null);
        queryDto.setCurrentPage(null);
        JSONObject result = PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>导出问题台账Excel开始, 输入参数: {}", queryDto);
            String sql = ProblemLedgerSql.getQueryDataSql(queryDto);
            List<ProblemLedger> list = JDBCUtils.getForList(conn, ProblemLedger.class, sql);
            List<ProblemLedgerExport> exportList = new ArrayList<>();
            if (ObjectUtil.isNotEmpty(list)) {
                for (ProblemLedger item : list) {
                    ProblemLedgerExport export = new ProblemLedgerExport();
                    BeanUtils.copyProperties(item, export);
                    exportList.add(export);
                }
            }
            JS.put("data", exportList);
            JS.put("info", "查询导出数据成功!");
            return JS;
        });
        if (!Integer.valueOf(200).equals(result.getInteger("status"))) {
            writeErrorResponse(response, result.getString("info"));
            return;
        }
        try {
            List<ProblemLedgerExport> exportList = result.getJSONArray("data")
                    .toJavaList(ProblemLedgerExport.class);
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setCharacterEncoding("utf-8");
            String fileName = URLEncoder.encode("问题台账报表_" + System.currentTimeMillis(), "UTF-8")
                    .replaceAll("\\+", "%20");
            response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");
            EasyExcel.write(response.getOutputStream(), ProblemLedgerExport.class)
                    .registerWriteHandler(new LongestMatchColumnWidthStyleStrategy())
                    .sheet("问题台账")
                    .doWrite(exportList);
        } catch (Exception e) {
            log.error("导出问题台账Excel失败", e);
            writeErrorResponse(response, "导出Excel失败: " + e.getMessage());
        }
    }

    @Override
    public JSONObject queryTeamData() {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            String userId = UserData.getInstance().getUserIDData();
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询当前登录人班组信息开始, userId: {}", userId);
            List<ProblemLedgerTeam> userTeams = JDBCUtils.getForList(conn, ProblemLedgerTeam.class,
                    ProblemLedgerSql.queryUserTeamSql, userId);
            List<ProblemLedgerTeam> allTeams = JDBCUtils.getForList(conn, ProblemLedgerTeam.class,
                    ProblemLedgerSql.queryAllTeamSql);
            JS.put("userTeams", ObjectUtil.isEmpty(userTeams) ? new ArrayList<>() : userTeams);
            JS.put("allTeams", ObjectUtil.isEmpty(allTeams) ? new ArrayList<>() : allTeams);
            JS.put("info", "查询班组信息成功!");
            return JS;
        });
    }

    private void validateSaveRecord(ProblemLedger record) {
        if (record == null) {
            throw new IllegalArgumentException("保存数据不能为空!");
        }
        if (StringUtils.isEmpty(record.getMomCategory())) {
            throw new IllegalArgumentException("问题分类不能为空!");
        }
        if (StringUtils.isEmpty(record.getMomQuestionTime())) {
            throw new IllegalArgumentException("提问时间不能为空!");
        }
        if (StringUtils.isEmpty(record.getMomTeamId()) || StringUtils.isEmpty(record.getMomTeamName())) {
            throw new IllegalArgumentException("提问班组不能为空!");
        }
        if (StringUtils.isEmpty(record.getMomDescription())) {
            throw new IllegalArgumentException("问题描述不能为空!");
        }
        if (record.getMomDescription().length() > 500) {
            throw new IllegalArgumentException("问题描述不能超过500字!");
        }
    }

    private void insertRecord(Connection conn, ProblemLedger record) {
        String nowTime = UserData.getInstance().getNowTime().toString();
        String userName = UserData.getInstance().getUserData();
        String userId = UserData.getInstance().getUserIDData();
        if (StringUtils.isEmpty(record.getId())) {
            record.setId(UUID.randomUUID().toString());
        }
        if (StringUtils.isEmpty(record.getWorkShopLd())) {
            record.setWorkShopLd(resolveWorkShopLd(conn));
        }
        record.setMomStatus(ProblemLedgerSql.STATUS_PENDING);
        Integer res = JDBCUtils.update(conn, ProblemLedgerSql.insertMainSql,
                record.getId(),
                record.getMomCategory(),
                userName,
                userId,
                nowTime,
                userName,
                userId,
                nowTime,
                record.getMomDescription(),
                formatDateTime(record.getMomQuestionTime()),
                record.getMomStatus(),
                record.getMomTeamId(),
                record.getMomTeamName(),
                nowTime,
                record.getWorkShopLd());
        if (res == 0) {
            throw new RuntimeException("新增问题提报失败!");
        }
        insertAttachments(conn, record.getId(), record.getAttachmentIds());
    }

    private void insertAttachments(Connection conn, String parentId, List<String> attachmentIds) {
        if (ObjectUtil.isEmpty(attachmentIds)) {
            return;
        }
        for (String attachmentId : attachmentIds) {
            if (StringUtils.isEmpty(attachmentId)) {
                continue;
            }
            Integer detailRes = JDBCUtils.update(conn, ProblemLedgerSql.insertDetailSql,
                    UUID.randomUUID().toString(),
                    attachmentId,
                    parentId);
            if (detailRes == 0) {
                throw new RuntimeException("保存附件失败!");
            }
        }
    }

    private ProblemLedgerTeam resolveUserTeam(Connection conn, String userId) {
        List<ProblemLedgerTeam> teams = JDBCUtils.getForList(conn, ProblemLedgerTeam.class,
                ProblemLedgerSql.queryUserTeamSql, userId);
        if (ObjectUtil.isEmpty(teams)) {
            return null;
        }
        return teams.get(0);
    }

    private String resolveWorkShopLd(Connection conn) {
        try {
            WorkShop workShop = BidConfigureServiceImpl.getWokShopIdBySysId(conn, UserData.getInstance().getSysIDData());
            return workShop.getMOMWORKSHOPLD();
        } catch (Exception e) {
            throw new RuntimeException(e.getLocalizedMessage());
        }
    }

    private String formatDateTime(String dateStr) {
        if (StringUtils.isEmpty(dateStr)) {
            return UserData.getInstance().getNowTime().toString();
        }
        String value = dateStr.trim();
        if (value.contains(":")) {
            if (!value.contains(".")) {
                value = value + ".00";
            }
            return value.replace("/", "-");
        }
        value = value.replace(".", "-").replace("/", "-");
        if (value.length() == 10) {
            return value + " 00:00:00.00";
        }
        return value + " 00:00:00.00";
    }

    private void writeErrorResponse(HttpServletResponse response, String message) {
        try {
            response.setContentType("application/json;charset=UTF-8");
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            JSONObject errorJson = new JSONObject();
            errorJson.put("info", message);
            errorJson.put("status", 500);
            response.getWriter().write(errorJson.toJSONString());
        } catch (Exception ex) {
            log.error("返回错误响应失败", ex);
        }
    }
}
