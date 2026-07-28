package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.dto;

import lombok.Data;

/**
 * @Author sym
 * @name ViewRecallRecords
 * @title null.java
 * @Date 2024:03:29 11:25:29
 **/
@Data
public class ViewRecallRecords {

    //工号
    private String jobNumber;
    //部件图号
    private String partsDrawingNumber;
    //开始时间
    private String startTime;
    //结束时间
    private String endTime;
    //当前页
    private Integer currentPage;
    //每页条数
    private Integer pageSize;

}
