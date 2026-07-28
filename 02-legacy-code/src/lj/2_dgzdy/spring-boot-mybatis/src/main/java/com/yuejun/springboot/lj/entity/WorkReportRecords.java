package com.yuejun.springboot.lj.entity;


import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2023/12/11$
 * @see
 */
public class WorkReportRecords {
    private String PROCESSNAME;//工序名称
    private BigDecimal COMPQTY;//完成数
    private String startTime;//开始时间
    private String endTime;//结束时间
    private String status;
    private String PARTSDRAWINGNUMBER;//部件图号
    private String LJLB;//零件类别
    private String JOBNUMBER;
    private String COMPONENTDRAWINGNUMBER;
    private String PROCESSCONTENT;
    private String REPORTTIME;
    private String MOMCOMPLETEDQUANTNO;

    public String getMOMCOMPLETEDQUANTNO() {
        return MOMCOMPLETEDQUANTNO;
    }

    public void setMOMCOMPLETEDQUANTNO(String MOMCOMPLETEDQUANTNO) {
        this.MOMCOMPLETEDQUANTNO = MOMCOMPLETEDQUANTNO;
    }

    public String getJOBNUMBER() {
        return JOBNUMBER;
    }

    public void setJOBNUMBER(String JOBNUMBER) {
        this.JOBNUMBER = JOBNUMBER;
    }

    public String getCOMPONENTDRAWINGNUMBER() {
        return COMPONENTDRAWINGNUMBER;
    }

    public void setCOMPONENTDRAWINGNUMBER(String COMPONENTDRAWINGNUMBER) {
        this.COMPONENTDRAWINGNUMBER = COMPONENTDRAWINGNUMBER;
    }

    public String getPROCESSCONTENT() {
        return PROCESSCONTENT;
    }

    public void setPROCESSCONTENT(String PROCESSCONTENT) {
        this.PROCESSCONTENT = PROCESSCONTENT;
    }

    public String getREPORTTIME() {
        return REPORTTIME;
    }

    public void setREPORTTIME(String REPORTTIME) {
        this.REPORTTIME = REPORTTIME;
    }

    public String getLJLB() {
        return LJLB;
    }

    public void setLJLB(String LJLB) {
        this.LJLB = LJLB;
    }

    public String getPARTSDRAWINGNUMBER() {
        return PARTSDRAWINGNUMBER;
    }

    public void setPARTSDRAWINGNUMBER(String PARTSDRAWINGNUMBER) {
        this.PARTSDRAWINGNUMBER = PARTSDRAWINGNUMBER;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPROCESSNAME() {
        return PROCESSNAME;
    }

    public void setPROCESSNAME(String PROCESSNAME) {
        this.PROCESSNAME = PROCESSNAME;
    }

    public BigDecimal getCOMPQTY() {
        return COMPQTY;
    }

    public void setCOMPQTY(BigDecimal COMPQTY) {
        this.COMPQTY = COMPQTY;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }
}
