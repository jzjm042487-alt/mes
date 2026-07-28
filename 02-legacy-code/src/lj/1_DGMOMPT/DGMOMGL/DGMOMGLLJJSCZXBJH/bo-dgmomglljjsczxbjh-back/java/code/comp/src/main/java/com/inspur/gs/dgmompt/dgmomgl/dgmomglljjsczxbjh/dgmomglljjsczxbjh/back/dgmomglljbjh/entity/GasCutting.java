package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.entity;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/1/18$
 * @see
 */
public class GasCutting {
    private String ID;//计划id
    private String MOMJOBNUMBER;//工号
    private String MOMPARTSDRAWINGNUMBER;//部件图号
    private String MOMPARTSDRAWINGNAME;//部件名称
    private String COMPONENTDRAWINGNUMBER;//零件图号
    private BigDecimal MOMPLANQUANTITY;//计划数
    private BigDecimal MOMCOMPLETEDQUANTITY;//完成数
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量
    private BigDecimal R;
    private String status;
    private BigDecimal MOMNUMBER;//库存数
    private String MOMMATERIALFORM;//形式
    private String GYBZ;//工艺备注
    private String canstatus;//(1:是 0:否)
    private String XID;//在制品id
    private String DID;//派工单id
    private String[] collaborator;//协同人
    private String[] teamIds;
    private BigDecimal qty;//报工数
    private String NOS;//批次号
    private String BID;//分批id
    private BigDecimal HEADCOUNT;//头数
    private String MOMSPECIFICATIONS;
    private String MOMMATERIALQUALITY;
    private BigDecimal MOMLENGTH;
    private BigDecimal MOMCOMPHEADCOUNT;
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
    public BigDecimal getMOMCOMPHEADCOUNT() {
        return MOMCOMPHEADCOUNT;
    }

    public void setMOMCOMPHEADCOUNT(BigDecimal MOMCOMPHEADCOUNT) {
        this.MOMCOMPHEADCOUNT = MOMCOMPHEADCOUNT;
    }
    public BigDecimal getMOMLENGTH() {
        return MOMLENGTH;
    }

    public void setMOMLENGTH(BigDecimal MOMLENGTH) {
        this.MOMLENGTH = MOMLENGTH;
    }

    public String getMOMSPECIFICATIONS() {
        return MOMSPECIFICATIONS;
    }

    public void setMOMSPECIFICATIONS(String MOMSPECIFICATIONS) {
        this.MOMSPECIFICATIONS = MOMSPECIFICATIONS;
    }

    public String getMOMMATERIALQUALITY() {
        return MOMMATERIALQUALITY;
    }

    public void setMOMMATERIALQUALITY(String MOMMATERIALQUALITY) {
        this.MOMMATERIALQUALITY = MOMMATERIALQUALITY;
    }

    public BigDecimal getHEADCOUNT() {
        return HEADCOUNT;
    }

    public void setHEADCOUNT(BigDecimal HEADCOUNT) {
        this.HEADCOUNT = HEADCOUNT;
    }

    public String[] getTeamIds() {
        return teamIds;
    }

    public void setTeamIds(String[] teamIds) {
        this.teamIds = teamIds;
    }

    public String getBID() {
        return BID;
    }

    public void setBID(String BID) {
        this.BID = BID;
    }

    public String getNOS() {
        return NOS;
    }

    public void setNOS(String NOS) {
        this.NOS = NOS;
    }

    public String[] getCollaborator() {
        return collaborator;
    }

    public void setCollaborator(String[] collaborator) {
        this.collaborator = collaborator;
    }

    public BigDecimal getQty() {
        return qty;
    }

    public void setQty(BigDecimal qty) {
        this.qty = qty;
    }

    public String getXID() {
        return XID;
    }

    public void setXID(String XID) {
        this.XID = XID;
    }

    public String getDID() {
        return DID;
    }

    public void setDID(String DID) {
        this.DID = DID;
    }

    public String getCanstatus() {
        return canstatus;
    }

    public void setCanstatus(String canstatus) {
        this.canstatus = canstatus;
    }

    public String getCOMPONENTDRAWINGNUMBER() {
        return COMPONENTDRAWINGNUMBER;
    }

    public void setCOMPONENTDRAWINGNUMBER(String COMPONENTDRAWINGNUMBER) {
        this.COMPONENTDRAWINGNUMBER = COMPONENTDRAWINGNUMBER;
    }

    public BigDecimal getMOMNUMBER() {
        return MOMNUMBER;
    }

    public void setMOMNUMBER(BigDecimal MOMNUMBER) {
        this.MOMNUMBER = MOMNUMBER;
    }

    public String getMOMMATERIALFORM() {
        return MOMMATERIALFORM;
    }

    public void setMOMMATERIALFORM(String MOMMATERIALFORM) {
        this.MOMMATERIALFORM = MOMMATERIALFORM;
    }

    public String getGYBZ() {
        return GYBZ;
    }

    public void setGYBZ(String GYBZ) {
        this.GYBZ = GYBZ;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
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

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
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

    public String getMOMPARTSDRAWINGNAME() {
        return MOMPARTSDRAWINGNAME;
    }

    public void setMOMPARTSDRAWINGNAME(String MOMPARTSDRAWINGNAME) {
        this.MOMPARTSDRAWINGNAME = MOMPARTSDRAWINGNAME;
    }

    public BigDecimal getMOMPLANQUANTITY() {
        return MOMPLANQUANTITY;
    }

    public void setMOMPLANQUANTITY(BigDecimal MOMPLANQUANTITY) {
        this.MOMPLANQUANTITY = MOMPLANQUANTITY;
    }

    public BigDecimal getMOMCOMPLETEDQUANTITY() {
        return MOMCOMPLETEDQUANTITY;
    }

    public void setMOMCOMPLETEDQUANTITY(BigDecimal MOMCOMPLETEDQUANTITY) {
        this.MOMCOMPLETEDQUANTITY = MOMCOMPLETEDQUANTITY;
    }
}
