package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.Data;

/**
 * @author guozy
 * @title: AssemblyPlan
 * @projectName code
 * @Description TODO
 * @date 2023年11月13日 19:27
 */
@Data
public class Line {
    /**
     * 产线ID
     */
    @TypeConversion(dataPropertyName = "ID")
    private String lineId;
    /**
     * 产线名称
     */
    @TypeConversion(dataPropertyName = "momLineName")
    private String lineName;
}
