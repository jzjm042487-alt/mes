package com.yuejun.userinfo.util;

import java.util.Map;

/**
 * 根据实体字段生成建表 SQL（用于初始化 T_EMP 等表）
 */
public class TableStructureGenerator {

    /**
     * 根据表名和字段定义生成 Oracle 建表 SQL
     *
     * @param tableName 表名
     * @param columns   字段名 -> (类型、注释等)
     * @return CREATE TABLE 语句
     */
    public static String generateCreateTableSql(String tableName,
                                                Map<String, Map<String, String>> columns) {
        if (tableName == null || tableName.isEmpty()) {
            return "";
        }
        StringBuilder sql = new StringBuilder("CREATE TABLE ").append(tableName).append(" (\n");
        if (columns != null && !columns.isEmpty()) {
            int i = 0;
            for (Map.Entry<String, Map<String, String>> e : columns.entrySet()) {
                String colName = e.getKey();
                Map<String, String> meta = e.getValue();
                String type = meta != null && meta.containsKey("type") ? meta.get("type") : "VARCHAR2(100)";
                if (i++ > 0) sql.append(",\n");
                sql.append("  ").append(colName).append(" ").append(type);
            }
        }
        sql.append("\n)");
        return sql.toString();
    }
}
