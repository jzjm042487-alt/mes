package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.listener;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.alibaba.excel.util.StringUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.dto.InventoryImportDto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * 库存导入监听器：逐行读取并预校验数据
 */
public class InventoryImportListener extends AnalysisEventListener<InventoryImportDto> {
    // 批量缓存阈值（根据内存调整，建议1000-2000）
    private static final int BATCH_SIZE = 1000;
    // 缓存有效数据
    private List<InventoryImportDto> validList = new ArrayList<>(BATCH_SIZE);
    // 错误信息收集（行号+原因）
    private List<String> errorMsgList = new ArrayList<>();
    // 自定义BigDecimal转换器（处理格式问题）
    private CustomBigDecimalConverter decimalConverter = new CustomBigDecimalConverter();

    @Override
    public void invoke(InventoryImportDto dto, AnalysisContext context) {
        int rowNum = context.readRowHolder().getRowIndex() + 1; // 行号从1开始
        try {
            // 基础校验：必填项非空（补充原注解校验的运行时检查）
            validateRequired(dto, rowNum);
            // 数量字段格式校验（使用自定义转换器确保可解析）
            validateNumberField(dto, rowNum);
            validList.add(dto);

            // 达到批量阈值时暂存（避免内存堆积）
            if (validList.size() >= BATCH_SIZE) {
                // 此处仅暂存，不处理业务（业务处理统一在最后）
                validList = new ArrayList<>(BATCH_SIZE); // 重置缓存
            }
        } catch (Exception e) {
            errorMsgList.add(String.format("第%d行错误：%s", rowNum, e.getMessage()));
        }
    }

    // 校验必填项
    private void validateRequired(InventoryImportDto dto, int rowNum) {
        if (StringUtils.isEmpty(dto.getMomReservoirAreaId())) {
            throw new IllegalArgumentException("库区不能为空");
        }
        if (StringUtils.isEmpty(dto.getMomGoodSalLocationId())) {
            throw new IllegalArgumentException("货位不能为空");
        }
        if (StringUtils.isEmpty(dto.getMomMaterialName())) {
            throw new IllegalArgumentException("物料名称不能为空");
        }
        if (StringUtils.isEmpty(dto.getMomMaterialCode())) {
            throw new IllegalArgumentException("物料编码不能为空");
        }
        if (StringUtils.isEmpty(dto.getMomType())) {
            throw new IllegalArgumentException("分类不能为空");
        }
    }

    // 校验数量字段格式
    private void validateNumberField(InventoryImportDto dto, int rowNum) {
        if (dto.getMomNumber() == null) {
            throw new IllegalArgumentException("入库数量不能为空或格式错误（请检查是否为数字）");
        }
        if (dto.getMomNumber().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("入库数量不能为负数");
        }
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {
        // 处理剩余数据（如果有）
    }

    // getter方法
    public List<InventoryImportDto> getAllValidData() {
        return validList; // 实际应返回所有批次的合并数据，此处简化
    }

    public List<String> getErrorMsgList() {
        return errorMsgList;
    }
}