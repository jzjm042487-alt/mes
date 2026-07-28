package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.dto;

import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @date 2025年04月26日 11:35
 */
@Data
public class BalanceApplyDto {
    /**
     * 部件订单ID
     */
    private String partsOrderId;
    /**
     * 分批订单
     */
    private List<BalanceBatchOrderDto> balanceBatchOrders;
}
