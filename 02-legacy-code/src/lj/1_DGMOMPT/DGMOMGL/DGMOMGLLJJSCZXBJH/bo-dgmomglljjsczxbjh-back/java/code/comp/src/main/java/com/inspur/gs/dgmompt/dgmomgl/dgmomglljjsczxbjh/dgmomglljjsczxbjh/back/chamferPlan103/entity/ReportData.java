package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.chamferPlan103.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2025/11/6$
 * @see
 */
@Data
public class ReportData {
    private String id;
    private String momJobNumber;//工号
    private String momPartDrawNo;//部件图号
    private String momPartOrderPlanId;//部件订单id
    private BigDecimal momBlankingLength;//长度
    private String momMaterial;// 材质
    private String momSpecification;// 规格
    private String momLeftChamfer;//左倒角
    private String momRightChamfer;//右倒角
    private String status;//状态
    private String lid;//派工单明细id
    private BigDecimal finishedNum;//已完成数量
    private BigDecimal qty;//数量
    private String momPljlbid;//排料记录表id
    private String workshopid;//车间id
    private BigDecimal compQty;
}
