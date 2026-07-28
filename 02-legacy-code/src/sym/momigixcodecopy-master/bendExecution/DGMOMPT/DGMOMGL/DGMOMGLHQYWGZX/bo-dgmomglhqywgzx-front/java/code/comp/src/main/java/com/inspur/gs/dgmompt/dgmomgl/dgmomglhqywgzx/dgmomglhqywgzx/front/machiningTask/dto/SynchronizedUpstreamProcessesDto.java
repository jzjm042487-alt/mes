package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.machiningTask.dto;

import lombok.Data;

/**
 * @Title: SynchronizedUpstreamProcessesDto.java
 * @Description:
 * @author: sym
 * @date: 2026/3/3 16:58
 */
@Data
public class SynchronizedUpstreamProcessesDto {

    /** 任务ID */
    private String taskID;

    /** 工号 */
    private String momJobNumber;

    /** 部件名称 */
    private String momPartsDrawingName;

    /** 部件图号 */
    private String momPartsDrawingNumber;

    /** 零件图号 */
    private String momPartDrawingNumber;

    /** 零件名称 */
    private String momPartName;

    /** 材质 */
    private String texture;

    /** 规格 */
    private String specific;

    /** 外径 */
    private String outerDiameter;

    /** 壁厚 */
    private String wallThickness;

    /** 单重 */
    private String singleWeight;

    /** 分批号 */
    private String batch;

    /** 分批号数量 */
    private String batchQTY;

    /** 物料编码 */
    private String partsNum;

    /** 下一道工序编码（一体化编码） */
    private String nextProcessId;
}
