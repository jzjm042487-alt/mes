package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.WeldingTaskWT.vo;

/**
 * 部件订单信息查询条件（工号、部件号、项目计划年/月均可为空）
 */
public class WeldingTaskPartOrderQuery {

    /**
     * 工号
     */
    private String JOBNUMBER;

    /**
     * 部件号（部件图号）
     */
    private String PARTDRAWINGNUMBER;

    /**
     * 项目计划年份（按 MOMPROJECTPLAN 前4位匹配，如 2026）
     */
    private String SEARCHYEAR;

    /**
     * 项目计划月份（按 MOMPROJECTPLAN 第6-7位匹配，如 4 或 04）
     */
    private String SEARCHMONTH;

    public String getJOBNUMBER() {
        return JOBNUMBER;
    }

    public void setJOBNUMBER(String JOBNUMBER) {
        this.JOBNUMBER = JOBNUMBER;
    }

    public String getPARTDRAWINGNUMBER() {
        return PARTDRAWINGNUMBER;
    }

    public void setPARTDRAWINGNUMBER(String PARTDRAWINGNUMBER) {
        this.PARTDRAWINGNUMBER = PARTDRAWINGNUMBER;
    }

    public String getSEARCHYEAR() {
        return SEARCHYEAR;
    }

    public void setSEARCHYEAR(String SEARCHYEAR) {
        this.SEARCHYEAR = SEARCHYEAR;
    }

    public String getSEARCHMONTH() {
        return SEARCHMONTH;
    }

    public void setSEARCHMONTH(String SEARCHMONTH) {
        this.SEARCHMONTH = SEARCHMONTH;
    }
}
