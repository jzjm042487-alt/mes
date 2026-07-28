package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.inspur.edp.cef.entity.dependenceTemp.Pagination;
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
public class QcWeldPipeTaskParam {
    /**
     * 分页参数
     */
    private Pagination pagination;
    /**
     * 任务状态(任务状态-0:待报检,1:已报检,2:已派工,3:录入已完工,4:评片已完
     */
    private String taskStatus;
    private String id;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partDrawingNumber;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 所有头尾码
     */
    private String allCode;
    /**
     * 是否合格(0:合格,1:不合格)
     */
    private String qualified;
    /**
     * 是否探伤(0:否,1:是)
     */
    private String hasFlawDetection;
    private Integer weldsTotal;
    private String qcFormTemplateId;
    private String qcFormTemplateName;
    private String assemblyBatchNo;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date htBeginTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date htEndTime;
    private String htFurnaceNumber;
    private String packageNo;
    private Boolean nonNullPackageNo = true;
    private Boolean approvalHt = false;
}
