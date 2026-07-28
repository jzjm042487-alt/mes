package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.chamferPlan103.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2025/9/24$
 * @see
 */
@Data
public class ChamferInfo {
    /**
     * id
     */
    private String id;
    /**
     * 工作号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partNumber;
    /**
     * 材质规格
     */
    private String specifications;
    /**
     * 数量
     */
    private BigDecimal momNumber;
    /**
     * 左倒角
     */
    private String leftChamfer;
    /**
     * 右倒角
     */
    private String rightChamfer;
    /**
     * 零件长度
     */
    private BigDecimal blankingLength;
    /**
     * 顺序号
     */
    private String momby3;
    /**
     * 总数
     */
    private BigDecimal total;
}
