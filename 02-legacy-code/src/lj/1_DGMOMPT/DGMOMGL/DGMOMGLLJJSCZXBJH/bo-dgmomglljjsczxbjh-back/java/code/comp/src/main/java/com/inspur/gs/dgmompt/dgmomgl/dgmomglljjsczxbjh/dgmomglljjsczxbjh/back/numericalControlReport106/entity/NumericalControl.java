package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.numericalControlReport106.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2025/4/7$
 * @see
 */
@Data
public class NumericalControl {
    /**
     * 排料id
     */
    private String dischargeId;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 物料
     */
    private String material;
    /**
     * 排料图号
     */
    private String typesettingNo;
    /**
     * 下发时间
     */
    private String issuedTime;
    /**
     * 尺寸
     */
    private String momSize;
    /**
     * 规格
     */
    private String specification;
    /**
     * 壁厚
     */
    private String wallThickness;
    /**
     * 原材料数量
     */
    private BigDecimal yclPlNumber;
    /**
     * 完成量
     */
    private BigDecimal completeQty;
}
