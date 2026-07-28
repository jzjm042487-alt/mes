package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Title: CommonToolsVo.java
 * @Description:
 * @author: sym
 * @date: 2026/4/13 16:20
 */
@Data
public class CommonToolsVo {
    //工具名称
    private String momMaterialName;
    //实物库存
    private BigDecimal momPhysicalInventory;
    //预警库存
    private BigDecimal momInventoryAlert;
    //库存差额
    private BigDecimal inventoryBalance;
}
