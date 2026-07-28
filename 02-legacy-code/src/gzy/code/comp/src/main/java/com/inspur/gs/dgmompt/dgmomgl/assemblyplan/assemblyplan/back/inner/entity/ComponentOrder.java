package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.BaseCommonEntity;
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
public class ComponentOrder extends BaseCommonEntity {
    /**
     * 需求量
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer qty;
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer finishQty;
    private String partOrderPlanId;
    /**
     * 已计划量
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer assemblyPlanNum = 0;
    /**
     * 计划状态（0：未计划,1:已计划,2:计划完成）
     */
    private String assemblyPlanStatus;
    private String MomWorkshopLd;
    private String orderStatus;
}
