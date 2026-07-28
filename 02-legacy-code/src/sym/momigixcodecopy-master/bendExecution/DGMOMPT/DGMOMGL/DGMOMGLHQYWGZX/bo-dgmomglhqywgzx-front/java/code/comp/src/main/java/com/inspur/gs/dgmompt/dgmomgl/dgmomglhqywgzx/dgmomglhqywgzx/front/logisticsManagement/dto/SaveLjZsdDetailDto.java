package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.logisticsManagement.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @Title: SaveLjZsdDetailDto.java
 * @Description:
 * @author: sym
 * @date: 2026/3/23 15:29
 */
@Data
public class SaveLjZsdDetailDto {
    // 子表ID  首次新增id为null，查询详情接口有id---直接赋值
    private String id;

    /**
     * 零件Id
     */
    private String componentId;

    /**
     * 零件图号
     */
    private String momComponentDrawing;

    /**
     * 零件名称
     */
    private String compName;

    /**
     * 材质
     */
    private String material;

    /**
     * 规格
     */
    private String specifications;

    /**
     * 长度（浮点数字）
     */
    private BigDecimal length;

    /**
     * 数量
     */
    private String momNumber;

    /**
     * 备注
     */
    private String momNotes;

    /**
     * 物流明细id
     */
    private String wlmxId;

    /**
     * 工号
     */
    @JsonProperty("momJobNumber")
    private String momJobNumber;

    /**
     * 部件图号
     */
    @JsonProperty("momPartDrawingNumber")
    private String momPartDrawingNumber;

    /**
     * 单重
     */
    @JsonProperty("singleWeight")
    private String singleWeight;

    /**
     * 单重
     */
    @JsonProperty("sumWeight")
    private String sumWeight;

    /**
     * 数据状态 true：删除 false：未删除
     */
    private Boolean MomDataState;

    /**
     * 物流管理转运单号
     */
    private String momTransferNumber;
}
