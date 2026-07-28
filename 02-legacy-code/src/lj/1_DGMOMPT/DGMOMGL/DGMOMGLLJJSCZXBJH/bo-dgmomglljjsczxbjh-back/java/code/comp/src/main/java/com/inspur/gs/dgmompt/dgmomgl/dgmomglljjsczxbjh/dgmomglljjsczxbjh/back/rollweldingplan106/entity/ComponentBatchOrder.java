package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.rollweldingplan106.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 零件订单
 */
@Data
public class ComponentBatchOrder {

    private String id;
    private String partorderplanid;
    /**
     * 材质
     */
    private String material;
    private String specification;

    private String leftPolish;
    private String leftChamfer;
    private String leftInsideBoring;
    private String leftWeld;
    private String leftNecking;
    private String rightPolish;
    private String rightChamfer;
    private String rightInsideBoring;
    private String rightWeld;
    private String rightNecking;
    /**
     * 外径
     */
    private BigDecimal outDiameter;
    /**
     * 壁厚
     */
    private BigDecimal wallThickness;
    private BigDecimal lengthNum;
    /**
     * 数量
     */
    private BigDecimal qty;
    private Integer componetOrderQty;
    private String MomWorkshopld;
    private String MomDischargeId;
    /**
     * 物料类别
     */
    private String ljlb;
    private String momStockDemand;
    private BigDecimal finishQty;
    /**
     * 零件订单id
     */
    private String componentOrderId;
    /**
     * 订单状态-0: 未开工,1: 已开工,2: 已完工,
     */
    private String orderStatus;
    /**
     * 开工状态-0: 未开工,1: 已开工,
     */
    private String startStatus;
    /**
     * 材质规格
     */
    private String materialspecifications;
    /**
     * 每页条数
     */
    private Integer limitlength;
    /**
     * 当前页数
     */
    private Integer startpage;
    /**
     * 工号
     */
    private String momjobnumber;
    /**
     * 部件图号
     */
    private String mompartdrawingnumber;
    /**
     * 部件名称
     */
    private String mompartdrawingname;
    /**
     * 零件图号
     */
    private String drawing;
    /**
     * 零件名称
     */
    private String compname;
    /**
     * PLM规格
     */
    private String plmguige;
    /**
     * 批次号
     */
    private String batchno;
    /**
     * 编号
     */
    private String momcodenumber;
    /**
     * 零件id
     */
    private String componentgid;
    private String username;
}
