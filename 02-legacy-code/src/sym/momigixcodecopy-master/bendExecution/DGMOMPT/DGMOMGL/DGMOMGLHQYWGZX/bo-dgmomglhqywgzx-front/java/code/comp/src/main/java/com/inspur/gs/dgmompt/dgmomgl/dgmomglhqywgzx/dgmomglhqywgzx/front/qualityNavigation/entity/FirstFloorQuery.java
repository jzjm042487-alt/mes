package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.qualityNavigation.entity;

import lombok.Data;

/**
 * @Author sym
 * @name FirstFloorQuery
 * @title null.java
 * @Date 2024:10:16 09:13:01
 **/
@Data
public class FirstFloorQuery {
    //工号
    private String jobNumber;
    //部件号
    private String partNumber;
    //质检表单名称
    private String qcName;
    //项目计划时间年
    private String year;
    //项目计划时间月
    private String month;
    //当前页
    private Integer currentPage;
    //每页条数
    private Integer pageSize;
}
