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
public class WgCn {
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    @TypeConversion(dataPropertyName = "MomLineType")
    private String lineType;
    /**
     * 0:单R,1:双R
     */
    @TypeConversion(dataPropertyName = "MomRNumber")
    private String processName;
    /**
     * 加工时长(秒)
     */
    @TypeConversion(dataPropertyName = "MomSingleProcessingTime", source = Integer.class, target = BigDecimal.class)
    private BigDecimal singleProcessingTime;
}
