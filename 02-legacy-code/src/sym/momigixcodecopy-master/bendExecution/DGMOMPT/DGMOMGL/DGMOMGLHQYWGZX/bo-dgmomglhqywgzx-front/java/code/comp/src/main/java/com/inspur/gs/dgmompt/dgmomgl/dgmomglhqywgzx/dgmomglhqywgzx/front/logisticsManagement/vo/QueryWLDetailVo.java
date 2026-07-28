package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.logisticsManagement.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Title: QueryWLDetailVo.java
 * @Description:
 * @author: sym
 * @date: 2026/3/23 15:14
 */
@Data
public class QueryWLDetailVo {

    //物流明细id
    private String ID;
    //发货单位 -----转出车间
    private String MomDispatcher;
    //发货单位ID
    private String MomDispatcherID;
    //收货单位 ----转入车间
    private String MomConsignee;
    //收货单位ID
    private String MomConsigneeID;
    //零件图号
    private String MomComponentDrawing;
    //部件ID
    private String MomPartPlanId;
    //发货数量
    private BigDecimal MomShipmentQuantity;
    //收货数量
    private BigDecimal MomReceivedQuantity;
    //材质
    private String mrl;
    //规格
    private String plmguige;
    //长度
    private String len;
    //需求数量
    private String qty;
    //零件ID
    private String componentId;
    //零件名称
    private String compName;
    // 工号
    private String momJobNumber;
    //部件图号
    private String momPartsDrawingNumber;
    //物流管理转运单号
    private String momTransferNumber;
}
