package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: AssemblyPlan
 * @projectName code
 * @date 2023年11月13日 19:27
 */
@Data
public class PartsReportStatus {
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 零件名称
     */
    private String componentDrawingName;
    /**
     * 批次号
     */
    private String batchNo;
    /**
     * 数量
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer qty;
    /**
     * 材质
     */
    private String mrl;
    /**
     * 规格
     */
    private String spec;
    /**
     * 长度
     */
    private String len;
    /**
     * 工艺路线
     */
    private String routeLine;
    /**
     * 工序总量
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer dispatchOrderQty;
    /**
     * 工序完工量
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer dispatchOrderFinishQty;
    /**
     * 报工工序
     */
    private String currentProcess;
}
