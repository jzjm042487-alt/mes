package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.sql;

/**
 * @author LJ
 * @date 2024/1/25$
 * @see
 */
public class PublicDataSql {
    public static String pageDataSql(String sql, Integer pageSize, Integer currentPage) {
        StringBuilder datasql = new StringBuilder(sql);
        if (pageSize != null && currentPage != null) {
            datasql.insert(0, "SELECT " +
                    " dk.* " +
                    " FROM ( select COUNT(*) OVER() as total,d.*,ROWNUM r from (");
            datasql.append(
                    ") d " +
                            ") dk " +
                            " WHERE" +
                            " dk.R <=  " + pageSize * currentPage +
                            " and dk.R >=" + (pageSize * (currentPage - 1) + 1));
        }

        return datasql.toString();
    }

    public static String countDataSql(String sql) {

        StringBuilder datasql = new StringBuilder(sql);
        datasql.insert(0, "select count(*)  from (");
        datasql.append(" )");
        return datasql.toString();
    }
}
