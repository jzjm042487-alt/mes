package com.yuejun.springboot.fgmjk.AssemblyPlan;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 管屏等级明细
 */
public class DgMomGpdjMx {

    private static final long serialVersionUID = 1L;

    /**
     * 工序编码
     */
    private String PROCESSNO;

    /**
     *
     */
    private BigDecimal DGXJD;


    /**
     * 工序编码
     */
    private String MOMPROCESSCODE;

    /**
     * 工序名称
     */
    private String MOMPROCESSNAME;


    /**
     *
     */
    private String ID;

    /**
     *
     */
    private String MOMBY1;

    /**
     *
     */
    private String MOMBY10;

    /**
     *
     */
    private String MOMBY2;

    /**
     *
     */
    private String MOMBY3;

    /**
     *
     */
    private String MOMBY4;

    /**
     *
     */
    private String MOMBY5;

    /**
     *
     */
    private String MOMBY6;

    /**
     *
     */
    private String MOMBY7;

    /**
     *
     */
    private String MOMBY8;

    /**
     *
     */
    private String MOMBY9;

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
     *
     */
    private String MOMDATASTATE;

    /**
     * 工作占比
     */
    private BigDecimal MOMJOBPROPORTION;

    /**
     * 是否弃用(0:否，1: 是)
     */
    private String MOMLSABANDON;

    /**
     * 备注
     */
    private String MOMNOTES;

    /**
     * 工序id(关联DGMOMGLLJJCSJGXGL : 工序关联 的ID)
     */
    private String MOMPROCESSID;

    /**
     * 父级ID
     */
    private String PARENTID;

    /**
     * 数据所属车间
     */
    private String WORKSHOPLD;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getMOMBY1() {
        return MOMBY1;
    }

    public void setMOMBY1(String MOMBY1) {
        this.MOMBY1 = MOMBY1;
    }

    public String getMOMBY10() {
        return MOMBY10;
    }

    public void setMOMBY10(String MOMBY10) {
        this.MOMBY10 = MOMBY10;
    }

    public String getMOMBY2() {
        return MOMBY2;
    }

    public void setMOMBY2(String MOMBY2) {
        this.MOMBY2 = MOMBY2;
    }

    public String getMOMBY3() {
        return MOMBY3;
    }

    public void setMOMBY3(String MOMBY3) {
        this.MOMBY3 = MOMBY3;
    }

    public String getMOMBY4() {
        return MOMBY4;
    }

    public void setMOMBY4(String MOMBY4) {
        this.MOMBY4 = MOMBY4;
    }

    public String getMOMBY5() {
        return MOMBY5;
    }

    public void setMOMBY5(String MOMBY5) {
        this.MOMBY5 = MOMBY5;
    }

    public String getMOMBY6() {
        return MOMBY6;
    }

    public void setMOMBY6(String MOMBY6) {
        this.MOMBY6 = MOMBY6;
    }

    public String getMOMBY7() {
        return MOMBY7;
    }

    public void setMOMBY7(String MOMBY7) {
        this.MOMBY7 = MOMBY7;
    }

    public String getMOMBY8() {
        return MOMBY8;
    }

    public void setMOMBY8(String MOMBY8) {
        this.MOMBY8 = MOMBY8;
    }

    public String getMOMBY9() {
        return MOMBY9;
    }

    public void setMOMBY9(String MOMBY9) {
        this.MOMBY9 = MOMBY9;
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

    public BigDecimal getMOMJOBPROPORTION() {
        return MOMJOBPROPORTION;
    }

    public void setMOMJOBPROPORTION(BigDecimal MOMJOBPROPORTION) {
        this.MOMJOBPROPORTION = MOMJOBPROPORTION;
    }

    public String getMOMLSABANDON() {
        return MOMLSABANDON;
    }

    public void setMOMLSABANDON(String MOMLSABANDON) {
        this.MOMLSABANDON = MOMLSABANDON;
    }

    public String getMOMNOTES() {
        return MOMNOTES;
    }

    public void setMOMNOTES(String MOMNOTES) {
        this.MOMNOTES = MOMNOTES;
    }

    public String getMOMPROCESSID() {
        return MOMPROCESSID;
    }

    public void setMOMPROCESSID(String MOMPROCESSID) {
        this.MOMPROCESSID = MOMPROCESSID;
    }

    public String getPARENTID() {
        return PARENTID;
    }

    public void setPARENTID(String PARENTID) {
        this.PARENTID = PARENTID;
    }

    public String getWORKSHOPLD() {
        return WORKSHOPLD;
    }

    public void setWORKSHOPLD(String WORKSHOPLD) {
        this.WORKSHOPLD = WORKSHOPLD;
    }

    public String getMOMPROCESSCODE() {
        return MOMPROCESSCODE;
    }

    public void setMOMPROCESSCODE(String MOMPROCESSCODE) {
        this.MOMPROCESSCODE = MOMPROCESSCODE;
    }

    public String getMOMPROCESSNAME() {
        return MOMPROCESSNAME;
    }

    public void setMOMPROCESSNAME(String MOMPROCESSNAME) {
        this.MOMPROCESSNAME = MOMPROCESSNAME;
    }

    public BigDecimal getDGXJD() {
        return DGXJD;
    }

    public void setDGXJD(BigDecimal DGXJD) {
        this.DGXJD = DGXJD;
    }

    public String getPROCESSNO() {
        return PROCESSNO;
    }

    public void setPROCESSNO(String PROCESSNO) {
        this.PROCESSNO = PROCESSNO;
    }
}
