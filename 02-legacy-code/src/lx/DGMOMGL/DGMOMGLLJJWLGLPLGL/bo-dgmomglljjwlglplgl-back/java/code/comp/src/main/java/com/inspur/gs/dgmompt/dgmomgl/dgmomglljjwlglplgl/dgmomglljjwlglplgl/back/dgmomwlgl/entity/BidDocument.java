package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 标书
 */
@Data
public class BidDocument {
    private String id;
    private String mombidnumber;
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量
    /**
     * 设备编号
     */
    private String deviceno;
    /**
     * 工厂名称
     */
    private String factoryname;
    /**
     * 产品类型
     */
    private String producttype;
    /**
     * 物料描述
     */
    private String materialname;
    /**
     * 单价
     */
    private BigDecimal conbidprice;
    /**
     * 物料类型
     */
    private String materialtype;

    private BigDecimal taxRate;

}
