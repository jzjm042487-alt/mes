package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglwgjh.dgmomglljjjhglwgjh.back.dgmomglljwgjh.entity;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2023/10/16$
 * @see
 */
public class ElbowPlan {
    private String ID;
    private String MOMJOBNUMBER;//工号
    private String PARTSDRAWINGNUMBER;//部件图号
    private BigDecimal TOTALELBOWQTY;//总弯管数量
    private BigDecimal  TOTALANGLEHEADQTY;//总弯头数量
    private BigDecimal DISPATCHINGQTY;//派发数量
    private BigDecimal COMPLETEQTY;//完成数量
    private String LEADTIME;//出产日期
    private String PLANSTARTTIME;//计划开始时间
    private String MOMCOMPLETETIME;//计划完成时间
    private String REALITYCOMPLETIONTIME;//实际完成时间
    private String STATUS;
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量
    private String starttime;
    private String endtime;
    private String MOMBY1;
    private BigDecimal MOMNUMBER;
    private String MOMPROJECTNAME;//项目名称
    private String MOMPROJECTPLAN;//项目计划
    private String PARTNAME;
    private String MOMHOLEASSEMBLYNO;//孔组件编号

    public String getMOMHOLEASSEMBLYNO() {
        return MOMHOLEASSEMBLYNO;
    }

    public void setMOMHOLEASSEMBLYNO(String MOMHOLEASSEMBLYNO) {
        this.MOMHOLEASSEMBLYNO = MOMHOLEASSEMBLYNO;
    }

    public String getPARTNAME() {
        return PARTNAME;
    }

    public void setPARTNAME(String PARTNAME) {
        this.PARTNAME = PARTNAME;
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

    public BigDecimal getMOMNUMBER() {
        return MOMNUMBER;
    }

    public void setMOMNUMBER(BigDecimal MOMNUMBER) {
        this.MOMNUMBER = MOMNUMBER;
    }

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

    public String getMOMCOMPLETETIME() {
        return MOMCOMPLETETIME;
    }

    public void setMOMCOMPLETETIME(String MOMCOMPLETETIME) {
        this.MOMCOMPLETETIME = MOMCOMPLETETIME;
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

    public String getMOMJOBNUMBER() {
        return MOMJOBNUMBER;
    }

    public void setMOMJOBNUMBER(String MOMJOBNUMBER) {
        this.MOMJOBNUMBER = MOMJOBNUMBER;
    }

    public String getPARTSDRAWINGNUMBER() {
        return PARTSDRAWINGNUMBER;
    }

    public void setPARTSDRAWINGNUMBER(String PARTSDRAWINGNUMBER) {
        this.PARTSDRAWINGNUMBER = PARTSDRAWINGNUMBER;
    }

    public BigDecimal getTOTALELBOWQTY() {
        return TOTALELBOWQTY;
    }

    public void setTOTALELBOWQTY(BigDecimal TOTALELBOWQTY) {
        this.TOTALELBOWQTY = TOTALELBOWQTY;
    }

    public BigDecimal getTOTALANGLEHEADQTY() {
        return TOTALANGLEHEADQTY;
    }

    public void setTOTALANGLEHEADQTY(BigDecimal TOTALANGLEHEADQTY) {
        this.TOTALANGLEHEADQTY = TOTALANGLEHEADQTY;
    }

    public BigDecimal getDISPATCHINGQTY() {
        return DISPATCHINGQTY;
    }

    public void setDISPATCHINGQTY(BigDecimal DISPATCHINGQTY) {
        this.DISPATCHINGQTY = DISPATCHINGQTY;
    }

    public BigDecimal getCOMPLETEQTY() {
        return COMPLETEQTY;
    }

    public void setCOMPLETEQTY(BigDecimal COMPLETEQTY) {
        this.COMPLETEQTY = COMPLETEQTY;
    }

    public String getLEADTIME() {
        return LEADTIME;
    }

    public void setLEADTIME(String LEADTIME) {
        this.LEADTIME = LEADTIME;
    }

    public String getPLANSTARTTIME() {
        return PLANSTARTTIME;
    }

    public void setPLANSTARTTIME(String PLANSTARTTIME) {
        this.PLANSTARTTIME = PLANSTARTTIME;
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
}
