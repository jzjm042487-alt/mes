package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.weeklyPlanPreparation106.entity.dto;

import lombok.Data;

/**
 * @author LJ
 * @date 2025/3/25$
 * @see
 */
@Data
public class WeeklyPlanDto {
    private String momJobNumber;//工号
    private String momPartDrawNo;//部件图号
    private String momPartName;//部件名称
    private String momCompDrawNo;//零件图号
    private String momCompName;//零件名称
    private String momBatchOrderId;//批次订单id
    private String id;//周计划编制id
    /**
     * 开始时间
     */
    private String startTime;
    /**
     * 结束时间
     */
    private String endTime;
    /**
     * 工序名称
     */
    private String processName;
    /**
     * 页码
     */
    private Integer pageSize;
    /**
     * 当前页
     */
    private Integer currentPage;
    private String momPlanYear;
    private String  momPlanMonthly;
}
