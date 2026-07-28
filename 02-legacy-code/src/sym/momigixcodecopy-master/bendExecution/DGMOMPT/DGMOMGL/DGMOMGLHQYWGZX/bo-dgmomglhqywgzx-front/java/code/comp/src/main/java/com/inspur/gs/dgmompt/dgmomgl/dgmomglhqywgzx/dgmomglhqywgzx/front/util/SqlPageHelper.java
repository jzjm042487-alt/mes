package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util;
/**
 * 分页
 * @Author sym
 * @name SqlPageHelper
 * @title null.java
 * @Date 2025:05:07 16:42:39
 **/
public class SqlPageHelper {

    /**
     * 构建 Oracle 12c+ 分页 SQL（动态列+分页+排序）
     *
     * @param selectColumns 查询列（如："a.ID, b.NAME"）
     * @param fromWhereClause FROM + WHERE 部分（如："FROM table a JOIN table b ON ... WHERE a.status = 1"）
     * @param orderByClause 排序部分（如："ORDER BY a.CREATE_TIME DESC"）
     * @param pageNum 当前页码（从 1 开始）
     * @param pageSize 每页条数
     * @return 拼接好的分页 SQL 字符串
     */
    public static String buildPagedSql(String selectColumns,
                                       String fromWhereClause,
                                       String orderByClause,
                                       int pageNum,
                                       int pageSize) {
        if (pageNum <= 0 || pageSize <= 0) {
            throw new IllegalArgumentException("pageNum 和 pageSize 必须大于 0");
        }
        int offset = (pageNum - 1) * pageSize;

        StringBuilder sql = new StringBuilder();
        sql.append("SELECT ").append(selectColumns).append(" ")
           .append(fromWhereClause).append(" ")
           .append(orderByClause).append(" ")
           .append("OFFSET ").append(offset).append(" ROWS FETCH NEXT ")
           .append(pageSize).append(" ROWS ONLY");
        return sql.toString();
    }


    /**
     * 构建 Oracle 12c+ 不带分页的查询 SQL（动态列+排序）
     *
     * @param selectColumns 查询列（如："a.ID, b.NAME"）
     * @param fromWhereClause FROM + WHERE 部分（如："FROM table a JOIN table b ON ... WHERE a.status = 1"）
     * @param orderByClause 排序部分（如："ORDER BY a.CREATE_TIME DESC"）
     * @return 拼接好的查询 SQL 字符串
     */
    public static String buildSimpleSql(String selectColumns,
                                        String fromWhereClause,
                                        String orderByClause) {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT ").append(selectColumns).append(" ")
                .append(fromWhereClause).append(" ")
                .append(orderByClause);
        return sql.toString();
    }

}
