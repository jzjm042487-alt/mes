package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.WeldingProcedureSpecification.vo;

import lombok.Data;

/**
 * 焊接参数查询结果VO
 */
@Data
public class WeldingParamsRespVo {

    /**
     * 焊接工艺规程编号
     */
    private String wpsNumber;

    /**
     * 母材厚度
     */
    private String baseMetalThickness;

    /**
     * 电流极性
     */
    private String currentPolarity;

    /**
     * 焊丝直径
     */
    private String fillerMetalDiameter;

    /**
     * 焊剂焊丝类型
     */
    private String fluxesFillerMetalType;

    /**
     * 实际预热温度
     */
    private String maxYlTemperature;

    /**
     * 实际层间温度
     */
    private String maxCjTemperature;

    /**
     * 实际施焊电流
     */
    private String maxCurrent;

    /**
     * 最大气体流量
     */
    private String maxGasFlowRate;

    /**
     * 实际后热温度
     */
    private String maxHrTemperature;

    /**
     * 实际后热时间
     */
    private String maxHrTime;

    /**
     * 实际线能量
     */
    private String maxLineEnergy;

    /**
     * 实际施焊电压
     */
    private String maxVoltage;

    /**
     * 实际焊接速度
     */
    private String maxWeldingSpeed;

    /**
     * 最小电流
     */
    private String minCurrent;

    /**
     * 最小气体流量
     */
    private String minGasFlowRate;

    /**
     * 最低热处理温度
     */
    private String minHrTemperature;

    /**
     * 最短热处理时间
     */
    private String minHrTime;

    /**
     * 最小线能量
     */
    private String minLineEnergy;

    /**
     * 最低电压
     */
    private String minVoltage;

    /**
     * 最小焊接速度
     */
    private String minWeldingSpeed;

    /**
     * 最低焊后温度
     */
    private String minYlTemperature;

    /**
     * 最低焊后温度要求
     */
    private String minYlTemperatureRequirement;

    /**
     * 保护气体种类浓度
     */
    private String protectiveGas;

    /**
     * 焊材类型
     */
    private String weldingFillerMetalType;

    /**
     * 焊接方法
     */
    private String weldingMethod;
}
