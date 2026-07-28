package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto;

import lombok.Data;

/**
 * @Author sym
 * @name HeatTreatment
 * @title null.java
 * @Date 2024:03:26 19:25:46
 **/
@Data
public class HeatTreatment {

    private String jobNumber;
    private String PartsDrawingNumber;
    private String startTime;
    private String endTime;
    //当前页
    private Integer currentPage;
    //每页条数
    private Integer pageSize;
}
