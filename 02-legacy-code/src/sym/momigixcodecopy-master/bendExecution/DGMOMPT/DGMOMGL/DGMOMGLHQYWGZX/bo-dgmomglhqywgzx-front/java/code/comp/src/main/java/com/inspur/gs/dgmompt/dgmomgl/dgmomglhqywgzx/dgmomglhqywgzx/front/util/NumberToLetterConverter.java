package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util;

/**
 * 数字转英文编码规则
 */
public class NumberToLetterConverter {
    public static String numberToLetter(int number) {
        if (number <= 0) {
            throw new IllegalArgumentException("Number must be greater than 0");
        }
        StringBuilder result = new StringBuilder();
        while (number > 0) {
            number--;
            result.insert(0, (char) ('A' + number % 26));
            number /= 26;
        }
        return result.toString();
    }

    public static void main(String[] args) {
        for (int i = 1; i <= 30; i++) {
            System.out.println(i + " -> " + numberToLetter(i));
        }
    }
}
