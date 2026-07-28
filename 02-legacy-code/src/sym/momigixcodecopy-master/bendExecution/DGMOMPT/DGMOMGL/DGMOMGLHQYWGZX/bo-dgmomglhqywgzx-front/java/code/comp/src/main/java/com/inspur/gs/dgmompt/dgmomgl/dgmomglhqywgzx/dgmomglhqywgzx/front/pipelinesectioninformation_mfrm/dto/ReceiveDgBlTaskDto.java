package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto;

import lombok.Data;

import java.util.List;

/**
 * @Author sym
 * @name ReceiveDgBlTaskVo
 * @title null.java
 * @Date 2024:12:24 15:32:35
 **/
@Data
public class ReceiveDgBlTaskDto {
    //工作中心
    private String WorkCenterID;
    //短管产线Id ----弃用
    private Integer InputRackid;
    //备料任务ID
    private String TaskID;
    //批次Id
    private String jcid;
    //产线ID
    private String lineid;

    private List<ReceiveDgBlTaskMXDto> Splicing;

}
