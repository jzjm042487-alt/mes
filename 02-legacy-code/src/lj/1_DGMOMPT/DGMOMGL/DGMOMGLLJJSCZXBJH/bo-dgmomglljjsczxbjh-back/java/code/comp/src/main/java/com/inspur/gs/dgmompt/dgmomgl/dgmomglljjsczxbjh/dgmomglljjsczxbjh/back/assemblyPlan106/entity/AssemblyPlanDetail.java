package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyPlan106.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2025/3/25$
 * @see
 */
@Data
public class AssemblyPlanDetail {
    private String id;
    private String reportStatus;//报工状态-0: 未报工,1: 已报工,2: 已完工,11: 已暂停
    private String processSerialNumber;//工序序号
    private String processNo;//工序编码
    private String processName;//工序名称
    private String processContent;//工序内容
    private BigDecimal singleManHour;//单件工时
    private BigDecimal momDesignQuantity;//设计数量
    private BigDecimal momPlanQuantity;//已计划量
}
