package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class WeldConfig {
    private String id;
    /**
     * 焊缝编号
     */
    private String weldNo;
    /**
     * 焊缝数量
     */
    private BigDecimal weldsNumber;
}
