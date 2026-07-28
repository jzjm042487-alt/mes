package com.yuejun.springboot.wjjk.productcatalog.dao;

import java.math.BigDecimal;

public class RawMaterialCatalog {
    private String ID;
    private String ITEMNO;
    private String BILLSOURCE = "MOM";
    private String ITEMNAME;
    private BigDecimal ITEMTYPE;
    private String MRL;
    private String LENGTH;
    private String EXTERNALDIAMETER;
    private String THICKNESS;
    private String WEIGHT;
    private String JOBNUM;
    private String PARTDRAWNUM;
    private String DRAWINGNUM;
    private BigDecimal FLAGPROCESSED;
    private String REMARK;
    private String LEFTCHAMFER;
    private String COLUMN1LEFTINSIDEBORING;
    private String LEFTNECKING;
    private String LEFTPOLISH;
    private String LEFTWELD;
    private String RIGHTCHAMFER;
    private String RIGHTLNSIDEBORING;
    private String RIGHTNECKING;
    private String RIGHTPOLISH;
    private String RIGHTWELD;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getITEMNO() {
        return ITEMNO;
    }

    public void setITEMNO(String ITEMNO) {
        this.ITEMNO = ITEMNO;
    }

    public String getBILLSOURCE() {
        return BILLSOURCE;
    }

    public void setBILLSOURCE(String BILLSOURCE) {
        this.BILLSOURCE = BILLSOURCE;
    }

    public String getITEMNAME() {
        return ITEMNAME;
    }

    public void setITEMNAME(String ITEMNAME) {
        this.ITEMNAME = ITEMNAME;
    }

    public BigDecimal getITEMTYPE() {
        return ITEMTYPE;
    }

    public void setITEMTYPE(BigDecimal ITEMTYPE) {
        this.ITEMTYPE = ITEMTYPE;
    }

    public String getMRL() {
        return MRL;
    }

    public void setMRL(String MRL) {
        this.MRL = MRL;
    }

    public String getLENGTH() {
        return LENGTH;
    }

    public void setLENGTH(String LENGTH) {
        this.LENGTH = LENGTH;
    }

    public String getEXTERNALDIAMETER() {
        return EXTERNALDIAMETER;
    }

    public void setEXTERNALDIAMETER(String EXTERNALDIAMETER) {
        this.EXTERNALDIAMETER = EXTERNALDIAMETER;
    }

    public String getTHICKNESS() {
        return THICKNESS;
    }

    public void setTHICKNESS(String THICKNESS) {
        this.THICKNESS = THICKNESS;
    }

    public String getWEIGHT() {
        return WEIGHT;
    }

    public void setWEIGHT(String WEIGHT) {
        this.WEIGHT = WEIGHT;
    }

    public String getJOBNUM() {
        return JOBNUM;
    }

    public void setJOBNUM(String JOBNUM) {
        this.JOBNUM = JOBNUM;
    }

    public String getPARTDRAWNUM() {
        return PARTDRAWNUM;
    }

    public void setPARTDRAWNUM(String PARTDRAWNUM) {
        this.PARTDRAWNUM = PARTDRAWNUM;
    }

    public String getDRAWINGNUM() {
        return DRAWINGNUM;
    }

    public void setDRAWINGNUM(String DRAWINGNUM) {
        this.DRAWINGNUM = DRAWINGNUM;
    }

    public BigDecimal getFLAGPROCESSED() {
        return FLAGPROCESSED;
    }

    public void setFLAGPROCESSED(BigDecimal FLAGPROCESSED) {
        this.FLAGPROCESSED = FLAGPROCESSED;
    }

    public String getREMARK() {
        return REMARK;
    }

    public void setREMARK(String REMARK) {
        this.REMARK = REMARK;
    }

    public String getLEFTCHAMFER() {
        return LEFTCHAMFER;
    }

    public void setLEFTCHAMFER(String LEFTCHAMFER) {
        this.LEFTCHAMFER = LEFTCHAMFER;
    }

    public String getCOLUMN1LEFTINSIDEBORING() {
        return COLUMN1LEFTINSIDEBORING;
    }

    public void setCOLUMN1LEFTINSIDEBORING(String COLUMN1LEFTINSIDEBORING) {
        this.COLUMN1LEFTINSIDEBORING = COLUMN1LEFTINSIDEBORING;
    }

    public String getLEFTNECKING() {
        return LEFTNECKING;
    }

    public void setLEFTNECKING(String LEFTNECKING) {
        this.LEFTNECKING = LEFTNECKING;
    }

    public String getLEFTPOLISH() {
        return LEFTPOLISH;
    }

    public void setLEFTPOLISH(String LEFTPOLISH) {
        this.LEFTPOLISH = LEFTPOLISH;
    }

    public String getLEFTWELD() {
        return LEFTWELD;
    }

    public void setLEFTWELD(String LEFTWELD) {
        this.LEFTWELD = LEFTWELD;
    }

    public String getRIGHTCHAMFER() {
        return RIGHTCHAMFER;
    }

    public void setRIGHTCHAMFER(String RIGHTCHAMFER) {
        this.RIGHTCHAMFER = RIGHTCHAMFER;
    }

    public String getRIGHTLNSIDEBORING() {
        return RIGHTLNSIDEBORING;
    }

    public void setRIGHTLNSIDEBORING(String RIGHTLNSIDEBORING) {
        this.RIGHTLNSIDEBORING = RIGHTLNSIDEBORING;
    }

    public String getRIGHTNECKING() {
        return RIGHTNECKING;
    }

    public void setRIGHTNECKING(String RIGHTNECKING) {
        this.RIGHTNECKING = RIGHTNECKING;
    }

    public String getRIGHTPOLISH() {
        return RIGHTPOLISH;
    }

    public void setRIGHTPOLISH(String RIGHTPOLISH) {
        this.RIGHTPOLISH = RIGHTPOLISH;
    }

    public String getRIGHTWELD() {
        return RIGHTWELD;
    }

    public void setRIGHTWELD(String RIGHTWELD) {
        this.RIGHTWELD = RIGHTWELD;
    }
}
