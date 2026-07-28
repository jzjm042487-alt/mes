package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.logisticsManagement.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Title: QueryCompToLKVo.java
 * @Description: 零件数据查询
 * @author: sym
 * @date: 2026/5/12 11:10
 */
@Data
public class QueryCompVo {
    //物流明细id
    private String CHILDID;
    //物流主表id
    private String MAINID;
    //厂商线边库id
    private String MOMXBKID;
    //零件id
    private String CompId;
    //工号
    private String JobNumber;
    //部件图号
    private String MomPartsDrawingNumber;
    //转送单号
    private String BillNo;
    //发货厂商
    private String SupplierFactory;
    //发货厂商id
    private String SupplierFactoryId;
    //零件图号
    private String MomPartDrawingNumber;
    //发货数量
    private BigDecimal MomShipmentQuantity;
}
