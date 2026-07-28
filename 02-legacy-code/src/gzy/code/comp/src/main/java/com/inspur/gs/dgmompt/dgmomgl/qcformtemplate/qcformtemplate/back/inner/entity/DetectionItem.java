package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * @author guozy
 * @title: DetectionItem
 * @projectName code
 * @Description TODO
 * @date 2025年09月18日 18:36
 */
@Data
public class DetectionItem {
    private String name;   // 检测名称
    private int percent;   // 百分比

    public DetectionItem(String name, int percent) {
        this.name = name;
        this.percent = percent;
    }

    public DetectionItem() {
    }

    // 解析单行
    public static List<DetectionItem> parseLine(String line) {
        List<DetectionItem> result = new ArrayList<>();
        if (line == null || line.isEmpty()) return result;
        // 去除空格
        line = line.replaceAll(" ", "");
        // 1. 先按 "&" 分隔
        String[] andParts = line.split("&");
        for (String andPart : andParts) {
            if (andPart.isEmpty()) continue;
            // 2. 检查当前部分是否包含 "|"
            String targetPart = andPart;
            if (andPart.contains("|")) {
                String[] orParts = andPart.split("\\|");
                int randomIndex = (int) (Math.random() * orParts.length);
                targetPart = orParts[randomIndex];
            }
            // 3. 解析最终选中的部分
            if (!targetPart.contains("%")) continue;

            String[] split = targetPart.split("%", 2);
            int percent = new BigDecimal(split[0].trim()).intValue();
            String name = split[1].trim();

            result.add(new DetectionItem(name, percent));
        }
        return result;
    }
    // 解析单行
    public static List<DetectionItem> parseLineBoth(String line) {
        List<DetectionItem> result = new ArrayList<>();
        if (line == null || line.trim().isEmpty()) return result;

        // 去除所有空格
        line = line.replaceAll("\\s+", "");

        // 使用正则表达式切割：只要遇到 & 或者 | 就进行切割
        String[] parts = line.split("[&|]");

        for (String part : parts) {
            if (part.isEmpty() || !part.contains("%")) continue;

            try {
                String[] split = part.split("%", 2);
                // 使用 BigDecimal 转换防止带小数点的百分比报错（如 10.5%）
                int percent = new BigDecimal(split[0].trim()).intValue();
                String name = split[1].trim();

                result.add(new DetectionItem(name, percent));
            } catch (Exception e) {
                // 增加防御性编程，防止单条数据格式错误导致整行解析崩溃
                // log.error("解析单项失败: " + part, e);
            }
        }
        return result;
    }

    // 批量解析
    public static List<List<DetectionItem>> parseAll(List<String> lines) {
        List<List<DetectionItem>> all = new ArrayList<>();
        for (String line : lines) {
            all.add(parseLine(line));
        }
        return all;
    }
}
