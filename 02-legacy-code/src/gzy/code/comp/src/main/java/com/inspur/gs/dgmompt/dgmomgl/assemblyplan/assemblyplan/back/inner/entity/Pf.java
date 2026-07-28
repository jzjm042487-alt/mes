package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: AssemblyPlan
 * @projectName code
 * @Description 拼法主表
 * @date 2023年11月13日 19:27
 */
@Data
public class Pf {
    private String id;
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer momRootNumber;
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer momScheduledProduction;
}
