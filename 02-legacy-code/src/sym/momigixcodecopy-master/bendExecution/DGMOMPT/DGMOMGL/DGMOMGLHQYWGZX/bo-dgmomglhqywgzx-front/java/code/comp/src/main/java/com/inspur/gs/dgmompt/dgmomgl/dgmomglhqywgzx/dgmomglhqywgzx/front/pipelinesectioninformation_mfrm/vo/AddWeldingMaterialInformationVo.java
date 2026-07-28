package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name AddWeldingMaterialInformationVo
 * @title null.java
 * @Date 2024:11:04 11:26:10
 **/
@Data
public class AddWeldingMaterialInformationVo {
    private String MRL;
    private String flag = "1";
    private BigDecimal MOMHARDNESSBOT;
    private BigDecimal MOMHARDNESSTOP;
    private BigDecimal MOMHARDNESSBC;

}
