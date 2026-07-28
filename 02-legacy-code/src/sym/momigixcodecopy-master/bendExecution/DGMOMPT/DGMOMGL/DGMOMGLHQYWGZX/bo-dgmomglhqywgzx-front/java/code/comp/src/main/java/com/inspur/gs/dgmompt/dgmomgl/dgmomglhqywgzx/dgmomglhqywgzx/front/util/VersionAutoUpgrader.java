package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util;

import java.util.regex.Pattern;

public class VersionAutoUpgrader {
    
    // 字母版本升级 (A -> B, B -> C, ..., Z -> AA, AA -> AB 等)
    public static String upgradeLetterVersion(String currentVersion) {
        if (currentVersion == null || currentVersion.trim().isEmpty()) {
            return "A"; // 默认初始版本
        }
        
        char[] chars = currentVersion.toCharArray();
        int index = chars.length - 1;
        
        // 从最后一位开始递增
        while (index >= 0) {
            if (chars[index] == 'Z') {
                chars[index] = 'A';
                index--;
            } else {
                chars[index]++;
                return new String(chars);
            }
        }
        
        // 如果所有字符都是Z，则在前面加一个A (如Z -> AA)
        return "A" + new String(chars);
    }
    
    // 数字版本升级 (如 1.0.0 -> 1.0.1, 1.2.3 -> 1.2.4)
    public static String upgradeNumberVersion(String currentVersion) {
        if (currentVersion == null || currentVersion.trim().isEmpty()) {
            return "1.0.0"; // 默认初始版本
        }
        
        // 验证版本格式是否为数字加点分隔
        if (!Pattern.matches("\\d+(\\.\\d+)*", currentVersion)) {
            throw new IllegalArgumentException("无效的数字版本格式: " + currentVersion);
        }
        
        String[] parts = currentVersion.split("\\.");
        int lastIndex = parts.length - 1;
        
        // 升级最后一位版本号
        int lastPart = Integer.parseInt(parts[lastIndex]);
        parts[lastIndex] = String.valueOf(lastPart + 1);
        
        return String.join(".", parts);
    }
    
    public static void main(String[] args) {
        // 测试字母版本升级
        System.out.println("字母版本升级测试:");
        System.out.println("A -> " + upgradeLetterVersion("A"));       // B
        System.out.println("B -> " + upgradeLetterVersion("B"));       // C
        System.out.println("Z -> " + upgradeLetterVersion("Z"));       // AA
        System.out.println("AA -> " + upgradeLetterVersion("AA"));     // AB
        System.out.println("AZ -> " + upgradeLetterVersion("AZ"));     // BA
        
        // 测试数字版本升级
        System.out.println("\n数字版本升级测试:");
        System.out.println("1.0.0 -> " + upgradeNumberVersion("1.0.0")); // 1.0.1
        System.out.println("2.3 -> " + upgradeNumberVersion("2.3"));     // 2.4
        System.out.println("5 -> " + upgradeNumberVersion("5"));         // 6
    }
}
