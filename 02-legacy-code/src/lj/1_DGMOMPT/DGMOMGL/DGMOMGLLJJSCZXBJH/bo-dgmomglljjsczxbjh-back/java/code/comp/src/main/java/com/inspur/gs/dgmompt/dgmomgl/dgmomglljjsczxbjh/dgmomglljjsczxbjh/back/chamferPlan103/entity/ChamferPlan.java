package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.chamferPlan103.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author LJ
 * @date 2025/9/24$
 * @see
 */
@Data
public class ChamferPlan {
    /**
     * id
     */
    private String id;
    /**
     * jIds(生产管理ids)
     */
    private String jIds;
    /**
     * 项目名称
     */
    private String projectName;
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
     * 排料人员
     */
    private String momDisCharger;
    /**
     * 左倒角数
     */
    private BigDecimal leftChamferQty;
    /**
     * 右倒角数
     */
    private BigDecimal rightChamferQty;
    /**
     * 左右倒角数
     */
    private BigDecimal leftAndRightChamferQty;
    /**
     * 倒角总数
     */
    private BigDecimal totalChamferQty;
    /**
     * 排料时间
     */
    private String planTime;
    /**
     * 状态
     */
    private String status;
    /**
     * 总数
     */
    private BigDecimal total;
}
