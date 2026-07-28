package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.delegationIssuance.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @DESC
 * @date 2025/12/18$
 * @see
 */
@Data
public class DelegationIssuance {
    //工单号
    private String jobNumber;
    //部件图号
    private String partDrawingNumber;
    //部件名称
    private String partDrawingName;
    //部件订单id
    private String partOrderId;
    //下发状态
    private String delegateIssue;
    //总数
    private BigDecimal total;

}
