package com.yuejun.springboot.mapper;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.fgmjk.util.StringUtils;

import java.util.Date;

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
    /**
     * 获取接口异常message
     *
     * @param res
     * @return
     * @throws Exception
     */
    public static String getCodeMessage(JSONObject res) throws Exception {
        if (StringUtils.isEmpty((String) res.get("data"))) {
            return "返回数据为空!";
        }
        String result = res.get("data").toString();
        JSONObject js= JSON.parseObject(result);
//        JsonNode jsonNode = objectMapper.readTree(result);
        String message = js.getString("Message");
        return message;
    }
    /*
     * @param sql    原始 SQL 语句，包含占位符 ?
     * @param params 参数列表，按顺序对应占位符
     * @return 替换后的 SQL 字符串
     */
    public static String replaceSqlPlaceholders(String sql, Object... params) {
        StringBuilder result = new StringBuilder();
        int paramIndex = 0;
        for (int i = 0; i < sql.length(); i++) {
            char ch = sql.charAt(i);
            if (ch == '?' && paramIndex < params.length) {
                // 替换占位符为参数值，并加上单引号（如果是字符串）
                Object param = params[paramIndex++];
                if (param instanceof String || param instanceof Date) {
                    result.append("'").append(param.toString()).append("'");
                } else {
                    result.append(param);
                }
            } else {
                result.append(ch);
            }
        }
        return result.toString();
    }
}
