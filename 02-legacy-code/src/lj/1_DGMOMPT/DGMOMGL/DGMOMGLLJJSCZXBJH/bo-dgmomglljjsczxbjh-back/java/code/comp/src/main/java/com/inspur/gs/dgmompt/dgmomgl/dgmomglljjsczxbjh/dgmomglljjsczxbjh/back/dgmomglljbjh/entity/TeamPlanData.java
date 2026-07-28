package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.entity;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @date 2023/10/8$
 * @see
 */
public class TeamPlanData {
    private String ID;
    private String MOMSTARTTIME;//开始时间
    private String MOMENDTIME;//结束时间
    private BigDecimal MOMINVENTORYQUANTITY;//库存量
    private BigDecimal MOMPLANQUANTITY;//计划量
    private String JOBNUMBER;//工号
    private String PARTNO;//部件图号
    private BigDecimal MOMUNCOMPLETEDQUANTITY;//待完成量
    private BigDecimal MOMCOMPLETEDQUANTITY;//完成量
    private String PROJECTNAME;//项目名称
    private String PARTNAME;//部件名称
    private String MOMTYPE;//类型(水压、油包)
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量
    private String MOMTEAMID;//班组id
    private String MOMTEAMNAME;//班组名称
    private String status;//是否完成
    private String workInProgressId;//在制品id
    private String COMPONENTNO;//零件图号
    private String COMPONENTNAME;//零件名称
    private String ISSUEDSTATUS;//是否下发(0:未下发 1:部分下发 2:已下发)
    private String PROCESSNAME;//工序名称
    private String  isSync;//是否同步
    private BigDecimal HEADCOUNT;//头数
    private BigDecimal MOMHEADCOMPLETEDQUANTITY;//头数完成数
    private String BATCHNO;//批次号
    private String PLANSTATUS;//派工单计划状态
    private String YBSYSTATUS;//派发状态
    private String PROJECTTIME;//项目时间
    private String ORDERSTATUS;//订单状态
    private String MOMMATERIALFORM;
    private String GYBZ;
    private String NOS;
    private String DID;//派工单id
    private BigDecimal MOMLENGTH;//长度
    private List<String> collaborator;//协同人
    private BigDecimal TUBEQTY;//管屏图号
    private String PROCESSNO;//工序编码
    private String XID;//线边库id
    private String type;
    private String eligibility;//是否合格
    private String blankingimport;//落料单是否导入
    private BigDecimal DISTRIBUTIONQTY;//下发量
    private BigDecimal UNDISTRIBUTIONQTY;//未下发量
    private List<BigDecimal> reportProportion;//报工占比
    private String momCompBatchOrderId;//分批订单id
    private String eid;

    public String getEid() {
        return eid;
    }

    public void setEid(String eid) {
        this.eid = eid;
    }

    public List<BigDecimal> getReportProportion() {
        return reportProportion;
    }

    public void setReportProportion(List<BigDecimal> reportProportion) {
        this.reportProportion = reportProportion;
    }
    /**
     * 是否发运 (0:否 1:是)
     */
    private String isShipped;
    public String getMomCompBatchOrderId() {
        return momCompBatchOrderId;
    }

    public void setMomCompBatchOrderId(String momCompBatchOrderId) {
        this.momCompBatchOrderId = momCompBatchOrderId;
    }

    public String getIsShipped() {
        return isShipped;
    }

    public void setIsShipped(String isShipped) {
        this.isShipped = isShipped;
    }

    /**
     * 下发状态
     */
    private String issued;

    public String getIssued() {
        return issued;
    }

    public void setIssued(String issued) {
        this.issued = issued;
    }
    public BigDecimal getDISTRIBUTIONQTY() {
        return DISTRIBUTIONQTY;
    }

    public void setDISTRIBUTIONQTY(BigDecimal DISTRIBUTIONQTY) {
        this.DISTRIBUTIONQTY = DISTRIBUTIONQTY;
    }

