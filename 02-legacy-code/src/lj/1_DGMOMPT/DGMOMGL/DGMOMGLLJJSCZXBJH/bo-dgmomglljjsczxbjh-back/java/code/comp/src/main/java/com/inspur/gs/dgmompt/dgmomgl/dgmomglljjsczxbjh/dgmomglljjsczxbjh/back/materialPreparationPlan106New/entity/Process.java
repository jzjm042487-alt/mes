package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationPlan106New.entity;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2025/3/12$
 * @see
 */
@Data
public class Process implements Serializable {
    /**
     * 派工单id
     */
    private String id;
    private String processCode;//工序编码
    private String processContent;//工序内容
    private String processName;//工序名称
    /**
     * 工种
     */
    private String processType;
    private BigDecimal processHour;//工时
    /**
     * 实动单件工时
     */
    private BigDecimal SDDJHour;
    /**
     * 实动合计工时
     */
    private BigDecimal SDHJHour;
    /**
     * 实动准结工时
     */
    private BigDecimal SDZJHour;
    /**
     * 执行频率
     */
    private String processFrequency;
    /**
     * 工序序号
     */
    private String processSerialnumber;
    /**
     * 派发计划数
     */
    private BigDecimal teamPlanFinishQty;
    /**
     * 批次订单id
     */
    private String momBatchOrderId;
    /**
     * 完成数量
     */
    private BigDecimal finishedNum;
    /**
     * 状态
     */
    private String status;
    /**
     * 报工类型（1：卷；2：焊）
     */
    private BigDecimal momType;
    /**
     * 数量
     */
    private BigDecimal qty;
}
