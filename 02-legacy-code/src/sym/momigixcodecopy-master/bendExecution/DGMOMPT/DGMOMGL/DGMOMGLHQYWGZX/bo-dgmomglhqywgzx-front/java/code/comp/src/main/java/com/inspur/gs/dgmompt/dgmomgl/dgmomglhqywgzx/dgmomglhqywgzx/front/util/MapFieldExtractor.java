package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * @Title: MapFieldExtractor.java
 * @Description:Map字段提取工具
 * @author: sym
 * @date: 2025/11/13 10:27
 */
public class MapFieldExtractor {

    /**
     * 从Map中提取机加报工数据，转换为MachiningReportDTO
     * @param dataMap 原始数据Map（键为字段名，值为对应类型数据）
     * @return 封装后的DTO对象
     * @throws IllegalArgumentException 必填字段缺失或类型错误时抛出
     */
/*    public static MachiningReportDTO extractMachiningReport(Map<String, Object> dataMap) {
        // 校验Map非空
        if (Objects.isNull(dataMap) || dataMap.isEmpty()) {
            throw new IllegalArgumentException("原始数据Map不能为空");
        }

        // 1. 提取必填字段（String类型）
        String machiningTaskId = getRequiredStringField(dataMap, "MachiningTaskld"); // 注意：你提供的字段名是MachiningTaskld（ld结尾）
        String taskSource = getRequiredStringField(dataMap, "Tasksource");
        String reportWorkUser = getRequiredStringField(dataMap, "ReportWorkUser");
        String equipmentId = getRequiredStringField(dataMap, "Equipmentld"); // 注意：Equipmentld（ld结尾）
        String momJobNumber = getRequiredStringField(dataMap, "MomJobNumber");
        String momPartDrawingNumber = getRequiredStringField(dataMap, "MomPartDrawingNumber");
        String compDrawing = getRequiredStringField(dataMap, "CompDrawing");
        String processCode = getRequiredStringField(dataMap, "ProcessCode");
        String processName = getRequiredStringField(dataMap, "ProcessName");

        // 2. 提取必填字段（datetime类型 -> Date）
        Date reportWorkTime = getRequiredDateField(dataMap, "ReportWorkTime");

        // 3. 提取必填字段（float类型 -> Float）
        Float reportWorkNum = getRequiredFloatField(dataMap, "ReportWorkNum");

        // 4. 提取可选字段（String类型，允许为null）
        String trumpet = getOptionalStringField(dataMap, "Trumpet");

        // 5. 构建并返回DTO
        return new MachiningReportDTO(
                machiningTaskId,
                taskSource,
                reportWorkUser,
                equipmentId,
                reportWorkTime,
                reportWorkNum,
                momJobNumber,
                momPartDrawingNumber,
                compDrawing,
                processCode,
                processName,
                trumpet
        );
    }*/

    /**
     * 获取必填String字段
     * @param map 数据Map
     * @param fieldName 字段名
     * @return 字段值（非空）
     * @throws IllegalArgumentException 字段缺失或非String类型
     */
    public static String getRequiredStringField(Map<String, Object> map, String fieldName) {
        Object value = map.get(fieldName);
        if (Objects.isNull(value)) {
            throw new IllegalArgumentException("必填字段[" + fieldName + "]缺失");
        }
        if (!(value instanceof String)) {
            throw new IllegalArgumentException("字段[" + fieldName + "]类型错误，预期String类型，实际为" + value.getClass().getName());
        }
        String strValue = (String) value;
        if (strValue.trim().isEmpty()) {
            throw new IllegalArgumentException("必填字段[" + fieldName + "]不能为空字符串");
        }
        return strValue;
    }

    /**
     * 获取必填Date字段（支持java.util.Date、java.sql.Timestamp等日期类型）
     * @param map 数据Map
     * @param fieldName 字段名
     * @return 字段值（Date类型）
     * @throws IllegalArgumentException 字段缺失或非日期类型
     */
    public static Date getRequiredDateField(Map<String, Object> map, String fieldName) {
        Object value = map.get(fieldName);
        if (Objects.isNull(value)) {
            throw new IllegalArgumentException("必填字段[" + fieldName + "]缺失");
        }
        if (!(value instanceof Date)) {
            throw new IllegalArgumentException("字段[" + fieldName + "]类型错误，预期Date/Timestamp类型，实际为" + value.getClass().getName());
        }
        return (Date) value;
    }

    /**
     * 获取必填Float字段（支持Float、Double、Integer等数值类型）
     * @param map 数据Map
     * @param fieldName 字段名
     * @return 字段值（Float类型）
     * @throws IllegalArgumentException 字段缺失或非数值类型
     */
    public static BigDecimal getRequiredFloatField(Map<String, Object> map, String fieldName) {
        Object value = map.get(fieldName);
        if (Objects.isNull(value)) {
            throw new IllegalArgumentException("必填字段[" + fieldName + "]缺失");
        }
        try {
            return new BigDecimal(value.toString());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("字段[" + fieldName + "]类型错误，无法转换为Float类型", e);
        }
    }

    /**
     * 获取可选String字段（允许为null或空字符串）
     * @param map 数据Map
     * @param fieldName 字段名
     * @return 字段值（可为null）
     */
    public static String getOptionalStringField(Map<String, Object> map, String fieldName) {
        Object value = map.get(fieldName);
        if (Objects.isNull(value)) {
            return null;
        }
        if (!(value instanceof String)) {
            throw new IllegalArgumentException("字段[" + fieldName + "]类型错误，预期String类型，实际为" + value.getClass().getName());
        }
        return (String) value;
    }

    public static void main(String[] args) {
        // 1. 模拟原始数据Map
        Map<String, Object> dataMap = new HashMap<>();
        dataMap.put("MachiningTaskld", "TASK_20251113_001"); // 机加任务id
        dataMap.put("Tasksource", "0"); // 核电类型
        dataMap.put("ReportWorkUser", "张三"); // 报工人
        dataMap.put("Equipmentld", "EQ_001"); // 报工设备
        dataMap.put("ReportWorkTime", new Date()); // 报工时间
        dataMap.put("ReportWorkNum", 10.5f); // 报工数量
        dataMap.put("MomJobNumber", "JOB_123456"); // 工号
        dataMap.put("MomPartDrawingNumber", "PART_DWG_001"); // 部件图号
        dataMap.put("CompDrawing", "COMP_DWG_001"); // 零件图号
        dataMap.put("ProcessCode", "PROC_001"); // 工序编码
        dataMap.put("ProcessName", "车削加工"); // 工序名称
        dataMap.put("Trumpet", "XH-001"); // 可选字段（可省略）

        // 2. 提取字段并转换为DTO
        try {
//            MachiningReportDTO reportDTO = MapFieldExtractor.extractMachiningReport(dataMap);
//            System.out.println("机加任务id：" + reportDTO.getMachiningTaskId());
//            System.out.println("任务类型：" + reportDTO.getTaskSource());
//            System.out.println("报工人：" + reportDTO.getReportWorkUser());
//            System.out.println("小号：" + reportDTO.getTrumpet()); // 可选字段，可能为null
        } catch (IllegalArgumentException e) {
            System.err.println("字段提取失败：" + e.getMessage());
        }
    }
}





