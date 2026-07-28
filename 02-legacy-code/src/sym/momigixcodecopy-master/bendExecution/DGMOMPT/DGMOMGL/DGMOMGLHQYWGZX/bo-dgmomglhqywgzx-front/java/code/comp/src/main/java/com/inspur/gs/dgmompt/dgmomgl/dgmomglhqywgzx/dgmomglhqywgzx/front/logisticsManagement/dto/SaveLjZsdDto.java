package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.logisticsManagement.dto;

import lombok.Data;

import java.util.List;

/**
 * @Title: SaveLjZsdDto.java
 * @Description:
 * @author: sym
 * @date: 2026/3/23 15:24
 */
@Data
public class SaveLjZsdDto {
    // 主表ID  首次新增id为null，查询详情接口有id---直接赋值
    private String id;
    // 转出车间
    private String transferOutWorkshop;
    // 转出车间Id
    private String transferOutWorkshopId;
    // 转入车间
    private String transferInWorkshop;
    // 转入车间Id
    private String transferInWorkshopId;
    // 转送单编码  -----需要重新生成，不能用物流管理的转运单号
    private String transferSlipCode;
    // 生产订单id
    private String productionOrderId;
    // 工号
    private String momJobNumber;
    // 部件图号
    private String momPartsDrawingNumber;
    // 部件名称
    private String momPartsDrawingName;
    // 转送单位id
    private String transferUnit;
    // 转送单位名称
    private String transferUnitName;
    // 转送检查人
    private String transferChecker;
    // 转送检查人id
    private String transferCheckerId;
    // 转送时间
    private String transferDate;
    // 受货单位id
    private String consignee;
    // 受货单位名称
    private String consigneeName;
    // 受货检查人
    private String consigneeChecker;
    // 受货检查人id
    private String consigneeCheckerId;
    // 受货时间
    private String consigneeDate;
    // 子对象
    private List<SaveLjZsdDetailDto> list;
}
