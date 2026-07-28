package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.RollingPlan;

import java.math.BigDecimal;
import java.util.Date;

/**
 * DGMOMPTDGMOMGLHQYJHCN(机焊产能)
 */
public class DgMomJHCN {
    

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
     * 头数
     */
    private BigDecimal MOMHEADNUMBER;

    /**
     * 下限值比较符-0: ＞,1: ≥,
     */
    private String MOMLOWERLIMITOPERATOR;

    /**
     * 壁厚下限值
     */
    private BigDecimal MOMLOWERLIMITWALLTHICKNESS;

    /**
     * 单头焊接时间
     */
    private BigDecimal MOMSINGLEHEADWELDTIME;

    /**
     * 上限值比较符-0: ＜,1: ≤,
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
     * 线别-0: 自动线,1: 手工线,
     */
    private String MOMLINETYPE;

    /**
     *  
     */
    private String MOMPROCESSINGTYPE;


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

    public BigDecimal getMOMHEADNUMBER() {
        return MOMHEADNUMBER;
    }

    public void setMOMHEADNUMBER(BigDecimal MOMHEADNUMBER) {
        this.MOMHEADNUMBER = MOMHEADNUMBER;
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

    public BigDecimal getMOMSINGLEHEADWELDTIME() {
        return MOMSINGLEHEADWELDTIME;
    }

    public void setMOMSINGLEHEADWELDTIME(BigDecimal MOMSINGLEHEADWELDTIME) {
        this.MOMSINGLEHEADWELDTIME = MOMSINGLEHEADWELDTIME;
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

    public String getMOMLINETYPE() {
        return MOMLINETYPE;
    }

    public void setMOMLINETYPE(String MOMLINETYPE) {
        this.MOMLINETYPE = MOMLINETYPE;
    }

    public String getMOMPROCESSINGTYPE() {
        return MOMPROCESSINGTYPE;
    }

    public void setMOMPROCESSINGTYPE(String MOMPROCESSINGTYPE) {
        this.MOMPROCESSINGTYPE = MOMPROCESSINGTYPE;
    }
}
