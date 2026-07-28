package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * @Author sym
 * @name PipeCutter
 * @title null.java
 * @Date 2025:02:26 17:59:02
 **/
public class PipeCutter {

    /**
     * 将管道切割成指定段数，每段长度尽量相等，最后一段稍长
     *
     * @param totalLength 总长度（BigDecimal）
     * @param segments    段数
     * @return 每段的长度数组（BigDecimal[]）
     */
    public static BigDecimal[] dividePipe(BigDecimal totalLength, int segments) {
        BigDecimal[] lengths = new BigDecimal[segments];

        // 计算基础段长，取整数，向下取整
        BigDecimal baseLength = totalLength.divide(BigDecimal.valueOf(segments), 0, RoundingMode.FLOOR);  // 向下取整

        // 计算总长度和切割后总长的差值（余数）
        BigDecimal totalCutLength = baseLength.multiply(BigDecimal.valueOf(segments)); // 所有段的总长度
        BigDecimal remainder = totalLength.subtract(totalCutLength); // 余数

        // 计算每段长度
        for (int i = 0; i < segments; i++) {
            if (i < segments - 1) {
                lengths[i] = baseLength;  // 前面的段长度为基础段长
            } else {
                lengths[i] = baseLength.add(remainder);  // 最后一段加上余数
            }
        }

        return lengths;
    }
}
