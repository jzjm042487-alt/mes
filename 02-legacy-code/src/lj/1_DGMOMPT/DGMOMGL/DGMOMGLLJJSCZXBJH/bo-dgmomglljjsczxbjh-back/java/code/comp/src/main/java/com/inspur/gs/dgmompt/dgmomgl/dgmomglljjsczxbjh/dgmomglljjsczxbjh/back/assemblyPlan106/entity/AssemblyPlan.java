package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyPlan106.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2025/3/25$
 * @see
 */
@Data
public class AssemblyPlan {
    private String id;
    private String cid;//零件订单id
    private String bid;//分批id
    private String momJobNumber;//工号
    private String momPartDrawNo;//部件图号
    private String momPartName;//部件名称
    private String momCompSerialNumber;//零件序号
    private String momCompDrawNo;//零件图号
    private String momCompName;//零件名称
    private BigDecimal momPlanQty;//计划数量
    private BigDecimal momCompPlanQty;//计划数量
    private String momPlanTime;//周计划时间
    private String momAssemblyPlanTime;//装配计划时间
    //作业组
    private String momTeam;
    //装配作业组
    private String momAssemblyPlanTeam;
    /**
     * 作业组名称
     */
    private String momTeamName;
    /**
     * 设计数量
     */
    private BigDecimal momDesignQty;
    /**
     * 班次
     */
    private String momClasses;
    /**
     * 库存数量
     */
    private BigDecimal momInventoryQty;
    private String momProjectName;
    private String momProjectPlan;
    private String momWorkShopId;
    /**
     * 备料数量
     */
    private BigDecimal momBLQty;
    /**
     * 机加数量
     */
    private BigDecimal momJJQty;
    private String momBLStatus;
    private String momJJStatus;
}
