package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.RollingPlan;

import java.math.BigDecimal;
import java.util.Date;

/**
 * DGMOMPTDGMOMGLHQYWGCN(弯管产能)
 */
public class DgMomWGCN {


    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String ID;

    /**
     *   
     */
    private String MOMCREATEEDIT_CREATEDBY;

    /**
     *   
     */
    private Date MOMCREATEEDIT_CREATEDON;

    /**
     *   
     */
    private String MOMCREATEEDIT_LASTCHANGEDBY;

    /**
     *   
     */
    private Date MOMCREATEEDIT_LASTCHANGEDON;

    /**
     * 数据状态
     */
    private String MOMDATASTATE;

    /**
     * 7跨弯管头数(头/班)
     */
    private BigDecimal MOMNUMBER;

    /**
     * 版本
     */
    private Date VERSION;

    /**
     * 线别-0: 自动线,1: 手工线,
     */
    private String MOMLINETYPE;

    /**
     * R数量-0: 单R,1: 双R,
     */
    private String MOMRNUMBER;

    /**
     *   
     */
    private BigDecimal MOMSINGLEPROCESSINGTIME;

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

    public String getMOMDATASTATE() {
        return MOMDATASTATE;
    }

    public void setMOMDATASTATE(String MOMDATASTATE) {
        this.MOMDATASTATE = MOMDATASTATE;
    }

    public BigDecimal getMOMNUMBER() {
        return MOMNUMBER;
    }

    public void setMOMNUMBER(BigDecimal MOMNUMBER) {
        this.MOMNUMBER = MOMNUMBER;
    }

    public Date getVERSION() {
        return VERSION;
    }

    public void setVERSION(Date VERSION) {
        this.VERSION = VERSION;
    }

    public String getMOMLINETYPE() {
        return MOMLINETYPE;
    }

    public void setMOMLINETYPE(String MOMLINETYPE) {
        this.MOMLINETYPE = MOMLINETYPE;
    }

    public String getMOMRNUMBER() {
        return MOMRNUMBER;
    }

    public void setMOMRNUMBER(String MOMRNUMBER) {
        this.MOMRNUMBER = MOMRNUMBER;
    }

    public BigDecimal getMOMSINGLEPROCESSINGTIME() {
        return MOMSINGLEPROCESSINGTIME;
    }

    public void setMOMSINGLEPROCESSINGTIME(BigDecimal MOMSINGLEPROCESSINGTIME) {
        this.MOMSINGLEPROCESSINGTIME = MOMSINGLEPROCESSINGTIME;
    }
}
