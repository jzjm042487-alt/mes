package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.dto;

import lombok.Data;

import java.util.Date;

/**
 * @author guozy
 * @title: OutSourcingData
 * @projectName code
 * @Description TODO
 * @date 2025年04月26日 11:35
 */
@Data
public class ExternalOutSourcingPlan {
    /**
     * id
     */
    private String id;
    /**
     * 备注
     */
    private String remark;
    /**
     * 流程id
     */
    private String processInstanceId;
    /**
     * 审批状态(0:制单,1:提交审批,2:审批通过)
     */
    private String billStatus;
    /**
     * 部件信息
     */
    private String drawingMsg;
    /**
     * 平衡单号
     */
    private String balanceOrderNo;
    /**
     * 执行状态(0:未开始,1:执行中,2:结算中,3:已关闭)
     */
    private String execStatus;
    /**
     * 计划类型(1:外协,2:外委,3:平衡)
     */
    private String planType;
    /**
     * 签收人
     */
    private String recipient;
    /**
     * 创建时间
     */
    private Date createOn;
    /**
     * 创建人
     */
    private String createBy;

}
