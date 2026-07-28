package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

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
public class Pfmx {
    private String componentDrawingNumber;
    private String pfmxId;
    private String bendRadius;
    private String rightWeld;
    private String leftWeld;
    private BigDecimal extrusionNumber;
    private BigDecimal bendNumber;
    private String mrl;
    private String spec;

}
