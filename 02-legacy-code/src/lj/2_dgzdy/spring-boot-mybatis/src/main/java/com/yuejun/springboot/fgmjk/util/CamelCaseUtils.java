package com.yuejun.springboot.fgmjk.util;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author LJ
 * @DESC
 * @date 2026/5/14$
 * @DESC 字符串转小驼峰格式工具类
 * 支持：全大写、全小写、下划线分隔、空格分隔、连字符分隔等多种格式
 */
public class CamelCaseUtils {

    /**
     * 将各种格式的字符串转换为小驼峰命名（lowerCamelCase）
     *
     * @param input 输入字符串，支持：全大写、全小写、下划线分隔、空格分隔、连字符分隔等
     * @return 小驼峰命名字符串，如果输入为null或空则返回原值
     */
    public static String toLowerCamelCase(String input) {
        if (input == null || input.trim().isEmpty()) {
            return input;
        }

        // 处理全大写或全小写但无分隔符的情况（如：USERNAME, username）
        if (!input.contains("_") && !input.contains("-") && !input.contains(" ") && !input.contains(".")) {
            return handleContinuousString(input);
        }

        // 使用正则表达式匹配单词分隔符（下划线、连字符、空格、点）
        String[] words = input.split("[_\\-\\s.]+");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            String word = words[i].toLowerCase();
            if (word.isEmpty()) {
                continue;
            }
            if (i == 0) {
                // 第一个单词全部小写
                result.append(word);
            } else {
                // 后续单词首字母大写，其余小写
                result.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1));
            }
        }

        return result.toString();
    }

    /**
     * 处理连续字符串（无分隔符的情况）
     * 如：USERNAME -> username, userName -> userName, Username -> username
     */
    private static String handleContinuousString(String input) {
        if (isAllUpperCase(input)) {
            // 全大写：USERNAME -> username
            return input.toLowerCase();
        } else if (isAllLowerCase(input)) {
            // 全小写：username -> username
            return input;
        } else {
            // 混合大小写：userName -> userName, UserName -> userName
            return input.substring(0, 1).toLowerCase() + input.substring(1);
        }
    }

    /**
     * 判断是否全大写
     */
    private static boolean isAllUpperCase(String str) {
        for (char c : str.toCharArray()) {
            if (Character.isLetter(c) && !Character.isUpperCase(c)) {
                return false;
            }
        }
        return true;
    }

    /**
     * 判断是否全小写
     */
    private static boolean isAllLowerCase(String str) {
        for (char c : str.toCharArray()) {
            if (Character.isLetter(c) && !Character.isLowerCase(c)) {
                return false;
            }
        }
        return true;
    }

    /**
     * 将下划线命名转换为小驼峰（兼容方法）
     *
     * @param underscoreStr 下划线命名字符串，如：user_name
     * @return 小驼峰字符串，如：userName
     */
    public static String underscoreToCamelCase(String underscoreStr) {
        if (underscoreStr == null || underscoreStr.isEmpty()) {
            return underscoreStr;
        }
        return toLowerCamelCase(underscoreStr);
    }

    /**
     * 将字符串首字母大写
     *
     * @param str 输入字符串
     * @return 首字母大写的字符串
     */
    public static String capitalize(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    /**
     * 将字符串首字母小写
     *
     * @param str 输入字符串
     * @return 首字母小写的字符串
     */
    public static String uncapitalize(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return Character.toLowerCase(str.charAt(0)) + str.substring(1);
    }
}