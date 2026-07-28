package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back.commoncmps.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * WPS明细同步数据DTO
 *
 * 数据来源：
 * DGMOMGLLJPLMCGFJWPS
 * DGMOMGLLJPLMCGFJWPSHC
 *
 * 用于同步：
 * DGMOMPTDGMOMGLLXWPSMX
 */
@Data
public class WpsDetailSyncDTO implements Serializable {

    /**
     * WPS主表ID
     *
     * 对应：
     * DGMOMPTDGMOMGLLXWPS.ID
     *
     * 同步后作为明细表PARENTID
     */
    private String id;


    /**
     * WPS号
     *
     * 来源：
     * DGMOMGLLJPLMCGFJWPS.wpsh
     *
     * 对应目标：
     * DGMOMPTDGMOMGLLXWPS.WPSNUMBER
     */
    private String wpsNumber;


    /**
     * WPS版本号
     *
     * 来源：
     * DGMOMGLLJPLMCGFJWPS.wpsbbh
     *
     * 对应目标：
     * DGMOMPTDGMOMGLLXWPS.VERSIONNUMBER
     */
    private String versionNumber;


    /**
     * 最低预热温度要求
     *
     * 对应目标字段：
     * MINYLTEMPERATUREREQUIREMENT
     */
    private String minYlTemperatureRequirement;


    /**
     * 最低预热温度（℃）
     *
     * 来源：
     * DGMOMGLLJPLMCGFJWPS.yrwd
     *
     * 对应目标字段：
     * MAXYLTEMPERATURE
     */
    private String maxYlTemperature;


    /**
     * 最高层间温度（℃）
     *
     * 来源：
     * DGMOMGLLJPLMCGFJWPS.cjwd
     *
     * 对应目标字段：
     * MAXCJTEMPERATURE
     */
    private String maxCjTemperature;


    /**
     * 母材厚度（mm）
     *
     * 对应目标字段：
     * BASEMETALTHICKNESS
     */
    private String baseMetalThickness;


    /**
     * 后热温度（℃）
     *
     * 来源：
     * DGMOMGLLJPLMCGFJWPS.hrwd
     *
     * 对应目标字段：
     * MAXHRTEMPERATURE
     */
    private String maxHrTemperature;


    /**
     * 后热时间（h）
     *
     * 对应目标字段：
     * MAXHRTIME
     */
    private String maxHrTime;


    /**
     * 保护气
     *
     * 来源：
     * DGMOMGLLJPLMCGFJWPS.bhqtsm
     *
     * 对应目标字段：
     * PROTECTIVEGAS
     */
    private String protectiveGas;


    /**
     * 气体流量（l/min）
     *
     * 对应目标字段：
     * MAXGASFLOWRATE
     */
    private String maxGasFlowRate;


    /**
     * 焊层
     *
     * 对应目标字段：
     * WELDLAYER
     */
    private String weldLayer;


    /**
     * 焊接方法
     *
     * 来源：
     * DGMOMGLLJPLMCGFJWPSHC.hjff
     *
     * 对应目标字段：
     * WELDINGMETHOD
     */
    private String weldingMethod;


    /**
     * 填充金属种类（焊材）
     *
     * 对应目标字段：
     * WELDINGFILLERMETALTYPE
     */
    private String weldingFillerMetalType;


    /**
     * 填充金属种类（焊剂）
     *
     * 对应目标字段：
     * FLUXESFILLERMETALTYPE
     */
    private String fluxesFillerMetalType;


    /**
     * 填充金属直径（mm）
     *
     * 对应目标字段：
     * FILLERMETALDIAMETER
     */
    private String fillerMetalDiameter;


    /**
     * 电流极性
     *
     * 对应目标字段：
     * CURRENTPOLARITY
     */
    private String currentPolarity;


    /**
     * 电流（A）
     *
     * 来源：
     * DGMOMGLLJPLMCGFJWPSHC.hjdl
     *
     * 对应目标字段：
     * MAXCURRENT
     */
    private String maxCurrent;


    /**
     * 电压（V）
     *
     * 来源：
     * DGMOMGLLJPLMCGFJWPSHC.hjdy
     *
     * 对应目标字段：
     * MAXVOLTAGE
     */
    private String maxVoltage;


    /**
     * 焊接速度（cm/min）
     *
     * 来源：
     * DGMOMGLLJPLMCGFJWPSHC.hjsd
     *
     * 对应目标字段：
     * MAXWELDINGSPEED
     */
    private String maxWeldingSpeed;


    /**
     * 线能量（KJ/cm）
     *
     * 来源：
     * DGMOMGLLJPLMCGFJWPSHC.hjxnnl
     *
     * 对应目标字段：
     * MAXLINEENERGY
     */
    private String maxLineEnergy;

}