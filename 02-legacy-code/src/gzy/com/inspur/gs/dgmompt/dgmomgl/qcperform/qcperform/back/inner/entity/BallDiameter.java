package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 通球直径
 *
 * @author guozy
 */
@Data
public class BallDiameter {
    /**
     * id:ID
     */
    private String id;
    /**
     * jobNumber:工号
     */
    private String jobNumber;
    /**
     * partsDrawingNumber:部件图号
     */
    private String partsDrawingNumber;
    /**
     * componentDrawingNumber:零件图号
     */
    private String componentDrawingNumber;
    /**
     * tubeDrawingNumber:管屏图号
     */
    private String tubeDrawingNumber;
    /**
     * 通球直径(可编辑)
     */
    private BigDecimal baseDiameter;
    /**
     * tubeType:管子类型
     */
    private String tubeType;
    /**
     * partsOrderPlanId:部件订单ID
     */
    private String partsOrderPlanId;

}
