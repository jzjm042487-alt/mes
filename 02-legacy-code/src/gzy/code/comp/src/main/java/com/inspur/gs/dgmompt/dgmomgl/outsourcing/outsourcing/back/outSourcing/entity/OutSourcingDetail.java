package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: OutSourcingData
 * @projectName code
 * @Description TODO
 * @date 2025年04月26日 11:35
 */
@Data
public class OutSourcingDetail {
    private String id;
    private String factoryId;
    private String outSourcingDataId;
    private String outSourcingPlanId;
    private Integer seqNum;
    private BigDecimal qty;
    private BigDecimal workshopld;
}
