package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.qcTask;

import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: QcTask
 * @date 2023年10月28日 10:55
 */
@Data
public class QcTaskPlanQo {
    private String planType;
    private List<QcTaskPlan> tableData;

}
