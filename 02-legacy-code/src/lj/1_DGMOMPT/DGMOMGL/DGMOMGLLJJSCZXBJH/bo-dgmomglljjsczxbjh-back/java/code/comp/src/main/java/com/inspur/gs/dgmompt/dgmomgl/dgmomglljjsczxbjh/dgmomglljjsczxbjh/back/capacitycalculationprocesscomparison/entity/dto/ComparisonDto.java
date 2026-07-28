package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.capacitycalculationprocesscomparison.entity.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2025/9/24$
 * @see
 */
@Data
public class ComparisonDto {
    /**
     * 工作号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partNumber;
    /**
     * 零件图号
     */
    private String compNumber;
    /**
     * 大工序名称
     */
    private String bigProcessName;
    /**
     * 数量
     */
    private BigDecimal qty;
}
