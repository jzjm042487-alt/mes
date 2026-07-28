package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.util.Date;

/**
 * 派工单调序审批
 */
@Data
public class OrderAdjustSqeApproval {
    private String id;
    /**
     * 派工单id
     */
    private String dispatchingOrderId;
    private String jobnumber;//工号
    private String partorderplanid;//部件计划id
    private String partsdrawingnumber;//部件图号
    private String componentdrawingnumber;//零件图号
    private String componentdrawingname;//零件名称
    private String partsdrawingname;//部件名称
    private String processserialnumber;//工序序号
    /**
     * 工序名称
     */
    private String processname;
    /**
     * 单据状态
     */
    private String billStatus;
    /**
     * 调序原因
     */
    private String adjustReason;
    /**
     * 调序顺序号
     */
    private String adjustSerialNumber;
    private String batchComponentorderId;//零件订单分批ID
    /**
     * 版本
     */
    private Date version;

}
