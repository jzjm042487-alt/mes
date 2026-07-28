package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import lombok.Data;

import java.util.Date;

/**
 * @author guozy
 * @title: QcTask
 * @projectName code
 * @Description TODO
 * @date 2023年10月28日 10:55
 */
@Data
public class QcTaskDetection {
    /**
     * id
     */
    private String id;
    /**
     * 当前执行人
     */
    private String currentWorker;
    /**
     * 焊缝编号
     */
    private String weldCode;
    /**
     * 任务状态(任务状态-0:待报检,1:已报检,2:已派工,3:录入已完工,4:评片已完工)
     */
    private String taskStatus;
    /**
     * 是否合格(0: 合格,1: 不合格,2:未检 ,)
     */
    private String qualified;
    /**
     * scada报工 1:是
     */
    private String scadaReport;
    /**
     * 在制品ID
     */
    private String zzpId;
    /**
     * scada探伤时间
     */
    private Date scadaReportDate;
}
