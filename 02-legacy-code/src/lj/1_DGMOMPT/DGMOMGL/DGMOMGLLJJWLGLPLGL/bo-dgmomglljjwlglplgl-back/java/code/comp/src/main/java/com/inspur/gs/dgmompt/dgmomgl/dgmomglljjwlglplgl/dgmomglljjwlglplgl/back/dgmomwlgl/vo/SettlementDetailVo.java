package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class SettlementDetailVo {
    private String ID;
    private String BalanceOrderNO;
    private String JobNumber;
    private String PartsDrawingNumber;
    private String PartName;
    private String ComponentDrawing;
    private String ComponentName;
    private BigDecimal InitiatedSettlementNumber;
    private String ProcessContext;
    private String Unit;
    private BigDecimal MomUnitPrice;
    private BigDecimal MomRemainingDeduction;
    private BigDecimal MomSettlementAmount;
    private String BidNumber;
    private String Momremark;
    /**
     * 签收人
     */
    private String recipientNames;
    /**
     * 厂商ID
     */
    private String factoryId;
    /**
     * 厂商名称
     */
    private String factoryName;
}
