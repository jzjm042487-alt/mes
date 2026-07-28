package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.inner;

import lombok.Data;

/**
 * aps排料结果
 */
@Data
public class ApsResult102 {
    /**
     * 零件订单分批ID
     */
    private String batchComponentOrderId;
    /**
     * 班次ID
     */
    private String teamClasses;
    private String panedrawing;
    private String isoutRing;
    private String coilSort;
    /**
     * 数量
     */
    private Integer dispatchNumber;
    /**
     * 计划开始时间 yyyy-MM-dd
     */
    private String planDate;
    /**
     * 计划结束时间 yyyy-MM-dd  派工单明细最晚时间;
     */
    private String planEndDate;
    /**
     * 分组号
     */
    private String groupNo;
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
    /**
     * 切法明细ID
     */
    private String cuttingWayDetailId;

    private Integer isChange;
    /**
     * | 是否切换产线（0表示不需要切换，1表示切换）（备料计划） |
     */
    private Integer isPartChange;
    private Integer waveNumber;
    private Integer partQuantity;
    /**
     * NO号（机焊计划）
     */
    private String no;
    /**
     * 计划类型(计划类型0:备料计划,1:机焊计划,2:弯管计划,3:组装焊计划)
     * 备料计划：有切法ID、切法明细ID、分组号、是否换产字段
     * 机焊计划：有NO号字段
     */
    private Integer planType;
}
