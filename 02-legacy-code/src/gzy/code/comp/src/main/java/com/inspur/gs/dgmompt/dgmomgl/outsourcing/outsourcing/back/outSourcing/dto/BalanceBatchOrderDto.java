package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author guozy
 * @date 2025年04月26日 11:35
 */
@Data
public class BalanceBatchOrderDto {
    /**
     * 分批订单ID
     */
    private String batchOrderId;
    private String mrl;
    private String spec;
    private BigDecimal qty;
    private String cylinderSection;
    /**
     * 派工单
     */
    private List<BalanceDispatchOrderDto> balanceDispatchOrders;
}
