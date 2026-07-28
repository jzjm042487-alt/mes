package com.yuejun.springboot.fgmjk.DispatchOrderSettleAccounts;


import java.sql.Date;

public class DgMomFgmJs extends BaseBean {
    private static final long serialVersionUID = 1L;

    /**
     * 所属部件ID
     */
    private String SSBJGUID;

    /**
     * 所属部件版本
     */
    private String SSBJBB;

    /**
     * 零件名称
     */
    private String COMPNAME;

    /**
     * 出产车间
     */
    private String FARM;
    private String CREATEDATE;

    /**
     * 搜索条件1
     * 开始
     */
    private String SEARCHTIME1;

    /**
     * 搜索条件2
     * 结束
     */

    private String SEARCHTIME2;

    /**
     * 部件信息
     */
    private String BJXX;

    /**
     * 文件号
     */

    private String MOMFILENUMBERS;

    /**
     * 零件图号
     */
    private String MOMCOMPONENTDRAWINGNO;

    /**
     * 所属部件ID
     */

    private String SSBJID;

    /**
     * 零件图号
     */

    private String DRAWING;
    /**
     * 派工单ID
     */
    private String DISPATCHORDERID;

    /**
     * 派工单报工人
     */
    private String REPORTINGWORKER;

    /**
     * 派工单报工时间
     */
    private String REPORTWORKTIME;


    /**
     * 质检人
     */
    private String QUALITYINSPECTORS;

    /**
     * 审核人
     */
    private String AUDITOR;

    /**
     * 审核时间
     */
    private String AUDITORTIME;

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
     * 派工单ID
     */
    private String MOMDISPATCHORDERID;

    /**
     * 审核状态 1通过  2驳回
     */
    private String MOMLSABANDON;

    /**
     * 数据父ID
     */
    private String MOMPARTID;

    /**
     * 审批意见
     */
    private String MOMREMARK;

    /**
     * 班组ID
     */
    private String MOMTEAMGROUPID;

    /**
     *
     */
    private Date VERSION;

    /**
     * 班组名称
     */
    private String MOMTEAMNAME;

    /**
     * 车间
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

    public String getMOMDISPATCHORDERID() {
        return MOMDISPATCHORDERID;
    }

    public void setMOMDISPATCHORDERID(String MOMDISPATCHORDERID) {
        this.MOMDISPATCHORDERID = MOMDISPATCHORDERID;
    }

    public String getMOMLSABANDON() {
        return MOMLSABANDON;
    }

    public void setMOMLSABANDON(String MOMLSABANDON) {
        this.MOMLSABANDON = MOMLSABANDON;
    }

    public String getMOMPARTID() {
        return MOMPARTID;
    }

    public void setMOMPARTID(String MOMPARTID) {
        this.MOMPARTID = MOMPARTID;
    }

    public String getMOMREMARK() {
        return MOMREMARK;
    }

    public void setMOMREMARK(String MOMREMARK) {
        this.MOMREMARK = MOMREMARK;
    }

    public String getMOMTEAMGROUPID() {
        return MOMTEAMGROUPID;
    }

    public void setMOMTEAMGROUPID(String MOMTEAMGROUPID) {
        this.MOMTEAMGROUPID = MOMTEAMGROUPID;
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

    public String getAUDITOR() {
        return AUDITOR;
    }

    public void setAUDITOR(String AUDITOR) {
        this.AUDITOR = AUDITOR;
    }

    public String getAUDITORTIME() {
        return AUDITORTIME;
    }

    public void setAUDITORTIME(String AUDITORTIME) {
        this.AUDITORTIME = AUDITORTIME;
    }

    public String getMOMTEAMNAME() {
        return MOMTEAMNAME;
    }

    public void setMOMTEAMNAME(String MOMTEAMNAME) {
        this.MOMTEAMNAME = MOMTEAMNAME;
    }

    public String getDISPATCHORDERID() {
        return DISPATCHORDERID;
    }

    public void setDISPATCHORDERID(String DISPATCHORDERID) {
        this.DISPATCHORDERID = DISPATCHORDERID;
    }

    public String getREPORTINGWORKER() {
        return REPORTINGWORKER;
    }

    public void setREPORTINGWORKER(String REPORTINGWORKER) {
        this.REPORTINGWORKER = REPORTINGWORKER;
    }

    public String getREPORTWORKTIME() {
        return REPORTWORKTIME;
    }

    public void setREPORTWORKTIME(String REPORTWORKTIME) {
        this.REPORTWORKTIME = REPORTWORKTIME;
    }

    public String getQUALITYINSPECTORS() {
        return QUALITYINSPECTORS;
    }

    public void setQUALITYINSPECTORS(String QUALITYINSPECTORS) {
        this.QUALITYINSPECTORS = QUALITYINSPECTORS;
    }

    public String getSSBJID() {
        return SSBJID;
    }

    public void setSSBJID(String SSBJID) {
        this.SSBJID = SSBJID;
    }

    public String getMOMCOMPONENTDRAWINGNO() {
        return MOMCOMPONENTDRAWINGNO;
    }

    public void setMOMCOMPONENTDRAWINGNO(String MOMCOMPONENTDRAWINGNO) {
        this.MOMCOMPONENTDRAWINGNO = MOMCOMPONENTDRAWINGNO;
    }

    public String getMOMFILENUMBERS() {
        return MOMFILENUMBERS;
    }

    public void setMOMFILENUMBERS(String MOMFILENUMBERS) {
        this.MOMFILENUMBERS = MOMFILENUMBERS;
    }

    public String getBJXX() {
        return BJXX;
    }

    public void setBJXX(String BJXX) {
        this.BJXX = BJXX;
    }

    public String getDRAWING() {
        return DRAWING;
    }

    public void setDRAWING(String DRAWING) {
        this.DRAWING = DRAWING;
    }


    public String getSSBJGUID() {
        return SSBJGUID;
    }

    public void setSSBJGUID(String SSBJGUID) {
        this.SSBJGUID = SSBJGUID;
    }

    public String getSSBJBB() {
        return SSBJBB;
    }

    public void setSSBJBB(String SSBJBB) {
        this.SSBJBB = SSBJBB;
    }

    public String getCOMPNAME() {
        return COMPNAME;
    }

    public void setCOMPNAME(String COMPNAME) {
        this.COMPNAME = COMPNAME;
    }

    public String getFARM() {
        return FARM;
    }

    public void setFARM(String FARM) {
        this.FARM = FARM;
    }

    public String getCREATEDATE() {
        return CREATEDATE;
    }

    public void setCREATEDATE(String CREATEDATE) {
        this.CREATEDATE = CREATEDATE;
    }

    public String getSEARCHTIME1() {
        return SEARCHTIME1;
    }

    public void setSEARCHTIME1(String SEARCHTIME1) {
        this.SEARCHTIME1 = SEARCHTIME1;
    }

    public String getSEARCHTIME2() {
        return SEARCHTIME2;
    }

    public void setSEARCHTIME2(String SEARCHTIME2) {
        this.SEARCHTIME2 = SEARCHTIME2;
    }
}
