package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.logisticsManagement.query;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common.dto.QueryParamsParentDTO;
import lombok.Data;

/**
 * @Title: ComponentQuery.java
 * @Description:
 * @author: sym
 * @date: 2026/4/22 15:32
 */
@Data
public class ComponentQuery extends QueryParamsParentDTO {
    //工号
    private String jobNumber;
    //部件图号
    private String partDrawingNum;
    // 部件订单ID ----查询详情用
    private String partOrderId;
    // 委托下发状态 0：未下发 1：已下发
    private String delegateIssue;
}
