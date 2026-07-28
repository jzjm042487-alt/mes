package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.inner;

import lombok.Data;

/**
 * aps排料结果
 */
@Data
public class ApsResult {
    /**
     * 零件订单分批ID
     */
    private String batchComponentOrderId;
    /**
     * 班次ID
     */
    private String teamClasses;
    /**
     * 数量
     */
    private Integer dispatchNumber;
    /**
     * 是否为原料 （0：否，1：是）
     */
    private Integer rawMaterial;
    /**
     * 计划开始时间 yyyy-MM-dd
     */
    private String planDate;
    /**
     * 计划开始时间 yyyy-MM
     */
    private String pd;
    /**
     * 计划结束时间 yyyy-MM-dd  派工单明细最晚时间;
     */
    private String planEndDate;
    /**
     * 分组号
     */
    private Integer groupNo;
    /**
     * 顺序号
     */
    private Integer sequenceNo;
    /**
     * 生产线ID
     */
    private String productionLineId;
    /**
     * 切法ID
     */
    private String cuttingWayId;
}
