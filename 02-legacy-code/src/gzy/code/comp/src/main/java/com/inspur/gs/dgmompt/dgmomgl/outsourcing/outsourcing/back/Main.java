package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author guozy
 * @title: Main
 * @projectName code
 * @Description TODO
 * @date 2025年07月25日 16:17
 */
public class Main {
    private static final Pattern CODE_PATTERN = Pattern.compile("^([a-zA-Z]+)(\\d+)$");
    public static void main(String[] args) {
        String input = "BW3";
        List<String> results = new ArrayList<>();


        // 1. 处理不含连字符的情况（单值原样返回）
        if (!input.contains("-")) {
            results = Collections.singletonList(input);
            System.out.println(results);
            return;
        }
        // 2. 校验连字符数量：split("-", -1) 确保末尾连字符也能被发现
        String[] parts = input.split("-");
        if (parts.length > 2) {
            throw new IllegalArgumentException("格式错误：不支持多段范围输入 [" + input + "]");
        }
        if (parts.length < 2 || parts[0].isEmpty() || parts[1].isEmpty()) {
            throw new IllegalArgumentException("格式错误：连字符前后不能为空 [" + input + "]");
        }

        // 3. 解析起始和结束位置
        Matcher m1 = CODE_PATTERN.matcher(parts[0]);
        Matcher m2 = CODE_PATTERN.matcher(parts[1]);

        if (m1.find() && m2.find()) {
            String prefix1 = m1.group(1);
            String prefix2 = m2.group(1);

            // 校验前后缀是否一致（如 A1-B2 这种通常也是非法的）
            if (!prefix1.equalsIgnoreCase(prefix2)) {
                throw new IllegalArgumentException("前缀不一致：[" + prefix1 + "] vs [" + prefix2 + "]");
            }

            int start = Integer.parseInt(m1.group(2));
            int end = Integer.parseInt(m2.group(2));

            // 4. 生成结果集

            // 业务逻辑：包含 start 到 end，并额外外推 1 位
            for (int i = start; i <= end; i++) {
                results.add(prefix1 + i);
            }
        }
        System.out.println(results);
        // 如果带了连字符但不符合 [字母+数字] 的规则
        throw new IllegalArgumentException("无法解析的编号格式：[" + input + "]");
    }


    private static String nextSeqByYear(int currentMax) {
        int next = currentMax + 1;
        if (next > 999999) {
            throw new IllegalStateException("当年序号超过 999999");
        }
        return String.format("%06d", next);
    }
}
