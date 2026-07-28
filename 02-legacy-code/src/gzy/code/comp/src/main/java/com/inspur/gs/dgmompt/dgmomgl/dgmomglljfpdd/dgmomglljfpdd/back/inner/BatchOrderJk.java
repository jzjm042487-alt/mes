package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.inner;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 集控进度
 */
@Data
public class BatchOrderJk {
    /**
     * 零件订单分批ID
     */
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    /**
     * 进度
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer dcsProductionSchedule;
}
