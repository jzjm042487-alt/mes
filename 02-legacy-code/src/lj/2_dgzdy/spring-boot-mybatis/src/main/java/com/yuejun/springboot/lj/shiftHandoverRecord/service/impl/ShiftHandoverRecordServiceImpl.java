package com.yuejun.springboot.lj.shiftHandoverRecord.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.fgmjk.util.JDBCUtils;
import com.yuejun.springboot.fgmjk.util.LoginPersonInfo;
import com.yuejun.springboot.fgmjk.util.PuMethod;
import com.yuejun.springboot.fgmjk.util.StringUtils;
import com.yuejun.springboot.lj.bidConfigure.service.impl.BidConfigureServiceImpl;
import com.yuejun.springboot.lj.entity.WorkShop;
import com.yuejun.springboot.lj.shiftHandoverRecord.entity.ShiftHandoverRecord;
import com.yuejun.springboot.lj.shiftHandoverRecord.entity.ShiftHandoverRecordImport;
import com.yuejun.springboot.lj.shiftHandoverRecord.entity.dto.ShiftHandoverRecordDto;
import com.yuejun.springboot.lj.shiftHandoverRecord.service.ShiftHandoverRecordService;
import com.yuejun.springboot.lj.shiftHandoverRecord.sql.ShiftHandoverRecordSql;
import com.yuejun.springboot.mapper.PublicDataSql;
import com.yuejun.springboot.mapper.UserData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * 交接班记录
 *
 * @author LJ
 * @date 2026/5/26
 */
@Service
@Slf4j
public class ShiftHandoverRecordServiceImpl implements ShiftHandoverRecordService {

