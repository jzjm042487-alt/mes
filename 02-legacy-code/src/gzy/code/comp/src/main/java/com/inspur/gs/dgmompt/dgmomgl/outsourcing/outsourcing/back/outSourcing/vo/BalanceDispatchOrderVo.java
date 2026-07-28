package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @date 2025年04月26日 11:35
 */
@Data
public class BalanceDispatchOrderVo {
    /**
     * 派工单ID
     */
    private String dispatchOrderId;
    /**
     * 车间
     */
    private String workShop;
    /**
     * 工序序号
     */
    private String processSerialNumber;
    /**
     * 工序编码
     */
    private String processCode;
    /**
     * 工序名称
     */
    private String processName;
    /**
     * 工序内容
     */
    private String processContent;
    /**
     * 工时
     */
    private BigDecimal workingHours;
    /**
     * 是否已平衡
     */
    private Boolean balanced = false;
}
