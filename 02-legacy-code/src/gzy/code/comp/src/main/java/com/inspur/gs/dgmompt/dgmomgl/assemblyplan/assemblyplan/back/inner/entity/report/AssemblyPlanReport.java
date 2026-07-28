package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.report;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.ReportWorker;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author guozy
 * @title: AssemblyProcess
 * @projectName code
 * @Description TODO
 * @date 2023年12月05日 16:08
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AssemblyPlanReport {
    /**
     * 装配计划ID
     */
    private String id;
    /**
     * 管屏集合
     */
    private List<AssemblyBatchNoReport> assemblyBatchNo;
    /**
     * 报工人员
     */
    private List<ReportWorker> reportWorkers;
    /**
     * 是否批量报工
     */
    private Boolean batchReport = false;
}
