package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.util.Date;

/**
 * 通球记录
 */
@Data
public class PiggingRecord {
    private String id;
    /**
     * 版本
     */
    private Date version;
    /**
     * 通球结果
     */
    private String momPiggingResult;
    /**
     * 派工单明细id
     */
    private String momDispatchOrderDetailId;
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
     * 零件图号
     */
    private String momComponentDrawingNo;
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
     * 通球时间
     */
    private Date momPiggingTime;
    /**
     * 通球人员
     */
    private String momPiggingUser;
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
     * 部件计划id
     */
    private String momPartId;
    /**
     * 零件订单分批id
     */
    private String momPartOrder;
    /**
     * 接长计划id
     */
    private String momExtensionPlanId;
    /**
     * 焊接方向
     */
    private String momweldingdirection;
    /**
     * 派工单id
     */
    private String dispatchOrderId;
}
