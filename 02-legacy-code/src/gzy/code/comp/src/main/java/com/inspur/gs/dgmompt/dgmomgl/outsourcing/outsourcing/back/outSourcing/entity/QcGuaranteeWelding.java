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
public class QcGuaranteeWelding {
    /**
     * id
     */
    private String id;
    /**
     * 部件订单ID
     */
    private String partsOrderId;
    /**
     * 焊缝编号或部位
     */
    private String weldingLocation;
    /**
     * 焊接种类
     */
    private String weldingTypes;
    /**
     * 焊工代号
     */
    private String welderCode;
    /**
     * 焊材牌号
     */
    private String weldingGrade;
    /**
     * 焊接工艺
     */
    private String weldingProcess;
    /**
     * 施焊日期
     */
    private String weldingDate;

}
