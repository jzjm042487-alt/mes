package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialreceiving103.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2025/10/11$
 * @see
 */
@Data
public class MaterialOrder {
    /**
     * id
     */
    private String id;
    /**
     * 工单号
     */
    private String momJobNumber;
    /**
     * 部件图号
     */
    private String momPartDrawNo;
    /**
     * 零件图号
     */
    private String momCompDrawNo;
    /**
     * 接长形式
     */
    private String momForm;
    /**
     * 材质
     */
    private String momMaterial;
    /**
     * 规格
     */
    private String momSpecifications;
    /**
     * 左坡口
     */
    private String momLeft;
    /**
     * 右坡口
     */
    private String momRight;
    /**
     * 长度
     */
    private BigDecimal momLength;
    /**
     * 数量
     */
    private BigDecimal momQty;
    /**
     * 放料
     */
    private String momStock;
    /**
     * 是否接长管
     */
    private String momIsPip;
    /**
     * 执行时间
     */
    private String momExecuteTime;
    /**
     * 工作中心编码
     */
    private String momWorkCenterCode;
    /**
     * 需要转运入库货架ID
     */
    private String momTransferWarehouseID;
    /**
     * 目的仓库ID
     */
    private String momDestinationWarehouseID;
    /**
     * 管段属性
     */
    private String pipeProperty;
    /**
     * 产线id
     */
    private String momLineId;
}

