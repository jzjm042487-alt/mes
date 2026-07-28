package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.chamferPlan103.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2025/9/24$
 * @see
 */
@Data
public class ChamferPlanDetail{
    /**
     * id
     */
    private String id;
    /**
     * 排料id
     */
    private String pId;
    /**
     * 备料计划id
     */
    private String jId;
    /**
     * 工作号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partNumber;
    /**
     * 部件名称
     */
    private String partName;
    /**
     * 材质规格
     */
    private String specifications;
    /**
     * 倒角数
     */
    private BigDecimal chamferQty;
    /**
     * 倒角完成数
     */
    private BigDecimal chamferCompleteQty;
    /**
     * 项目计划
     */
    private String projectPlan;
    /**
     * 开始时间
     */
    private String startTime;
    /**
     * 结束时间
     */
    private String endTime;
    /**
     * 状态
     */
    private String status;
    /**
     * 下发集控
     */
    private String issued;
    /**
     * 总数
     */
    private BigDecimal total;
}
