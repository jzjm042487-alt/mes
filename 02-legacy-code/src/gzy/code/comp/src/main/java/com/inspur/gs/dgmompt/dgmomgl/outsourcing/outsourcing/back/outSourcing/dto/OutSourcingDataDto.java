package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.dto;

import lombok.Data;
import org.apache.commons.lang3.StringUtils;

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
public class OutSourcingDataDto {
    /**
     *
     */
    private Date completedDate;
    private String batchOrderId;
    private String batchNo;
    /**
     *
     */
    private String componentDrawing;
    /**
     *
     */
    private String componentName;
    /**
     *
     */
    private String jobNumber;
    private String mrl;
    private String spec;
    /**
     *
     */
    private String outSourcingFactory;
    /**
     *
     */
    private String partsDrawingNumber;
    /**
     *
     */
    private String processContext;
    /**
     *
     */
    private BigDecimal qty;
    /**
     *
     */
    private String remark;
    /**
     *
     */
    private String unit;
    /**
     *
     */
    private BigDecimal weight;
    private BigDecimal unitWeight;
    /**
     *
     */
    private BigDecimal workingHours;
    /**
     *
     */
    private String workshop;
    private String bidNumber;
    private String routeLine;
    private String suddenChange;

    public String getSuddenChange() {
        return StringUtils.isNotBlank(suddenChange) ? suddenChange.replaceAll(" ","") : suddenChange;
    }

    public BigDecimal getWeight() {
        return weight;
    }

    public BigDecimal getUnitWeight() {
        return unitWeight;
    }

    public String getOutSourcingFactory() {
        return StringUtils.isNotBlank(outSourcingFactory) ? outSourcingFactory.replaceAll(" ",""): outSourcingFactory;
    }

    public String getWorkshop() {
        return StringUtils.isNotBlank(workshop) ? workshop.replaceAll(" ",""): workshop;
    }
}
