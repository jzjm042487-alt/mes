package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.RollingPlan;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 装配产能
 */
public class DgMomZPCN {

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
     * 下限值比较符-0: ＞,1: ≥,
     */
    private String MOMLOWERLIMITOPERATOR;

    /**
     * 圈数下限值
     */
    private BigDecimal MOMLOWERLIMITTURNS;

    /**
     * 单屏组装时间
     */
    private BigDecimal MOMSINGLESCREENTIME;

    /**
     * 上限值比较符-0: ＜,1: ≤,
     */
    private String MOMUPPERLIMITOPERATOR;

    /**
     * 圈数上限值
     */
    private BigDecimal MOMUPPERLIMITTURNS;

    /**
     * 7跨装焊屏数
     */
    private BigDecimal MOMWELDINGSCREENSNUMBER;
    /**
     * 版本
     */
    private Date VERSION;

    /**
     * 线别-0: 自动线,1: 手工线,
     */
    private String MOMLINETYPE;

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

    public String getMOMLOWERLIMITOPERATOR() {
        return MOMLOWERLIMITOPERATOR;
    }

    public void setMOMLOWERLIMITOPERATOR(String MOMLOWERLIMITOPERATOR) {
        this.MOMLOWERLIMITOPERATOR = MOMLOWERLIMITOPERATOR;
    }

    public BigDecimal getMOMLOWERLIMITTURNS() {
        return MOMLOWERLIMITTURNS;
    }

    public void setMOMLOWERLIMITTURNS(BigDecimal MOMLOWERLIMITTURNS) {
        this.MOMLOWERLIMITTURNS = MOMLOWERLIMITTURNS;
    }

    public BigDecimal getMOMSINGLESCREENTIME() {
        return MOMSINGLESCREENTIME;
    }

    public void setMOMSINGLESCREENTIME(BigDecimal MOMSINGLESCREENTIME) {
        this.MOMSINGLESCREENTIME = MOMSINGLESCREENTIME;
    }

    public String getMOMUPPERLIMITOPERATOR() {
        return MOMUPPERLIMITOPERATOR;
    }

    public void setMOMUPPERLIMITOPERATOR(String MOMUPPERLIMITOPERATOR) {
        this.MOMUPPERLIMITOPERATOR = MOMUPPERLIMITOPERATOR;
    }

    public BigDecimal getMOMUPPERLIMITTURNS() {
        return MOMUPPERLIMITTURNS;
    }

    public void setMOMUPPERLIMITTURNS(BigDecimal MOMUPPERLIMITTURNS) {
        this.MOMUPPERLIMITTURNS = MOMUPPERLIMITTURNS;
    }

    public BigDecimal getMOMWELDINGSCREENSNUMBER() {
        return MOMWELDINGSCREENSNUMBER;
    }

    public void setMOMWELDINGSCREENSNUMBER(BigDecimal MOMWELDINGSCREENSNUMBER) {
        this.MOMWELDINGSCREENSNUMBER = MOMWELDINGSCREENSNUMBER;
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
}
