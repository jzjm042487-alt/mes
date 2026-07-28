package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.numericalControlReport106.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2025/4/7$
 * @see
 */
@Data
public class NumericalControlDetail {
    /**
     * 排料id
     */
    private String id;
    /**
     * 分批id
     */
    private String bId;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 零件序号
     */
    private String componentSequenceNumber;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 零件名称
     */
    private String componentDrawingName;
    /**
     * 数量
     */
    private BigDecimal bcQty;
    /**
     * 规格
     */
    private String specification;
    /**
     * 物料
     */
    private String material;
}
