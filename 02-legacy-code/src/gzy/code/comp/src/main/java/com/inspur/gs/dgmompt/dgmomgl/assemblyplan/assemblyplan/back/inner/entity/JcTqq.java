package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: AssemblyPlan
 * @projectName code
 * @Description 部件工序负荷
 * @date 2023年11月13日 19:27
 */
@Data
public class JcTqq {
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    @TypeConversion(dataPropertyName = "MomLineType")
    private String lineType;
    /**
     * 加工类别-0: 机焊,1: 手氩,
     */
    @TypeConversion(dataPropertyName = "MomProcesCate")
    private String processCate;


    @TypeConversion(dataPropertyName = "MomUpperLimitWallThickness")
    private BigDecimal upperLimitWallThickness;
    @TypeConversion(dataPropertyName = "MomLowerLimitWallThickness")
    private BigDecimal lowerLimitWallThickness;
    /**
     * 提前期(天)
     */
    @TypeConversion(dataPropertyName = "MomLeadTime", source = Integer.class, target = BigDecimal.class)
    private BigDecimal leadTime;
}
