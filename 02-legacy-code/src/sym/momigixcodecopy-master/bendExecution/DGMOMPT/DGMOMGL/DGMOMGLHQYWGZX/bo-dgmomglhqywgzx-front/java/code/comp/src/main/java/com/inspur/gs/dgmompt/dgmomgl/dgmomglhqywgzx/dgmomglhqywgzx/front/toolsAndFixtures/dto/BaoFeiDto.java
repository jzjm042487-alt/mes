package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name BaoFeiDto
 * @title null.java
 * @Date 2024:08:12 13:59:54
 **/
@Data
public class BaoFeiDto {
    //车间ID
    private String shopId;
    //明细ID
    private String childId;
    //工具ID
    private String toolId;
    //报废数量
    private BigDecimal number;
    //原因
    private String reason;
}
