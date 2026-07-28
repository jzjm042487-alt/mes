package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.logisticsManagement.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name SaveWlChildDto
 * @title null.java
 * @Date 2025:05:08 16:15:41
 **/
@Data
public class SaveWlChildDto {
    //子表Id
    private String childId;
    //平衡单号 （收货传的车间id）
    private String phCode;
    //工号
    private String JobNumber;
    //部件号
    private String partNumber;
    //零件图号
    private String componentNumber;
    //发货数量
    private BigDecimal number;
    //工序
    private String process;
    //收货车间
    private String workShopId;
    //外协线边库Id
    private String xbkID;
    //零件Id
    private String momComponentId;
    //分批订单Id
    private String momBatchId;
    //部件订单Id
    private String partOrderPlanId;
    //零件名称
    private String momComponentName;

    //收货单位
    private String momConsignee;
    //收货单位ID
    private String momConsigneeID;
    //收货人签名url
    private String MomConsigneeUserUrl;
}
