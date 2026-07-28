package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author guozy
 * @title: OutSourcingDataDto
 * @projectName code
 * @Description TODO
 * @date 2025年04月26日 11:34
 */
@Data
public class ThreeToolsFixtures {
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 部件名称
     */
    private String partsDrawingName = "三包件";
    /**
     * 项目名称
     */
    private String projectName = "三包件";
    /**
     * 零件图号
     */
    private String componentDrawing;
    /**
     * 零件名称
     */
    private String componentName;
    /**
     * 单位
     */
    private String unit;
    /**
     * 完工时间
     */
    private Date completedDate;
    /**
     * 工时
     */
    private BigDecimal workingHours;
    /**
     * 工序内容
     */
    private String processContext;
    /**
     * 工艺路线
     */
    private String routeLine;
    /**
     * 材质
     */
    private String mrl;
    /**
     * 规格
     */
    private String spec;
    /**
     * 数量
     */
    private Integer qty;
    /**
     * 总重量
     */
    private BigDecimal weight;
    /**
     * 单重量
     */
    private BigDecimal unitWeight;
    /**
     * 协作单位
     */
    private String outSourcingFactory;
    /**
     * 出产单位
     */
    private String workshop;
}
