package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.extensiosnPlan103.entity;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/3/12$
 * @see
 */
public class MachineWeldingDetail {
    private String ID;
    private String PFID;//拼法id
    private String PLANTIME;//计划时间
    private String WORKCENTERNAME;
    private String ORDERSTATUS;
    private String JOBNUMBER;
    private String PARTDRAWINGNO;
    private String COMPDRAWINGNO;
    private String TUBECOILNO;//元件图号
    private BigDecimal REQUIREMENT;//需求量
    private BigDecimal MOMMACHINEWELDINGOUTPUT;//排产量
    private BigDecimal COMPLETEQTY;//完成量
    private BigDecimal R;
    private String CREATETIME;//创建时间
    private String LID;

    public BigDecimal getCOMPLETEQTY() {
        return COMPLETEQTY;
    }

    public void setCOMPLETEQTY(BigDecimal COMPLETEQTY) {
        this.COMPLETEQTY = COMPLETEQTY;
    }

    public BigDecimal getMOMMACHINEWELDINGOUTPUT() {
        return MOMMACHINEWELDINGOUTPUT;
    }

    public void setMOMMACHINEWELDINGOUTPUT(BigDecimal MOMMACHINEWELDINGOUTPUT) {
        this.MOMMACHINEWELDINGOUTPUT = MOMMACHINEWELDINGOUTPUT;
    }

    public String getLID() {
        return LID;
    }

    public void setLID(String LID) {
        this.LID = LID;
    }

    public String getCOMPDRAWINGNO() {
        return COMPDRAWINGNO;
    }

    public void setCOMPDRAWINGNO(String COMPDRAWINGNO) {
        this.COMPDRAWINGNO = COMPDRAWINGNO;
    }

    public String getPFID() {
        return PFID;
    }

    public void setPFID(String PFID) {
        this.PFID = PFID;
    }

    public BigDecimal getREQUIREMENT() {
        return REQUIREMENT;
    }

    public void setREQUIREMENT(BigDecimal REQUIREMENT) {
        this.REQUIREMENT = REQUIREMENT;
    }

    public String getCREATETIME() {
        return CREATETIME;
    }

    public void setCREATETIME(String CREATETIME) {
        this.CREATETIME = CREATETIME;
    }

    public String getTUBECOILNO() {
        return TUBECOILNO;
    }

    public void setTUBECOILNO(String TUBECOILNO) {
        this.TUBECOILNO = TUBECOILNO;
    }

    public BigDecimal getR() {
        return R;
    }

    public void setR(BigDecimal r) {
        R = r;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getWORKCENTERNAME() {
        return WORKCENTERNAME;
    }

    public void setWORKCENTERNAME(String WORKCENTERNAME) {
        this.WORKCENTERNAME = WORKCENTERNAME;
    }

    public String getORDERSTATUS() {
        return ORDERSTATUS;
    }

    public void setORDERSTATUS(String ORDERSTATUS) {
        this.ORDERSTATUS = ORDERSTATUS;
    }

    public String getJOBNUMBER() {
        return JOBNUMBER;
    }

    public void setJOBNUMBER(String JOBNUMBER) {
        this.JOBNUMBER = JOBNUMBER;
    }

    public String getPARTDRAWINGNO() {
        return PARTDRAWINGNO;
    }

    public void setPARTDRAWINGNO(String PARTDRAWINGNO) {
        this.PARTDRAWINGNO = PARTDRAWINGNO;
    }

    public String getPLANTIME() {
        return PLANTIME;
    }

    public void setPLANTIME(String PLANTIME) {
        this.PLANTIME = PLANTIME;
    }
}
