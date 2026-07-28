package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.codeFormation.entity;

import lombok.Data;

/**
 * @Author sym
 * @Date 2024:01:08 18:17:09
 **/
@Data
public class CodeFormationQueryEntity {
    //工号
    private String jobNumber;
    //部件号
    private String partsDrawingNumber;
    //生产状态(1:未开工,2:已开工,3:已完工)
    private String productionStatus;
    //是否匹配（0：是 1：否）
    private String matchrOrNot;
    //车间ID
    private String cjId;
    //当前页
    private Integer currentPage;
    //每页条数
    private Integer pageSize;
}
