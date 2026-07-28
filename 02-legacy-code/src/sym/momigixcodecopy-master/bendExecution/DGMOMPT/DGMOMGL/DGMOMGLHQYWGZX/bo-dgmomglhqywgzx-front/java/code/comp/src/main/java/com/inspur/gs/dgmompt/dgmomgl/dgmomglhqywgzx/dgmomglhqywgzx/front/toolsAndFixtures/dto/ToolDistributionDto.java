package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 工具发放
 * @Author sym
 * @name ToolDistributionDto
 * @title null.java
 * @Date 2024:08:07 14:23:56
 **/
@Data
public class ToolDistributionDto {
    //库存ID
    private String kcId;
    //库存明细ID
    private String kcMxId;
    //出入库明细ID
    private String mxId;
    //出入库ID
    private String mainId;
    //申请数量
    private BigDecimal applyNumber;
    //本次下发数量
    private BigDecimal momNumber;
    //工具类型（0：工具工装 1：劳保）
    private String momTypeNew;
    //借用状态（1：长借 2：临借）
    private String momBorrowingStatus;
}
