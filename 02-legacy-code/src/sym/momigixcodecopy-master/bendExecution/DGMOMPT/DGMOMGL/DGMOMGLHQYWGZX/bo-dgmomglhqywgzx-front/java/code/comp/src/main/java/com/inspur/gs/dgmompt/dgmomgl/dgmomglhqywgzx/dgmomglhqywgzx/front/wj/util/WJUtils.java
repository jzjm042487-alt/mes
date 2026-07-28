package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wj.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

public class WJUtils {
    public WJUtils() {
    }

    public static String generateId() {
        LocalDate today = LocalDate.now();
        return today.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
    }

    public static void appendCondition(StringBuilder sql, String field, String value) {
        if (Optional.ofNullable(value).filter((v) -> {
            return !v.trim().isEmpty();
        }).isPresent()) {
            sql.append(" AND ").append(field).append(" LIKE '%").append(value).append("%' ");
        }

    }

    public static void appendConditions(StringBuilder sql, String field, String value) {
        if (Optional.ofNullable(value).filter((v) -> {
            return !v.trim().isEmpty();
        }).isPresent()) {
            sql.append(" AND ").append(field).append(" ='").append(value).append("' ");
        }

    }

    public static StringBuilder appendConditions(StringBuilder sql, String value) {
        if (Optional.ofNullable(value).filter((v) -> {
            return !v.trim().isEmpty();
        }).isPresent()) {
            sql.append("'").append(value).append("',");
        } else {
            sql.append("'',");
        }

        return sql;
    }

    public static StringBuilder appendConditionStringBuilder(StringBuilder sql, String field, String value) {
        if (Optional.ofNullable(value).filter((v) -> {
            return !v.trim().isEmpty();
        }).isPresent()) {
            sql.append(" AND ").append(field).append(" LIKE '%").append(value).append("%' ");
        }

        return sql;
    }

    public static String generateCode(String code) {
        Integer num = code.substring(0, code.length() - 3).lastIndexOf("0");
        code = increment(Integer.parseInt(code.substring(num + 1, code.length())));
        code = code.substring(code.length() - 4);
        return code;
    }

    public static String generateDocumentNumbers(String code) {
        return generateId() + generateCode(code);
    }

    public static String increment(int num) {
        return String.format("%04d", num + 1);
    }

    public static void handleExceptions(int update, String message) {
        if (update == 0) {
            throw new RuntimeException(message + "异常!");
        }
    }
}
