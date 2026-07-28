package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class KittingInfo {
    /**
     * 工号
     */
    private String jobnumber;
    /**
     * 部件图号
     */
    private String partsdrawingnumber;
    /**
     * 零件图号
     */
    private String componentdrawingnumber;
    /**
     * 需求量
     */
    private String consumedquantity;
    /**
     * 库存量
     */
    private BigDecimal currentinventory;
    /**
     * 是否齐套  0：否  1：是
     */
    private Integer iskitting;

}
