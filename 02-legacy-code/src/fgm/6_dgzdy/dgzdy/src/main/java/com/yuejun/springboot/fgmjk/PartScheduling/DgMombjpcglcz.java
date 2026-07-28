package com.yuejun.springboot.fgmjk.PartScheduling;

import java.util.Date;

/**
 * 部件排产记录
 */
public class DgMombjpcglcz {


    private static final long serialVersionUID = 1L;

    private String MOMPROSCHEDULTIMESTR;
    private String MOMREQUESTPARAMETER;
    private String MOMRETURNRESULT;

    /**
     * 搜索的开始时间 yyyy-MM-dd
     */
    private String MOMPROSCHEDULTIMESTAR;
    /**
     *搜索的结束时间 yyyy-MM-dd
     */
    private String MOMPROSCHEDULTIMEEND;

    /**
     * 参数类型
     * 1:查看请求参数
     * 2:查看返回结果
     */
    private Integer PARAMTYPE;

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
     *   
     */
    private String MOMLSABANDON;

    /**
     *   
     */
    private String MOMPROSCHEDULPER;

    /**
     *   
     */
    private Date MOMPROSCHEDULRETURN;

    /**
     *   
     */
    private String MOMPROSCHEDULSTATUE;

    /**
     *   
     */
    private Date MOMPROSCHEDULTIME;

    /**
     *   
     */
    private Date VERSION;

    /**
     *   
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

    public String getMOMLSABANDON() {
        return MOMLSABANDON;
    }

    public void setMOMLSABANDON(String MOMLSABANDON) {
        this.MOMLSABANDON = MOMLSABANDON;
    }

    public String getMOMPROSCHEDULPER() {
        return MOMPROSCHEDULPER;
    }

    public void setMOMPROSCHEDULPER(String MOMPROSCHEDULPER) {
        this.MOMPROSCHEDULPER = MOMPROSCHEDULPER;
    }

    public Date getMOMPROSCHEDULRETURN() {
        return MOMPROSCHEDULRETURN;
    }

    public void setMOMPROSCHEDULRETURN(Date MOMPROSCHEDULRETURN) {
        this.MOMPROSCHEDULRETURN = MOMPROSCHEDULRETURN;
    }

    public String getMOMPROSCHEDULSTATUE() {
        return MOMPROSCHEDULSTATUE;
    }

    public void setMOMPROSCHEDULSTATUE(String MOMPROSCHEDULSTATUE) {
        this.MOMPROSCHEDULSTATUE = MOMPROSCHEDULSTATUE;
    }

    public Date getMOMPROSCHEDULTIME() {
        return MOMPROSCHEDULTIME;
    }

    public void setMOMPROSCHEDULTIME(Date MOMPROSCHEDULTIME) {
        this.MOMPROSCHEDULTIME = MOMPROSCHEDULTIME;
    }

    public Date getVERSION() {
        return VERSION;
    }

    public void setVERSION(Date VERSION) {
        this.VERSION = VERSION;
    }

    public String getWORKSHOPLD() {
        return WORKSHOPLD;
    }

    public void setWORKSHOPLD(String WORKSHOPLD) {
        this.WORKSHOPLD = WORKSHOPLD;
    }

    public String getMOMPROSCHEDULTIMESTAR() {
        return MOMPROSCHEDULTIMESTAR;
    }

    public void setMOMPROSCHEDULTIMESTAR(String MOMPROSCHEDULTIMESTAR) {
        this.MOMPROSCHEDULTIMESTAR = MOMPROSCHEDULTIMESTAR;
    }

    public String getMOMPROSCHEDULTIMEEND() {
        return MOMPROSCHEDULTIMEEND;
    }

    public void setMOMPROSCHEDULTIMEEND(String MOMPROSCHEDULTIMEEND) {
        this.MOMPROSCHEDULTIMEEND = MOMPROSCHEDULTIMEEND;
    }

    public Integer getPARAMTYPE() {
        return PARAMTYPE;
    }

    public void setPARAMTYPE(Integer PARAMTYPE) {
        this.PARAMTYPE = PARAMTYPE;
    }

    public String getMOMREQUESTPARAMETER() {
        return MOMREQUESTPARAMETER;
    }

    public void setMOMREQUESTPARAMETER(String MOMREQUESTPARAMETER) {
        this.MOMREQUESTPARAMETER = MOMREQUESTPARAMETER;
    }

    public String getMOMRETURNRESULT() {
        return MOMRETURNRESULT;
    }

    public void setMOMRETURNRESULT(String MOMRETURNRESULT) {
        this.MOMRETURNRESULT = MOMRETURNRESULT;
    }

    public String getMOMPROSCHEDULTIMESTR() {
        return MOMPROSCHEDULTIMESTR;
    }

    public void setMOMPROSCHEDULTIMESTR(String MOMPROSCHEDULTIMESTR) {
        this.MOMPROSCHEDULTIMESTR = MOMPROSCHEDULTIMESTR;
    }
}
