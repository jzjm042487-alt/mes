package com.yuejun.springboot.fgmjk.util;

import java.util.Optional;

/**
 * @author LJ
 * @date 2023/11/16$
 * @see
 */
public class AppendCondition {
    public static void appendCondition(StringBuilder sql, String field, String value,Integer i) {
        if (Optional.ofNullable(value).filter(v -> !v.trim().isEmpty()).isPresent()&&i==1) {
            sql.append(" AND ").append(field).append(" LIKE '%").append(value).append("%' ");
        }
        if (Optional.ofNullable(value).filter(v -> !v.trim().isEmpty()).isPresent()&&i==2) {
            sql.append(" AND ").append(field).append(" = '").append(value).append("' ");
        }
        if (Optional.ofNullable(value).filter(v -> !v.trim().isEmpty()).isPresent()&&i==3) {
            sql.append(" AND ").append(field).append(" = ").append(value).append(" ");
        }
    }
}
