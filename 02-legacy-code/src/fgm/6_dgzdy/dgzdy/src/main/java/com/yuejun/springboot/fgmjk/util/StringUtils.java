package com.yuejun.springboot.fgmjk.util;


import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


/**
 * 字符串工具类
 *
 * @author FGM
 */
public class StringUtils extends org.apache.commons.lang3.StringUtils {
    /** 空字符串 */
    private static final String NULLSTR = "";

    /** 下划线 */
    private static final char SEPARATOR = '_';

    /**
     * 获取参数不为空值
     *
     * @param value defaultValue 要判断的value
     * @return value 返回值
     */
    public static <T> T nvl(T value, T defaultValue) {
        return value != null ? value : defaultValue;
    }

    /**
     * * 判断一个Collection是否为空， 包含List，Set，Queue
     *
     * @param coll 要判断的Collection
     * @return true：为空 false：非空
     */
    public static boolean isEmpty(Collection<?> coll) {
        return isNull(coll) || coll.isEmpty();
    }

    /**
     * * 判断一个Collection是否非空，包含List，Set，Queue
     *
     * @param coll 要判断的Collection
     * @return true：非空 false：空
     */
    public static boolean isNotEmpty(Collection<?> coll) {
        return !isEmpty(coll);
    }

    /**
     * * 判断一个对象数组是否为空
     *
     * @param objects 要判断的对象数组
     ** @return true：为空 false：非空
     */
    public static boolean isEmpty(Object[] objects) {
        return isNull(objects) || (objects.length == 0);
    }

    /**
     * * 判断一个对象数组是否非空
     *
     * @param objects 要判断的对象数组
     * @return true：非空 false：空
     */
    public static boolean isNotEmpty(Object[] objects) {
        return !isEmpty(objects);
    }

    /**
     * * 判断一个Map是否为空
     *
     * @param map 要判断的Map
     * @return true：为空 false：非空
     */
    public static boolean isEmpty(Map<?, ?> map) {
        return isNull(map) || map.isEmpty();
    }

    /**
     * * 判断一个Map是否为空
     *
     * @param map 要判断的Map
     * @return true：非空 false：空
     */
    public static boolean isNotEmpty(Map<?, ?> map) {
        return !isEmpty(map);
    }

    /**
     * * 判断一个字符串是否为空串
     *
     * @param str String
     * @return true：为空 false：非空
     */
    public static boolean isEmpty(String str) {
        return isNull(str) || NULLSTR.equals(str.trim());
    }

    /**
     * * 判断一个字符串是否为非空串
     *
     * @param str String
     * @return true：非空串 false：空串
     */
    public static boolean isNotEmpty(String str) {
        return !isEmpty(str);
    }

    /**
     * * 判断一个对象是否为空
     *
     * @param object Object
     * @return true：为空 false：非空
     */
    public static boolean isNull(Object object) {
        return object == null;
    }

    /**
     * * 判断一个对象是否非空
     *
     * @param object Object
     * @return true：非空 false：空
     */
    public static boolean isNotNull(Object object) {
        return !isNull(object);
    }

    /**
     * * 判断一个对象是否是数组类型（Java基本型别的数组）
     *
     * @param object 对象
     * @return true：是数组 false：不是数组
     */
    public static boolean isArray(Object object) {
        return isNotNull(object) && object.getClass().isArray();
    }

    /**
     * 去空格
     */
    public static String trim(String str) {
        return (str == null ? "" : str.trim());
    }

    /**
     * 截取字符串
     *
     * @param str   字符串
     * @param start 开始
     * @return 结果
     */
    public static String substring(final String str, int start) {
        if (str == null) {
            return NULLSTR;
        }

        if (start < 0) {
            start = str.length() + start;
        }

        if (start < 0) {
            start = 0;
        }
        if (start > str.length()) {
            return NULLSTR;
        }

        return str.substring(start);
    }

    /**
     * 截取字符串
     *
     * @param str   字符串
     * @param start 开始
     * @param end   结束
     * @return 结果
     */
    public static String substring(final String str, int start, int end) {
        if (str == null) {
            return NULLSTR;
        }

        if (end < 0) {
            end = str.length() + end;
        }
        if (start < 0) {
            start = str.length() + start;
        }

        if (end > str.length()) {
            end = str.length();
        }

        if (start > end) {
            return NULLSTR;
        }

        if (start < 0) {
            start = 0;
        }
        if (end < 0) {
            end = 0;
        }

        return str.substring(start, end);
    }

