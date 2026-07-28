package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * @Title: WeldingMaterialApplicationVo.java
 * @Description: 焊材申请列表返回实体
 * @author: sym
 * @date: 2026/6/3 16:56
 */
@Data
public class WeldingMaterialApplicationVo {
    /**
     * ID
     */
    @JsonProperty("id")
    private String id;

    /**
     * 单据编号
     */
    @JsonProperty("momNumber")
    private String momNumber;

    /**
     * 钢印号
     */
    @JsonProperty("momSteelSealNumber")
    private String momSteelSealNumber;

    /**
     * 材质标记
     */
    @JsonProperty("momMark")
    private String momMark;

    /**
     * 规格型号
     */
    @JsonProperty("momSpecifications")
    private String momSpecifications;
}
