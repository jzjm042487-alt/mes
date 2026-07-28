package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Date;

public class DateConverter {
    // 固定业务时区（比如东八区，根据实际需求调整为UTC/其他时区）
    private static final ZoneId BUSINESS_ZONE = ZoneId.of("Asia/Shanghai");
    // 定义可复用的格式化器（线程安全，无需重复创建）
    private static final DateTimeFormatter FULL_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final DateTimeFormatter DATE_ONLY_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    /**
     * 解析日期字符串为Date，无误差版本
     * @param momTime 日期字符串（格式：yyyy-MM-dd HH:mm:ss 或 yyyy-MM-dd）
     * @return 解析后的Date，null表示输入为null
     * @throws DateTimeParseException 格式解析失败时抛出异常（而非返回当前时间）
     */
    public static Date parseDate(String momTime) {
        // 输入为null时返回null，而非当前时间，符合空值语义
        if (momTime == null) {
            return null;
        }

        try {
            // 尝试解析完整时间格式（固定时区）
            LocalDateTime dateTime = LocalDateTime.parse(momTime, FULL_FORMATTER);
            return Date.from(dateTime.atZone(BUSINESS_ZONE).toInstant());
        } catch (DateTimeParseException e) {
            try {
                // 解析仅日期格式，默认当天0点（固定时区）
                LocalDate date = LocalDate.parse(momTime, DATE_ONLY_FORMATTER);
                return Date.from(date.atStartOfDay(BUSINESS_ZONE).toInstant());
            } catch (DateTimeParseException ex) {
                // 解析失败抛异常，让调用方处理非法格式，避免数据错误
                throw new DateTimeParseException("日期格式解析失败，支持的格式：yyyy-MM-dd HH:mm:ss 或 yyyy-MM-dd，输入值：" + momTime,
                        ex.getParsedString(), ex.getErrorIndex(), ex);
            }
        }
    }

    // 测试示例
    public static void main(String[] args) {
        // 测试1：完整格式
        System.out.println(parseDate("2025-12-29 10:30:00"));
        // 测试2：仅日期格式（转为东八区2025-12-29 00:00:00）
        System.out.println(parseDate("2025-12-29"));
        // 测试3：null返回null
        System.out.println(parseDate(null));
        // 测试4：非法格式抛异常
        try {
            parseDate("2025/12/29");
        } catch (DateTimeParseException e) {
            e.printStackTrace();
        }
    }
}