    public BigDecimal getUNDISTRIBUTIONQTY() {
        return UNDISTRIBUTIONQTY;
    }

    public void setUNDISTRIBUTIONQTY(BigDecimal UNDISTRIBUTIONQTY) {
        this.UNDISTRIBUTIONQTY = UNDISTRIBUTIONQTY;
    }

    public String getBlankingimport() {
        return blankingimport;
    }

    public void setBlankingimport(String blankingimport) {
        this.blankingimport = blankingimport;
    }
    public String getEligibility() {
        return eligibility;
    }

    public void setEligibility(String eligibility) {
        this.eligibility = eligibility;
    }
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getXID() {
        return XID;
    }

    public void setXID(String XID) {
        this.XID = XID;
    }

    public String getPROCESSNO() {
        return PROCESSNO;
    }

    public void setPROCESSNO(String PROCESSNO) {
        this.PROCESSNO = PROCESSNO;
    }

    public BigDecimal getTUBEQTY() {
        return TUBEQTY;
    }

    public void setTUBEQTY(BigDecimal TUBEQTY) {
        this.TUBEQTY = TUBEQTY;
    }

    public List<String> getCollaborator() {
        return collaborator;
    }

    public void setCollaborator(List<String> collaborator) {
        this.collaborator = collaborator;
    }

    public BigDecimal getMOMLENGTH() {
        return MOMLENGTH;
    }

    public void setMOMLENGTH(BigDecimal MOMLENGTH) {
        this.MOMLENGTH = MOMLENGTH;
    }

    public String getDID() {
        return DID;
    }

    public void setDID(String DID) {
        this.DID = DID;
    }

    public String getNOS() {
        return NOS;
    }

