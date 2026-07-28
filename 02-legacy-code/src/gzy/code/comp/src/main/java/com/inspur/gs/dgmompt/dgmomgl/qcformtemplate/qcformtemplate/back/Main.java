package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.DetectionItem;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling.Weld104DispatchQcDetailSubVo;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling.Weld104DispatchQcDetailVo;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling.Weld104DispatchQcVo;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * @author guozy
 * @title: Main
 * @projectName code
 * @Description TODO
 * @date 2025年02月19日 12:18
 */
public class Main {
    private static final Pattern P = Pattern.compile(
            "^\\s*([A-Za-z]+)?(\\d+)\\s*(?:-\\s*([A-Za-z]+)?(\\d+))?\\s*$");

    public static List<String> expandToList(String s) {
        List<String> out = new ArrayList<>();
        if (s == null || s.trim().isEmpty()) {
            return out; // null 或空字符串返回空列表
        }
        Matcher m = P.matcher(s.trim());
        if (!m.matches()) {
            throw new IllegalArgumentException("格式不正确，示例：K229-230 或 K185");
        }

        String leftPrefix = m.group(1) != null ? m.group(1) : "";
        String leftNumStr = m.group(2);
        String rightPrefix = m.group(3);
        String rightNumStr = m.group(4);

        if (rightNumStr == null) {
            // 单个编号
            out.add(leftPrefix + leftNumStr);
            return out;
        }

        if (rightPrefix == null) rightPrefix = leftPrefix;
        if (!leftPrefix.equals(rightPrefix)) {
            throw new IllegalArgumentException("两端前缀不一致：" + leftPrefix + " vs " + rightPrefix);
        }

        int start = Integer.parseInt(leftNumStr);
        int end = Integer.parseInt(rightNumStr);
        int width = Math.max(leftNumStr.length(), rightNumStr.length()); // 保留位数

        if (start <= end) {
            for (int i = start; i <= end; i++) {
                out.add(leftPrefix + String.format("%0" + width + "d", i));
            }
        } else {
            for (int i = start; i >= end; i--) {
                out.add(leftPrefix + String.format("%0" + width + "d", i));
            }
        }
        return out;
    }

    public static void main(String[] args) {
        String s = "333";
        String s2 = s;
        s = s.substring(1, 2);
        System.out.println(s2);
//        System.out.println(expandToList("K229-230")); // [K229, K230]
//        System.out.println(expandToList("K185"));     // [K185]
//        System.out.println(expandToList(""));         // []
//        System.out.println(expandToList(null));       // []
//        System.out.println("1#".split(",")[0]);

        /*List<DetectionItem> detectionItems = DetectionItem.parseLine("100%UT+100%MT");
        System.out.println(detectionItems);*/
        /*Weld104DispatchQcVo weld104DispatchQcVo = new Weld104DispatchQcVo();
        String percentDesc = "100%RT+100%MT";
        String nodeName = "热处理前";
        List<Weld104DispatchQcDetailSubVo> weld104DispatchQcDetailSubVos = new ArrayList<>();
        // D822010001,11,MT检查,dee1a98e-705e-4ff5-a8b4-011c1e0e7c67
        //D822010003,12,UT检查,6ee2ba43-7440-4a36-99f5-dce6538d8015
        //D822010008,14,射线检测,03692815-0eee-4a8c-95c4-bd612da9b34f
        //D822010001,20,MT检查,a013e3f9-ea65-4b47-b0db-311131c96ef9
        //D822010001,35,MT检查,116e2cd0-1c45-49e7-aed0-ae74106fdfb6
        //D822010006,37,PAUT检查,cdaedbf4-3a07-4b8d-b02e-a0fe597506a5
        //D822010001,45,MT检查,25b07045-0b20-4f91-a9e3-97404a4330b0
        Weld104DispatchQcDetailSubVo vo1 = new Weld104DispatchQcDetailSubVo("11","MT检查","D822010001","dee1a98e-705e-4ff5-a8b4-011c1e0e7c67");
        Weld104DispatchQcDetailSubVo vo2 = new Weld104DispatchQcDetailSubVo("12","UT检查","D822010003","6ee2ba43-7440-4a36-99f5-dce6538d8015");
        Weld104DispatchQcDetailSubVo vo3 = new Weld104DispatchQcDetailSubVo("14","射线检测","D822010008","03692815-0eee-4a8c-95c4-bd612da9b34f");
        Weld104DispatchQcDetailSubVo vo4 = new Weld104DispatchQcDetailSubVo("20","MT检查","D822010001","a013e3f9-ea65-4b47-b0db-311131c96ef9");
        Weld104DispatchQcDetailSubVo vo5 = new Weld104DispatchQcDetailSubVo("35","MT检查","D822010001","116e2cd0-1c45-49e7-aed0-ae74106fdfb6");
        Weld104DispatchQcDetailSubVo vo6 = new Weld104DispatchQcDetailSubVo("37","PAUT检查","D822010006","cdaedbf4-3a07-4b8d-b02e-a0fe597506a5");
        Weld104DispatchQcDetailSubVo vo7 = new Weld104DispatchQcDetailSubVo("45","MT检查","D822010001","25b07045-0b20-4f91-a9e3-97404a4330b0");
        weld104DispatchQcDetailSubVos.add(vo1);
        weld104DispatchQcDetailSubVos.add(vo2);
        weld104DispatchQcDetailSubVos.add(vo3);
        weld104DispatchQcDetailSubVos.add(vo4);
        weld104DispatchQcDetailSubVos.add(vo5);
        weld104DispatchQcDetailSubVos.add(vo6);
        weld104DispatchQcDetailSubVos.add(vo7);
        buildDetails(weld104DispatchQcVo,percentDesc,nodeName,weld104DispatchQcDetailSubVos);*/
    }

    public static void buildDetails(Weld104DispatchQcVo weld104DispatchQcVo, String percentDesc, String nodeName, List<Weld104DispatchQcDetailSubVo> weld104DispatchQcDetailSubVos) {
        List<DetectionItem> detectionItems = DetectionItem.parseLine(percentDesc);
        List<Weld104DispatchQcDetailVo> weld104DispatchQcDetailVos = new ArrayList<>();
        for (DetectionItem detectionItem : detectionItems) {
            String name = detectionItem.getName();
            int percent = detectionItem.getPercent();
            if (percent > 0) {
                Weld104DispatchQcDetailVo wdqdv = new Weld104DispatchQcDetailVo();
                wdqdv.setFlawNode(nodeName);
                wdqdv.setFlawType(name);
                wdqdv.setSamplingProportion(percent);
                if (!weld104DispatchQcDetailSubVos.isEmpty()) {
                    wdqdv.setSubDispatchOrders(weld104DispatchQcDetailSubVos.stream()
                            .sorted(Comparator
                                    // 1️⃣ 包含 name 的排在前面
                                    .comparing((Weld104DispatchQcDetailSubVo vo) -> !vo.getProcessName().contains(name))
                                    // 2️⃣ 如果都包含或都不包含，则按 processSerialnumber 升序排序
                                    .thenComparing(vo -> vo.getProcessSerialnumber() == null ? Integer.MAX_VALUE : Integer.parseInt(vo.getProcessSerialnumber()))
                            )
                            .collect(Collectors.toList()));
                }
                weld104DispatchQcDetailVos.add(wdqdv);
            }
        }
        weld104DispatchQcVo.setWeldNodeTypes(weld104DispatchQcDetailVos);
    }
}
