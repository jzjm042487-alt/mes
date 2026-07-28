package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: DispatchDetail
 * @projectName code
 * @Description TODO
 * @date 2023年09月16日 17:57
 */
@Data
public class DispatchOrder {
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer teamPlanFinishQty;
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer qty;
    private BigDecimal finishedNum;
    private String planStatus;
    private String productionStatus;
    private String batchComponentOrderId;
}
