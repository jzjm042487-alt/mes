package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.machiningTask.query;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common.dto.QueryParamsParentDTO;
import lombok.Data;

@Data
public class PlanListQuery extends QueryParamsParentDTO {
    //工号
    private String jobNumber;
    //部件号
    private String partDrawingNumber;
    //计划月
    private String planMonth;
    //计划年
    private String planYear;
    //计划编制状态（0：未编制 1：已编制）
    private String planningStatus;
}
