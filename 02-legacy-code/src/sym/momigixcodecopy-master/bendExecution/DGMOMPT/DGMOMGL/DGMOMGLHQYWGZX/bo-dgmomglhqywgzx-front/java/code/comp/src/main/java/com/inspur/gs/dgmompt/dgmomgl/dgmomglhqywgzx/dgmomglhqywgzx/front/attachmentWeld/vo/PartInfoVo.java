package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.attachmentWeld.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * @Title: PartInfoVo.java
 * @Description:
 * @author: sym
 * @date: 2026/4/22 15:52
 */
@Data
public class PartInfoVo {
    //部件订单id
    @JsonProperty("id")
    private String id;
    //工号
    @JsonProperty("jobNumber")
    private String jobNumber;
    //部件图号
    @JsonProperty("partDrawingNumber")
    private String partDrawingNumber;
    //部件名称
    @JsonProperty("momPartsDrawingName")
    private String momPartsDrawingName;
    //部件名称
    @JsonProperty("momProjectName")
    private String momProjectName;
    //车间id
    @JsonProperty("momWorkShopId")
    private String momWorkShopId;
}
