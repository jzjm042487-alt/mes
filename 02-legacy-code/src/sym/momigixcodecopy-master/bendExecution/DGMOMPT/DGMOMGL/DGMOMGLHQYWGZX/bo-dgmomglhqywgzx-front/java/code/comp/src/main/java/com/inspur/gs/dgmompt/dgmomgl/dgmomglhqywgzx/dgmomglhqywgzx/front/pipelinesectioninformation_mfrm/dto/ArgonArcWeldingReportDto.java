package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto;

import lombok.Data;

/**
 * 氩弧管板焊报工接收实体
 *
 * @Title: ArgonArcWeldingReportDto.java
 * @Description:
 * @author: sym
 * @date: 2025/12/18 12:21
 */
@Data
public class ArgonArcWeldingReportDto {
    /**
     * 工号
     */
    private String workNo;

    /**
     * 部件图号
     */
    private String assemblyDrawingNo;

    /**
     * 零件图号
     */
    private String partDrawingNo;

    /**
     * 零件名称
     */
    private String partName;

    /**
     * 设备名称1
     */
    private String equipmentName1;

    /**
     * 设备名称2
     */
    private String equipmentName2;

    /**
     * 实际焊接开始时间（yyyy-MM-dd HH:mm:ss）
     */
    private String weldingStartTime;

    /**
     * 实际焊接结束时间（yyyy-MM-dd HH:mm:ss）
     */
    private String weldingEndTime;

    /**
     * 实际焊接头数
     */
    private Integer actualWeldCount;

    /**
     * 电流电压
     */
    private String currentVoltage;

    /**
     * 焊材信息
     */
    private String weldingMaterial;

    /**
     * 班次
     */
    private String shift;

    /**
     * 报工人员
     */
    private String operator;

    /**
     * 实际焊接时间
     */
    private String actualWeldingTime;

}
