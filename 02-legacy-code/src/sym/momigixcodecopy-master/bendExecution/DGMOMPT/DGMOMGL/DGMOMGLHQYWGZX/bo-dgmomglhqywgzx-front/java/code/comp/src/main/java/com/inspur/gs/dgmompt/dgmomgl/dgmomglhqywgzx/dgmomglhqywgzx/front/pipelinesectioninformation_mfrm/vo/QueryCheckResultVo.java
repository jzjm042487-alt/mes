package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo;

import lombok.Data;

/**
 * @Author sym
 * @name QueryCheckResultVo
 * @title null.java
 * @Date 2025:04:08 10:01:37
 **/
@Data
public class QueryCheckResultVo {
    private String ID;
    private String TestingInstrumCode;
    private String TestingInstrumName;
    private String DetectionType;
    private String ValidityPeriod;
    private String MomSpecifications;
    private String MomMaterialQuality;
    private String MOMJOBNUMBER;
    private String MOMCOMPONENTDRAWINGNO;
    private String MOMBATCHNO;
    private String MomBaseMaterial1;
    private String MomBaseMaterial2;
    private String MomWeldingMaterials1;
    private String MomWeldingMaterials2;
    private String MomCheckPosition;
    private String MomTestingConclusion;
}
