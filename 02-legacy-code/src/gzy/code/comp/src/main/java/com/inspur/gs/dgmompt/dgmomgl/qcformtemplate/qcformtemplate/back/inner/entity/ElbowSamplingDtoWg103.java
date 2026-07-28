package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author guozy
 * @title: ElbowSamplingDto
 * @projectName code
 * @Description TODO
 * @date 2024年05月31日 14:25
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ElbowSamplingDtoWg103 {
    /**
     * 弯曲半径
     */
    private String bendingRadius;
    private String partsPlanOrderId;
    /**
     * 材质
     */
    private String mrl;
    /**
     * 规格
     */
    private String spec;

}