    /**
     * 格式化文本, {} 表示占位符<br>
     * 此方法只是简单将占位符 {} 按照顺序替换为参数<br>
     * 如果想输出 {} 使用 \\转义 { 即可，如果想输出 {} 之前的 \ 使用双转义符 \\\\ 即可<br>
     * 例：<br>
     * 通常使用：format("this is {} for {}", "a", "b") -> this is a for b<br>
     * 转义{}： format("this is \\{} for {}", "a", "b") -> this is \{} for a<br>
     * 转义\： format("this is \\\\{} for {}", "a", "b") -> this is \a for b<br>
     *
     * @param template 文本模板，被替换的部分用 {} 表示
     * @param params   参数值
     * @return 格式化后的文本
     */
    public static String format(String template, Object... params) {
        if (isEmpty(params) || isEmpty(template)) {
            return template;
        }
        return StrFormatter.format(template, params);
    }

    /**
     * 下划线转驼峰命名
     */
    public static String toUnderScoreCase(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        // 前置字符是否大写
        boolean preCharIsUpperCase = true;
        // 当前字符是否大写
        boolean curreCharIsUpperCase = true;
        // 下一字符是否大写
        boolean nexteCharIsUpperCase = true;
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (i > 0) {
                preCharIsUpperCase = Character.isUpperCase(str.charAt(i - 1));
            } else {
                preCharIsUpperCase = false;
            }

            curreCharIsUpperCase = Character.isUpperCase(c);

            if (i < (str.length() - 1)) {
                nexteCharIsUpperCase = Character.isUpperCase(str.charAt(i + 1));
            }

            if (preCharIsUpperCase && curreCharIsUpperCase && !nexteCharIsUpperCase) {
                sb.append(SEPARATOR);
            } else if ((i != 0 && !preCharIsUpperCase) && curreCharIsUpperCase) {
                sb.append(SEPARATOR);
            }
            sb.append(Character.toLowerCase(c));
        }
        return sb.toString();
    }

    /**
     * 是否包含字符串
     *
     * @param str  验证字符串
     * @param strs 字符串组
     * @return 包含返回true
     */
    public static boolean inStringIgnoreCase(String str, String... strs) {
        if (str != null && strs != null) {
            for (String s : strs) {
                if (str.equalsIgnoreCase(trim(s))) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * 将下划线大写方式命名的字符串转换为驼峰式。如果转换前的下划线大写方式命名的字符串为空，则返回空字符串。
     * 例如：HELLO_WORLD->HelloWorld
     *
     * @param name 转换前的下划线大写方式命名的字符串
     * @return 转换后的驼峰式命名的字符串
     */
    public static String convertToCamelCase(String name) {
        StringBuilder result = new StringBuilder();
        // 快速检查
        if (name == null || name.isEmpty()) {
            // 没必要转换
            return "";
        } else if (!name.contains("_")) {
            // 不含下划线，仅将首字母大写
            return name.substring(0, 1).toUpperCase() + name.substring(1);
        }
        // 用下划线将原始字符串分割
        String[] camels = name.split("_");
        for (String camel : camels) {
            // 跳过原始字符串中开头、结尾的下换线或双重下划线
            if (camel.isEmpty()) {
                continue;
            }
            // 首字母大写
            result.append(camel.substring(0, 1).toUpperCase());
            result.append(camel.substring(1).toLowerCase());
        }
        return result.toString();
    }

    /**
     * 驼峰式命名法 例如：user_name->userName
     */
    public static String toCamelCase(String s) {
        if (s == null) {
            return null;
        }
        if (s.indexOf(SEPARATOR) == -1) {
            return s;
        }
        s = s.toLowerCase();
        StringBuilder sb = new StringBuilder(s.length());
        boolean upperCase = false;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c == SEPARATOR) {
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

    @SuppressWarnings("unchecked")
    public static <T> T cast(Object obj) {
        return (T) obj;
    }


    /**
     * 适用于aa,bb,cc, 转换成'aa','bb','cc'
     *
     * @return 返回转换后的数据结构
     * @author fgm
     * @date 2021年9月25日21:55:00
     */
    public static String conversionDataForIn(String ids) {

        if (isEmpty(ids)) {
            return "";
        }

        StringBuilder argFieldCondition = new StringBuilder("");

        String[] tempStr = ids.split(",");

        // 异常情况
        if (tempStr.length < 0) {

            return "";
        }

        for (int i = 0; i < tempStr.length; i++) {

            if (!org.apache.commons.lang3.StringUtils.isEmpty(tempStr[i])) {

                argFieldCondition.append("'" + tempStr[i] + "',");
            }
        }

        if (argFieldCondition != null && argFieldCondition.length() > 0 && !"".equals(argFieldCondition.toString())) {
            argFieldCondition.deleteCharAt(argFieldCondition.length() - 1);
        }
        return argFieldCondition.toString();
    }

    /**
     * 构建 Oracle IN 条件，自动将超过 1000 个元素拆分为多个 IN 子句并用 OR 连接，
     * 规避 ORA-01795（列表中的最大表达式数为 1000）。
     * 示例结果：(COL IN ('a','b',...) OR COL IN ('c','d',...))
     *
     * @param columnName 列名，例如 "WGJH.ID"
     * @param ids        逗号分隔的 ID 字符串
     * @return 完整的 SQL 条件片段；若 ids 为空则返回 "1=0"
     */
    public static String buildInCondition(String columnName, String ids) {
        if (isEmpty(ids)) {
            return "1=0";
        }
        String[] tempStr = ids.split(",");
        List<String> validIds = new ArrayList<>();
        for (String id : tempStr) {
            if (!org.apache.commons.lang3.StringUtils.isEmpty(id.trim())) {
                validIds.add("'" + id.trim() + "'");
            }
        }
        if (validIds.isEmpty()) {
            return "1=0";
        }
        int batchSize = 1000;
        List<String> batches = new ArrayList<>();
        for (int i = 0; i < validIds.size(); i += batchSize) {
            List<String> batch = validIds.subList(i, Math.min(i + batchSize, validIds.size()));
            batches.add(columnName + " IN (" + String.join(",", batch) + ")");
        }
        return "(" + String.join(" OR ", batches) + ")";
    }


//    public static StringBuilder getPageSqlByOracle(String sql,int limitLength,int startPage) {
//
//
//        StringBuilder sqlRes = new StringBuilder("SELECT   " +
//                "   *    " +
//                " FROM   " +
//                "   ( SELECT YUEJUN.*, ROWNUM AS rowno FROM (" + sql + ") YUEJUN )    " +
//                " WHERE ");
//        int tempVal = 0;
//        int start = 0;
//        start = (startPage - 1) * limitLength + 1;
//        tempVal = limitLength + 1;
//        sqlRes.append("  rowno >= " + start + " " +
//                "   AND ROWNUM < " + tempVal + " ");
////        return sqlRes;
////        StringBuilder sqlRes = new StringBuilder("SELECT * FROM (SELECT YJ.*, ROWNUM RN FROM (");
////        int tempVal = 0;
////        int start = 0;
////        start = (startPage - 1) * limitLength + 1 ;
////        tempVal = startPage * limitLength ;
////        sqlRes.append(sql);
////        sqlRes.append(") YJ WHERE ROWNUM <= ").append(tempVal).append(") WHERE RN >= ").append(start);
//
//
//
//        return sqlRes;
//    }


        public static StringBuilder getPageSqlByOracle(String sql,int limitLength,int startPage) {
            StringBuilder fySql = new StringBuilder(sql);
            fySql.append(" OFFSET "+(startPage - 1) * limitLength +" ROWS FETCH NEXT "+limitLength+"  ROWS ONLY  ");
            return fySql;
        }


    public static boolean isNull(String param){
        if(param == null || param.equals("")){
            return true;
        }
        return false;
    }

//                        // 示例范围：[a1, b1]和[a2, b2]
//                        int a1 = 1;
//                        int b1 = 5;
//                        int a2 = 3;
//                        int b2 = 8;
//                        boolean hasOverlap = checkRangeOverlap(a1, b1, a2, b2);
//                        System.out.println("是否存在交叉：" + hasOverlap);
    public static boolean checkRangeOverlap(int a1, int b1, int a2, int b2) {
        if (b1 < a2 || b2 < a1) {
            return false;
        } else {
            return true;
        }
    }


    /**
     * 以下是一个Java方法的实现，用于从字符串中提取小括号里面的内容，并将其放入数组中：
     * @param s
     * @return
     */
    /**
     * 以下是一个Java方法的实现，用于从字符串中提取小括号里面的内容，并将其放入数组中：
     * @param s
     * @return
     */
    public static String[] extractStrings(String s) {
        List<String> matches = new ArrayList<>();
        Pattern pattern = Pattern.compile("\\((.*?)\\)"); // 匹配小括号里面的内容
        Matcher matcher = pattern.matcher(s);
        while (matcher.find()) {
            String match = matcher.group(1); // 获取匹配到的内容
            matches.add(match);
        }
        return matches.toArray(new String[0]);
    }


    public static int generateRandomTwoDigitNumber() {
        Random random = new Random();
        int number = random.nextInt(90) + 10; // 生成10到99之间的随机数
        return number;
    }

    /**
     * @param is 输入流
     * @return 将输入流转为字节数组
     */
    public static byte[] streamToByte(InputStream is) throws IOException {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        byte[] bytes = new byte[1024];
        int i = -1;
            //将输入流中的数据读到bytes中，i表示bytes的长度，当读完时i=-1退出循环
            while ((i = is.read(bytes)) != -1) {
                //将指定的字节数组从偏移量off开始，写入i个字节到输出流
                bos.write(bytes, 0, i);
            }
        return bos.toByteArray();
    }


    public static void main(String[] args) throws IOException {
//        String aaa = "2024-04-23T16:00:00.000Z";
//        System.out.println("============"+aaa.substring(0,10));
//        String s = "(300∠Ｕ+∠Ｕ955∠Ｕ)+∠Ｕ12000∠Ｕ+∠Ｕ10100∠Ｕ+∠Ｕ300";
//        String[] result = extractStrings(s);
//        for (String str : result) {
//            System.out.println(str);
//        }
//        String aa = "300∠Ｕ+∠Ｕ955∠Ｕ+∠Ｕ12000∠Ｕ+∠Ｕ10100∠Ｕ+∠Ｕ300";
//        String[] split = aa.split(",");
//        System.out.println(split);
//          String sql = "SELECT  ID aodata  from DGMOMPTGCJMSYMGCGL where  (  (ID in ('27c506db-db09-4e6d-a44e-02eaa9eb41e6','14720016-072c-4752-8a16-d37d1ad866af','ba78a506-8f9f-49d3-8632-e548746c7b56')) )";
//          sql = sql.replaceAll("SELECT  ID aodata  from DGMOMPTGCJMSYMGCGL where  \\(  \\(ID in \\(", "").replaceAll("\\)\\) \\)", "").replaceAll("'","");
//          System.out.println(sql);
//
//        double mdj = 145;
//        double dsj = 135;
//        double dj = dsj / 0.85;
//        double hxj = dj / 0.88;
//        System.out.println(dj);
//        System.out.println(hxj);


//        String returnDate = "[{\"processId\":null,\"standId\":\"e282559d-30b1-4988-bfa1-f6f6bce2e9d7\",\"standPath\":\"MOM->集箱->筒身->磨平环缝及修磨探伤面(A)\",\"parmCode\":\"φ\",\"parmName\":\"筒身外径(φ:mm)\",\"parmValue\":\"406.4\",\"parmSort\":1,\"parmCatelog\":\"输入参数\",\"message\":null,\"selectItems\":[]},{\"processId\":null,\"standId\":\"e282559d-30b1-4988-bfa1-f6f6bce2e9d7\",\"standPath\":\"MOM->集箱->筒身->磨平环缝及修磨探伤面(A)\",\"parmCode\":\"S\",\"parmName\":\"筒身厚度(S:mm)\",\"parmValue\":\"68\",\"parmSort\":1,\"parmCatelog\":\"输入参数\",\"message\":null,\"selectItems\":[]},{\"processId\":null,\"standId\":\"e282559d-30b1-4988-bfa1-f6f6bce2e9d7\",\"standPath\":\"MOM->集箱->筒身->磨平环缝及修磨探伤面(A)\",\"parmCode\":\"L\",\"parmName\":\"筒身长度(L:mm)\",\"parmValue\":\"7410\",\"parmSort\":1,\"parmCatelog\":\"输入参数\",\"message\":null,\"selectItems\":[]},{\"processId\":null,\"standId\":\"e282559d-30b1-4988-bfa1-f6f6bce2e9d7\",\"standPath\":\"MOM->集箱->筒身->磨平环缝及修磨探伤面(A)\",\"parmCode\":\"NUM\",\"parmName\":\"数量(NUM:mm)\",\"parmValue\":\"1\",\"parmSort\":1,\"parmCatelog\":\"输入参数\",\"message\":null,\"selectItems\":[]},{\"processId\":null,\"standId\":\"e282559d-30b1-4988-bfa1-f6f6bce2e9d7\",\"standPath\":\"MOM->集箱->筒身->磨平环缝及修磨探伤面(A)\",\"parmCode\":\"SJSL\",\"parmName\":\"设计数量(SJSL:mm)\",\"parmValue\":\"1\",\"parmSort\":1,\"parmCatelog\":\"输入参数\",\"message\":null,\"selectItems\":[]},{\"processId\":null,\"standId\":\"e282559d-30b1-4988-bfa1-f6f6bce2e9d7\",\"standPath\":\"MOM->集箱->筒身->磨平环缝及修磨探伤面(A)\",\"parmCode\":\"XLSL\",\"parmName\":\"下料数量(XLSL:mm)\",\"parmValue\":\"1\",\"parmSort\":1,\"parmCatelog\":\"输入参数\",\"message\":null,\"selectItems\":[]}]";
//        List<Map<String, Object>> mapList = (List<Map<String, Object>>) JSONUtils
//                .readJson2ListFormat(returnDate, List.class, Map.class, "yyyy-mm-dd hh24:mm:ss");
//        System.out.println(mapList);


    }

}
