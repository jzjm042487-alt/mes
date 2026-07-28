package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.DigitalTwin.bean;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class DigitalTwin {

    /**
     * 年份
     */
    private String momplanyear;
    /**
     * 总重量
     */
    private BigDecimal momtotalweight;
    /**
     * 月份
     */
    private String momplanmonthly;
    /**
     * 计划数量
     */
    private BigDecimal momplanqty;
    /**
     * 完成数量
     */
    private BigDecimal momcompletedqty;
}
