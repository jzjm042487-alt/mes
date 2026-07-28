package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.thirdPartyApi.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @DESC
 * @date 2026/4/14$
 * @see
 */
@Data
public class PartCompletion {
    /** 工号 */
    private String jobNumber;

    /** 部件图号 */
    private String componentDrawing;

    /** 备料计划数量 */
    private BigDecimal blPlanTotal;

    /** 备料报工数量 */
    private BigDecimal blReportTotal;

    /** 备料完成率 */
    private BigDecimal blCompletionRate;

    /** 机加计划数量 */
    private BigDecimal jjPlanTotal;

    /** 机加报工数量 */
    private BigDecimal jjReportTotal;
    /** 机加完成率 */
    private BigDecimal jjCompletionRate;

    /** 装配计划数量 */
    private BigDecimal zpPlanTotal;

    /** 装配报工数量 */
    private BigDecimal zpReportTotal;

    /** 装配完成率 */
    private BigDecimal zpCompletionRate;

    /** 备料派工率 */
    private BigDecimal blDispatchRate;
    /** 机加派工率 */
    private BigDecimal jjDispatchRate;
    /** 装配派工率 */
    private BigDecimal zpDispatchRate;
}
