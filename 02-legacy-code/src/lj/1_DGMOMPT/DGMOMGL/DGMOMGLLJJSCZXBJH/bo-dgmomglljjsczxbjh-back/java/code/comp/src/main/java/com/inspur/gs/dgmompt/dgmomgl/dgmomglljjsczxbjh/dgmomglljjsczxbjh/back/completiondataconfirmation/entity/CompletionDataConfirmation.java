package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.completiondataconfirmation.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @DESC
 * @date 2026/4/24$
 * @see
 */
@Data
public class CompletionDataConfirmation {
    /**
     * 工号
     */
    private String momJobNumber;
    /**
     * 部件图号
     */
    private String momPartDrawNo;
    /**
     * 订单状态
     */
    private String momOrderStatus;

    private BigDecimal total;
}