    public void setNOS(String NOS) {
        this.NOS = NOS;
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

    public String getORDERSTATUS() {
        return ORDERSTATUS;
    }

    public void setORDERSTATUS(String ORDERSTATUS) {
        this.ORDERSTATUS = ORDERSTATUS;
    }

    public String getPROJECTTIME() {
        return PROJECTTIME;
    }

    public void setPROJECTTIME(String PROJECTTIME) {
        this.PROJECTTIME = PROJECTTIME;
    }

    public String getYBSYSTATUS() {
        return YBSYSTATUS;
    }

    public void setYBSYSTATUS(String YBSYSTATUS) {
        this.YBSYSTATUS = YBSYSTATUS;
    }

    public String getPLANSTATUS() {
        return PLANSTATUS;
    }

    public void setPLANSTATUS(String PLANSTATUS) {
        this.PLANSTATUS = PLANSTATUS;
    }

    public String getBATCHNO() {
        return BATCHNO;
    }

    public void setBATCHNO(String BATCHNO) {
        this.BATCHNO = BATCHNO;
    }

    public BigDecimal getMOMHEADCOMPLETEDQUANTITY() {
        return MOMHEADCOMPLETEDQUANTITY;
    }

    public void setMOMHEADCOMPLETEDQUANTITY(BigDecimal MOMHEADCOMPLETEDQUANTITY) {
        this.MOMHEADCOMPLETEDQUANTITY = MOMHEADCOMPLETEDQUANTITY;
    }

    public BigDecimal getHEADCOUNT() {
        return HEADCOUNT;
    }

    public void setHEADCOUNT(BigDecimal HEADCOUNT) {
        this.HEADCOUNT = HEADCOUNT;
    }

    public String getIsSync() {
        return isSync;
    }

    public void setIsSync(String isSync) {
        this.isSync = isSync;
    }

    public String getPROCESSNAME() {
        return PROCESSNAME;
    }

    public void setPROCESSNAME(String PROCESSNAME) {
        this.PROCESSNAME = PROCESSNAME;
    }

    public String getCOMPONENTNO() {
        return COMPONENTNO;
    }

    public String getCOMPONENTNAME() {
        return COMPONENTNAME;
    }

    public void setCOMPONENTNAME(String COMPONENTNAME) {
        this.COMPONENTNAME = COMPONENTNAME;
    }

    public void setCOMPONENTNO(String COMPONENTNO) {
        this.COMPONENTNO = COMPONENTNO;
    }

    public String getMOMTEAMID() {
        return MOMTEAMID;
    }

    public void setMOMTEAMID(String MOMTEAMID) {
        this.MOMTEAMID = MOMTEAMID;
    }

    public String getWorkInProgressId() {
        return workInProgressId;
    }

    public void setWorkInProgressId(String workInProgressId) {
        this.workInProgressId = workInProgressId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getISSUEDSTATUS() {
        return ISSUEDSTATUS;
    }

    public void setISSUEDSTATUS(String ISSUEDSTATUS) {
        this.ISSUEDSTATUS = ISSUEDSTATUS;
    }

    public String getMOMTEAMNAME() {
        return MOMTEAMNAME;
    }

    public void setMOMTEAMNAME(String MOMTEAMNAME) {
        this.MOMTEAMNAME = MOMTEAMNAME;
    }

    public String getMOMTYPE() {
        return MOMTYPE;
    }

    public void setMOMTYPE(String MOMTYPE) {
        this.MOMTYPE = MOMTYPE;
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

    public String getMOMSTARTTIME() {
        return MOMSTARTTIME;
    }

    public void setMOMSTARTTIME(String MOMSTARTTIME) {
        this.MOMSTARTTIME = MOMSTARTTIME;
    }

    public String getMOMENDTIME() {
        return MOMENDTIME;
    }

    public void setMOMENDTIME(String MOMENDTIME) {
        this.MOMENDTIME = MOMENDTIME;
    }

    public BigDecimal getMOMINVENTORYQUANTITY() {
        return MOMINVENTORYQUANTITY;
    }

    public void setMOMINVENTORYQUANTITY(BigDecimal MOMINVENTORYQUANTITY) {
        this.MOMINVENTORYQUANTITY = MOMINVENTORYQUANTITY;
    }

    public BigDecimal getMOMPLANQUANTITY() {
        return MOMPLANQUANTITY;
    }

    public void setMOMPLANQUANTITY(BigDecimal MOMPLANQUANTITY) {
        this.MOMPLANQUANTITY = MOMPLANQUANTITY;
    }

    public String getJOBNUMBER() {
        return JOBNUMBER;
    }

    public void setJOBNUMBER(String JOBNUMBER) {
        this.JOBNUMBER = JOBNUMBER;
    }

    public String getPARTNO() {
        return PARTNO;
    }

    public void setPARTNO(String PARTNO) {
        this.PARTNO = PARTNO;
    }

    public BigDecimal getMOMUNCOMPLETEDQUANTITY() {
        return MOMUNCOMPLETEDQUANTITY;
    }

    public void setMOMUNCOMPLETEDQUANTITY(BigDecimal MOMUNCOMPLETEDQUANTITY) {
        this.MOMUNCOMPLETEDQUANTITY = MOMUNCOMPLETEDQUANTITY;
    }

    public BigDecimal getMOMCOMPLETEDQUANTITY() {
        return MOMCOMPLETEDQUANTITY;
    }

    public void setMOMCOMPLETEDQUANTITY(BigDecimal MOMCOMPLETEDQUANTITY) {
        this.MOMCOMPLETEDQUANTITY = MOMCOMPLETEDQUANTITY;
    }

    public String getPROJECTNAME() {
        return PROJECTNAME;
    }

    public void setPROJECTNAME(String PROJECTNAME) {
        this.PROJECTNAME = PROJECTNAME;
    }

    public String getPARTNAME() {
        return PARTNAME;
    }

    public void setPARTNAME(String PARTNAME) {
        this.PARTNAME = PARTNAME;
    }
}
