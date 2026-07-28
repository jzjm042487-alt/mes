package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmscadatomom.dgmomglfgmscadatomom.back.fgmjk.DispatchOrderSettleAccounts;
import java.math.BigDecimal;
public class TeamGroupBg extends BaseBean{


    /**
     * 班组名称
     */
    private String MOMTEAMNAME;
    /**
     * 人员姓名
     */
    private String MOMUSERNAME;
    /**
     * 完成数量
     */
    private java.math.BigDecimal MOMCOMPLETEDQUANTNO;

    /**
     * 完成数量
     */
    private String MOMCOMPLETEDQUANTNOSTR;

    /**
     * 人员ID
     */
    private String MOMEMPLOYEEID;

    /**
     * 班组ID
     */
    private String MOMTEAMGROUP;

    /**
     * 派工单明细ID
     */
    private String MOMDISPATCHORDERDETAIL;

    /**
     * 派工单ID
     */
    private String DISPATCHORDERID;

    /**
     * 工时
     * @return
     */
    private String grbasetotalmanhour;

    /**
     * 报工时间
     */
    private String MOMENDTIME;

    public String getMOMENDTIME() {
        return MOMENDTIME;
    }

    public void setMOMENDTIME(String MOMENDTIME) {
        this.MOMENDTIME = MOMENDTIME;
    }

    public String getGrbasetotalmanhour() {
        return grbasetotalmanhour;
    }

    public void setGrbasetotalmanhour(String grbasetotalmanhour) {
        this.grbasetotalmanhour = grbasetotalmanhour;
    }

    public String getMOMTEAMNAME() {
        return MOMTEAMNAME;
    }

    public void setMOMTEAMNAME(String MOMTEAMNAME) {
        this.MOMTEAMNAME = MOMTEAMNAME;
    }

    public String getMOMUSERNAME() {
        return MOMUSERNAME;
    }

    public void setMOMUSERNAME(String MOMUSERNAME) {
        this.MOMUSERNAME = MOMUSERNAME;
    }

    public BigDecimal getMOMCOMPLETEDQUANTNO() {
        return MOMCOMPLETEDQUANTNO;
    }

    public void setMOMCOMPLETEDQUANTNO(BigDecimal MOMCOMPLETEDQUANTNO) {
        this.MOMCOMPLETEDQUANTNO = MOMCOMPLETEDQUANTNO;
    }

    public String getMOMEMPLOYEEID() {
        return MOMEMPLOYEEID;
    }

    public void setMOMEMPLOYEEID(String MOMEMPLOYEEID) {
        this.MOMEMPLOYEEID = MOMEMPLOYEEID;
    }

    public String getMOMTEAMGROUP() {
        return MOMTEAMGROUP;
    }

    public void setMOMTEAMGROUP(String MOMTEAMGROUP) {
        this.MOMTEAMGROUP = MOMTEAMGROUP;
    }

    public String getMOMDISPATCHORDERDETAIL() {
        return MOMDISPATCHORDERDETAIL;
    }

    public void setMOMDISPATCHORDERDETAIL(String MOMDISPATCHORDERDETAIL) {
        this.MOMDISPATCHORDERDETAIL = MOMDISPATCHORDERDETAIL;
    }

    public String getDISPATCHORDERID() {
        return DISPATCHORDERID;
    }

    public void setDISPATCHORDERID(String DISPATCHORDERID) {
        this.DISPATCHORDERID = DISPATCHORDERID;
    }

    public String getMOMCOMPLETEDQUANTNOSTR() {
        return MOMCOMPLETEDQUANTNOSTR;
    }

    public void setMOMCOMPLETEDQUANTNOSTR(String MOMCOMPLETEDQUANTNOSTR) {
        this.MOMCOMPLETEDQUANTNOSTR = MOMCOMPLETEDQUANTNOSTR;
    }
}
