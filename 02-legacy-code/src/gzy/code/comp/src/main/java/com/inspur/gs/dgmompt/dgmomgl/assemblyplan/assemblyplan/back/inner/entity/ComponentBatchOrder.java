package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.Association;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: ComponentOrder
 * @projectName code
 * @Description TODO
 * @date 2023年11月14日 14:38
 */
@Data
public class ComponentBatchOrder {
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    @TypeConversion(association = @Association(propertyName = "componentOrderId"))
    @Association
    private String componentOrderId;
    private String orderStatus;
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer qty;
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer finishQty;
}
