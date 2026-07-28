package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils;

import lombok.extern.slf4j.Slf4j;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author LJ
 * @date 2024/6/14$
 * @see
 */
@Slf4j
public class SqlUtils {
    public static String getSaveSql(String sql, Map<String, String> map) {
        StringBuffer rSql = new StringBuffer(); //接口对应的sql
        Pattern p = Pattern.compile("#\\{([^}])*\\}"); //编译对象
        Matcher m = p.matcher(sql); //进行匹配
        int index=0;
        int length=sql.length();
        while(m.find()) {
            int start=m.start();
            String text=m.group();
            log.info("参数信息:"+text);
            //System.out.println("参数信息:"+text); //一定要先find()，然后才能group()
            if(index<start) {
                rSql.append(sql.substring(index,start));
            }
            //三元表达式 (expr1)?(expr2):(expr3) 在 expr1 求值为 true 时的值为 expr2，在 expr1 求值为 false 时的值为 expr3
            //当传入的参数等于null时，该参数对应的值为null
            rSql.append(map.get(text.substring(text.indexOf("#{")+2,text.indexOf("}")).trim())==null?null:"'"+map.get(text.substring(text.indexOf("#{")+2,text.indexOf("}")).trim())+"'");
            index=m.end();
        }
        if(index<length) {
            rSql.append(sql.substring(index,length));
        }
        log.info("最终的SQL语句："+rSql.toString());
        return rSql.toString();
    }
    public static String getSaveSqlNew(String sql, Map<String, Object> map) {
        StringBuffer rSql = new StringBuffer(); //接口对应的sql
        Pattern p = Pattern.compile("#\\{([^}])*\\}"); //编译对象
        Matcher m = p.matcher(sql); //进行匹配
        int index=0;
        int length=sql.length();
        while(m.find()) {
            int start=m.start();
            String text=m.group();
            log.info("参数信息:"+text);
            //System.out.println("参数信息:"+text); //一定要先find()，然后才能group()
            if(index<start) {
                rSql.append(sql.substring(index,start));
            }
            //三元表达式 (expr1)?(expr2):(expr3) 在 expr1 求值为 true 时的值为 expr2，在 expr1 求值为 false 时的值为 expr3
            //当传入的参数等于null时，该参数对应的值为null
            rSql.append(map.get(text.substring(text.indexOf("#{")+2,text.indexOf("}")).trim())==null?null:"'"+map.get(text.substring(text.indexOf("#{")+2,text.indexOf("}")).trim())+"'");
            index=m.end();
        }
        if(index<length) {
            rSql.append(sql.substring(index,length));
        }
        log.info("最终的SQL语句："+rSql.toString());
        return rSql.toString();
    }
}
