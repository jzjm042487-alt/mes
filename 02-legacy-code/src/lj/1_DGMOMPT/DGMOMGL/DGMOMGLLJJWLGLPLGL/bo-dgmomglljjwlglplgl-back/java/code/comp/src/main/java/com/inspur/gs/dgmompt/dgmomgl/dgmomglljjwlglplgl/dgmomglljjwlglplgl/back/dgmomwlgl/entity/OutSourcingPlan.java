package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

/**
 * 外协外委计划
 */
@Data
public class OutSourcingPlan {
    private String id;
    /**
     * 平衡单号
     */
    private String balanceorderno;
    /**
     * 完成状态
     */
    private String execstatus;
    /**
     * 发起时间
     */
    private String initiationtime;
    /**
     * 当前版本
     */
    private String upgradedLog;
    private String partsdrawingnumber;
    /**
     * 最新版本
     */
    private String latestVersion;
    private String pdf;
    /**
     * pdfId
     */
    private String pdfId;
    /**
     * 工作状态（来自DGMOMPTOUTSOURCINGDETAIL表）
     */
    private String workStatus;
    /**
     * 附件信息（JSON格式字符串）
     */
    private String attInfo;
    /**
     * 附件信息（解析后的对象，供前端使用）
     */
    private AttachmentInfo attInfoObj;
}
