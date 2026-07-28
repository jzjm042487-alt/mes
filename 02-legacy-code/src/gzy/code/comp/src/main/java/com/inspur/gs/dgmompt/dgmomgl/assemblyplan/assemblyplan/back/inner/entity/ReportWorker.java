package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: AssemblyPlan
 * @projectName code
 * @Description TODO
 * @date 2023年11月13日 19:27
 */
@Data
public class ReportWorker {
    /**
     * 班组ID
     */
    private String teamId;
    /**
     * 报工人ID
     */
    private String reportWorkerId;
    /**
     * 分工量
     */
    private BigDecimal reportNum;
}
