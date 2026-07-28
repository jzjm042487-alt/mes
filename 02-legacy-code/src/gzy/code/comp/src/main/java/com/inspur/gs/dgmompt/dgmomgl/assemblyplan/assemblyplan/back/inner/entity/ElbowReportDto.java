package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: AssemblyPlan
 * @projectName code
 * @date 2023年11月13日 19:27
 */
@Data
public class ElbowReportDto {
    /**
     * 弯管计划ID
     */
    private String elbowClassPlanId;
    private String momNos;
    private String momSpellingId;
    private Integer reportNum;
    /**
     * 线边库IDS
     */
    private List<String> xbkIds;
    /**
     * 报工人员
     */
    private List<ReportWorker> reportWorkers;
}
