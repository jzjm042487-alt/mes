package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @Title: WeldingMaterialApplicationDetailListVo.java
 * @Description: 申领明细返回实体
 * @author: sym
 * @date: 2026/6/3 17:14
 */
@Data
public class WeldingMaterialApplicationDetailListVo {
    /**
     * 焊接主表ID
     */
    @JsonProperty("hjid")
    private String hjid;

    /**
     * 焊接明细表ID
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
     * 焊接部位
     */
    @JsonProperty("momWeldedParts")
    private String momWeldedParts;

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
     * 牌号
     */
    @JsonProperty("momMark")
    private String momMark;

    /**
     * 规格
     */
    @JsonProperty("momSpecifications")
    private String momSpecifications;

    /**
     * 检验编码
     */
    @JsonProperty("momInspectionCode")
    private String momInspectionCode;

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
     * 钢印号
     */
    @JsonProperty("momSteelSealNumber")
    private String momSteelSealNumber;

    /**
     * 焊接类型(0:自动焊 1:手工焊 2:集箱)
     */
    @JsonProperty("weldType")
    private String weldType;
}
