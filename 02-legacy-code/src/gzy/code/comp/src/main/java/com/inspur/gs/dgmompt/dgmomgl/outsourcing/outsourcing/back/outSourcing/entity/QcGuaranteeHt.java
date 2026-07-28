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
public class QcGuaranteeHt {
    /**
     * id
     */
    private String id;
    /**
     * 部件订单ID
     */
    private String partsOrderId;
    /**
     * 工件名称
     */
    private String workpieceName;
    /**
     * 方法
     */
    private String method;
    /**
     * 入炉温度
     */
    private String entryTemperature;
    /**
     * 升温速度
     */
    private String heatingRate;
    /**
     * 保温温度
     */
    private String holdingTemperature;
    /**
     * 保温时间
     */
    private String heatDuration;
    /**
     * 降温速度
     */
    private String coolingRate;
    /**
     * 冷却方式
     */
    private String coolingMethod;
    /**
     * 实际入炉温度
     */
    private String actualEntryTemperature;
    /**
     * 实际升温速度
     */
    private String actualHeatingRate;
    /**
     * 实际保温温度
     */
    private String actualHoldingTemperature;
    /**
     * 实际保温时间
     */
    private String actualHeatDuration;
    /**
     * 实际降温速度
     */
    private String actualCoolingRate;
    /**
     * 实际冷却方式
     */
    private String actualCoolingMethod;
    /**
     * 出炉温度
     */
    private String disTemperature;
    /**
     * 实际出炉温度
     */
    private String actualDisTemperature;

}
