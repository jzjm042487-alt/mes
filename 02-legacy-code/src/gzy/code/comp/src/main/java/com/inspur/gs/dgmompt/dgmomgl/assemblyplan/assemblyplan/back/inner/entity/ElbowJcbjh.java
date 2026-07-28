package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: 接长班计划
 * @projectName code
 * @Description TODO
 * @date 2023年11月13日 19:27
 */
@Data
public class ElbowJcbjh {
    /**
     * 机焊班计划ID
     */
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer MomCompleteQuantity;

    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer MomBendReportQuantity;

    public Integer getMomBendReportQuantity() {
        return MomBendReportQuantity == null ? 0 : MomBendReportQuantity;
    }

    public Integer getMomCompleteQuantity() {
        return MomCompleteQuantity == null ? 0 : MomCompleteQuantity;
    }
}
