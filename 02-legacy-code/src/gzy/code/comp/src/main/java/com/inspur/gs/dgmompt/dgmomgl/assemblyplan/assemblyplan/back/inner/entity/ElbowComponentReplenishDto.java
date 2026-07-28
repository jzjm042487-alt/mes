package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: 弯管计划补报Vo
 * @projectName code
 * @Description TODO
 * @date 2023年11月13日 19:27
 */
@Data
public class ElbowComponentReplenishDto {
    /**
     * 机焊班计划参数
     */
    private List<ElbowComponentReplenishVo> elbowComponentReplenish;
    /**
     * 报工人员
     */
    private List<ReportWorker> reportWorkers;
}
