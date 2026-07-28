package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.qualityNavigation.vo;

import lombok.Data;

import java.util.List;

/**
 * 质量资料汇总表单名称
 *
 * @Title: SummaryQualityDataFormNameVo.java
 * @Description:
 * @author: sym
 * @date: 2026/1/14 15:32
 */
@Data
public class SummaryQualityDataFormNameVo {
    //主键id
    private String id;
    //表单名称
    private String formName;
    //生产管理Id
    private String orderId;
    //数据状态（false ：不删除  true：删除）
    private Boolean momDataState;

    private List<SummaryQualityDataDetailVo> list;

}
