package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class OrderReport {
    /**
     * 主键
     */
    private String id;
    /**
     * 完工数量（实际报工）
     */
    private String momCompleteQuantno;
    /**
     * 派工单id
     */
    private String momDispatchOrder;
    /**
     * 派工单明细id
     */
    private String momDispatchOrderDetail;
    /**
     * 完工时间
     */
    private Date momEndTime;
    /**
     * 部件计划id
     */
    private String momPartId;
    /**
     * 零件订单分批id
     */
    private String momPartOrder;
    /**
     * 版本
     */
    private Date version;
    /**
     * 是否弃用
     */
    private String momlsabandon;
    /**
     * 数据状态
     */
    private String momdatastate;
    /**
     * 创建人
     */
    private String momcreateedit_createdby;
    /**
     * 创建时间
     */
    private Date momcreateedit_createdon;
    /**
     * 接长计划id
     */
    private String momExtensionPlanId;
    /**
     * 头码
     */
    private String momHeaderCode;
    /**
     * 尾码
     */
    private String momTailCode;
    /**
     * 焊接方向
     */
    private String momweldingdirection;
    /**
     * 备注
     */
    private String remark;
    /**
     * 附件id
     */
    private String attachmentId;
    /**
     * 检验编号
     */
    private String inspectionNumber;
    /**
     * 合计工时
     */
    private BigDecimal basetotalmanhour;
    /**
     * 班组id
     */
    private String momteamgroup;
    /**
     * 补加工时
     */
    private BigDecimal momadditionalmanhour;
    /**
     * 报工工时
     */
    private BigDecimal momby10;
    /**
     * 报工班组
     */
    private String reportingTeam;
    /**
     * 下料尺寸
     */
    private String blankSize;
}
