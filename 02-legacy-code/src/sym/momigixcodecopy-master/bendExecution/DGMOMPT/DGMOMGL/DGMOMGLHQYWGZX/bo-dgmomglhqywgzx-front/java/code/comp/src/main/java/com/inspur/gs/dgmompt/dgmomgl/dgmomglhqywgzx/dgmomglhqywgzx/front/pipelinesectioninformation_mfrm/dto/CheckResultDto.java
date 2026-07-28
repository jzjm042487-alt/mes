package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name CheckResultDto
 * @title null.java
 * @Date 2024:05:29 21:36:38
 **/
@Data
public class CheckResultDto {

    //部件硬度id
    private String bjYdId;
    //线边库id
    private String xbkId;
    //执行状态（1：执行中 2：已执行）
    private String momExecutionStatus;
    //硬度检测主表Id
    private String id;
    //硬度检测明细表Id
    private String childId;
    //仪器Id
    private String momYqId;
    //管屏图号
    private String momBatchNo;
    //检验标准ID
    private String MomJYBZID;
    //检验标准名称
    private String MomJYBZName;

    private String mrl;

    private String specifications;
    private String momBaseMaterial1;
    private String momBaseMaterial2;
    private String momWeldingMaterials1;
    private String momWeldingMaterials2;
    private String momWeldSeam1;
    private String momWeldSeam2;
    private String momTestingConclusion;
    //检测位置
    private String momCheckPosition;

    //硬度对照材质1
    private String momyddzcz1;
    //硬度对照材质2
    private String momyddzcz2;
    //检测日期
    private String testDate;


    //下限值
    private BigDecimal momhardnessbot;
    //上限值
    private BigDecimal momhardnesstop;
    //补偿值
    private BigDecimal momhardnessbc;
}
