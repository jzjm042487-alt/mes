package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.thirdPartyApi.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @DESC
 * @date 2026/5/7$
 * @see
 */
@Data
public class CompCompletion {
    /**
     * 记录序号
     */
    private String recordSerialNo;

    /**
     * 编号
     */
    private String serialNo;

    /**
     * 零件图号
     */
    private String compDrawNo;

    /**
     * 零件名称
     */
    private String compName;

    /**
     * 数量
     */
    private String quantity;

    /**
     * 备料计划数
     */
    private BigDecimal blPlanQty;

    /**
     * 备料报工数
     */
    private BigDecimal blReportQty;

    /**
     * 机加计划数
     */
    private BigDecimal machiningPlanQty;

    /**
     * 机加报工数
     */
    private BigDecimal machiningReportQty;

    /**
     * 装配计划数
     */
    private BigDecimal assemblyPlanQty;

    /**
     * 装配报工数
     */
    private BigDecimal assemblyReportQty;

    /**
     * 子集合
     */
    private List<CompCompletion> children;
}
