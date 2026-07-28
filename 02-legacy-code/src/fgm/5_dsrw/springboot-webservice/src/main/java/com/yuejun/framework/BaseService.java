package com.yuejun.framework;

import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;

import java.util.List;

public class BaseService {
    @Deprecated
    protected static <E> int[] updateBath(NamedParameterJdbcTemplate jdbcTemplate, String sql, List<E> param) {
        return jdbcTemplate.batchUpdate(sql, getSqlParameterSource(param));
    }

    /**
     * 获取SqlParameterSource数组,用于批量操作时匹配参数列表
     *
     * @return
     */
    private static SqlParameterSource[] getSqlParameterSource(List<?> list) {
        if (list != null && list.size() != 0) {
            SqlParameterSource sps[] = new SqlParameterSource[list.size()];
            for (int i = 0; i < list.size(); i++) {
                sps[i] = getSqlParameterSource(list.get(i));
            }
            return sps;
        } else {
            return null;
        }
    }

    /**
     * 获取SqlParameterSource,用于匹配参数列表
     *
     * @param obj
     * @return
     */
    private static SqlParameterSource getSqlParameterSource(Object obj) {
        return new BeanPropertySqlParameterSource(obj);
    }
}
