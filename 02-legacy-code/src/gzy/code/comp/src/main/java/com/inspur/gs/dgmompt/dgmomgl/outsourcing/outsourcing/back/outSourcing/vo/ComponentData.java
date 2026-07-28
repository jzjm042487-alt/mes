package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.vo;

import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.Query;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.TypeConversion;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * @author guozy
 * @title: OutSourcingData
 * @projectName code
 * @Description TODO
 * @date 2025年04月26日 11:35
 */
@Data
public class ComponentData {
    /**
     *
     */
    private String seqNo;
    private String componentDrawing;
    private String outSourcingIssued;
    /**
     *
     */
    private String componentName;
    /**
     *
     */
    private String jobNumber;
    /**
     *
     */
    private String partsDrawingNumber;
    private String routeLine;
    private String mrl;
    private String spec;
    private String sourceMrl;
    private String batchNo;
    /**
     *
     */
    private BigDecimal qty;
    /**
     *
     */
    @TypeConversion(query = @Query(source = String.class, target = BigDecimal.class))
    private BigDecimal weight;
    /**
     *
     */
    @TypeConversion(query = @Query(source = String.class, target = BigDecimal.class))
    private BigDecimal unitWeight;
    private String workshop;
    private String processContext;
    private String batchComponentOrderId;
    private String componentOrderId;

    public String getOutSourcingIssued() {
        return StringUtils.isBlank(outSourcingIssued) || "0".equals(outSourcingIssued) ? "未下发" : "已下发过";
    }

    public BigDecimal getWeight() {
        BigDecimal tuw = Objects.nonNull(unitWeight) ? unitWeight : BigDecimal.ZERO;
        BigDecimal tqty = Objects.nonNull(qty) ? qty : BigDecimal.ZERO;
        return tuw.multiply(tqty).setScale(2, RoundingMode.HALF_DOWN);
    }
}
