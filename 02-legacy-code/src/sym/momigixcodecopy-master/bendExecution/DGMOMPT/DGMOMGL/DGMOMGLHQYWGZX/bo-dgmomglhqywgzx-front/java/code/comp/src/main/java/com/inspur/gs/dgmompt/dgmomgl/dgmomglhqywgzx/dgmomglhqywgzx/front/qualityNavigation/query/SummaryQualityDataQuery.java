package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.qualityNavigation.query;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common.dto.QueryParamsParentDTO;
import lombok.Data;

/**
 * 106质量资料汇总查询条件
 * @Title: SummaryQualityDataQuery.java
 * @Description:
 * @author: sym
 * @date: 2026/1/14 15:03
 */
@Data
public class SummaryQualityDataQuery extends QueryParamsParentDTO {
    //工号
    private String jobNumber;
    //部件号
    private String partDrawing;
}
