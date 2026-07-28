package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.logisticsManagement.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Title: BatchReceivingVo201.java
 * @Description:
 * @author: sym
 * @date: 2026/6/11 12:02
 */
@Data
public class BatchReceivingVo201 {
    //物流主表id
    private String mainId;
    //物流明细id
    private String childId;
    //转运单号
    private String momTransferNumber;
    //厂商线边库id
    private String xbkID;
    //
    private String outSouringPlanDetailId;
    //部件id
    private String momPartPlanId;
    //零件id
    private String momComponentId;
    //收货单位id
    private String consigneeId;
    //收货单位
    private String consignee;
    //发货数量
    private BigDecimal shipmentQuantity;
}
