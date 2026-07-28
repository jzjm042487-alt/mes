package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.RollingPlan;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 备料产能
 * 切管，倒角，磨光
 */
public class DgMomBlCn {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String ID;

    /**
     * null
     */
    private String MOMCREATEEDIT_CREATEDBY;

    /**
     * null
     */
    private Date MOMCREATEEDIT_CREATEDON;

    /**
     * null
     */
    private String MOMCREATEEDIT_LASTCHANGEDBY;

    /**
     * null
     */
    private Date MOMCREATEEDIT_LASTCHANGEDON;

    /**
     * 数据状态
     */
    private String MOMDATASTATE;

    /**
     * 下限值比较符-0: >,1: ≥,
     */
    private String MOMLOWERLIMITOPERATOR;

    /**
     * 壁厚下限值
     */
    private BigDecimal MOMLOWERLIMITWALLTHICKNESS;

    /**
     * 材质-SA-213TP310HCbN: SA-213TP310HCbN,SA-213TP347H: SA-213TP347H,SA-213S30432: SA-213S30432,SA-213TP304HFG: SA-213TP304HFG,SA-213T91: SA-213T91,SA-213T92: SA-213T92,12Cr1MoVG: 12Cr1MoVG,SA-213T91type1: SA-213T91type1,
     */
    private String MOMMATERIAL;

    /**
     * 单根加工时间（s）
     */
    private BigDecimal MOMSINGLEPROCESSINGTIME;

    /**
     * 上限值比较符-0: <,1: ≤,
     */
    private String MOMUPPERLIMITOPERATOR;

    /**
     * 壁厚上限值
     */
    private BigDecimal MOMUPPERLIMITWALLTHICKNESS;

    /**
     * 版本
     */
    private Date VERSION;

    /**
     * 备料线能力（根）
     */
    private BigDecimal MOMCAPACITY;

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

    public BigDecimal getMOMLOWERLIMITWALLTHICKNESS() {
        return MOMLOWERLIMITWALLTHICKNESS;
    }

    public void setMOMLOWERLIMITWALLTHICKNESS(BigDecimal MOMLOWERLIMITWALLTHICKNESS) {
        this.MOMLOWERLIMITWALLTHICKNESS = MOMLOWERLIMITWALLTHICKNESS;
    }

    public String getMOMMATERIAL() {
        return MOMMATERIAL;
    }

    public void setMOMMATERIAL(String MOMMATERIAL) {
        this.MOMMATERIAL = MOMMATERIAL;
    }

    public BigDecimal getMOMSINGLEPROCESSINGTIME() {
        return MOMSINGLEPROCESSINGTIME;
    }

    public void setMOMSINGLEPROCESSINGTIME(BigDecimal MOMSINGLEPROCESSINGTIME) {
        this.MOMSINGLEPROCESSINGTIME = MOMSINGLEPROCESSINGTIME;
    }

    public String getMOMUPPERLIMITOPERATOR() {
        return MOMUPPERLIMITOPERATOR;
    }

    public void setMOMUPPERLIMITOPERATOR(String MOMUPPERLIMITOPERATOR) {
        this.MOMUPPERLIMITOPERATOR = MOMUPPERLIMITOPERATOR;
    }

    public BigDecimal getMOMUPPERLIMITWALLTHICKNESS() {
        return MOMUPPERLIMITWALLTHICKNESS;
    }

    public void setMOMUPPERLIMITWALLTHICKNESS(BigDecimal MOMUPPERLIMITWALLTHICKNESS) {
        this.MOMUPPERLIMITWALLTHICKNESS = MOMUPPERLIMITWALLTHICKNESS;
    }

    public Date getVERSION() {
        return VERSION;
    }

    public void setVERSION(Date VERSION) {
        this.VERSION = VERSION;
    }

    public BigDecimal getMOMCAPACITY() {
        return MOMCAPACITY;
    }

    public void setMOMCAPACITY(BigDecimal MOMCAPACITY) {
        this.MOMCAPACITY = MOMCAPACITY;
    }

    public String getMOMLINETYPE() {
        return MOMLINETYPE;
    }

    public void setMOMLINETYPE(String MOMLINETYPE) {
        this.MOMLINETYPE = MOMLINETYPE;
    }
}
