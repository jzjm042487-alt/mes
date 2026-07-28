package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.discharge.query;

import lombok.Data;

/**
 * 104排料记录主表查询条件
 *
 * @Author sym
 * @name DischargeQuery
 * @title null.java
 * @Date 2024:11:25 18:39:59
 **/
@Data
public class DischargeQuery {
    //车间ID
    private String cjId;
    //工号
    private String jobNumber;
    //部件号
    private String partsDrawingNumber;
    //排料状态 （0：未排料 1：已排料 2：部分排料）
    private String dischargeStatus;
    //当前页
    private Integer currentPage;
    //每页条数
    private Integer pageSize;
}
