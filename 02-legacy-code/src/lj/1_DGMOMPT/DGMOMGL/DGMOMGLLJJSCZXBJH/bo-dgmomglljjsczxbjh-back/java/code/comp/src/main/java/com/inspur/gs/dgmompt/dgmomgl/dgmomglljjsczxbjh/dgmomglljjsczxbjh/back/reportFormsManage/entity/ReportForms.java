package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.reportFormsManage.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2025/3/25$
 * @see
 */
@Data
public class ReportForms {
    private String id;
    private String momBidNumber;//标号
    private BigDecimal momBudgetAmount; //预算金额
    private BigDecimal momFixedAmount; //定额金额
    private BigDecimal momTotalAmount;//总金额
    private BigDecimal momSettlementAmount;//结算金额


}
