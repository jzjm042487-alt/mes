package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name SaveJYDataChildEntity
 * @title null.java
 * @Date 2024:07:09 15:05:34
 **/
@Data
public class SaveJYDataChildEntity {
    //零件清单ID
    private String momPartList;
    //库区ID
    private String kqID;
    //货位ID
    private String hwID;
    //部件guid
    private String momBJGUID;
    //零件编码
    private String momMaterialCode;
    //物料ID
    private String momMaterialId;
    //借出数量/还回数量
    private BigDecimal momNumber;

    private String componentDrawing;
    private String componentName;
    private String mrl;
    private String plmGuiGe;
}
