package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wj.reportLossreportoverflow.dao;

import java.math.BigDecimal;

public class QueryReportOverflowStorageInputDao {
    private String MOMCODE;
    private String MOMONDOCUMENTTIME;
    private String MOMOFFDOCUMENTTIME;
    private String MOMWAREHOUSENAME;
    private String MOMDOCUMENTSTATE;
    private String MOMJOBNUMBER;
    private String MOMPARTSDRAWINGNUMBER;
    private String DRAWING;
    private String MOMHANDLEDBY;
    private String state;
    private Integer total;
    private Integer pageNumber;
    private BigDecimal RN;

    public String getMOMCODE() {
        return MOMCODE;
    }

    public void setMOMCODE(String MOMCODE) {
        this.MOMCODE = MOMCODE;
    }

    public String getMOMONDOCUMENTTIME() {
        return MOMONDOCUMENTTIME;
    }

    public void setMOMONDOCUMENTTIME(String MOMONDOCUMENTTIME) {
        this.MOMONDOCUMENTTIME = MOMONDOCUMENTTIME;
    }

    public String getMOMOFFDOCUMENTTIME() {
        return MOMOFFDOCUMENTTIME;
    }

    public void setMOMOFFDOCUMENTTIME(String MOMOFFDOCUMENTTIME) {
        this.MOMOFFDOCUMENTTIME = MOMOFFDOCUMENTTIME;
    }

    public String getMOMWAREHOUSENAME() {
        return MOMWAREHOUSENAME;
    }

    public void setMOMWAREHOUSENAME(String MOMWAREHOUSENAME) {
        this.MOMWAREHOUSENAME = MOMWAREHOUSENAME;
    }

    public String getMOMDOCUMENTSTATE() {
        return MOMDOCUMENTSTATE;
    }

    public void setMOMDOCUMENTSTATE(String MOMDOCUMENTSTATE) {
        this.MOMDOCUMENTSTATE = MOMDOCUMENTSTATE;
    }

    public String getMOMJOBNUMBER() {
        return MOMJOBNUMBER;
    }

    public void setMOMJOBNUMBER(String MOMJOBNUMBER) {
        this.MOMJOBNUMBER = MOMJOBNUMBER;
    }

    public String getMOMPARTSDRAWINGNUMBER() {
        return MOMPARTSDRAWINGNUMBER;
    }

    public void setMOMPARTSDRAWINGNUMBER(String MOMPARTSDRAWINGNUMBER) {
        this.MOMPARTSDRAWINGNUMBER = MOMPARTSDRAWINGNUMBER;
    }

    public String getDRAWING() {
        return DRAWING;
    }

    public void setDRAWING(String DRAWING) {
        this.DRAWING = DRAWING;
    }

    public String getMOMHANDLEDBY() {
        return MOMHANDLEDBY;
    }

    public void setMOMHANDLEDBY(String MOMHANDLEDBY) {
        this.MOMHANDLEDBY = MOMHANDLEDBY;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    public Integer getPageNumber() {
        return pageNumber;
    }

    public void setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
    }

    public BigDecimal getRN() {
        return RN;
    }

    public void setRN(BigDecimal RN) {
        this.RN = RN;
    }
}
