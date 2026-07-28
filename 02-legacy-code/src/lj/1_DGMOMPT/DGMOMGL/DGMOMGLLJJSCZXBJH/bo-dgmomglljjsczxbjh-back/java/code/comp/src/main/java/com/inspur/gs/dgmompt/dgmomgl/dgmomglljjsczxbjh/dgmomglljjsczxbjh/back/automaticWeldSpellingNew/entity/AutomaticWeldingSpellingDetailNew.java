package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.automaticWeldSpellingNew.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @DESC
 * @date 2026/4/22$
 * @see
 */
@Data
public class AutomaticWeldingSpellingDetailNew {
    /**
     * 部件订单ID
     */
    private String id;

    /**
     * 工号
     */
    private String momJobNumber;

    /**
     * 部件图号
     */
    private String momPartsDrawingNumber;

    /**
     * 零件图号
     */
    private String momComponentDrawingNo;

    /**
     * 长度
     */
    private BigDecimal tubeLength;

    /**
     * 根数
     */
    private BigDecimal tubeNum;

    /**
     * 需求数量
     */
    private BigDecimal qty;

    /**
     * 计划时间
     */
    private String planTime;

    /**
     * pfid
     */
    private String pfid;

    /**
     * 完成数量
     */
    private BigDecimal compQty;

    /**
     * 规格
     */
    private String momSpecification;

    /**
     * 材质
     */
    private String momMaterial;

    /**
     * 节距
     */
    private BigDecimal sectionDistance;

    /**
     * 斜率
     */
    private BigDecimal momSlope;

    /**
     * 基准端
     */
    private String momDatumTerminal;

    /**
     * 气割形式
     */
    private String momGasCuttingForm;

    /**
     * 焊接位置1（左边距）
     */
    private BigDecimal momWeldingPosition1;

    /**
     * 焊接位置2（右边距）
     */
    private BigDecimal momWeldingPosition2;

    /**
     * 焊接位置3（不焊区域1）
     */
    private BigDecimal momWeldingPosition3;

    /**
     * 焊接位置4（不焊区域2）
     */
    private BigDecimal momWeldingPosition4;

    /**
     * 气割形式第一段
     */
    private BigDecimal gasCuttingFirst;

    /**
     * 气割形式第二段
     */
    private BigDecimal gasCuttingSecond;

//    /**
//     * 左焊长1
//     */
//    private BigDecimal leftWeldLength1;
//
//    /**
//     * 右焊长1
//     */
//    private BigDecimal rightWeldLength1;

    /**
     * 左焊长
     */
    private BigDecimal leftWeldLength;

    /**
     * 右焊长
     */
    private BigDecimal rightWeldLength;

    /**
     * 错边长（保留两位小数）
     */
    private BigDecimal offsetLength;

    /**
     * 不焊长
     */
    private BigDecimal nonWeldLength;

    /**
     * 焊长
     */
    private BigDecimal weldLength;

    /**
     * 接长形式
     */
    private String momForm;
    /**
     * 小屏形式
     */
    private String smallScreenType;

    /**
     * 任务状态
     */
    private BigDecimal taskStatus;

    private BigDecimal total;
}
