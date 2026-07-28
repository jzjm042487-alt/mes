package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglbljh.dgmomglljjjhglbljh.back.dgmomglljbljh.entity;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2023/10/28$
 * @see
 */
public class MaterialPreparation {
    private String ID;//排料记录表id
    private String MOMJOBNUMBER;//工号
    private String MOMPROJECTNAME;//项目名称
    private String MOMPROJECTPLAN;//项目计划
    private String MOMCOMPONENTDRAWINGNO;//部件图号
    private String MOMDISCHARGER;//排料人
    private String MOMDISCHARGINGTIME;//排料时间
    private String MOMPRODUCTIONORDERID;//部件订单ids
    private String STATUS;
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量
    private String startTime;
    private String endTime;
    private String DISPATCHINGORDERID;//派工单id
    private BigDecimal PLANQTY;//计划数量
    private String CID;//零件订单id
    private String DID;//零件分批订单id
    private BigDecimal EDGEQTY;//刀口数
    private BigDecimal TUBECUTTINGQTY;//切管段数
    private BigDecimal TUBECOMPLETEQTY;//管段完成数
    private String MOMNUMBER;//数量
    private String MOMPIPESECTION;//切法
    private String MOMSTOCKLENGTH;//余量
    private String MOMSTOCKDEMAND;
    private String MATERIALSPECIFICATIONS;//材质规格
    private String BID;
    private BigDecimal TEAMPLANFINISHQTY;
    private String PARTNAME;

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

    public BigDecimal getTEAMPLANFINISHQTY() {
        return TEAMPLANFINISHQTY;
    }

    public void setTEAMPLANFINISHQTY(BigDecimal TEAMPLANFINISHQTY) {
        this.TEAMPLANFINISHQTY = TEAMPLANFINISHQTY;
    }

    public String getBID() {
        return BID;
    }

    public void setBID(String BID) {
        this.BID = BID;
    }

    public String getDID() {
        return DID;
    }

    public void setDID(String DID) {
        this.DID = DID;
    }

    public String getMATERIALSPECIFICATIONS() {
        return MATERIALSPECIFICATIONS;
    }

    public void setMATERIALSPECIFICATIONS(String MATERIALSPECIFICATIONS) {
        this.MATERIALSPECIFICATIONS = MATERIALSPECIFICATIONS;
    }

    public String getMOMJOBNUMBER() {
        return MOMJOBNUMBER;
    }

    public void setMOMJOBNUMBER(String MOMJOBNUMBER) {
        this.MOMJOBNUMBER = MOMJOBNUMBER;
    }

    public String getMOMPROJECTPLAN() {
        return MOMPROJECTPLAN;
    }

    public void setMOMPROJECTPLAN(String MOMPROJECTPLAN) {
        this.MOMPROJECTPLAN = MOMPROJECTPLAN;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public BigDecimal getEDGEQTY() {
        return EDGEQTY;
    }

    public void setEDGEQTY(BigDecimal EDGEQTY) {
        this.EDGEQTY = EDGEQTY;
    }

    public BigDecimal getTUBECUTTINGQTY() {
        return TUBECUTTINGQTY;
    }

    public void setTUBECUTTINGQTY(BigDecimal TUBECUTTINGQTY) {
        this.TUBECUTTINGQTY = TUBECUTTINGQTY;
    }

    public BigDecimal getTUBECOMPLETEQTY() {
        return TUBECOMPLETEQTY;
    }

    public void setTUBECOMPLETEQTY(BigDecimal TUBECOMPLETEQTY) {
        this.TUBECOMPLETEQTY = TUBECOMPLETEQTY;
    }

    public String getMOMNUMBER() {
        return MOMNUMBER;
    }

    public void setMOMNUMBER(String MOMNUMBER) {
        this.MOMNUMBER = MOMNUMBER;
    }

    public String getMOMPIPESECTION() {
        return MOMPIPESECTION;
    }

    public void setMOMPIPESECTION(String MOMPIPESECTION) {
        this.MOMPIPESECTION = MOMPIPESECTION;
    }

    public String getMOMSTOCKLENGTH() {
        return MOMSTOCKLENGTH;
    }

    public void setMOMSTOCKLENGTH(String MOMSTOCKLENGTH) {
        this.MOMSTOCKLENGTH = MOMSTOCKLENGTH;
    }

    public String getMOMSTOCKDEMAND() {
        return MOMSTOCKDEMAND;
    }

    public void setMOMSTOCKDEMAND(String MOMSTOCKDEMAND) {
        this.MOMSTOCKDEMAND = MOMSTOCKDEMAND;
    }

    public String getCID() {
        return CID;
    }

    public void setCID(String CID) {
        this.CID = CID;
    }

    public BigDecimal getPLANQTY() {
        return PLANQTY;
    }

    public void setPLANQTY(BigDecimal PLANQTY) {
        this.PLANQTY = PLANQTY;
    }

    public String getDISPATCHINGORDERID() {
        return DISPATCHINGORDERID;
    }

    public void setDISPATCHINGORDERID(String DISPATCHINGORDERID) {
        this.DISPATCHINGORDERID = DISPATCHINGORDERID;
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

    public String getMOMCOMPONENTDRAWINGNO() {
        return MOMCOMPONENTDRAWINGNO;
    }

    public void setMOMCOMPONENTDRAWINGNO(String MOMCOMPONENTDRAWINGNO) {
        this.MOMCOMPONENTDRAWINGNO = MOMCOMPONENTDRAWINGNO;
    }

    public String getMOMDISCHARGER() {
        return MOMDISCHARGER;
    }

    public void setMOMDISCHARGER(String MOMDISCHARGER) {
        this.MOMDISCHARGER = MOMDISCHARGER;
    }

    public String getMOMDISCHARGINGTIME() {
        return MOMDISCHARGINGTIME;
    }

    public void setMOMDISCHARGINGTIME(String MOMDISCHARGINGTIME) {
        this.MOMDISCHARGINGTIME = MOMDISCHARGINGTIME;
    }

    public String getMOMPRODUCTIONORDERID() {
        return MOMPRODUCTIONORDERID;
    }

    public void setMOMPRODUCTIONORDERID(String MOMPRODUCTIONORDERID) {
        this.MOMPRODUCTIONORDERID = MOMPRODUCTIONORDERID;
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
}
