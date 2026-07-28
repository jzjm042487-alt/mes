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
public class QcGuaranteeWm {
    /**
     * id
     */
    private String id;
    /**
     * 部件订单ID
     */
    private String partsOrderId;
    /**
     * 焊材规格
     */
    private String weldingSpec;
    /**
     * 检验编号
     */
    private String inspectionNumber;
    /**
     * 焊材牌号
     */
    private String weldingGrade;
    /**
     * 代用单号
     */
    private String substituteNumber;

}
