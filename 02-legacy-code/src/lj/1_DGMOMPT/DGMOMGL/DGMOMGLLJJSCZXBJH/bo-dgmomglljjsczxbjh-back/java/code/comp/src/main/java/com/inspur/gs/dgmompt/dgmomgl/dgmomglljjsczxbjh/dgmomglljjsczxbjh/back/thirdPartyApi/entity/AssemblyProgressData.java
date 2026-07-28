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
public class AssemblyProgressData {

    /** 工号 */
    private String momJobNumber;

    /** 部件名称 */
    private String momPartName;

    /** 部件图号 */
    private String momPartDrawNo;

    /** 组件序列号 */
    private String momCompSerialNumber;

    /** 组件名称 */
    private String momCompName;

    /** 组件图号 */
    private String momCompDrawNo;

    /** 设计数量 */
    private BigDecimal momDesignQty;

    /** 组件计划数量 */
    private BigDecimal momCompPlanQty;

    /** 车间ID */
    private String momWorkShopId;

    /** 装配件型号 */
    private BigDecimal zjlxh;

    /** 备料数量 */
    private BigDecimal momBlQty;

    /** 备料状态（0：未完成，1：已完成） */
    private String momBlStatus;

    /** 机加数量 */
    private BigDecimal momJjQty;

    /** 机加状态（0：未完成，1：已完成） */
    private String momJjStatus;
}
