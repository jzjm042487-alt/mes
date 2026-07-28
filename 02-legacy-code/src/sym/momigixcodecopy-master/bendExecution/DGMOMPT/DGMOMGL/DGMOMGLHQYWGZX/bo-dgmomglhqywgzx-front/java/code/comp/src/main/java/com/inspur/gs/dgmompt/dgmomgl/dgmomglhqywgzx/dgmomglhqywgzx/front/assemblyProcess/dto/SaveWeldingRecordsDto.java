package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @Title: SaveWeldingRecordsDto.java
 * @Description:
 * @author: sym
 * @date: 2026/6/3 17:39
 */
@Data
public class SaveWeldingRecordsDto {
    /**
     * 焊接主表ID  编辑状态有值，新增状态无值
     */
    @JsonProperty("hjid")
    private String hjid;

    /**
     * 焊接明细表ID  编辑状态有值，新增状态无值
     */
    @JsonProperty("hjmxid")
    private String hjmxid;

    /**
     * 申领ID
     */
    @JsonProperty("slid")
    private String slid;

    /**
     * 申领明细ID
     */
    @JsonProperty("slmxid")
    private String slmxid;

    /**
     * wps号
     */
    @JsonProperty("momzcwjandhc")
    private String momzcwjandhc;


    /**
     * 焊接数量
     */
    @JsonProperty("weldSeamCount")
    private String weldSeamCount;

    /**
     * 焊道
     */
    @JsonProperty("weldPass")
    private String weldPass;

    /**
     * 实际预热温度
     */
    @JsonProperty("actualPreheatTemp")
    private BigDecimal actualPreheatTemp;

    /**
     * 实际焊接电流
     */
    @JsonProperty("actualweldCurrent")
    private BigDecimal actualweldCurrent;

    /**
     * 实际焊接电压
     */
    @JsonProperty("actualweldvoltage")
    private BigDecimal actualweldvoltage;

    /**
     * 实际层间温度
     */
    @JsonProperty("actualinterlayertemp")
    private BigDecimal actualinterlayertemp;

    /**
     * 表面质量(0:符合 1:不符合)
     */
    @JsonProperty("surfaceQuality")
    private String surfaceQuality;

    /**
     * 派工单id
     */
    @JsonProperty("dispatchOrderId")
    private String dispatchOrderId;

    /**
     * 焊接类型(0:自动焊 1:手工焊 2:集箱)
     */
    @JsonProperty("weldType")
    private String weldType;

    /**
     * 车间id
     */
    @JsonProperty("workshopId")
    private String workshopId;


}
