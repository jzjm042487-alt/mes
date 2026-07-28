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
public class ElbowReportScada {
    /**
     * 计划ID
     */
    private String plan_id;
    private String momSpellingId;
    private String momNos;
    /**
     * 产线ID
     */
    private String line_id;
    private String task_id;
    private String order_id;
    private String part_drawing_no;
    private String part_no;
    /**
     * 报工量
     */
    private Integer num;
    /**
     * 报工人员ID
     */
    private List<String> peportingworkerid;
}
