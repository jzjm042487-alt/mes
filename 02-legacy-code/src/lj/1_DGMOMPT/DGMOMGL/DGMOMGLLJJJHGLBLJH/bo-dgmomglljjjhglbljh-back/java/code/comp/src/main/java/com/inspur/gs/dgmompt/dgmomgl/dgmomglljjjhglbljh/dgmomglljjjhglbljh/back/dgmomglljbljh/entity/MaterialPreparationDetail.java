package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglbljh.dgmomglljjjhglbljh.back.dgmomglljbljh.entity;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2023/10/28$
 * @see
 */
public class MaterialPreparationDetail {
    private String ID;//部件id
    private String MOMJOBNUMBER;//工号
    private String MOMCOMPONENTDRAWINGNO;//部件图号
    private String MOMCOMPONENTDRAWINGNANE;//部件名称
    private String MATERIALSPECIFICATIONS;//材质规格
    private BigDecimal CHAMFERNUMBER;//倒角数
    private BigDecimal WELDTOTALNUMBER;//焊口数
    private BigDecimal COMPLETETOTALNUMBER;//总完成数
    private String MOMPROJECTPLAN;//项目计划
    private String STATUS;
    private String PID;//排料主表id
    private String QID;//切法id
    private String MOMLEFTCHAMFER;//左倒角
    private String MOMRIGHTCHAMFER;//右倒角
    private String MOMCOMPLETETIME;//完成时间节点
    private BigDecimal CHAMFERCOMPLETEQTY;//倒角完成数
    private BigDecimal WELDCOMPLETEQTY;//焊口完成数
    private BigDecimal MOMUSENUMBER;//使用原料数量
    private String STARTTIME;
    private String ENDTIME;
    private String MOMISSUEDSTATUS;//下发集控状态
    private String jId;//计划id

    public String getjId() {
        return jId;
    }

    public void setjId(String jId) {
        this.jId = jId;
    }
    public String getMOMISSUEDSTATUS() {
        return MOMISSUEDSTATUS;
    }

    public void setMOMISSUEDSTATUS(String MOMISSUEDSTATUS) {
        this.MOMISSUEDSTATUS = MOMISSUEDSTATUS;
    }

    public String getSTARTTIME() {
        return STARTTIME;
    }

    public void setSTARTTIME(String STARTTIME) {
        this.STARTTIME = STARTTIME;
    }

    public String getENDTIME() {
        return ENDTIME;
    }

    public void setENDTIME(String ENDTIME) {
        this.ENDTIME = ENDTIME;
    }

    public String getQID() {
        return QID;
    }

    public void setQID(String QID) {
        this.QID = QID;
    }

    public BigDecimal getMOMUSENUMBER() {
        return MOMUSENUMBER;
    }

    public void setMOMUSENUMBER(BigDecimal MOMUSENUMBER) {
        this.MOMUSENUMBER = MOMUSENUMBER;
    }

    public BigDecimal getCHAMFERCOMPLETEQTY() {
        return CHAMFERCOMPLETEQTY;
    }

    public void setCHAMFERCOMPLETEQTY(BigDecimal CHAMFERCOMPLETEQTY) {
        this.CHAMFERCOMPLETEQTY = CHAMFERCOMPLETEQTY;
    }

    public BigDecimal getWELDCOMPLETEQTY() {
        return WELDCOMPLETEQTY;
    }

    public void setWELDCOMPLETEQTY(BigDecimal WELDCOMPLETEQTY) {
        this.WELDCOMPLETEQTY = WELDCOMPLETEQTY;
    }

    public String getMOMCOMPLETETIME() {
        return MOMCOMPLETETIME;
    }

    public void setMOMCOMPLETETIME(String MOMCOMPLETETIME) {
        this.MOMCOMPLETETIME = MOMCOMPLETETIME;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getPID() {
        return PID;
    }

    public void setPID(String PID) {
        this.PID = PID;
    }

    public String getMOMLEFTCHAMFER() {
        return MOMLEFTCHAMFER;
    }

    public void setMOMLEFTCHAMFER(String MOMLEFTCHAMFER) {
        this.MOMLEFTCHAMFER = MOMLEFTCHAMFER;
    }

    public String getMOMRIGHTCHAMFER() {
        return MOMRIGHTCHAMFER;
    }

    public void setMOMRIGHTCHAMFER(String MOMRIGHTCHAMFER) {
        this.MOMRIGHTCHAMFER = MOMRIGHTCHAMFER;
    }

    public String getMOMJOBNUMBER() {
        return MOMJOBNUMBER;
    }

    public void setMOMJOBNUMBER(String MOMJOBNUMBER) {
        this.MOMJOBNUMBER = MOMJOBNUMBER;
    }

    public String getMOMCOMPONENTDRAWINGNO() {
        return MOMCOMPONENTDRAWINGNO;
    }

    public void setMOMCOMPONENTDRAWINGNO(String MOMCOMPONENTDRAWINGNO) {
        this.MOMCOMPONENTDRAWINGNO = MOMCOMPONENTDRAWINGNO;
    }

    public String getMOMCOMPONENTDRAWINGNANE() {
        return MOMCOMPONENTDRAWINGNANE;
    }

    public void setMOMCOMPONENTDRAWINGNANE(String MOMCOMPONENTDRAWINGNANE) {
        this.MOMCOMPONENTDRAWINGNANE = MOMCOMPONENTDRAWINGNANE;
    }

    public String getMATERIALSPECIFICATIONS() {
        return MATERIALSPECIFICATIONS;
    }

    public void setMATERIALSPECIFICATIONS(String MATERIALSPECIFICATIONS) {
        this.MATERIALSPECIFICATIONS = MATERIALSPECIFICATIONS;
    }

    public BigDecimal getCHAMFERNUMBER() {
        return CHAMFERNUMBER;
    }

    public void setCHAMFERNUMBER(BigDecimal CHAMFERNUMBER) {
        this.CHAMFERNUMBER = CHAMFERNUMBER;
    }

    public BigDecimal getWELDTOTALNUMBER() {
        return WELDTOTALNUMBER;
    }

    public void setWELDTOTALNUMBER(BigDecimal WELDTOTALNUMBER) {
        this.WELDTOTALNUMBER = WELDTOTALNUMBER;
    }

    public BigDecimal getCOMPLETETOTALNUMBER() {
        return COMPLETETOTALNUMBER;
    }

    public void setCOMPLETETOTALNUMBER(BigDecimal COMPLETETOTALNUMBER) {
        this.COMPLETETOTALNUMBER = COMPLETETOTALNUMBER;
    }

    public String getMOMPROJECTPLAN() {
        return MOMPROJECTPLAN;
    }

    public void setMOMPROJECTPLAN(String MOMPROJECTPLAN) {
        this.MOMPROJECTPLAN = MOMPROJECTPLAN;
    }

    public String getSTATUS() {
        return STATUS;
    }

    public void setSTATUS(String STATUS) {
        this.STATUS = STATUS;
    }
}
