package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.util.Date;

/**
 * 报检撤回审批
 */
@Data
public class WithdrawInspectionApproval {
    private String id;
    /**
     * 派工单id
     */
    private String dispatchingorderid;
    private String jobnumber;//工号
    private String partorderplanid;//部件计划id
    private String partsdrawingnumber;//部件图号
    private String componentdrawingnumber;//零件图号
    private String componentdrawingname;//零件名称
    private String partsdrawingname;//部件名称
    /**
     * 工序信息
     */
    private String processinfo;
    /**
     * 单据状态
     */
    private String billStatus;
    /**
     * 撤回原因
     */
    private String rejectreason;
    /**
     * 版本
     */
    private Date version;
    /**
     * 材质
     */
    private String mrl;
    /**
     * 规格
     */
    private String specification;
    /**
     * 长度
     */
    private String len;
    /**
     * 项目名称
     */
    private String projectname;
    /**
     * 派工单明细id
     */
    private String orderdetailid;
}
