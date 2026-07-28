package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class InspectionApplicationRejection {
    private String id;
    /**
     * 版本
     */
    private Date version;
    /**
     * 派工单id
     */
    private String orderid;
    /**
     * 驳回原因
     */
    private String rejectReason;
    /**
     * 附件id
     */
    private String attachmentId;
    /**
     * 报检次数
     */
    private BigDecimal inspectionTime;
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
     *
     */
    private String momcreateedit_createdby;

    /**
     *
     */
    private Date momcreateedit_createdon;
    private String create_date;
    /**
     * 是否撤回 0：否  1：是
     */
    private String momiswithdraw;
    /**
     * 派工单明细id
     */
    private String orderdetailid;
    /**
     * 实物检查时间
     */
    private String physicalchecktime;
}
