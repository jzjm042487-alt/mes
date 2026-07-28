package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.qualityNavigation.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 106质量资料汇总查询结果返回实体
 *
 * @Title: SummaryQualityDataVo.java
 * @Description:
 * @author: sym
 * @date: 2026/1/14 15:21
 */
@Data
public class SummaryQualityDataVo {
    //生产管理id
    private String id;
    //项目名称
    private String momProjectName;
    //工号
    private String momJobNumber;
    //部件图号
    private String momPartsDrawingNumber;
    //部件名称
    private String momPartsDrawingName;
    //表单数量
    private BigDecimal formNumber;
}
