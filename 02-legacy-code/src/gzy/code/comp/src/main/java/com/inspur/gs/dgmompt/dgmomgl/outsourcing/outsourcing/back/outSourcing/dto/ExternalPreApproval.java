package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.dto;

import lombok.Data;

/**
 * @author guozy
 * @title: OutSourcingDataDto
 * @projectName code
 * @Description TODO
 * @date 2025年04月26日 11:34
 */
@Data
public class ExternalPreApproval {
    /**
     * 工作项Id，就是任务的sourceId，必需
     */
    private String workItemId;
    /**
     * 审批结论值，通过： “Pass”；驳回： “Back”；否决：“Refuse”等，必需。
     */
    private String workItemState;
    /**
     * 审批意见，必需。
     */
    private String participant;
}
