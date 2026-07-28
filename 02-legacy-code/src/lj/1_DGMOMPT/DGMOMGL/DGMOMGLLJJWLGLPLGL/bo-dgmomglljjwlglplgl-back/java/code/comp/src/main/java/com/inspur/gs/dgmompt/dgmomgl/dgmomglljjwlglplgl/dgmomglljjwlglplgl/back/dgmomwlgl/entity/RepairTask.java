package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.util.Date;

@Data
public class RepairTask {
    /**
     * 返修任务id
     */
    private String id;
    /**
     * 版本
     */
    private Date version;
    /**
     * 部件计划id
     */
    private String momPartOrderPlanId;
    /**
     * 生产订单分批id
     */
    private String momBatchComponentOrderId;
    /**
     * 接长计划id
     */
    private String momExtensionPlanId;
    /**
     * 在制品id
     */
    private String momZzpId;
    /**
     * 工号
     */
    private String momJobNumber;
    /**
     * 部件图号
     */
    private String momPartDrawingNo;
    /**
     * 部件名称
     */
    private String momPartName;
    /**
     * 零件图号
     */
    private String momComponentDrawingNo;
    /**
     * 零件名称
     */
    private String momComponentName;
    /**
     * 项目名称
     */
    private String momProjectName;
    /**
     * NO号
     */
    private String momNoNumber;
    /**
     * 头码
     */
    private String momHeaderCode;
    /**
     * 尾码
     */
    private String momTailCode;
    /**
     * 探伤时间
     */
    private Date momDetectionTime;
    /**
     * 探伤人员
     */
    private String momDetectionUser;
    /**
     * 返修状态(0:未开始、1:返修中、2:已完成)
     */
    private String momRepairStatus;
    /**
     * 是否弃用
     */
    private String momlsabandon;
    /**
     * 数据状态
     */
    private String momdatastate;
    /**
     * 数据所属车间
     */
    private String workshopid;
    /**
     * 创建人
     */
    private String momcreateedit_createdby;
    /**
     * 创建时间
     */
    private Date momcreateedit_createdon;
    /**
     * 拼法id
     */
    private String momSpellingId;
}
