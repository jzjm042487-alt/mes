package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.capacitycalculationprocesscomparison.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @DESC
 * @date 2026/4/8$
 * @see
 */
@Data
public class ComparisonDetail {
    //工号
    private String  jobNumber;
    //部件图号
    private String  partsDrawingNumber;
    //零件图号
    private String  componentDrawingNumber;
    //工序名称
    private String  processName;
    //工时
    private BigDecimal totalHssddj;
    //工作天数
    private BigDecimal workingDays;
    //每日工时
    private BigDecimal dailyWorkingHours;
    //作业人数
    private BigDecimal numberOfWorkers;
    //系数1
    private String coefficient1;
    //系数2
    private String coefficient2;
    //系数1
    private String coefficient3;
}
