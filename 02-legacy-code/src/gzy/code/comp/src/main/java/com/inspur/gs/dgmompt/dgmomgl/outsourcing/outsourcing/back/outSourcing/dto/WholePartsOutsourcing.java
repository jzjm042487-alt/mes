package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: OutSourcingDataDto
 * @projectName code
 * @Description TODO
 * @date 2025年04月26日 11:34
 */
@Data
public class WholePartsOutsourcing {
    /**
     * 1:外协 2:外委 4:生产扩散
     */
    private String planType;
    /**
     * 部件订单ID
     */
    private String partsOrderId;
    /**
     * 协作单位
     */
    private String outSourcingFactory;
    /**
     * 出产单位
     */
    private String workshop;
    /**
     * 总重
     */
    private BigDecimal weight;
    /**
     * 备注
     */
    private String remark;
}
