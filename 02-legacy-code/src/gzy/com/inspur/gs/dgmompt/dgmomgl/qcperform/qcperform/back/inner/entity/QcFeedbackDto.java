package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import lombok.Data;

import java.util.List;

/**
 * 完工特殊检查dto
 *
 * @author guozy
 * @date 2023年10月27日 23:48
 */
@Data
public class QcFeedbackDto {
    /**
     * 任务ID
     */
    private String weldQcTaskId;
    /**
     * 反馈列表
     */
    private List<QcFeedback> qcFeedbacks;
}
