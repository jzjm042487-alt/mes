package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.WeldingProcedureSpecification.bean;

import lombok.Data;

import java.util.Date;

@Data
public class WeldingProcedureSpecificationDetail {
    private String id;
    private String parentid;
    /**
     * 最低预热温度要求
     */
    private String minyltemperaturerequirement;
    /**
     * 最低预热温度
     */
    private String minyltemperature;
    /**
     * 最高预热温度
     */
    private String maxyltemperature;
    /**
     * 最高层间温度
     */
    private String maxcjtemperature;
    /**
     * 母材厚度
     */
    private String basemetalthickness;
    /**
     * 最小后热温度
     */
    private String minhrtemperature;
    /**
     * 最大后热温度
     */
    private String maxhrtemperature;
    /**
     * 最小后热时间
     */
    private String minhrtime;
    /**
     * 最大后热时间
     */
    private String maxhrtime;
    /**
     * 保护气
     */
    private String protectivegas;
    /**
     * 最小气体流量
     */
    private String mingasflowrate;
    /**
     * 最大气体流量
     */
    private String maxgasflowrate;
    /**
     * 焊层
     */
    private String weldlayer;
    /**
     * 焊接方法
     */
    private String weldingmethod;
    /**
     * 填充金属种类（焊材）
     */
    private String weldingfillermetaltype;
    /**
     * 填充金属种类 （焊剂）
     */
    private String fluxesfillermetaltype;
    /**
     * 填充金属直径
     */
    private String fillermetaldiameter;
    /**
     * 电流极性
     */
    private String currentpolarity;
    /**
     * 最小电流
     */
    private String mincurrent;
    /**
     * 最大电流
     */
    private String maxcurrent;
    /**
     * 最小电压
     */
    private String minvoltage;
    /**
     * 最大电压
     */
    private String maxvoltage;
    /**
     * 最小焊接速度
     */
    private String minweldingspeed;
    /**
     * 最大焊接速度
     */
    private String maxweldingspeed;
    /**
     * 最小线能量
     */
    private String minlineenergy;
    /**
     * 最大线能量
     */
    private String maxlineenergy;
    /**
     * 是否弃用
     */
    private String momlsabandon;
    /**
     * 数据状态
     */
    private String momdatastate;
    /**
     * 数据所属车间
     */
    private String workshopid;
    /**
     * 创建人
     */
    private String momcreateedit_createdby;

    /**
     * 创建时间
     */
    private Date momcreateedit_createdon;
    /**
     * 更新人
     */
    private String momcreateedit_lastchangedby;
    /**
     * 更新时间
     */
    private String momcreateedit_lastchangedon;
    /**
     * WPS号
     */
    private String wpsnumber;
    /**
     * 版本号
     */
    private String versionnumber;
}
