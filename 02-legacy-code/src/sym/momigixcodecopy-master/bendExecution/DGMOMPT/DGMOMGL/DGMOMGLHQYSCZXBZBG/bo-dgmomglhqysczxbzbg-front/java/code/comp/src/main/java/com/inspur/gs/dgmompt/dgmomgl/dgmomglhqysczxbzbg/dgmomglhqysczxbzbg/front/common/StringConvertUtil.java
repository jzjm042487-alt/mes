package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.common;

import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.sysmanager.api.manager.user.UserManager;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * 字符串转换工具类
 *
 * @Author sym
 * @name StringConvertUtil
 * @title null.java
 * @Date 2024:12:02 17:15:13
 **/
public class StringConvertUtil {

    public static String generateReportingWorkerString(List<String> employeeIds, String date) throws Exception {
        UserManager userManager = SpringBeanUtils.getBean(UserManager.class);
        List<String> userNames = new ArrayList<>();

        for (String employeeId : employeeIds) {
            if (employeeId == null || employeeId.trim().isEmpty()) {
                throw new Exception("人员ID为空，api调用失败！");
            }
            String userName = userManager.getUser(employeeId).getName();
            userNames.add(userName);
        }

        // 拼接格式：张三,李四,王五,2025-05-21;
        return String.join(",", userNames) + "," + date + ";";
    }


    //字符串集合转sql的in语法字符串
    public static String listConvertInString(List<String> list) {
        if (list == null || list.size() == 0) {
            return "";
        }
        String str = list.stream()
                .map(s -> "'" + s + "'")
                .collect(Collectors.joining(","));
        return str;
    }
    //字符串集合转sql的in语法字符串
    public static String listConvertOrString(List<String> list,String filed) {
        if (list == null || list.size() == 0) {
            return "";
        }
        String str = list.stream()
                .map(s -> filed + " LIKE '%" + s + "%'")
                .collect(Collectors.joining(" OR "));
        return str;
    }

    // 判断字符串是否为空
    public static boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    // 首字母大写
    public static String capitalize(String str) {
        if (isEmpty(str)) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }

    // 判断是否为数字
    public static boolean isNumeric(String str) {
        if (isEmpty(str)) {
            return false;
        }
        return Pattern.matches("\\d+", str);
    }

    // 按指定分隔符拼接字符串
    public static String join(String[] array, String delimiter) {
        if (array == null || array.length == 0) {
            return "";
        }
        return String.join(delimiter, array);
    }
}
