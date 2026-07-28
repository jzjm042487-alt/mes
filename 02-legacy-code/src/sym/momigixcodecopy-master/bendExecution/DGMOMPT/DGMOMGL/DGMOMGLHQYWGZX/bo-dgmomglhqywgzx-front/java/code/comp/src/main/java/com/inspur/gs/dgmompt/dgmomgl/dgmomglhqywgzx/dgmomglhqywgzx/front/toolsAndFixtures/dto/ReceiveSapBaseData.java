package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * @Title: ReceiveSapBaseData.java
 * @Description: 接收sap基础数据实体对象
 * @author: sym
 * @date: 2026/6/23 16:51
 */
@Data
public class ReceiveSapBaseData {
    //车间id
    @JsonProperty("momWorkShopId")
    private String momWorkShopId;
    //物料编码
    @JsonProperty("momMaterialCode")
    private String momMaterialCode;
    //物料名称
    @JsonProperty("momMaterialName")
    private String momMaterialName;
    //规格
    @JsonProperty("momSpecification")
    private String momSpecification;
}
