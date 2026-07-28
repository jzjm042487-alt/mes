package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: OutSourcingDataDto
 * @projectName code
 * @Description TODO
 * @date 2025年04月26日 11:34
 */
@Data
public class ToolsFixturesSub {
    /**
     * 外协外委类型(1:外协 2:外委 3:平衡)
     */
    private String planType = "3";
    /**
     * 工艺路线
     */
    private String routeLine;
    /**
     * 序号
     */
    private String seqNo;
    /**
     * 零件图号
     */
    private String componentDrawing;
    /**
     * 零件名称
     */
    private String componentName;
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

}
