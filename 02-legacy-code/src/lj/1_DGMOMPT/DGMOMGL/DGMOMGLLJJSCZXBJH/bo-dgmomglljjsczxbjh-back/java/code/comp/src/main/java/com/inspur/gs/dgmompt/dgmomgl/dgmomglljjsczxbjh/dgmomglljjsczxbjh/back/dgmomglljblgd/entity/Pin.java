package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.entity;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2023/12/15$
 * @see
 */
public class Pin {
    private String ID;
    private String BID;//分批id
    private String JOBNUMBER;//工号
    private String PARTSDRAWINGNUMBER;//部件图号
    private String PLANTIME;//计划时间
    private String COMPONENTDRAWINGNUMBER;//零件图号
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量
    private BigDecimal R;//行
    private String momstatus;//状态(0:未完成 1:已完成)
    private String BATNO;
    private String starttime;
    private String endtime;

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
    public String getBATNO() {
        return BATNO;
    }

    public void setBATNO(String BATNO) {
        this.BATNO = BATNO;
    }

    public String getMomstatus() {
        return momstatus;
    }

    public void setMomstatus(String momstatus) {
        this.momstatus = momstatus;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public BigDecimal getR() {
        return R;
    }

    public void setR(BigDecimal r) {
        R = r;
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

    public String getBID() {
        return BID;
    }

    public void setBID(String BID) {
        this.BID = BID;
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

    public String getPLANTIME() {
        return PLANTIME;
    }

    public void setPLANTIME(String PLANTIME) {
        this.PLANTIME = PLANTIME;
    }

    public String getCOMPONENTDRAWINGNUMBER() {
        return COMPONENTDRAWINGNUMBER;
    }

    public void setCOMPONENTDRAWINGNUMBER(String COMPONENTDRAWINGNUMBER) {
        this.COMPONENTDRAWINGNUMBER = COMPONENTDRAWINGNUMBER;
    }
}
