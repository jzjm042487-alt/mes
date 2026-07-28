package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back;

public class SqlValidator {

    /**
     * 检查 SQL 是否为安全的 SELECT 查询
     * @param sql 前端输入的 SQL
     * @return true 表示通过验证，只允许简单 SELECT 查询
     */
    public static boolean isSafeSelectSql(String sql) {
        if (sql == null || sql.trim().isEmpty()) return false;

        // 标准化处理
        String trimmed = sql.trim()
                .replaceAll("--.*", "")    // 移除单行注释
                .replaceAll("/\\*.*?\\*/", "") // 移除多行注释
                .toLowerCase();

        // 必须以 select 开头
        if (!trimmed.startsWith("select")) return false;

        // 禁止出现分号（防止多语句执行）
        if (trimmed.contains(";")) return false;

        // 禁止危险关键字（任何位置）
        String[] forbiddenKeywords = {
                "insert", "update", "delete", "drop", "alter",
                "create", "truncate", "merge", "exec", "execute",
                "grant", "revoke", "set ", "commit", "rollback"
        };
        for (String keyword : forbiddenKeywords) {
            if (trimmed.contains(keyword + " ")) return false;
            if (trimmed.contains(" " + keyword)) return false;
        }

        // 禁止 union 联合查询（常用于注入）
        if (trimmed.contains(" union ")) return false;

        // 禁止双横线注释残留（SQL注入风险）
        if (trimmed.contains("--")) return false;

        // 禁止 OR 1=1 这类注入片段
        if (trimmed.matches(".*(['\"]?\\s*or\\s+1\\s*=\\s*1).*")) return false;

        // 简单通过
        return true;
    }

}

