package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.Data;

/**
 * @author guozy
 * @title: AssemblyPlan
 * @projectName code
 * @Description 拼法主表
 * @date 2023年11月13日 19:27
 */
@Data
public class DgFgmComponent {
    @TypeConversion(dataPropertyName = "BendRegion")
    private String bendRegion;
}
