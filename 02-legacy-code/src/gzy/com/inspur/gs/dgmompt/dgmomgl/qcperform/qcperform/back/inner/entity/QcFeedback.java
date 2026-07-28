package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 完工特殊检查dto
 *
 * @author guozy
 * @date 2023年10月27日 23:48
 */
@Data
public class QcFeedback {
    /**
     * id
     */
    private String id;
    /**
     * 任务ID
     */
    private String weldQcTaskId;
    /**
     * 反馈内容
     */
    private String feedbackText;
    /**
     * 用户名称
     */
    private String userName;
    /**
     *图片1
     */
    private String img01;
    /**
     *图片2
     */
    private String img02;
    /**
     *图片3
     */
    private String img03;
    /**
     *图片4
     */
    private String img04;
    /**
     *图片5
     */
    private String img05;
    /**
     *0:反馈,1:检测退回
     */
    private String fbType;
    /**
     * 反馈时间
     */
    private String feedbackDate;
    private String zfm;
    private String qcResult;
    private String gph;
    private Integer qcNum;
    private Integer defectNum;
    private BigDecimal defectCount;
    private Integer repairCount;
    private BigDecimal defectLength;
}
