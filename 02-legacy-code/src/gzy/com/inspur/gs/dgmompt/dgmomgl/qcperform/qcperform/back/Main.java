package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back;

import jodd.util.StringUtil;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.stream.Collectors;

/**
 * @author guozy
 * @title: Main
 * @projectName code
 * @Description TODO
 * @date 2023年12月11日 22:29
 */
public class Main {
    public static void main(String[] args) {
        /*List<String> ids = Arrays.asList("yyy");
        String sql = "select tir.QCITEMNAME as projectName,LISTAGG(tir.QCGROUPNAME,',') within GROUP (ORDER BY tir.QCGROUPNAME) as projectGroupName,LISTAGG(tir.QCRESULT,',') within GROUP (ORDER BY tir.QCRESULT) as qcResult from DGMOMPTWELDQCTASK qt,DGMOMPTWELDSLICEBIT wb,DGMOMPTQCTYPEINRESULT tir where qt.id = wb.WELDQCTASKID and wb.id = tir.QCRELATIONID and qt.id in ("+ conversionDataForIn(String.join(",",ids)) +") group by tir.QCITEMNAME";
        List<QcReportDetail> qcReportDetails = null;
        try {
            qcReportDetails = JDBCUtils.getForList(JDBCUtils.getConnection(),QcReportDetail.class,sql);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        System.out.println(qcReportDetails);*/
//        System.out.println(FlawType.RT.name().equals("RT"));
        /*String id = "123";
        String id1 = "123,456";
        Arrays.stream(id.split(",")).forEach(System.out::println);
        System.out.println("------------------------");
        Arrays.stream(id1.split(",")).forEach(System.out::println);*/
        /*BakingMainList bakingMainList = new BakingMainList();
        bakingMainList.setInventoryId("123");
        bakingMainList.setDryingMachineId("123");
        bakingMainList.setYkrwId("123");
        bakingMainList.setYkrwmxId("123");
        bakingMainList.setWareHouseId("123");
        bakingMainList.setPositionId("123");
        bakingMainList.setReservoirAreaId("123");
        boolean anyBlank = StringUtils.isAnyBlank(bakingMainList.getInventoryId(),
                bakingMainList.getPositionId(), bakingMainList.getDryingMachineId(), bakingMainList.getYkrwId()
                , bakingMainList.getYkrwmxId(), bakingMainList.getWareHouseId(), bakingMainList.getReservoirAreaId()
        );
        System.out.println(anyBlank);*/
        /*LocalDateTime parse = LocalDateTime.parse("2024-10-10 16:00:00", DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        System.out.println(Date.from(parse.atZone(ZoneId.systemDefault()).toInstant()));*/

        /*List<String> ids = Arrays.asList("a", "b", "c");
        String collect = ids.stream().map(x -> "'" + x + "'").collect(Collectors.joining(","));
        System.out.println(collect);*/
        /*System.out.println("1".equals(null));
        OptionType optionType = OptionType.ExecuteSql;
        System.out.println(OptionType.ExecuteSql.equals(optionType));
        System.out.println(OptionType.ExecuteBql.equals(optionType));*/

        /*System.out.println(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));*/

        /*String fileName = FilesUtils.headerByExtension(FilenameUtils.getExtension("微信视频2025-10-23_102905_422.mp4"));
        System.out.println(fileName);*/
        //焊丝\ER55-B2\φ1.2
       /* String wlmc = "焊丝\\ER55-B2\\φ1.2";
        String[] split = wlmc.split("\\\\");*/

        /*Date d = new Date();

        String dd = LocalDateTime.ofInstant(d.toInstant(), ZoneId.systemDefault()).format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        System.out.println(dd);*/
        /*int i = 10;
        for (int i1 = 0; i1 < i; i1++) {
            String codeT = new Random()
                    .ints(0, 10)
                    .distinct()
                    .limit(6)
                    .collect(StringBuilder::new,
                            StringBuilder::append,
                            StringBuilder::append)
                    .toString();
            System.out.println(codeT);

        }*/

        try {
            throw new RuntimeException(".......3333");
        }catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }

    public static String conversionDataForIn(String ids) {

        if (StringUtils.isEmpty(ids)) {
            return "";
        }

        StringBuilder argFieldCondition = new StringBuilder("");

        String[] tempStr = ids.split(",");
        // 异常情况
        if (tempStr.length < 0) {

            return "";
        }
        tempStr = distinctArr(tempStr);
        for (int i = 0; i < tempStr.length; i++) {

            if (!StringUtil.isEmpty(tempStr[i])) {
                argFieldCondition.append("'" + tempStr[i] + "',");
            }
        }

        if (argFieldCondition != null && argFieldCondition.length() > 0 && !"".equals(argFieldCondition.toString())) {
            argFieldCondition.deleteCharAt(argFieldCondition.length() - 1);
        }
        return argFieldCondition.toString();
    }

    private static String[] distinctArr(String[] tempStr) {
        String[] r = {};
        return Arrays.stream(tempStr).distinct().collect(Collectors.toList()).toArray(r);
    }
}
