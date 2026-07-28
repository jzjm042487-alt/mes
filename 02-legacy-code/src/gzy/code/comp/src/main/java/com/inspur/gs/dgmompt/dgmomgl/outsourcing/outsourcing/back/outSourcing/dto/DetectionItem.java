package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.dto;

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
        line = line.replaceAll(" ", "");
        // 按 + 或 - 分隔
        String[] parts = line.split("[&\\|]");
        for (String part : parts) {
            part = part.trim();
            if (!part.contains("%")) continue;

            // 提取百分比和值
            String[] split = part.split("%", 2);
            int percent = new BigDecimal(split[0].trim()).intValue();
            String name = split[1].trim();

            result.add(new DetectionItem(name, percent));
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
