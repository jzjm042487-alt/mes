package com.yuejun.springboot.lj.util;

import com.yuejun.springboot.fgmjk.util.StringUtils;

import java.lang.reflect.Field;
import java.util.List;

/**
 * @author LJ
 * @date 2024/7/18$
 * @see
 */
public class PublicQueryUtils {
    public static <T> String conditionalQuerySqlNew(String sql, T t) {
        StringBuilder sqlBuilder = new StringBuilder(sql);
        try {

            Field[] fields = t.getClass().getDeclaredFields();
            for (Field field : fields) {
                field.setAccessible(true);
                if (field.isAnnotationPresent(IsUse.class)) {
                    if (field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString())) {
                        if(field.getAnnotation(IsUse.class).value() != 4)
                        sqlBuilder.append(" and " + field.getName());
                        if (field.getAnnotation(IsUse.class).value() == 2)
                            sqlBuilder.append(" like '%" + field.get(t) + "%' ");
                        else if(field.getAnnotation(IsUse.class).value() == 3){
                            if(field.getType().equals(boolean.class))
                                if ((boolean)field.get(t))
                                    sqlBuilder.append(" is not null ");
                                else
                                    sqlBuilder.append(" is  null ");
                        } else if(field.getAnnotation(IsUse.class).value() == 4){
                            sqlBuilder.append(" and (MOMMERGEDLENGTH='"+field.get(t)+"' or MOMLENGTH='"+field.get(t)+"') ");
                        }
                        else if (field.getType().equals(String.class))
                            sqlBuilder.append(" = '" + field.get(t) + "' ");
                        else
                            sqlBuilder.append(" = " + field.get(t) + " ");
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return sqlBuilder.toString();
        }
    }
}
