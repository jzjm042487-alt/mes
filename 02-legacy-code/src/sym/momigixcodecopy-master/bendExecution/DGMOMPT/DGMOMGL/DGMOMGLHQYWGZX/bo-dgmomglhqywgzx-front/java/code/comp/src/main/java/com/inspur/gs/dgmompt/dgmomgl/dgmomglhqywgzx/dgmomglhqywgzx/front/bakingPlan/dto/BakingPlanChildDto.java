package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bakingPlan.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class BakingPlanChildDto {
    //库存明细id
    private String MomInventory;
    //备注
    private String MomNotes;
    //数量
    private BigDecimal MomNumber;
    //物料id
    private String MomMaterialID;
    //生产订单id
    private String MomProductionOrderId;
    //净需求量
    private BigDecimal MomNetRequirement;
}
