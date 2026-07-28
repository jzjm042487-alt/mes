package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author guozy
 * @title: CustomCodeSorter
 * @projectName code
 * @Description TODO
 * @date 2025年05月15日 14:29
 */
public class CustomCodeSorter {
    // 用于排序的键
    public static SortKey parseKey(String code) {
        if (code == null || code.trim().isEmpty()) {
            return new SortKey(true, "", 0, 0); // 空字符串最小
        }

        Pattern pattern = Pattern.compile("([A-Za-z]+)(\\d+)(?:-(\\d+))?");
        Matcher matcher = pattern.matcher(code);
        if (matcher.matches()) {
            String prefix = matcher.group(1);
            int mainNum = Integer.parseInt(matcher.group(2));
            int subNum = matcher.group(3) != null ? Integer.parseInt(matcher.group(3)) : 0;
            return new SortKey(false, prefix, mainNum, subNum);
        } else {
            // 不匹配格式的放在末尾
            return new SortKey(false, "~", Integer.MAX_VALUE, Integer.MAX_VALUE);
        }
    }

    // 排序键类
    public static class SortKey implements Comparable<SortKey> {
        boolean isEmpty;
        String prefix;
        int mainNum;
        int subNum;

        SortKey(boolean isEmpty, String prefix, int mainNum, int subNum) {
            this.isEmpty = isEmpty;
            this.prefix = prefix;
            this.mainNum = mainNum;
            this.subNum = subNum;
        }

        @Override
        public int compareTo(SortKey o) {
            if (this.isEmpty && !o.isEmpty) return -1;
            if (!this.isEmpty && o.isEmpty) return 1;

            int cmp = this.prefix.compareTo(o.prefix);
            if (cmp != 0) return cmp;

            cmp = Integer.compare(this.mainNum, o.mainNum);
            if (cmp != 0) return cmp;

            return Integer.compare(this.subNum, o.subNum);
        }
    }
}
