package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.inner;

import lombok.Data;

/**
 * @author guozy
 * @title: AssemblyPlan
 * @projectName code
 * @Description TODO
 * @date 2023年11月13日 19:27
 */
@Data
public class AssemblyPlanOrder {
    /**
     * 零件订单ID
     */
    private String componentOrderId;
    /**
     * 日排产量
     */
    private Integer dailyDischargeNum;
}
