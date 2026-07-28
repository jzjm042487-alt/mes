package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util;

public class ArrayUtil {

    /**
     * 判断 String 数组是否为空：
     * - 数组为 null；
     * - 数组长度为 0；
     * - 所有元素都是 null 或空字符串（包含空格）。
     */
    public static boolean isEmpty(String[] arr) {
        if (arr == null || arr.length == 0) {
            return true;
        }
        for (String s : arr) {
            if (s != null && !s.trim().isEmpty()) {
                return false; // 有一个有效元素就不算空
            }
        }
        return true; // 所有元素都是空或null
    }
}
