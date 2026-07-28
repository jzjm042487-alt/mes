package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.inner;

import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: AssemblyPlan
 * @projectName code
 * @Description TODO
 * @date 2023年11月13日 19:27
 */
@Data
public class AssemblyPlanOrderDto {
    /**
     * 管屏装配排产列表
     */
    private List<AssemblyPlanOrder> assemblyPlanOrders;
    /**
     * 产线、排产日历
     */
    private LineAndDateParam productionLineAndDateRange;
}
