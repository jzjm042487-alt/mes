package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.entity;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2023/10/1$
 * @see
 */
public class ComponentData {
    private String ID;
    private String SPELLINGID;//拼法id
    private String TUBECOILNUMBER;//管圈图号
    private String TUBECOILNO;//管圈No号
    private BigDecimal REQUIREMENT;//需求量
    private BigDecimal SCHEDULEDPRODUCTION;//已排产量
    private String SPELLINGPREVIEW;//拼法预览
    private String SPELLING;//拼法
    private BigDecimal  QUANTITY;//数量
    private String STARTTIME;//开始时间
    private String ENDTIME;//开始时间
    private BigDecimal SCHEDULEPRODUCTION;
    private String MOMBLANKINGID;//落料单id
    private String MOMPRODUCTIONORDERID;//零件订单id
    private String MOMBATCHPRODUCTIONORDERID;//零件订单分批id
    private BigDecimal MOMLENGTH;//长度
    private String MOMATYPEOFSTEEL;//是否异种钢
    private BigDecimal MOMDISCHARGELENGTH;//排料长度
    private String isKitting;//是否齐套
    private String momMaterial;//材质
    private String momSpecification;//规格

    public String getMomMaterial() {
        return momMaterial;
    }

    public void setMomMaterial(String momMaterial) {
        this.momMaterial = momMaterial;
    }

    public String getMomSpecification() {
        return momSpecification;
    }

    public void setMomSpecification(String momSpecification) {
        this.momSpecification = momSpecification;
    }
    public String getIsKitting() {
        return isKitting;
    }

    public void setIsKitting(String isKitting) {
        this.isKitting = isKitting;
    }

    public String getMOMBATCHPRODUCTIONORDERID() {
        return MOMBATCHPRODUCTIONORDERID;
    }

    public void setMOMBATCHPRODUCTIONORDERID(String MOMBATCHPRODUCTIONORDERID) {
        this.MOMBATCHPRODUCTIONORDERID = MOMBATCHPRODUCTIONORDERID;
    }

    public BigDecimal getMOMDISCHARGELENGTH() {
        return MOMDISCHARGELENGTH;
    }

    public void setMOMDISCHARGELENGTH(BigDecimal MOMDISCHARGELENGTH) {
        this.MOMDISCHARGELENGTH = MOMDISCHARGELENGTH;
    }

    public BigDecimal getMOMLENGTH() {
        return MOMLENGTH;
    }

    public void setMOMLENGTH(BigDecimal MOMLENGTH) {
        this.MOMLENGTH = MOMLENGTH;
    }

    public String getMOMATYPEOFSTEEL() {
        return MOMATYPEOFSTEEL;
    }

    public void setMOMATYPEOFSTEEL(String MOMATYPEOFSTEEL) {
        this.MOMATYPEOFSTEEL = MOMATYPEOFSTEEL;
    }

    public String getSPELLINGID() {
        return SPELLINGID;
    }

    public void setSPELLINGID(String SPELLINGID) {
        this.SPELLINGID = SPELLINGID;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getTUBECOILNUMBER() {
        return TUBECOILNUMBER;
    }

    public void setTUBECOILNUMBER(String TUBECOILNUMBER) {
        this.TUBECOILNUMBER = TUBECOILNUMBER;
    }

    public String getTUBECOILNO() {
        return TUBECOILNO;
    }

    public void setTUBECOILNO(String TUBECOILNO) {
        this.TUBECOILNO = TUBECOILNO;
    }

    public BigDecimal getREQUIREMENT() {
        return REQUIREMENT;
    }

    public void setREQUIREMENT(BigDecimal REQUIREMENT) {
        this.REQUIREMENT = REQUIREMENT;
    }

    public BigDecimal getSCHEDULEDPRODUCTION() {
        return SCHEDULEDPRODUCTION;
    }

    public void setSCHEDULEDPRODUCTION(BigDecimal SCHEDULEDPRODUCTION) {
        this.SCHEDULEDPRODUCTION = SCHEDULEDPRODUCTION;
    }

    public String getSPELLINGPREVIEW() {
        return SPELLINGPREVIEW;
    }

    public void setSPELLINGPREVIEW(String SPELLINGPREVIEW) {
        this.SPELLINGPREVIEW = SPELLINGPREVIEW;
    }

    public String getSPELLING() {
        return SPELLING;
    }

    public void setSPELLING(String SPELLING) {
        this.SPELLING = SPELLING;
    }

    public BigDecimal getQUANTITY() {
        return QUANTITY;
    }

    public void setQUANTITY(BigDecimal QUANTITY) {
        this.QUANTITY = QUANTITY;
    }

    public String getSTARTTIME() {
        return STARTTIME;
    }

    public void setSTARTTIME(String STARTTIME) {
        this.STARTTIME = STARTTIME;
    }

    public String getENDTIME() {
        return ENDTIME;
    }

    public void setENDTIME(String ENDTIME) {
        this.ENDTIME = ENDTIME;
    }

    public BigDecimal getSCHEDULEPRODUCTION() {
        return SCHEDULEPRODUCTION;
    }

    public void setSCHEDULEPRODUCTION(BigDecimal SCHEDULEPRODUCTION) {
        this.SCHEDULEPRODUCTION = SCHEDULEPRODUCTION;
    }

    public String getMOMBLANKINGID() {
        return MOMBLANKINGID;
    }

    public void setMOMBLANKINGID(String MOMBLANKINGID) {
        this.MOMBLANKINGID = MOMBLANKINGID;
    }

    public String getMOMPRODUCTIONORDERID() {
        return MOMPRODUCTIONORDERID;
    }

    public void setMOMPRODUCTIONORDERID(String MOMPRODUCTIONORDERID) {
        this.MOMPRODUCTIONORDERID = MOMPRODUCTIONORDERID;
    }
}
