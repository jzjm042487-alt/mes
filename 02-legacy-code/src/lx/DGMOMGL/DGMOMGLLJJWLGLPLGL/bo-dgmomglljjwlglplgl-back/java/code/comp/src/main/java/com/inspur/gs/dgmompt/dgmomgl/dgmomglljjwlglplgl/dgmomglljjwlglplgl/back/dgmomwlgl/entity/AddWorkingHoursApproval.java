package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 补加工时申请
 */
@Data
public class AddWorkingHoursApproval {
    private String id;
    /**
     * 版本
     */
    private Date version;
    /**
     * 单号
     */
    private String ordernumber;
    /**
     * 发起时间
     */
    private Date initiationtime;
    /**
     * 发起人
     */
    private String initiator;
    /**
     * 发起班组
     */
    private String initiatingteam;
    /**
     * 补加工时
     */
    private BigDecimal addmanhour;
    /**
     * 补加工时
     */
    private String bjgs;
    /**
     * 单据状态  1：提交审批  2：审批通过  3：审批不通过
     */
    private String billStatus;
    /**
     * 驳回原因
     */
    private String rejectionreason;
    private List<AddWorkingHoursApprovalDetail> detailList;
    private String workshopid;
    /**
     *  创建人
     */
    private String momcreateedit_createdby;

    /**
     *  创建时间
     */
    private Date momcreateedit_createdon;
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量
    /**
     * 发起时间
     */
    private String initiationtimestr;
    private String startdate;
    private String enddate;
    /**
     * 流程实例
     */
    private String processinstance;
    private String comments;
}
