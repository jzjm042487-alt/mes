package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.vo;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.entity.TeamPlanData;


import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @date 2023/10/7$
 * @see
 */
public class PlanningDataVo {
    private String MOMCOMPID;//
    private String MOMPARTORDERID;//部件订单id
    private String MOMSTARTTIME;
    private String MOMENDTIME;//计划完成时间
    private BigDecimal MOMINVENTORYQUANTITY;//库存量
    private BigDecimal PENDINGPRODUCTION;//待排产量
    private BigDecimal SCHEDULABLEPRODUCTION;//可排产量
    private BigDecimal SCHEDULEDPRODUCTION;//本次排产量
    private String MOMTEAMID;//班组id
    private String MOMTEAMNAME;//班组名称
    private String Momtype;
    private List<TeamPlanData> teamPlanData;
    private String nos;

    public String getNos() {
        return nos;
    }

    public void setNos(String nos) {
        this.nos = nos;
    }

    public List<TeamPlanData> getTeamPlanData() {
        return teamPlanData;
    }
    public void setTeamPlanData(List<TeamPlanData> teamPlanData) {
        this.teamPlanData = teamPlanData;
    }

    public String getMOMCOMPID() {
        return MOMCOMPID;
    }

    public void setMOMCOMPID(String MOMCOMPID) {
        this.MOMCOMPID = MOMCOMPID;
    }

    public String getMOMTEAMID() {
        return MOMTEAMID;
    }

    public void setMOMTEAMID(String MOMTEAMID) {
        this.MOMTEAMID = MOMTEAMID;
    }

    public String getMOMTEAMNAME() {
        return MOMTEAMNAME;
    }

    public void setMOMTEAMNAME(String MOMTEAMNAME) {
        this.MOMTEAMNAME = MOMTEAMNAME;
    }

    public String getMomtype() {
        return Momtype;
    }

    public void setMomtype(String momtype) {
        Momtype = momtype;
    }

    public String getMOMPARTORDERID() {
        return MOMPARTORDERID;
    }

    public void setMOMPARTORDERID(String MOMPARTORDERID) {
        this.MOMPARTORDERID = MOMPARTORDERID;
    }

    public String getMOMSTARTTIME() {
        return MOMSTARTTIME;
    }

    public void setMOMSTARTTIME(String MOMSTARTTIME) {
        this.MOMSTARTTIME = MOMSTARTTIME;
    }

    public String getMOMENDTIME() {
        return MOMENDTIME;
    }

    public void setMOMENDTIME(String MOMENDTIME) {
        this.MOMENDTIME = MOMENDTIME;
    }

    public BigDecimal getMOMINVENTORYQUANTITY() {
        return MOMINVENTORYQUANTITY;
    }

    public void setMOMINVENTORYQUANTITY(BigDecimal MOMINVENTORYQUANTITY) {
        this.MOMINVENTORYQUANTITY = MOMINVENTORYQUANTITY;
    }

    public BigDecimal getPENDINGPRODUCTION() {
        return PENDINGPRODUCTION;
    }

    public void setPENDINGPRODUCTION(BigDecimal PENDINGPRODUCTION) {
        this.PENDINGPRODUCTION = PENDINGPRODUCTION;
    }

    public BigDecimal getSCHEDULABLEPRODUCTION() {
        return SCHEDULABLEPRODUCTION;
    }

    public void setSCHEDULABLEPRODUCTION(BigDecimal SCHEDULABLEPRODUCTION) {
        this.SCHEDULABLEPRODUCTION = SCHEDULABLEPRODUCTION;
    }

    public BigDecimal getSCHEDULEDPRODUCTION() {
        return SCHEDULEDPRODUCTION;
    }

    public void setSCHEDULEDPRODUCTION(BigDecimal SCHEDULEDPRODUCTION) {
        this.SCHEDULEDPRODUCTION = SCHEDULEDPRODUCTION;
    }
}