    @Override
    public JSONObject queryData(ShiftHandoverRecordDto dto) {
        final ShiftHandoverRecordDto queryDto = dto == null ? new ShiftHandoverRecordDto() : dto;
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询交接班记录开始, 输入参数: {}", queryDto);
            String sql = ShiftHandoverRecordSql.getQueryDataSql(queryDto);
            List<ShiftHandoverRecord> list = JDBCUtils.getForList(conn, ShiftHandoverRecord.class,
                    PublicDataSql.pageDataSql(sql, queryDto.getPageSize(), queryDto.getCurrentPage()));
            BigDecimal total = JDBCUtils.getValue(conn, PublicDataSql.countDataSql(sql));
            JS.put("total", total == null ? BigDecimal.ZERO : total);
            JS.put("data", ObjectUtil.isEmpty(list) ? new ArrayList<>() : list);
            JS.put("info", "查询交接班记录成功!");
            return JS;
        });
    }

    @Override
    public JSONObject queryDataById(ShiftHandoverRecordDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>根据ID查询交接班记录开始, 输入参数: {}", dto);
            if (dto == null || StringUtils.isEmpty(dto.getId())) {
                throw new IllegalArgumentException("id不能为空!");
            }
            ShiftHandoverRecord record = JDBCUtils.getInstance(conn, ShiftHandoverRecord.class,
                    ShiftHandoverRecordSql.queryDataByIdSql, dto.getId());
            JS.put("data", record);
            JS.put("info", "查询交接班记录成功!");
            return JS;
        });
    }

    @Override
    public JSONObject saveData(ShiftHandoverRecord record) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>新增交接班记录开始, 输入参数: {}", record);
            if (record == null) {
                throw new IllegalArgumentException("保存数据不能为空!");
            }
            insertRecord(conn, record);
            JS.put("data", record);
            JS.put("info", "新增交接班记录成功!");
            return JS;
        });
    }

    @Override
    public JSONObject importSaveData(MultipartFile file, String momJobGroup, String momShift,
                                     String momSubmitDate, String workShopLd) throws IOException {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("请上传导入文件!");
        }
        if (StringUtils.isEmpty(momJobGroup)) {
            throw new IllegalArgumentException("班组不能为空!");
        }
        if (StringUtils.isEmpty(momShift)) {
            throw new IllegalArgumentException("班次不能为空!");
        }
        if (StringUtils.isEmpty(momSubmitDate)) {
            throw new IllegalArgumentException("提交日期不能为空!");
        }
        String fileName = file.getOriginalFilename();
        if (StringUtils.isEmpty(fileName)
                || (!fileName.toLowerCase().endsWith(".xls") && !fileName.toLowerCase().endsWith(".xlsx"))) {
            throw new IllegalArgumentException("请上传xls或xlsx格式文件!");
        }

        List<ShiftHandoverRecordImport> importRows;
        try (InputStream inputStream = file.getInputStream()) {
            importRows = EasyExcel.read(inputStream)
                    .head(ShiftHandoverRecordImport.class)
                    .sheet()
                    .headRowNumber(1)
                    .doReadSync();
        }
        if (ObjectUtil.isEmpty(importRows)) {
            throw new IllegalArgumentException("导入文件无有效数据!");
        }

        final String submitDate = formatDateTime(momSubmitDate);
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>导入新增交接班记录开始, 班组:{}, 班次:{}, 提交日期:{}, 行数:{}",
                    momJobGroup, momShift, submitDate, importRows.size());

            String resolvedWorkShopLd = LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId();
            int successCount = 0;
            List<String> failRows = new ArrayList<>();
            for (int i = 0; i < importRows.size(); i++) {
                ShiftHandoverRecordImport row = importRows.get(i);
                if (isEmptyImportRow(row)) {
                    continue;
                }
                try {
                    ShiftHandoverRecord record = buildRecordFromImport(row, momJobGroup, momShift, submitDate, resolvedWorkShopLd);
                    insertRecord(conn, record);
                    successCount++;
                } catch (Exception e) {
                    failRows.add("第" + (i + 2) + "行:" + e.getMessage());
                }
            }
            if (successCount == 0) {
                throw new RuntimeException("导入失败，未成功保存任何数据!"
                        + (failRows.isEmpty() ? "" : failRows.get(0)));
            }
            JS.put("successCount", successCount);
            JS.put("failRows", failRows);
            JS.put("info", "导入成功，共保存" + successCount + "条记录"
                    + (failRows.isEmpty() ? "" : "，失败" + failRows.size() + "条"));
            return JS;
        });
    }

    @Override
    public JSONObject updateData(ShiftHandoverRecord record) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>修改交接班记录开始, 输入参数: {}", record);
            if (record == null || StringUtils.isEmpty(record.getId())) {
                throw new IllegalArgumentException("修改数据或id不能为空!");
            }
            String nowTime = new UserData().getNowTime().toString();
            String userName = UserData.getInstance().getUserData();
            String userId = UserData.getInstance().getUserIDData();
            Integer res = JDBCUtils.update(conn, ShiftHandoverRecordSql.updateSql,
                    record.getMomActualSituation(),
                    userName,
                    userId,
                    nowTime,
                    formatDateTime(record.getMomHandoverDate()),
                    record.getMomIssue(),
                    record.getMomIssueContent(),
                    record.getMomIssueResponse(),
                    record.getMomJobGroup(),
                    record.getMomJobNumber(),
                    record.getMomShift(),
                    formatDateTime(record.getMomSubmitDate()),
                    record.getMomUploader(),
                    formatDateTime(record.getMomUploadTime()),
                    nowTime,
                    record.getId());
            if (res == 0) {
                throw new RuntimeException("修改交接班记录失败!");
            }
            JS.put("info", "修改交接班记录成功!");
            return JS;
        });
    }

    @Override
    public JSONObject deleteData(ShiftHandoverRecordDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>删除交接班记录开始, 输入参数: {}", dto);
            if (dto == null || StringUtils.isEmpty(dto.getIds())) {
                throw new IllegalArgumentException("请选择要删除的数据!");
            }
            Integer res = JDBCUtils.update(conn, ShiftHandoverRecordSql.deleteDataSql(dto.getIds()));
            if (res == 0) {
                throw new RuntimeException("删除交接班记录失败!");
            }
            JS.put("info", "删除交接班记录成功!");
            return JS;
        });
    }

    private void insertRecord(Connection conn, ShiftHandoverRecord record) {
        String nowTime = new UserData().getNowTime().toString();
        String userName = UserData.getInstance().getUserData();
        String userId = UserData.getInstance().getUserIDData();
        if (StringUtils.isEmpty(record.getId())) {
            record.setId(UUID.randomUUID().toString());
        }
        if (StringUtils.isEmpty(record.getWorkShopLd())) {
            record.setWorkShopLd(resolveWorkShopLd(conn, null));
        }
        if (StringUtils.isEmpty(record.getMomLsAbandon())) {
            record.setMomLsAbandon("0");
        }
        Integer res = JDBCUtils.update(conn, ShiftHandoverRecordSql.insertSql,
                record.getId(),
                record.getMomActualSituation(),
                userName,
                userId,
                nowTime,
                userName,
                userId,
                nowTime,
                "0",
                formatDateTime(record.getMomHandoverDate()),
                record.getMomIssue(),
                record.getMomIssueContent(),
                record.getMomIssueResponse(),
                record.getMomJobGroup(),
                record.getMomJobNumber(),
                record.getMomLsAbandon(),
                record.getMomShift(),
                formatDateTime(record.getMomSubmitDate()),
                StringUtils.isNotEmpty(record.getMomUploader()) ? record.getMomUploader() : userName,
                formatDateTime(record.getMomUploadTime()),
                nowTime,
                record.getWorkShopLd());
        if (res == 0) {
            throw new RuntimeException("新增交接班记录失败!");
        }
    }

    private ShiftHandoverRecord buildRecordFromImport(ShiftHandoverRecordImport row, String momJobGroup,
                                                      String momShift, String momSubmitDate, String workShopLd) {
        ShiftHandoverRecord record = new ShiftHandoverRecord();
        record.setMomIssue(trimToNull(row.getMomIssue()));
        record.setMomJobNumber(trimToNull(row.getMomJobNumber()));
        record.setMomIssueContent(trimToNull(row.getMomIssueContent()));
        record.setMomHandoverDate(formatDateTime(row.getMomHandoverDate()));
        record.setMomIssueResponse(trimToNull(row.getMomIssueResponse()));
        record.setMomActualSituation(trimToNull(row.getMomActualSituation()));
        record.setMomJobGroup(momJobGroup);
        record.setMomShift(momShift);
        record.setMomSubmitDate(momSubmitDate);
        record.setWorkShopLd(workShopLd);
        record.setMomLsAbandon("0");
        return record;
    }

    private String resolveWorkShopLd(Connection conn, String workShopLd) {
        if (StringUtils.isNotEmpty(workShopLd)) {
            return workShopLd;
        }
        try {
            WorkShop workShop = BidConfigureServiceImpl.getWokShopIdBySysId(conn, new UserData().getSysIDData());
            return workShop.getMOMWORKSHOPLD();
        } catch (Exception e) {
            throw new RuntimeException(e.getLocalizedMessage());
        }
    }

    private boolean isEmptyImportRow(ShiftHandoverRecordImport row) {
        if (row == null) {
            return true;
        }
        return StringUtils.isEmpty(row.getMomIssue())
                && StringUtils.isEmpty(row.getMomJobNumber())
                && StringUtils.isEmpty(row.getMomIssueContent())
                && StringUtils.isEmpty(row.getMomHandoverDate())
                && StringUtils.isEmpty(row.getMomIssueResponse())
                && StringUtils.isEmpty(row.getMomActualSituation());
    }

    private String trimToNull(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }

    /**
     * 将 Excel 日期(如 2025.12.18) 或已有时间串转为 Oracle TIMESTAMP 格式
     */
    private String formatDateTime(String dateStr) {
        if (StringUtils.isEmpty(dateStr)) {
            return new UserData().getNowTime().toString();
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
}
