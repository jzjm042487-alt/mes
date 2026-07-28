package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author guozy
 * @title: AssemblyPlan
 * @projectName code
 * @date 2023年11月13日 19:27
 */
@Data
public class ReportRecordVo2 {
    /**
     * 批次号
     */
    private String batchNo;
    /**
     * 报工量
     */
    private Integer reportQty;
    /**
     * 报工时间
     */
    private String reportDate;
    /**
     * 详情
     */
    private String detail;
}
