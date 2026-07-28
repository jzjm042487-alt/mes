package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.qualityNavigation.vo;

import lombok.Data;

/**
 * 质量资料汇总明细
 *
 * @Title: SummaryQualityDataDetailVo.java
 * @Description:
 * @author: sym
 * @date: 2026/1/14 15:46
 */
@Data
public class SummaryQualityDataDetailVo {
    //明细主键id（新增为空，编辑不允许为空）
    private String id;
    //上传后的附件Id
    private String fileInfo;
    //数据状态（false ：不删除  true：删除）
    private Boolean momDataState;
}
