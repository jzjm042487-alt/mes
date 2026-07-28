package com.yuejun.springboot.wjjk.util;

import com.yuejun.springboot.fgmjk.util.StrFormatter;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringUtils extends org.apache.commons.lang3.StringUtils {
    private static final String NULLSTR = "";
    private static final char SEPARATOR = '_';

    public StringUtils() {
    }

    public static <T> T nvl(T value, T defaultValue) {
        return value != null ? value : defaultValue;
    }

    public static boolean isEmpty(Collection<?> coll) {
        return isNull((Object)coll) || coll.isEmpty();
    }

    public static boolean isNotEmpty(Collection<?> coll) {
        return !isEmpty(coll);
    }

    public static boolean isEmpty(Object[] objects) {
        return isNull((Object)objects) || objects.length == 0;
    }

    public static boolean isNotEmpty(Object[] objects) {
        return !isEmpty(objects);
    }

    public static boolean isEmpty(Map<?, ?> map) {
        return isNull((Object)map) || map.isEmpty();
    }

    public static boolean isNotEmpty(Map<?, ?> map) {
        return !isEmpty(map);
    }

    public static boolean isEmpty(String str) {
        return isNull(str) || "".equals(str.trim());
    }

    public static boolean isNotEmpty(String str) {
        return !isEmpty(str);
    }

    public static boolean isNull(Object object) {
        return object == null;
    }

    public static boolean isNotNull(Object object) {
        return !isNull(object);
    }

    public static boolean isArray(Object object) {
        return isNotNull(object) && object.getClass().isArray();
    }

    public static String trim(String str) {
        return str == null ? "" : str.trim();
    }

    public static String substring(String str, int start) {
        if (str == null) {
            return "";
        } else {
            if (start < 0) {
                start += str.length();
            }

            if (start < 0) {
                start = 0;
            }

            return start > str.length() ? "" : str.substring(start);
        }
    }

    public static String substring(String str, int start, int end) {
        if (str == null) {
            return "";
        } else {
            if (end < 0) {
                end += str.length();
            }

            if (start < 0) {
                start += str.length();
            }

            if (end > str.length()) {
                end = str.length();
            }

            if (start > end) {
                return "";
            } else {
                if (start < 0) {
                    start = 0;
                }

                if (end < 0) {
                    end = 0;
                }

                return str.substring(start, end);
            }
        }
    }

    public static String format(String template, Object... params) {
        return !isEmpty(params) && !isEmpty(template) ? StrFormatter.format(template, params) : template;
    }

    public static String toUnderScoreCase(String str) {
        if (str == null) {
            return null;
        } else {
            StringBuilder sb = new StringBuilder();
            boolean preCharIsUpperCase = true;
            boolean curreCharIsUpperCase = true;
            boolean nexteCharIsUpperCase = true;

            for(int i = 0; i < str.length(); ++i) {
                char c = str.charAt(i);
                if (i > 0) {
                    preCharIsUpperCase = Character.isUpperCase(str.charAt(i - 1));
                } else {
                    preCharIsUpperCase = false;
                }

                curreCharIsUpperCase = Character.isUpperCase(c);
                if (i < str.length() - 1) {
                    nexteCharIsUpperCase = Character.isUpperCase(str.charAt(i + 1));
                }

                if (preCharIsUpperCase && curreCharIsUpperCase && !nexteCharIsUpperCase) {
                    sb.append('_');
                } else if (i != 0 && !preCharIsUpperCase && curreCharIsUpperCase) {
                    sb.append('_');
                }

                sb.append(Character.toLowerCase(c));
            }

            return sb.toString();
        }
    }

    public static boolean inStringIgnoreCase(String str, String... strs) {
        if (str != null && strs != null) {
            String[] var2 = strs;
            int var3 = strs.length;

            for(int var4 = 0; var4 < var3; ++var4) {
                String s = var2[var4];
                if (str.equalsIgnoreCase(trim(s))) {
                    return true;
                }
            }
        }

        return false;
    }

    public static String convertToCamelCase(String name) {
        StringBuilder result = new StringBuilder();
        if (name != null && !name.isEmpty()) {
            if (!name.contains("_")) {
                return name.substring(0, 1).toUpperCase() + name.substring(1);
            } else {
                String[] camels = name.split("_");
                String[] var3 = camels;
                int var4 = camels.length;

                for(int var5 = 0; var5 < var4; ++var5) {
                    String camel = var3[var5];
                    if (!camel.isEmpty()) {
                        result.append(camel.substring(0, 1).toUpperCase());
                        result.append(camel.substring(1).toLowerCase());
                    }
                }

                return result.toString();
            }
        } else {
            return "";
        }
    }

    public static String toCamelCase(String s) {
        if (s == null) {
            return null;
        } else if (s.indexOf(95) == -1) {
            return s;
        } else {
            s = s.toLowerCase();
            StringBuilder sb = new StringBuilder(s.length());
            boolean upperCase = false;

            for(int i = 0; i < s.length(); ++i) {
                char c = s.charAt(i);
                if (c == '_') {
                    upperCase = true;
                } else if (upperCase) {
                    sb.append(Character.toUpperCase(c));
                    upperCase = false;
                } else {
                    sb.append(c);
                }
            }

            return sb.toString();
        }
    }

    public static <T> T cast(Object obj) {
        return (T) obj;
    }

    public static String conversionDataForIn(String ids) {
        if (isEmpty(ids)) {
            return "";
        } else {
            StringBuilder argFieldCondition = new StringBuilder("");
            String[] tempStr = ids.split(",");
            if (tempStr.length < 0) {
                return "";
            } else {
                for(int i = 0; i < tempStr.length; ++i) {
                    if (!org.apache.commons.lang3.StringUtils.isEmpty(tempStr[i])) {
                        argFieldCondition.append("'" + tempStr[i] + "',");
                    }
                }

                if (argFieldCondition != null && argFieldCondition.length() > 0 && !"".equals(argFieldCondition.toString())) {
                    argFieldCondition.deleteCharAt(argFieldCondition.length() - 1);
                }

                return argFieldCondition.toString();
            }
        }
    }

    public static StringBuilder getPageSqlByOracle(String sql,int limitLength,int startPage) {


        StringBuilder sqlRes = new StringBuilder("SELECT   " +
                "   *    " +
                " FROM   " +
                "   ( SELECT YUEJUN.*, ROWNUM AS rowno FROM (" + sql + ") YUEJUN )    " +
                " WHERE ");
        int tempVal = 0;
        int start = 0;
        start = (startPage - 1) * limitLength + 1;
        tempVal = limitLength + 1;
        sqlRes.append("  rowno >= " + start + " " +
                "   AND ROWNUM < " + tempVal + " ");
//        return sqlRes;
//        StringBuilder sqlRes = new StringBuilder("SELECT * FROM (SELECT YJ.*, ROWNUM RN FROM (");
//        int tempVal = 0;
//        int start = 0;
//        start = (startPage - 1) * limitLength + 1 ;
//        tempVal = startPage * limitLength ;
//        sqlRes.append(sql);
//        sqlRes.append(") YJ WHERE ROWNUM <= ").append(tempVal).append(") WHERE RN >= ").append(start);



        return sqlRes;
    }

    public static boolean isNull(String param) {
        return param == null || param.equals("");
    }

    public static boolean checkRangeOverlap(int a1, int b1, int a2, int b2) {
        return b1 >= a2 && b2 >= a1;
    }

    public static String[] extractStrings(String s) {
        List<String> matches = new ArrayList();
        Pattern pattern = Pattern.compile("\\((.*?)\\)");
        Matcher matcher = pattern.matcher(s);

        while(matcher.find()) {
            String match = matcher.group(1);
            matches.add(match);
        }

        return (String[])matches.toArray(new String[0]);
    }

    public static int generateRandomTwoDigitNumber() {
        Random random = new Random();
        int number = random.nextInt(90) + 10;
        return number;
    }
}

