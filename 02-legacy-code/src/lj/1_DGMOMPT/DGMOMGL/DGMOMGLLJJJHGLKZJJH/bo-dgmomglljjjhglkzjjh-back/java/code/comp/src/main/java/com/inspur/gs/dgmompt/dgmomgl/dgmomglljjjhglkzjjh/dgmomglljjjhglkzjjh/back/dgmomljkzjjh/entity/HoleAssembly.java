package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglkzjjh.dgmomglljjjhglkzjjh.back.dgmomljkzjjh.entity;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2023/10/19$
 * @see
 */
public class HoleAssembly {
    private String ID;//零件订单id
    private String JOBNUMBER;//工号
    private String PARTSDRAWINGNUMBER;//部件号
    private String COMPONENTDRAWINGNUMBER;//零件图号
    private BigDecimal HOLESTOTALQTY;//孔组数
    private BigDecimal COMPLETEQTY;//完成数
    private BigDecimal DISPATCHINGQTY;//派发数量
    private String LEADTIME;//出产日期
    private String DISPATCHINGGROUP;//派发班组
    private String PLANCOMPLETETIME;//计划完成时间
    private String REALITYCOMPLETIONTIME;//实际完成时间
    private String STATUS;
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量
    private String starttime;
    private String endtime;
    private String MOMPROJECTNAME;//项目名称
    private String MOMPROJECTPLAN;//项目计划
    private String PARTNAME;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getJOBNUMBER() {
        return JOBNUMBER;
    }

    public void setJOBNUMBER(String JOBNUMBER) {
        this.JOBNUMBER = JOBNUMBER;
    }

    public String getPARTSDRAWINGNUMBER() {
        return PARTSDRAWINGNUMBER;
    }

    public void setPARTSDRAWINGNUMBER(String PARTSDRAWINGNUMBER) {
        this.PARTSDRAWINGNUMBER = PARTSDRAWINGNUMBER;
    }

    public String getCOMPONENTDRAWINGNUMBER() {
        return COMPONENTDRAWINGNUMBER;
    }

    public void setCOMPONENTDRAWINGNUMBER(String COMPONENTDRAWINGNUMBER) {
        this.COMPONENTDRAWINGNUMBER = COMPONENTDRAWINGNUMBER;
    }

    public BigDecimal getHOLESTOTALQTY() {
        return HOLESTOTALQTY;
    }

    public void setHOLESTOTALQTY(BigDecimal HOLESTOTALQTY) {
        this.HOLESTOTALQTY = HOLESTOTALQTY;
    }

    public BigDecimal getCOMPLETEQTY() {
        return COMPLETEQTY;
    }

    public void setCOMPLETEQTY(BigDecimal COMPLETEQTY) {
        this.COMPLETEQTY = COMPLETEQTY;
    }

    public BigDecimal getDISPATCHINGQTY() {
        return DISPATCHINGQTY;
    }

    public void setDISPATCHINGQTY(BigDecimal DISPATCHINGQTY) {
        this.DISPATCHINGQTY = DISPATCHINGQTY;
    }

    public String getLEADTIME() {
        return LEADTIME;
    }

    public void setLEADTIME(String LEADTIME) {
        this.LEADTIME = LEADTIME;
    }

    public String getDISPATCHINGGROUP() {
        return DISPATCHINGGROUP;
    }

    public void setDISPATCHINGGROUP(String DISPATCHINGGROUP) {
        this.DISPATCHINGGROUP = DISPATCHINGGROUP;
    }

    public String getPLANCOMPLETETIME() {
        return PLANCOMPLETETIME;
    }

    public void setPLANCOMPLETETIME(String PLANCOMPLETETIME) {
        this.PLANCOMPLETETIME = PLANCOMPLETETIME;
    }

    public String getREALITYCOMPLETIONTIME() {
        return REALITYCOMPLETIONTIME;
    }

    public void setREALITYCOMPLETIONTIME(String REALITYCOMPLETIONTIME) {
        this.REALITYCOMPLETIONTIME = REALITYCOMPLETIONTIME;
    }

    public String getSTATUS() {
        return STATUS;
    }

    public void setSTATUS(String STATUS) {
        this.STATUS = STATUS;
    }

    public Integer getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public String getStarttime() {
        return starttime;
    }

    public void setStarttime(String starttime) {
        this.starttime = starttime;
    }

    public String getEndtime() {
        return endtime;
    }

    public void setEndtime(String endtime) {
        this.endtime = endtime;
    }

    public String getMOMPROJECTNAME() {
        return MOMPROJECTNAME;
    }

    public void setMOMPROJECTNAME(String MOMPROJECTNAME) {
        this.MOMPROJECTNAME = MOMPROJECTNAME;
    }

    public String getMOMPROJECTPLAN() {
        return MOMPROJECTPLAN;
    }

    public void setMOMPROJECTPLAN(String MOMPROJECTPLAN) {
        this.MOMPROJECTPLAN = MOMPROJECTPLAN;
    }

    public String getPARTNAME() {
        return PARTNAME;
    }

    public void setPARTNAME(String PARTNAME) {
        this.PARTNAME = PARTNAME;
    }
}
