package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.vo;

import lombok.Data;

/**
 * @Author sym
 * @name WeightCoefficientVo
 * @title null.java
 * @Date 2024:05:28 19:07:34
 **/
@Data
public class WeightCoefficientVo {

    private String ID;
    //工序名称
    private String PROCESSNAME;
    //工序编号
    private String PROCESSCODE;
    //工时公分
    private String WORKHOURMIN;
    //工时公分系数
    private String WORKHOURMINCOEFFICIENT;
}
