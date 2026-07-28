package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.problemLedger.entity;

import lombok.Data;

import java.util.List;

/**
 * 问题台账主表
 */
@Data
public class ProblemLedger {
    private String id;
    /** 问题分类 */
    private String momCategory;
    /** 关闭人ID */
    private String momClosePersonId;
    /** 关闭人姓名 */
    private String momClosePersonName;
    /** 关闭说明 */
    private String momCloseReason;
    /** 关闭班组ID */
    private String momCloseTeamId;
    /** 关闭班组名称 */
    private String momCloseTeamName;
    /** 关闭时间 */
    private String momCloseTime;
    private String momCreateEditCreatedBy;
    private String momCreateEditCreatedById;
    private String momCreateEditCreatedOn;
    private String momCreateEditLastChangedBy;
    private String momCreateEditLastChangedById;
    private String momCreateEditLastChangedOn;
    /** 数据状态 */
    private String momDataState;
    /** 问题描述 */
    private String momDescription;
    private String momLsAbandon;
    /** 提问时间 */
    private String momQuestionTime;
    /** 状态：0-待处理，1-已处理 */
    private String momStatus;
    /** 提问班组ID */
    private String momTeamId;
    /** 提问班组名称 */
    private String momTeamName;
    private String version;
    /** 车间ID */
    private String workShopLd;
    /** 附件ID列表（非表字段） */
    private List<String> attachmentIds;
}
