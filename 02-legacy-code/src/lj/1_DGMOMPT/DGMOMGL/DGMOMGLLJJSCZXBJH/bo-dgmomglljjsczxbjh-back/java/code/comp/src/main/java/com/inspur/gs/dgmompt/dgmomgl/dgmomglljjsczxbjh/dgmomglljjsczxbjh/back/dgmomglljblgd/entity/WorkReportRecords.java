package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.entity;


import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2023/12/11$
 * @see
 */
public class WorkReportRecords {
    private String processname;//工序名称
    private BigDecimal compqty;//完成数
    private String startTime;//开始时间
    private String endTime;//结束时间
    private String status;
    private String partsdrawingnumber;//部件图号
    private String ljlb;//零件类别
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

    public String getProcessname() {
        return processname;
    }

    public void setProcessname(String processname) {
        this.processname = processname;
    }

    public BigDecimal getCompqty() {
        return compqty;
    }

    public void setCompqty(BigDecimal compqty) {
        this.compqty = compqty;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPartsdrawingnumber() {
        return partsdrawingnumber;
    }

    public void setPartsdrawingnumber(String partsdrawingnumber) {
        this.partsdrawingnumber = partsdrawingnumber;
    }

    public String getLjlb() {
        return ljlb;
    }

    public void setLjlb(String ljlb) {
        this.ljlb = ljlb;
    }
}
