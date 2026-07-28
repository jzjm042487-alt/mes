package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name SaveRKDataChildEntity
 * @title null.java
 * @Date 2024:07:08 16:56:00
 **/
@Data
public class SaveRKDataChildEntity {
    //报表ID（出库用）
    private String bbId;
    //零件清单ID
    private String momPartList;
    //零件编码
    private String momMaterialCode;
    //货位
    private String momGoodsAllocation;
    //库区
    private String momReservoirArea;
    private BigDecimal momNumber;
    private String momBoxNo;
    private String momNotes;
}
