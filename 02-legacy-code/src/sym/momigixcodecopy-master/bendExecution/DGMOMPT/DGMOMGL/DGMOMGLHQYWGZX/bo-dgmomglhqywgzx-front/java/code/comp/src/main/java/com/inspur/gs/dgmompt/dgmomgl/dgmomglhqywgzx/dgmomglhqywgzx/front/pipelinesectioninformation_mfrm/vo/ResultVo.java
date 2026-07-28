package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name ResultVo
 * @title null.java
 * @Date 2024:08:30 14:11:02
 **/
@Data
public class ResultVo {

    //吨位数
    private BigDecimal MOMTOTALWEIGHT;
    //屏数
    private BigDecimal SCREENS;
    //部件总数
    private BigDecimal PARTS;
    //备料计划完成数
    private BigDecimal COMPLETENUMBER;
    //备料计划总数
    private BigDecimal TOTALNUMBER;
    //部件名称
    private String  MOMPARTSDRAWINGNAME;
    //部件计划数量
    private BigDecimal  PARTPLANTOTALNUMER;

}
