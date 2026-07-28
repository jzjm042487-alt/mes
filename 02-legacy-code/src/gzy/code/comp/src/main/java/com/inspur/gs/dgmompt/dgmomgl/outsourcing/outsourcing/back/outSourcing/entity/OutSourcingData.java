package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author guozy
 * @title: OutSourcingData
 * @projectName code
 * @Description TODO
 * @date 2025年04月26日 11:35
 */
@Data
public class OutSourcingData {
    /**
     * 详情id
     */
    private String id;
    private String mrl;
    private String spec;
    private String cylinderSection;
    /**
     * 分批订单ID
     */
    private String batchOrderId;
    /**
     * 完成时间
     */
    private Date completedDate;
    /**
     * 零件图号
     */
    private String componentDrawing;
    /**
     * 车间id
     */
    private String workshopld;
    /**
     * 零件名称
     */
    private String componentName;
    /**
     * 完成量
     */
    private BigDecimal finishNum;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 协作厂商
     */
    private String outSourcingFactory;
    /**
     * 计划id
     */
    private String parentId;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 工序
     */
    private String processContext;
    /**
     * 计划量
     */
    private BigDecimal qty;
    /**
     * 备注
     */
    private String remark;
    /**
     * 单位
     */
    private String unit;
    /**
     * 总重量
     */
    private BigDecimal weight;
    /**
     * 单重
     */
    private BigDecimal unitWeight;
    /**
     * 工时
     */
    private BigDecimal workingHours;
    /**
     * 车间
     */
    private String workshop;
    /**
     * 标书号
     */
    private String bidNumber;
    private String dispatchOrderIds;
    private String workingHoursAll;
    private String routeLine;
}
