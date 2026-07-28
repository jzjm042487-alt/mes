package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.machineWelding102.vo;

/**
 * @author LJ
 * @date 2024/3/12$
 * @see
 */
public class QueryVo {
    private String ID;//部件id
    private String PFID;//拼法id
    private String PLANTIME;//开始时间
    private String WORKCENTERNAME;//工作中心名称
    private String ORDERSTATUS;//订单状态
    private String JOBNUMBER;//工号
    private String PARTDRAWINGNO;//部件图号
    private String COMPDRAWINGNO;//零件图号
    private String MOMMACHINEWELDTYPE;//机焊类型
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量

    public String getMOMMACHINEWELDTYPE() {
        return MOMMACHINEWELDTYPE;
    }

    public void setMOMMACHINEWELDTYPE(String MOMMACHINEWELDTYPE) {
        this.MOMMACHINEWELDTYPE = MOMMACHINEWELDTYPE;
    }

    public String getPFID() {
        return PFID;
    }

    public void setPFID(String PFID) {
        this.PFID = PFID;
    }

    public String getCOMPDRAWINGNO() {
        return COMPDRAWINGNO;
    }

    public void setCOMPDRAWINGNO(String COMPDRAWINGNO) {
        this.COMPDRAWINGNO = COMPDRAWINGNO;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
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
