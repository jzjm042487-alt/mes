package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: AssemblyPlan
 * @projectName code
 * @Description TODO
 * @date 2023年11月13日 19:27
 */
@Data
public class LineEdgeLibraryMore {
    /**
     * 下料长度
     */
    @TypeConversion(target = String.class,source = BigDecimal.class)
    private String cuttingLength;
    /**
     * 弯头数
     */
    private BigDecimal numberOfBends;

    /**
     * 规格
     */
    private String spec;
    /**
     * 材质
     */
    private String material;
}
