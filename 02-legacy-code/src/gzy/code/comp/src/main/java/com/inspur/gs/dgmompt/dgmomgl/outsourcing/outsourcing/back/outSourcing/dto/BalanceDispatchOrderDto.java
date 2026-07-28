package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @date 2025年04月26日 11:35
 */
@Data
public class BalanceDispatchOrderDto {
    /**
     * 派工单ID
     */
    private String dispatchOrderId;
    /**
     * 工序名称
     */
    private String processName;
    /**
     * 工时
     */
    private BigDecimal workingHours;
}
