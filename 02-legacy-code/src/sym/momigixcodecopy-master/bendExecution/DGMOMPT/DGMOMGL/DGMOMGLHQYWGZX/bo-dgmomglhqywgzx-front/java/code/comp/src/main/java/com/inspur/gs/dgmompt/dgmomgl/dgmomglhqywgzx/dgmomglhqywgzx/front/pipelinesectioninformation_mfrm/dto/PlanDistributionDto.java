package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto;

import lombok.Data;

/**
 * @Author sym
 * 热处理计划下发
 * @name PlanDistributionDto
 * @title null.java
 * @Date 2024:03:27 10:58:24
 **/
@Data
public class PlanDistributionDto {

    private String partOrderPlanId;
    private String componentOrderId;
    private String componentBatchOrderId;
    private String MomPlanStartTime;
    private String MomPlanEndTime;

}
