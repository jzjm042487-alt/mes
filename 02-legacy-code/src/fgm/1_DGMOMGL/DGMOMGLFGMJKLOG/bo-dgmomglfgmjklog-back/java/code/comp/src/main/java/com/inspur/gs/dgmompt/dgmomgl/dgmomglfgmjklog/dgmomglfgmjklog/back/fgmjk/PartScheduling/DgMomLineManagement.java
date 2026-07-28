package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.PartScheduling;

import java.util.Date;

/**
 * 产线管理
 */
public class DgMomLineManagement {



    private static final long serialVersionUID = 1L;


    /**
     * 最早空闲时间
     * yyyy-MM-dd HH:mm:ss
     */
    private String FREETIME;

    /**
     * 工厂名称
     */
    private String MOMFACTORYNAME;

    /**
     * 区域
     */
    private  String MOMAREANAME;

    /**
     *
     */
    private String PLANENDDATESTR;

    /**
     * 主键
     */
    private String ID;

    /**
     * 备用字段1(操作状态)
     */
    private String MOMBY1;

    /**
     * 备用字段10
     */
    private String MOMBY10;

    /**
     * 备用字段2
     */
    private String MOMBY2;

    /**
     * 备用字段3
     */
    private String MOMBY3;

    /**
     * 备用字段4
     */
    private String MOMBY4;

    /**
     * 备用字段5
     */
    private String MOMBY5;

    /**
     * 备用字段6
     */
    private String MOMBY6;

    /**
     * 备用字段7
     */
    private String MOMBY7;

    /**
     * 备用字段8
     */
    private String MOMBY8;

    /**
     * 备用字段9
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
     * 数据状态(0:有效，1:无效)
     */
    private String MOMDATASTATE;

    /**
     * 产线编码
     */
    private String MOMLINECODE;

    /**
     * 产线名称
     */
    private String MOMLINENAME;

    /**
     * 生产类型-0: 连续生产,1: 不连续生产,
     */
    private String MOMPRODUCTIONTYPE;

    /**
     * 工作中心(关联GCJMHQYGZZXGL : 工作中心管理 的ID)
     */
    private String MOMWORKCENTERNAME;

    /**
     * 版本
     */
    private Date VERSION;


    /**
     * 产线方式-0: 手动,1: 自动,
     */
    private String MOMLINEMETHOD;

    /**
     * 产线状态-1: 运行中,2: 已暂停,
     */
    private String MOMLINESTATE;

    /**
     *
     */
    private String MOMFEATURE;

    /**
     *
     */
    private String MOMISSAWING;

    /**
     *
     */
    private String MOMPRODUCTIONLINEBPAN;

    /**
     *
     */
    private String MOMSAWINGONELENGTH;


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

    public String getMOMLINECODE() {
        return MOMLINECODE;
    }

    public void setMOMLINECODE(String MOMLINECODE) {
        this.MOMLINECODE = MOMLINECODE;
    }

    public String getMOMLINENAME() {
        return MOMLINENAME;
    }

    public void setMOMLINENAME(String MOMLINENAME) {
        this.MOMLINENAME = MOMLINENAME;
    }

    public String getMOMPRODUCTIONTYPE() {
        return MOMPRODUCTIONTYPE;
    }

    public void setMOMPRODUCTIONTYPE(String MOMPRODUCTIONTYPE) {
        this.MOMPRODUCTIONTYPE = MOMPRODUCTIONTYPE;
    }

    public String getMOMWORKCENTERNAME() {
        return MOMWORKCENTERNAME;
    }

    public void setMOMWORKCENTERNAME(String MOMWORKCENTERNAME) {
        this.MOMWORKCENTERNAME = MOMWORKCENTERNAME;
    }

    public Date getVERSION() {
        return VERSION;
    }

    public void setVERSION(Date VERSION) {
        this.VERSION = VERSION;
    }

    public String getMOMFACTORYNAME() {
        return MOMFACTORYNAME;
    }

    public void setMOMFACTORYNAME(String MOMFACTORYNAME) {
        this.MOMFACTORYNAME = MOMFACTORYNAME;
    }

    public String getMOMLINEMETHOD() {
        return MOMLINEMETHOD;
    }

    public void setMOMLINEMETHOD(String MOMLINEMETHOD) {
        this.MOMLINEMETHOD = MOMLINEMETHOD;
    }

    public String getMOMLINESTATE() {
        return MOMLINESTATE;
    }

    public void setMOMLINESTATE(String MOMLINESTATE) {
        this.MOMLINESTATE = MOMLINESTATE;
    }

    public String getMOMFEATURE() {
        return MOMFEATURE;
    }

    public void setMOMFEATURE(String MOMFEATURE) {
        this.MOMFEATURE = MOMFEATURE;
    }

    public String getMOMISSAWING() {
        return MOMISSAWING;
    }

    public void setMOMISSAWING(String MOMISSAWING) {
        this.MOMISSAWING = MOMISSAWING;
    }

    public String getMOMPRODUCTIONLINEBPAN() {
        return MOMPRODUCTIONLINEBPAN;
    }

    public void setMOMPRODUCTIONLINEBPAN(String MOMPRODUCTIONLINEBPAN) {
        this.MOMPRODUCTIONLINEBPAN = MOMPRODUCTIONLINEBPAN;
    }

    public String getMOMSAWINGONELENGTH() {
        return MOMSAWINGONELENGTH;
    }

    public void setMOMSAWINGONELENGTH(String MOMSAWINGONELENGTH) {
        this.MOMSAWINGONELENGTH = MOMSAWINGONELENGTH;
    }

    public String getPLANENDDATESTR() {
        return PLANENDDATESTR;
    }

    public void setPLANENDDATESTR(String PLANENDDATESTR) {
        this.PLANENDDATESTR = PLANENDDATESTR;
    }



    public String getMOMAREANAME() {
        return MOMAREANAME;
    }

    public void setMOMAREANAME(String MOMAREANAME) {
        this.MOMAREANAME = MOMAREANAME;
    }

    public String getFREETIME() {
        return FREETIME;
    }

    public void setFREETIME(String FREETIME) {
        this.FREETIME = FREETIME;
    }
}
