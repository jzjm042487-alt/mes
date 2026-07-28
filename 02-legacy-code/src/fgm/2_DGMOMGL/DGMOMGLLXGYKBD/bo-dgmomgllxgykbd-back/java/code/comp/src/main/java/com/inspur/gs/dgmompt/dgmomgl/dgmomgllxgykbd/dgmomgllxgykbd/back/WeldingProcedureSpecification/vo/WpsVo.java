package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.WeldingProcedureSpecification.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

@Data
public class WpsVo {
    /**
     * WPS号
     */
    @ExcelProperty(value = "WPS编号")
    private String wpsnumber;
    /**
     * 版本号
     */
    @ExcelProperty(value = "版本号")
    private String versionnumber;
    /**
     * 最低预热温度要求
     */
    @ExcelProperty(value = "最低预热温度要求")
    private String minyltemperaturerequirement;
    /**
     * 最低预热温度
     */
    @ExcelProperty(value = "最低预热温度（℃）")
    private String minyltemperature;
    /**
     * 最高层间温度
     */
    @ExcelProperty(value = "最高层间温度（℃）")
    private String maxcjtemperature;
    /**
     * 母材厚度
     */
    @ExcelProperty(value = "最母材厚度（mm）")
    private String basemetalthickness;
    /**
     * 最小后热温度
     */
    @ExcelProperty(value = "最小后热温度（℃）")
    private String minhrtemperature;
    /**
     * 最大后热温度
     */
    @ExcelProperty(value = "最大后热温度（℃）")
    private String maxhrtemperature;
    /**
     * 最小后热时间
     */
    @ExcelProperty(value = "最小后热时间（h）")
    private String minhrtime;
    /**
     * 最大后热时间
     */
    @ExcelProperty(value = "最小后热时间（h）")
    private String maxhrtime;
    /**
     * 保护气
     */
    @ExcelProperty(value = "保护气")
    private String protectivegas;
    /**
     * 最小气体流量
     */
    @ExcelProperty(value = "最小气体流量（l/min）")
    private String mingasflowrate;
    /**
     * 最大气体流量
     */
    @ExcelProperty(value = "最大气体流量（l/min）")
    private String maxgasflowrate;
    /**
     * 焊层
     */
    @ExcelProperty(value = "焊层")
    private String weldlayer;
    /**
     * 焊接方法
     */
    @ExcelProperty(value = "焊接方法")
    private String weldingmethod;
    /**
     * 填充金属种类（焊材）
     */
    @ExcelProperty(value = "填充金属种类（焊材）")
    private String weldingfillermetaltype;
    /**
     * 填充金属种类 （焊剂）
     */
    @ExcelProperty(value = "填充金属种类 （焊剂）")
    private String fluxesfillermetaltype;
    /**
     * 填充金属直径
     */
    @ExcelProperty(value = "填充金属直径（mm）")
    private String fillermetaldiameter;
    /**
     * 电流极性
     */
    @ExcelProperty(value = "电流极性")
    private String currentpolarity;
    /**
     * 最小电流
     */
    @ExcelProperty(value = "最小电流（A）")
    private String mincurrent;
    /**
     * 最大电流
     */
    @ExcelProperty(value = "最大电流（A）")
    private String maxcurrent;
    /**
     * 最小电压
     */
    @ExcelProperty(value = "最小电压（V）")
    private String minvoltage;
    /**
     * 最大电压
     */
    @ExcelProperty(value = "最大电压（V）")
    private String maxvoltage;
    /**
     * 最小焊接速度
     */
    @ExcelProperty(value = "最小焊接速度（cm/min）")
    private String minweldingspeed;
    /**
     * 最大焊接速度
     */
    @ExcelProperty(value = "最大焊接速度（cm/min）")
    private String maxweldingspeed;
    /**
     * 最小线能量
     */
    @ExcelProperty(value = "最小线能量（KJ/cm）")
    private String minlineenergy;
    /**
     * 最大线能量
     */
    @ExcelProperty(value = "最大线能量（KJ/cm）")
    private String maxlineenergy;
}
