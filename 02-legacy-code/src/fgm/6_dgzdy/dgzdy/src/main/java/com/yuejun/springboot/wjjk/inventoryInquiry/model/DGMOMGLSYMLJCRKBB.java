package com.yuejun.springboot.wjjk.inventoryInquiry.model;

import java.math.BigDecimal;
import java.util.Date;

public class DGMOMGLSYMLJCRKBB {

    private String ID;
    private String MOMCREATEEDIT_CREATEDBY;
    private Date MOMCREATEEDIT_CREATEDON;
    private String MOMCREATEEDIT_LASTCHANGEDBY;
    private Date MOMCREATEEDIT_LASTCHANGEDON;
    private String MOMPRODUCTIONPLAN;
    private String MOMPARTLIST;
    private String MOMWAREHOUSEID;
    private String MOMRESERVOIRAREA;
    private String MomGoodsAllocation;
    private Date VERSION;
    private String MOMBOXNO;
    private BigDecimal CURRENTINVENTORY;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getMOMCREATEEDIT_CREATEDBY() {
        return MOMCREATEEDIT_CREATEDBY;
    }

    public void setMOMCREATEEDIT_CREATEDBY(String MOMCREATEEDIT_CREATEDBY) {
        this.MOMCREATEEDIT_CREATEDBY = MOMCREATEEDIT_CREATEDBY;
    }

    public Date getMOMCREATEEDIT_CREATEDON() {
        return MOMCREATEEDIT_CREATEDON;
    }

    public void setMOMCREATEEDIT_CREATEDON(Date MOMCREATEEDIT_CREATEDON) {
        this.MOMCREATEEDIT_CREATEDON = MOMCREATEEDIT_CREATEDON;
    }

    public String getMOMCREATEEDIT_LASTCHANGEDBY() {
        return MOMCREATEEDIT_LASTCHANGEDBY;
    }

    public void setMOMCREATEEDIT_LASTCHANGEDBY(String MOMCREATEEDIT_LASTCHANGEDBY) {
        this.MOMCREATEEDIT_LASTCHANGEDBY = MOMCREATEEDIT_LASTCHANGEDBY;
    }

    public Date getMOMCREATEEDIT_LASTCHANGEDON() {
        return MOMCREATEEDIT_LASTCHANGEDON;
    }

    public void setMOMCREATEEDIT_LASTCHANGEDON(Date MOMCREATEEDIT_LASTCHANGEDON) {
        this.MOMCREATEEDIT_LASTCHANGEDON = MOMCREATEEDIT_LASTCHANGEDON;
    }

    public String getMOMPRODUCTIONPLAN() {
        return MOMPRODUCTIONPLAN;
    }

    public void setMOMPRODUCTIONPLAN(String MOMPRODUCTIONPLAN) {
        this.MOMPRODUCTIONPLAN = MOMPRODUCTIONPLAN;
    }

    public String getMOMPARTLIST() {
        return MOMPARTLIST;
    }

    public void setMOMPARTLIST(String MOMPARTLIST) {
        this.MOMPARTLIST = MOMPARTLIST;
    }

    public String getMOMWAREHOUSEID() {
        return MOMWAREHOUSEID;
    }

    public void setMOMWAREHOUSEID(String MOMWAREHOUSEID) {
        this.MOMWAREHOUSEID = MOMWAREHOUSEID;
    }

    public String getMOMRESERVOIRAREA() {
        return MOMRESERVOIRAREA;
    }

    public void setMOMRESERVOIRAREA(String MOMRESERVOIRAREA) {
        this.MOMRESERVOIRAREA = MOMRESERVOIRAREA;
    }

    public String getMomGoodsAllocation() {
        return MomGoodsAllocation;
    }

    public void setMomGoodsAllocation(String momGoodsAllocation) {
        MomGoodsAllocation = momGoodsAllocation;
    }

    public Date getVERSION() {
        return VERSION;
    }

    public void setVERSION(Date VERSION) {
        this.VERSION = VERSION;
    }

    public String getMOMBOXNO() {
        return MOMBOXNO;
    }

    public void setMOMBOXNO(String MOMBOXNO) {
        this.MOMBOXNO = MOMBOXNO;
    }

    public BigDecimal getCURRENTINVENTORY() {
        return CURRENTINVENTORY;
    }

    public void setCURRENTINVENTORY(BigDecimal CURRENTINVENTORY) {
        this.CURRENTINVENTORY = CURRENTINVENTORY;
    }
}
