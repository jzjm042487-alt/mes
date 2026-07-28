package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.shiftHandoverRecord.entity;

import lombok.Data;

/**
 * 交接班记录
 *
 * @author LJ
 * @date 2026/5/26
 */
@Data
public class ShiftHandoverRecord {
    private String id;
    /** 现场实际情况 */
    private String momActualSituation;
    private String momCreateEditCreatedBy;
    private String momCreateEditCreatedById;
    private String momCreateEditCreatedOn;
    private String momCreateEditLastChangedBy;
    private String momCreateEditLastChangedById;
    private String momCreateEditLastChangedOn;
    /** 数据状态 */
    private String momDataState;
    /** 交接班日期 */
    private String momHandoverDate;
    /** 是否有问题 */
    private String momIssue;
    /** 问题内容 */
    private String momIssueContent;
    /** 问题回复 */
    private String momIssueResponse;
    /** 班组 */
    private String momJobGroup;
    /** 工号 */
    private String momJobNumber;
    /** 是否弃用 */
    private String momLsAbandon;
    /** 班次 */
    private String momShift;
    /** 提交日期 */
    private String momSubmitDate;
    /** 上传人 */
    private String momUploader;
    /** 上传时间 */
    private String momUploadTime;
    private String version;
    /** 车间id */
    private String workShopLd;
}
