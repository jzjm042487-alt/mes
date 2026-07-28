package com.inspur.gs.dgmompt.dgmomgl.dgmomglsymxtsjsbgl.dgmomglsymxtsjsbgl.front.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LogUtil {

    private static Logger getLogger() {
        String className = Thread.currentThread().getStackTrace()[3].getClassName();
        return LoggerFactory.getLogger(className);
    }

    // ==== 基础打印方法 ====
    public static void info(String msg, Object... args) {
        Logger logger = getLogger();
        if (logger.isInfoEnabled()) {
            logger.info(formatMessage(msg), args);
        }
    }

    public static void debug(String msg, Object... args) {
        Logger logger = getLogger();
        if (logger.isDebugEnabled()) {
            logger.debug(formatMessage(msg), args);
        }
    }

    public static void warn(String msg, Object... args) {
        Logger logger = getLogger();
        if (logger.isWarnEnabled()) {
            logger.warn(formatMessage(msg), args);
        }
    }

    public static void error(String msg, Object... args) {
        Logger logger = getLogger();
        if (logger.isErrorEnabled()) {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            logger.error(String.format("{%s} [{%s}]", msg, timestamp));
        }
    }

    public static void error(String msg, Throwable t) {
        Logger logger = getLogger();
        if (logger.isErrorEnabled()) {
            logger.error(formatMessage(msg), t);
        }
    }

    // ==== 可选：格式化通用结构 ====
    private static String formatMessage(String msg) {
        // 可扩展，如添加时间戳、traceId等上下文信息
        return "[Log] " + msg;
    }

    // ==== 可选：添加业务TAG标记 ====
    public static void infoWithTag(String tag, String msg, Object... args) {
        info("[{}] {}", tag, msg, args);
    }
}
