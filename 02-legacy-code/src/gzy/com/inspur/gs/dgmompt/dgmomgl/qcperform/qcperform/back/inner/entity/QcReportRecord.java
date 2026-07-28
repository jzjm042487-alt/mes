package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import lombok.Data;

import java.util.Date;

/**
 * @author guozy
 * @title: QcReportRecord
 * @projectName code
 * @Description TODO
 * @date 2023年10月29日 14:58
 */
@Data
public class QcReportRecord {
    /**
     * id
     */
    private String id;
    /**
     * 报工人
     */
    private String reportWorker;
    /**
     * 报工人
     */
    private String reportWorkerId;
    /**
     * 报工时间
     */
    private Date reportTime;
    /**
     * 报工类型(1:录入,2:评片)
     */
    private String reportType;
    /**
     * 报工来源ID
     */
    private String reportSourceId;
    /**
     * 任务类型(1:焊缝探伤质检,2:普通质检)
     */
    private String qcTaskType;
}
