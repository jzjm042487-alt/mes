package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import lombok.Data;

/**
 * 完工特殊检查dto
 *
 * @author guozy
 * @date 2023年10月27日 23:48
 */
@Data
public class WeldQcRepair {
    /**
     * id
     */
    private String id;
    /**
     * 原任务id
     */
    private String weldQcTaskId;

    /**
     * 工号
     */
    private String jobNumber;

    /**
     * 部件图号
     */
    private String partDrawingNo;

    /**
     * 检测方法
     */
    private String detectionMethod;

    /**
     * 焊缝编号
     */
    private String weldSeamNo;

    /**
     * 返修次数
     */
    private Integer reworkTimes;

    /**
     * 缺陷性质
     */
    private String defectNature;

    /**
     * 长度
     */
    private String length;

    /**
     * 深度
     */
    private String depth;

    /**
     * 宽度
     */
    private String width;

    /**
     * X:起始片位
     */
    private String xStartPosition;
    /**
     * Y:篇离焊缝
     */
    private String yDeviationFromWeld;
    /**
     * 焊工钢印
     */
    private String welderStamp;

}
