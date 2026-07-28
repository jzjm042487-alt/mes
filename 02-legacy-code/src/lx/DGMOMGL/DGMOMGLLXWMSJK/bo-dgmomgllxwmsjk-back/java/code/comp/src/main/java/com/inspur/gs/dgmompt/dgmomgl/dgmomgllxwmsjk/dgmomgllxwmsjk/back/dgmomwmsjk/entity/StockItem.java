package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxwmsjk.dgmomgllxwmsjk.back.dgmomwmsjk.entity;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class StockItem {
    /**
     * WMS 物料标识
     */
    private BigDecimal itemId;
    /**
     * 物料名称
     */
    private String itemName;
    /**
     * 物料编码
     */
    private String itemCode;
    /**
     * 目标仓库编码
     */
    private String wareCode;
    /**
     * WMS 货位编码
     */
    private String cellCode;
    /**
     * 物料数量
     */
    private BigDecimal quantity;
    /**
     * 长度(mm)
     */
    private String length;
    /**
     * 外径
     */
    private String externalDiameter;
    /**
     * 壁厚
     */
    private String thickNess;
    /**
     * 材质
     */
    private String mrl;
    /**
     * 左坡口
     */
    private String leftChamfer;
    /**
     * 右坡口
     */
    private String rightChamfer;
    /**
     * 物料类型(原材料：10,管段：21、管圈：22)
     */
    private BigDecimal itemType;
    /**
     * 左内镗
     */
    private String leftinsideboring;
    /**
     * 右内镗
     */
    private String rightinsideboring;
    /**
     * 左缩口
     */
    private String leftnecking;
    /**
     * 右缩口
     */
    private String rightnecking;
    /**
     * 左磨光
     */
    private String leftpolish;
    /**
     * 右磨光
     */
    private String rightpolish;
    /**
     * 左焊口
     */
    private String leftweld;
    /**
     * 右焊口
     */
    private String rightweld;

}
