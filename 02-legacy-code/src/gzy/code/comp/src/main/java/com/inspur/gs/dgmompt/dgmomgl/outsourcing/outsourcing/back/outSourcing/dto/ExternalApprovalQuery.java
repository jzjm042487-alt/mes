package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.dto;

import com.inspur.edp.cef.entity.dependenceTemp.Pagination;
import lombok.Data;

/**
 * @author guozy
 * @title: OutSourcingDataDto
 * @projectName code
 * @Description TODO
 * @date 2025年04月26日 11:34
 */
@Data
public class ExternalApprovalQuery {
    /**
     * 分页参数
     */
    private Pagination pagination;
    /**
     * 状态(0:制单,1:提交审批,2:审批通过)
     */
    private String billState;
    /**
     * 计划类型(1:外协,2:外委,3:平衡)
     */
    private String planType;
    /**
     * 平衡单号
     */
    private String balanceOrderNo;
    /**
     * 待我审批(false,true)
     */
    private Boolean approvalByMe;
}
