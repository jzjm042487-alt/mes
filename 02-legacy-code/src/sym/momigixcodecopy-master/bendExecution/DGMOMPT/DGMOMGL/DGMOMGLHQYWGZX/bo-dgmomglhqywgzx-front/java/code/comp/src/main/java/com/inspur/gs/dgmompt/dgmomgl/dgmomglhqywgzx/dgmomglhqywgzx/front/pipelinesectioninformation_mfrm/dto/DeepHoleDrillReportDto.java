package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto;

import lombok.Data;

/**
 * 深孔钻任务报工接收实体
 *
 * @Title: DeepHoleDrillReportDto.java
 * @Description:
 * @author: sym
 * @date: 2025/12/18 12:24
 */
@Data
public class DeepHoleDrillReportDto {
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
     * 钻孔开始时间（yyyy-MM-dd HH:mm:ss）
     */
    private String drillingStartTime;

    /**
     * 钻孔结束时间（yyyy-MM-dd HH:mm:ss）
     */
    private String drillingEndTime;

    /**
     * 实际钻孔数量
     */
    private Integer actualDrillQty;

    /**
     * 班次
     */
    private String shift;

    /**
     * 报工人员
     */
    private String operator;

    /**
     * 实际加工时间（分钟）
     */
    private String actualProcessTime;


}
