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
public class BatchOrder {
    /**
     *
     */
    private String id;
    private String componentDrawingName;
    private String componentDrawingNumber;
    /**
     *
     */
    private BigDecimal qty;
    private String sumWeight;
    private String unitWeight;

}
