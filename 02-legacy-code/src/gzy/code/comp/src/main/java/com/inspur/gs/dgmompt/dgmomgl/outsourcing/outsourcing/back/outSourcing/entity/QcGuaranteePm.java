package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.entity;

import lombok.Data;

/**
 * @author guozy
 * @title: OutSourcingData
 * @projectName code
 * @Description TODO
 * @date 2025年04月26日 11:35
 */
@Data
public class QcGuaranteePm {
    /**
     * id
     */
    private String id;
    /**
     * 部件订单ID
     */
    private String partsOrderId;
    /**
     * 零件名称
     */
    private String componentName;
    /**
     * 零件图号
     */
    private String componentDrawing;
    /**
     * 牌号规格
     */
    private String gradeSpec;
    /**
     * 检验编号
     */
    private String inspectionNumber;
    /**
     * 待用单号
     */
    private String substituteNumber;
    /**
     * 类型(1:主要,2:其他)
     */
    private String type;

}
