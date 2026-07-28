package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 设置库存预警值
 *
 * @Title: InventoryAlertDto.java
 * @Description:
 * @author: sym
 * @date: 2025/12/29 10:12
 */
@Data
public class InventoryAlertDto {
    //库存id
    private String kcId;
    //预置值
    private BigDecimal momInventoryAlert;
}
