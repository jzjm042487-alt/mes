package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.logisticsManagement.dto;

import lombok.Data;

import java.util.List;

/**
 * @Author sym
 * @name ReceivingDto
 * @title null.java
 * @Date 2025:05:13 16:00:45
 **/
@Data
public class ReceivingDto {
    private String mainId;
    //0:所有子表数据收货/撤回所有子表是数据 1：部分子表数据收货/撤回部分子表数据
    private String flag;
    //工厂Id
    private String workShopId;
    //班组Id
    private String teamId;
    //仓库Id
    private String ckId;
    //发货单位Id
    private String MomDispatcherID;
    //发货单位
    private String MomDispatcher;
    //收货人签名url
    private String MomConsigneeUserUrl;
    private List<SaveWlChildDto> childList;
}
