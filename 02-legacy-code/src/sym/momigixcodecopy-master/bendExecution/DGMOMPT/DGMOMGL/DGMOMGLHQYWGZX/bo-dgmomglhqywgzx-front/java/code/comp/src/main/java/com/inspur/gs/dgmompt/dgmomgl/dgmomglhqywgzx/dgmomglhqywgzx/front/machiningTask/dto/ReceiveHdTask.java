package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.machiningTask.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Title: ReceiveHdTask.java
 * @Description:
 * @author: sym
 * @date: 2026/3/2 16:33
 */
@Data
public class ReceiveHdTask {
    /**
     * 任务ID
     */
    private String taskID;

    /**
     * 任务类型（默认1）
     */
    private String takeType;

    /**
     * 工号
     */
    private String momJobNumber;

    /**
     * 部件名称
     */
    private String momPartsDrawingName;

    /**
     * 部件图号
     */
    private String momPartsDrawingNumber;

    /**
     * 零件图号
     */
    private String momPartDrawingNumber;
    /**
     * 零件ID
     */
    private String momPartId;

    /**
     * 零件名称
     */
    private String momPartName;
    /**
     * 零件编号
     */
    private String momPartCode;

    /**
     * 材质
     */
    private String texture;

    /**
     * 规格
     */
    private String specific;

    /**
     * 外径
     */
    private String outerDiameter;

    /**
     * 壁厚
     */
    private String wallThickness;

    /**
     * 准节工时
     */
    private String quasiHours;

    /**
     * 单件工时
     */
    private String singleHours;

    /**
     * 合计工时
     */
    private String totalHours;

    /**
     * 工序编码（一体化工序号）
     */
    private String opCODE;

    /**
     * 工序名称
     */
    private String opName;

    /**
     * 工序序号
     */
    private String opNumber;

    /**
     * 加工程序ID  @TODO 暂时未处理，等后续业务确定
     */
    private String programID;

    /**
     * 图纸ID
     */
    private String drawingID;

    /**
     * 人员信息
     */
    private String usercode;

    /**
     * 任务数量
     */
    private BigDecimal qty;
}
