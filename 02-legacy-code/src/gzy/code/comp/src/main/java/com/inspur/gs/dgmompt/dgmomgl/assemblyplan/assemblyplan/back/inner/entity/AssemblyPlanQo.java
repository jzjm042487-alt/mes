package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.BaseCommonEntity;
import lombok.Data;

/**
 * @author guozy
 * @title: AssemblyPlan
 * @projectName code
 * @Description TODO
 * @date 2023年11月13日 19:27
 */
@Data
public class AssemblyPlanQo extends BaseCommonEntity {
    /**
     * 产线ID
     */
    private String lineId;
    /**
     * 日期(yyyy-MM)
     */
    private String dateMonthly;
}
