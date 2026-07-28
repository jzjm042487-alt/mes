package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.text.ParseException;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * @author guozy
 * @title: Main
 * @projectName code
 * @Description TODO
 * @date 2023年07月27日 20:54
 */
public class Main {
    private static Logger logger = LoggerFactory.getLogger(Main.class);
    public static final String appKey = "controlApi";
    public static final String appSecret = "0571c586df89b45571c2a9e";
    public static final String account = "mom";
    public static final String ClientId = "com.dec.mfg.mom";
    public static final String OperationCode = "com.dec.mfg.mdc.controlApi.productionTaskSave";
    private static final String COMMA_SYMBOL = ",";
    private static final String ASTERISK = "*";
    private static final String PLUS_SYMBOL = "\\+";
    private static final String HORIZONTAL_LINE = "-";
    private static final String ZH_CN_HORIZONTAL_LINE = "——";

    public static void main(String[] args) throws ParseException {
        /*List<String> ids = Arrays.asList("111", "222", "333");
        System.out.println(getInParameter(ids, "t.gid"));*/
        /*String s = "112312-1-11";
        System.out.println(s.substring(0,s.lastIndexOf("-")));*/
        /*Float i = 1111.1111f;
        Float x = 2211.2222f;
        System.out.println(i + x);*/
        /*DateTimeFormatter fmt = new DateTimeFormatterBuilder()
                .appendPattern("yyyy-MM-dd")
                .parseDefaulting(ChronoField.DAY_OF_MONTH, 1)
                .toFormatter();
        LocalDate dt = LocalDate.parse("2020-04-09", fmt);
        System.out.println(dt.getYear());
        System.out.println((dt.getMonthValue()-1)/3 + 1);
        System.out.println(dt.getMonthValue());*/

        /*String theDigits = CharMatcher.inRange('0', '9').retainFrom("No5");
        System.out.println(theDigits);*/

/*
        PartOrder partOrder = new PartOrder();
        Type genericType = partOrder.getClass().getDeclaredFields()[1].getGenericType();
        Class d = (Class)genericType;
        System.out.println(d);
        System.out.println(genericType.getTypeName());
        System.out.println(genericType.getClass());*/
        /*long timestamp = new Date().getTime() / 1000L;
        String accessToken = SM3Utils.encrypt(appKey + account + appSecret + timestamp);
        System.out.println(timestamp);
        System.out.println(accessToken);*/

        /*Date date = DateUtils.parseDate("2023-11-27 17:30:30", "yyyy-MM-dd HH:mm:ss");
        System.out.println(date);*/

        /*DateTimeFormatter fmt = new DateTimeFormatterBuilder()
                .appendPattern("yyyy-MM")
                .parseDefaulting(ChronoField.DAY_OF_MONTH, 1)
                .toFormatter();
        String format = LocalDate.now().format(fmt);
        System.out.println(format);*/
        /*Set<String> jobNumbers = new HashSet<>();
        jobNumbers.add("123");
        Set<String> partsDrawingNumbers = new HashSet<>();
        partsDrawingNumbers.add("345MX");
        String jobNumbersLike = jobNumbers.stream().collect(Collectors.joining("%"));
        String partsDrawingNumbersLike = partsDrawingNumbers.stream().collect(Collectors.joining("%"));
        System.out.println("%" + jobNumbersLike + "%" + partsDrawingNumbersLike + "%");*/
//        String apsResultsLog = "[{\"batchComponentOrderId\":\"98f97422-409a-4a36-aa80-caa5b0d185c7\",\"cuttingWayId\":\"346506a0-1828-4963-8096-5cf623ce3814\",\"dispatchNumber\":245,\"groupNo\":1,\"planDate\":\"2023-12-24\",\"planEndDate\":\"2023-12-24\",\"productionLineId\":\"b63b0ba6-c57f-4f80-bca2-13471ee57a58\",\"rawMaterial\":1,\"sequenceNo\":1,\"teamClasses\":\"66a26732-4a49-4915-8374-a64808b1f677\"},{\"batchComponentOrderId\":\"98f97422-409a-4a36-aa80-caa5b0d185c7\",\"cuttingWayId\":\"346506a0-1828-4963-8096-5cf623ce3814\",\"dispatchNumber\":252,\"groupNo\":1,\"planDate\":\"2023-12-25\",\"planEndDate\":\"2023-12-25\",\"productionLineId\":\"b63b0ba6-c57f-4f80-bca2-13471ee57a58\",\"rawMaterial\":1,\"sequenceNo\":1,\"teamClasses\":\"66a26732-4a49-4915-8374-a64808b1f677\"},{\"batchComponentOrderId\":\"98f97422-409a-4a36-aa80-caa5b0d185c7\",\"cuttingWayId\":\"346506a0-1828-4963-8096-5cf623ce3814\",\"dispatchNumber\":175,\"groupNo\":1,\"planDate\":\"2023-12-26\",\"planEndDate\":\"2023-12-26\",\"productionLineId\":\"b63b0ba6-c57f-4f80-bca2-13471ee57a58\",\"rawMaterial\":1,\"sequenceNo\":1,\"teamClasses\":\"66a26732-4a49-4915-8374-a64808b1f677\"},{\"batchComponentOrderId\":\"98f97422-409a-4a36-aa80-caa5b0d185c7\",\"cuttingWayId\":\"32aaf633-c7ab-4d84-969a-9e61926a306b\",\"dispatchNumber\":4,\"groupNo\":1,\"planDate\":\"2023-12-26\",\"planEndDate\":\"2023-12-26\",\"productionLineId\":\"b63b0ba6-c57f-4f80-bca2-13471ee57a58\",\"rawMaterial\":1,\"sequenceNo\":1,\"teamClasses\":\"66a26732-4a49-4915-8374-a64808b1f677\"},{\"batchComponentOrderId\":\"48153ec1-b3c8-4f93-afab-9667f1633108\",\"cuttingWayId\":\"346506a0-1828-4963-8096-5cf623ce3814\",\"dispatchNumber\":63,\"groupNo\":2,\"planDate\":\"2023-12-26\",\"planEndDate\":\"2023-12-26\",\"productionLineId\":\"b63b0ba6-c57f-4f80-bca2-13471ee57a58\",\"rawMaterial\":1,\"sequenceNo\":2,\"teamClasses\":\"66a26732-4a49-4915-8374-a64808b1f677\"},{\"batchComponentOrderId\":\"48153ec1-b3c8-4f93-afab-9667f1633108\",\"cuttingWayId\":\"346506a0-1828-4963-8096-5cf623ce3814\",\"dispatchNumber\":245,\"groupNo\":1,\"planDate\":\"2023-12-27\",\"planEndDate\":\"2023-12-27\",\"productionLineId\":\"b63b0ba6-c57f-4f80-bca2-13471ee57a58\",\"rawMaterial\":1,\"sequenceNo\":1,\"teamClasses\":\"66a26732-4a49-4915-8374-a64808b1f677\"},{\"batchComponentOrderId\":\"48153ec1-b3c8-4f93-afab-9667f1633108\",\"cuttingWayId\":\"346506a0-1828-4963-8096-5cf623ce3814\",\"dispatchNumber\":245,\"groupNo\":1,\"planDate\":\"2023-12-28\",\"planEndDate\":\"2023-12-28\",\"productionLineId\":\"b63b0ba6-c57f-4f80-bca2-13471ee57a58\",\"rawMaterial\":1,\"sequenceNo\":1,\"teamClasses\":\"66a26732-4a49-4915-8374-a64808b1f677\"},{\"batchComponentOrderId\":\"48153ec1-b3c8-4f93-afab-9667f1633108\",\"cuttingWayId\":\"346506a0-1828-4963-8096-5cf623ce3814\",\"dispatchNumber\":119,\"groupNo\":1,\"planDate\":\"2023-12-29\",\"planEndDate\":\"2023-12-29\",\"productionLineId\":\"b63b0ba6-c57f-4f80-bca2-13471ee57a58\",\"rawMaterial\":1,\"sequenceNo\":1,\"teamClasses\":\"66a26732-4a49-4915-8374-a64808b1f677\"},{\"batchComponentOrderId\":\"48153ec1-b3c8-4f93-afab-9667f1633108\",\"cuttingWayId\":\"32aaf633-c7ab-4d84-969a-9e61926a306b\",\"dispatchNumber\":4,\"groupNo\":1,\"planDate\":\"2023-12-29\",\"planEndDate\":\"2023-12-29\",\"productionLineId\":\"b63b0ba6-c57f-4f80-bca2-13471ee57a58\",\"rawMaterial\":1,\"sequenceNo\":1,\"teamClasses\":\"66a26732-4a49-4915-8374-a64808b1f677\"},{\"batchComponentOrderId\":\"17825d08-ee98-4d74-b17d-76b6f034c313\",\"cuttingWayId\":\"096d42c3-6523-420f-bb68-5b2092e9dd3b\",\"dispatchNumber\":28,\"groupNo\":2,\"planDate\":\"2023-12-29\",\"planEndDate\":\"2023-12-29\",\"productionLineId\":\"b63b0ba6-c57f-4f80-bca2-13471ee57a58\",\"rawMaterial\":1,\"sequenceNo\":2,\"teamClasses\":\"66a26732-4a49-4915-8374-a64808b1f677\"},{\"batchComponentOrderId\":\"17825d08-ee98-4d74-b17d-76b6f034c313\",\"cuttingWayId\":\"b7611d06-78b9-40c7-bd6b-69b738b9b8c6\",\"dispatchNumber\":8,\"groupNo\":2,\"planDate\":\"2023-12-29\",\"planEndDate\":\"2023-12-29\",\"productionLineId\":\"b63b0ba6-c57f-4f80-bca2-13471ee57a58\",\"rawMaterial\":1,\"sequenceNo\":2,\"teamClasses\":\"66a26732-4a49-4915-8374-a64808b1f677\"},{\"batchComponentOrderId\":\"6279e4b0-c276-4a40-840c-3fc073186890\",\"cuttingWayId\":\"096d42c3-6523-420f-bb68-5b2092e9dd3b\",\"dispatchNumber\":28,\"groupNo\":3,\"planDate\":\"2023-12-29\",\"planEndDate\":\"2023-12-29\",\"productionLineId\":\"b63b0ba6-c57f-4f80-bca2-13471ee57a58\",\"rawMaterial\":1,\"sequenceNo\":3,\"teamClasses\":\"66a26732-4a49-4915-8374-a64808b1f677\"},{\"batchComponentOrderId\":\"6279e4b0-c276-4a40-840c-3fc073186890\",\"cuttingWayId\":\"b7611d06-78b9-40c7-bd6b-69b738b9b8c6\",\"dispatchNumber\":8,\"groupNo\":3,\"planDate\":\"2023-12-29\",\"planEndDate\":\"2023-12-29\",\"productionLineId\":\"b63b0ba6-c57f-4f80-bca2-13471ee57a58\",\"rawMaterial\":1,\"sequenceNo\":3,\"teamClasses\":\"66a26732-4a49-4915-8374-a64808b1f677\"}]";
        /*int interval = 3000;
        if (apsResultsLog.length() < interval) {
            System.out.println(apsResultsLog);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        while (true) {
            String subResultLog = apsResultsLog.substring(0, interval);
            stringBuilder.append("to_blob(");
            stringBuilder.append("'"+ subResultLog +"'");
            stringBuilder.append(") || ");
            apsResultsLog = apsResultsLog.substring(interval);
            if (apsResultsLog.length() < interval) {
                stringBuilder.append("'"+ apsResultsLog +"'");
                break;
            }
        }
        System.out.println(stringBuilder);*/
        /*int interval = 2000;

        String regex = "(?<=\\G.{" + interval + "})";
        String[] split = apsResultsLog.split(regex);
        StringBuilder stringBuilder = new StringBuilder();
        Arrays.stream(split).forEach(s -> stringBuilder.append("to_blob(" + "'"+ s +"'" + ") || "));
        System.out.println(stringBuilder.substring(0,stringBuilder.length() - 3));*/

        /*BigDecimal total = new BigDecimal("20");
        BigDecimal per = new BigDecimal("100");
        BigDecimal divide = per.divide(total,2,BigDecimal.ROUND_DOWN).setScale(2, BigDecimal.ROUND_DOWN);
        BigDecimal remainder = per.subtract(divide.multiply(total)).setScale(2, BigDecimal.ROUND_DOWN);
        System.out.println(divide);
        System.out.println(remainder);
        if (remainder.compareTo(BigDecimal.ZERO) > 0) {
            System.out.println(divide.add(remainder));
        }*/
        /*ElbowClassPlan elbowClassPlan = new ElbowClassPlan();
        List<ElbowClassPlan> elbowClassPlans = new ArrayList<>();
        //2598.56,"{""Bending_point"":""225"",""Length"":""141"",""Bending_angle"":""45""},{""Bending_point"":""634"",""Length"":""189"",""Bending_angle"":""60.1""},{""Bending_point"":""1074"",""Length"":""143"",""Bending_angle"":""45.6""}"
        //586.90,
        //8216.79,"{""Bending_point"":""825"",""Length"":""173"",""Bending_angle"":""55""},{""Bending_point"":""4187"",""Length"":""388"",""Bending_angle"":""125""}"
        //10775.50,
        //11775.50,
        //200.00,
        ElbowClassPlan e1 = new ElbowClassPlan();
        e1.setLength("2598.56");
        e1.setElbowContent("{\"Bending_point\":\"225\",\"Length\":\"141\",\"Bending_angle\":\"45\"},{\"Bending_point\":\"634\",\"Length\":\"189\",\"Bending_angle\":\"60.1\"},{\"Bending_point\":\"1074\",\"Length\":\"143\",\"Bending_angle\":\"45.6\"}");
        ElbowClassPlan e2 = new ElbowClassPlan();
        e2.setLength("586.90");
        e2.setElbowContent(null);
        ElbowClassPlan e3 = new ElbowClassPlan();
        e3.setLength("8216.79");
        e3.setElbowContent("{\"Bending_point\":\"825\",\"Length\":\"173\",\"Bending_angle\":\"55\"},{\"Bending_point\":\"4187\",\"Length\":\"388\",\"Bending_angle\":\"125\"}");
        ElbowClassPlan e4 = new ElbowClassPlan();
        e4.setLength("10775.50");
        e4.setElbowContent(null);
        ElbowClassPlan e5 = new ElbowClassPlan();
        e5.setLength("11775.50");
        e5.setElbowContent(null);
        ElbowClassPlan e6 = new ElbowClassPlan();
        e6.setLength("200.00");
        e6.setElbowContent(null);
        elbowClassPlans.add(e1);
        elbowClassPlans.add(e2);
        elbowClassPlans.add(e3);
        elbowClassPlans.add(e4);
        elbowClassPlans.add(e5);
        elbowClassPlans.add(e6);


        double len = 0;
        StringBuilder ec = new StringBuilder();
        ec.append("[");
        for (int i = 0; i < elbowClassPlans.size(); i++) {
            ElbowClassPlan ecp = elbowClassPlans.get(i);
            String elbowContentStr = ecp.getElbowContent();
            String length = ecp.getLength();
            len += Double.parseDouble(org.apache.commons.lang3.StringUtils.isNotEmpty(length) ? length : "0");
            if (org.apache.commons.lang3.StringUtils.isNotEmpty(elbowContentStr)) {
                if (i != 0) {
                    elbowContentStr = "[" + elbowContentStr + "]";
                    List<ElbowContent> elbowContents = JSON.parseArray(elbowContentStr, ElbowContent.class);
                    for (ElbowContent elbowContent : elbowContents) {
                        String bending_point = elbowContent.getBending_point();
                        double bp = Double.parseDouble(org.apache.commons.lang3.StringUtils.isNotEmpty(bending_point) ? bending_point : "0");
                        elbowContent.setBending_point(String.valueOf(bp + len));
                    }
                    String s = JSON.toJSONString(elbowContents);
                    elbowContentStr = s.substring(1,s.length() -1);
                }
                ec.append(elbowContentStr).append(",");
            }
        }
        elbowClassPlan.setLength(String.valueOf(len));
        elbowClassPlan.setElbowContent(ec.substring(0,ec.length() -1) + "]");
        System.out.println(elbowClassPlan);*/
        /*String s = "-4*10,5，fa";
        s = s.replaceAll("\\，", ",");
        System.out.println(s);*/

        /*List<String> ss = new ArrayList<>();
        ss.add(null);
        ss.add(null);
        ss.add(null);
        ss.add(null);
        ss.add(null);
        System.out.println(ss);*/
//        String s = CharMatcher.inRange('0', '9').retainFrom("---");


        /*String ss = "-3-*10";
        if (ss.contains("*")) {
            String[] split = ss.split("\\*");
            System.out.println(split[1]);
        }*/
        /*String partsDrawingNumber = "192B1122MX";

        partsDrawingNumber = partsDrawingNumber.substring(0, partsDrawingNumber.length() - 2);
        System.out.println(partsDrawingNumber);*/
        //φ45×10 57x4
        /*String spec = "φ38.1×7.5内".replaceAll("φ", "").replaceAll("Φ", "");
        ;
        String[] split = spec.replaceAll("×", "x").split("x");
        if (split.length == 2) {
            System.out.println(new BigDecimal(split[0]));
            System.out.println(new BigDecimal(split[1]));
        }*/
        /*Stream<String> gnsStm = Stream.of("".split(","));
        Stream<String> newGnsStm = Stream.of("2,3,4".split(","));
        String finalGroupNames = Stream.concat(gnsStm, newGnsStm).distinct().collect(Collectors.joining(","));
        System.out.println(finalGroupNames);*/
        /*HttpClientResult httpClientResult = new HttpClientResult();
        httpClientResult.setCode(200);
        httpClientResult.setContent("The request is time out!");

        logger.error("响应结果:{}", httpClientResult);
        JSONObject parse = (JSONObject) JSON.parse(httpClientResult.getContent());
        if (httpClientResult.getCode() != 200) {
            logger.error("url:{},接口异常:{}", "xxxx",httpClientResult);
            throw new RuntimeException("接口异常: " + JSON.toJSONString(parse.get("content")));
        }*/


        //R118.5（对应的弯头数）/R86（对应的弯头数量）
        /*String bend = "R130（2）/75（1）";
        bend = bend.replaceAll(" ","").replaceAll("（", "(").replaceAll("）", ")");
        if (org.apache.commons.lang3.StringUtils.countMatches(bend,"(") >= 2
                && org.apache.commons.lang3.StringUtils.countMatches(bend,")") >= 2
                && org.apache.commons.lang3.StringUtils.contains(bend,"/")) {
            String[] split = org.apache.commons.lang3.StringUtils.split(bend, "/");
            for (String s : split) {
                String[] bendAndNum = s.replaceAll("\\)", "").split("\\(");
                for (String s1 : bendAndNum) {
                    System.out.println(s1);
                }
            }
        }*/
        /*int i = 1;
        System.out.println(++i);
        System.out.println(i);
        int x = 1;
        System.out.println(x++);
        System.out.println(x);*/
        //d7a9f75b08551bc25172e2c8e7169474a3b4e585e3aab51e0ff2778eff0b4747
        //d7a9f75b08551bc25172e2c8e7169474a3b4e585e3aab51e0ff2778eff0b4747
        /*long timestamp = new Date().getTime() / 1000L;
        String accessToken = SM3Utils.encrypt(appKey + account + appSecret + 1754465277l);
        String accessToken2 = SM3Utils2.encrypt(appKey + account + appSecret + 1754465277l);
        System.out.println(accessToken);
        System.out.println(accessToken2);*/
        /*LocalDateTime now = LocalDateTime.now();
        String apsDate = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String apsNo = now.format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        System.out.println(apsDate);
        System.out.println(apsNo);*/
        List<String> doIds = Arrays.asList("123", "456");
        String baseDelSql = "select distinct d2.id from DGMOMPTDISPATCHORDER d1 , DGMOMPTDISPATCHORDER d2 where d1.id in (%s) and d1.PARTORDERPLANID = d2.PARTORDERPLANID and d1.momby7 = d2.momby7 and d1.momby7 is not null and d2.momby7 is not null";
        baseDelSql = String.format(baseDelSql, doIds.stream().map(x -> "'" + x + "'").collect(Collectors.joining(",")));
        String updateDoSql = "update DGMOMPTDISPATCHORDER do set do.APSCURRENTNUM = 0,do.PLANSTATUS = '0',do.TEAMPLANFINISHQTY = 0 where do.id in (%s)";
        System.out.println(String.format(updateDoSql, baseDelSql));
    }

    private static <T> Predicate<T> distinctByKey(Function<? super T, Object> keyExtractor) {
        Map<Object, Boolean> map = new ConcurrentHashMap<>();
        return t -> map.putIfAbsent(keyExtractor.apply(t), Boolean.TRUE) == null;
    }

    public static String getInParameter(List list, String parameter)
    {
        if (!list.isEmpty())
        {
            List<String> setList = new ArrayList<String>(0);
            Set set = new HashSet();
            StringBuffer stringBuffer = new StringBuffer();
            for (int i = 1; i <= list.size(); i++)
            {
                set.add("'" + list.get(i - 1) + "'");
                if (i % 900 == 0)
                {// 900为阈值
                    setList.add(StringUtils.join(set.iterator(), ","));
                    set.clear();
                }
            }
            if (!set.isEmpty())
            {
                setList.add(StringUtils.join(set.iterator(), ","));
            }
            stringBuffer.append(setList.get(0));
            for (int j = 1; j < setList.size(); j++)
            {
                stringBuffer.append(") or " + parameter + " in (");
                stringBuffer.append(setList.get(j));
            }
            return stringBuffer.toString();
        } else
        {
            return "''";
        }

    }
}
