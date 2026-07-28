package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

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
public class ElbowSamplingDto {
    /**
     * 1:弯管无计划  2:手工弯管、scada
     */
    private Integer reportType;
    /**
     * 派工单ID
     */
    private String dispatchOrderId;
    /**
     * 线边库ID集合
     */
    private List<String> xbkId;
    /**
     * 拼法ID
     */
    private String pfId;
    /**
     * 连续段号
     */
    private String lxDh;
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
    /**
     * 报工数
     */
    private Integer reportingQty = 1;
}
