package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.toolsAndFixtures.query;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common.dto.QueryParamsParentDTO;
import lombok.Data;

/**
 * 量具检定查询
 * @Title: MeasuringToolQuery.java
 * @Description:
 * @author: sym
 * @date: 2026/1/21 15:26
 */
@Data
public class MeasuringToolQuery extends QueryParamsParentDTO {
    //工具名称
    private String momMaterialName;
    //工具编码
    private String momMaterialCode;
    //工具类型
    private String momMaterialType;
    //规格
    private String momSpecification;
    //型号
    private String momModelNumber;
    //唯一编号
    private String momUniqueNumber;
    //是否临期/超期------有效期七天内为临期 false：未超期  true：已超期
    private Boolean isOverdue;
    //是否报废 0：否  1：是
    private String momIsScrapped;
    //是否已送检（0：未送检 1：已送检）
    private String isSentForInspection;
    //有效期
    private String validityPeriod;
}
