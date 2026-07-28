package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxwmsjk.dgmomgllxwmsjk.back.dgmomwmsjk.entity;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ComponentBatchOrder {
    /**
     * 零件分批id
     */
    private String id;
    /**
     * 本批次数量
     */
    private BigDecimal qty;
    /**
     * WMS库存数量
     */
    private BigDecimal stockQuantity;
    /**
     * 材质
     */
    private String material;
    /**
     * 规格
     */
    private String specification;
    /**
     * 长度
     */
    private BigDecimal lengthnum;
    /**
     * 左内镗
     */
    private String leftinsideboring;
    /**
     * 右内镗
     */
    private String rightlnsideboring;
    /**
     * 左磨光
     */
    private String leftpolish;
    /**
     * 右磨光
     */
    private String rightpolish;
    /**
     * 左倒角
     */
    private String leftchamfer;
    /**
     * 右倒角
     */
    private String rightchamfer;
    /**
     * 是否齐套
     */
    private String isComplete;
}
