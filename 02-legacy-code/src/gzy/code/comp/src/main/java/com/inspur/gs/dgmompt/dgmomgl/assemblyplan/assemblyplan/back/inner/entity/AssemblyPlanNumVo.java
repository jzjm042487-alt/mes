package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.ConversionRule;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author guozy
 * @title: AssemblyPlan
 * @projectName code
 * @Description TODO
 * @date 2023年11月13日 19:27
 */
@Data
public class AssemblyPlanNumVo {
    /**
     * 日期(yyyy-MM-dd)
     */
    @TypeConversion(source = Date.class,target = String.class)
    private String dateMonthly;
    /**
     * 已计划数
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer planNum;
}
