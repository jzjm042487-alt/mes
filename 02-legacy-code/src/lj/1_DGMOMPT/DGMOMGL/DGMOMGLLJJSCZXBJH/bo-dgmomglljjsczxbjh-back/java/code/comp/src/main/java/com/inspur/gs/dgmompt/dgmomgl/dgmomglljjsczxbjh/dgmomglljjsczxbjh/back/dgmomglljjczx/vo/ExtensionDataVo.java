package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.vo;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @date 2023/10/3$
 * @see
 */
public class ExtensionDataVo {
    private String ID;
    private String JID;
    private String STATUS;//状态
    private String MODES;//模式
    private String PLANDATE;//计划日期
    private String PRODUCTIONLINE;//产线
    private String MOMPRODUCTIONLINESID;//产线id
    private String GROUPS;//班组
    private String CLASSES;//班次
    private String BLANKINGLISTNO;//落料单号
    private String SPELLING;//拼法
    private BigDecimal PLANQUANTITY;//计划数量
    private BigDecimal COMPLETEQUANTITY;//完成数量
    private BigDecimal UNCOMPLETEQUANTITY;//待完成数量
    private String JOBNUMBER;//工号
    private String PROJECTNAME;//项目名称
    private String PARTDRAWINGNUMBER;//部件图号
    private String PARTNAME;//部件名称
    private String COMPONENTDRAWINGNO;//零件图号
    private String MOMPLANENDTIME;//结束时间
    private String MOMPLANSTARTTIME;//开始时间
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量
    private List<InventoryDetails> inventoryDetails;
    private String MOMPLANID;
    private String MOMFLAWDETECTIONVERIFICATION;//报工探伤校验
    private String MOMCREATEEDIT_CREATEDON;
    private String MOMCLASSESID;//班次id
    private String MOMCLASSESNAME;//班次名称
    private String MOMISSUED;//是否下发
    private String NOS;
    private String PARTSDRAWINGNUMBER;//部件图号(前端传后端)
    private String ISAPS;//(0:否 1:是 )
    private String MOMSYNCSTATUS;//同步状态
    private String PROJECTTIME;//项目时间
    private String USERNAME;
    private BigDecimal MomChangeOverQty;
    private String momBatchProductionOrderId;
    private String momPartId;
    private String momBlankingListId;
    private String momSpellingId;
    private BigDecimal momDischargeLength;
    private BigDecimal momLength;
    private String momDispatchingDetailOrderId;
    private String momProductionOrderId;
    private String momBatNo;
    private String MOMFACTORYSHORTNAME;//工厂短名
    private String JHNO;
    private String MOMWELDTYPE;//焊接方向

    public String getMOMPRODUCTIONLINESID() {
        return MOMPRODUCTIONLINESID;
    }

    public void setMOMPRODUCTIONLINESID(String MOMPRODUCTIONLINESID) {
        this.MOMPRODUCTIONLINESID = MOMPRODUCTIONLINESID;
    }

    public String getMOMWELDTYPE() {
        return MOMWELDTYPE;
    }

    public void setMOMWELDTYPE(String MOMWELDTYPE) {
        this.MOMWELDTYPE = MOMWELDTYPE;
    }

    public String getJHNO() {
        return JHNO;
    }

    public void setJHNO(String JHNO) {
        this.JHNO = JHNO;
    }

    public String getMOMFACTORYSHORTNAME() {
        return MOMFACTORYSHORTNAME;
    }

    public void setMOMFACTORYSHORTNAME(String MOMFACTORYSHORTNAME) {
        this.MOMFACTORYSHORTNAME = MOMFACTORYSHORTNAME;
    }

    public String getMomBatNo() {
        return momBatNo;
    }

    public void setMomBatNo(String momBatNo) {
        this.momBatNo = momBatNo;
    }

    public String getMomDispatchingDetailOrderId() {
        return momDispatchingDetailOrderId;
    }

    public void setMomDispatchingDetailOrderId(String momDispatchingDetailOrderId) {
        this.momDispatchingDetailOrderId = momDispatchingDetailOrderId;
    }

    public String getMomProductionOrderId() {
        return momProductionOrderId;
    }

    public void setMomProductionOrderId(String momProductionOrderId) {
        this.momProductionOrderId = momProductionOrderId;
    }

    public BigDecimal getMomLength() {
        return momLength;
    }

    public void setMomLength(BigDecimal momLength) {
        this.momLength = momLength;
    }

    public BigDecimal getMomDischargeLength() {
        return momDischargeLength;
    }

    public void setMomDischargeLength(BigDecimal momDischargeLength) {
        this.momDischargeLength = momDischargeLength;
    }

    public String getMomBatchProductionOrderId() {
        return momBatchProductionOrderId;
    }

    public void setMomBatchProductionOrderId(String momBatchProductionOrderId) {
        this.momBatchProductionOrderId = momBatchProductionOrderId;
    }

    public String getMomPartId() {
        return momPartId;
    }

    public void setMomPartId(String momPartId) {
        this.momPartId = momPartId;
    }

    public String getMomBlankingListId() {
        return momBlankingListId;
    }

    public void setMomBlankingListId(String momBlankingListId) {
        this.momBlankingListId = momBlankingListId;
    }

    public String getMomSpellingId() {
        return momSpellingId;
    }

    public void setMomSpellingId(String momSpellingId) {
        this.momSpellingId = momSpellingId;
    }

    public BigDecimal getMomChangeOverQty() {
        return MomChangeOverQty;
    }

    public void setMomChangeOverQty(BigDecimal momChangeOverQty) {
        MomChangeOverQty = momChangeOverQty;
    }

    public String getUSERNAME() {
        return USERNAME;
    }

    public void setUSERNAME(String USERNAME) {
        this.USERNAME = USERNAME;
    }

    public String getPROJECTTIME() {
        return PROJECTTIME;
    }

    public void setPROJECTTIME(String PROJECTTIME) {
        this.PROJECTTIME = PROJECTTIME;
    }

    public String getMOMSYNCSTATUS() {
        return MOMSYNCSTATUS;
    }

    public void setMOMSYNCSTATUS(String MOMSYNCSTATUS) {
        this.MOMSYNCSTATUS = MOMSYNCSTATUS;
    }
    public String getISAPS() {
        return ISAPS;
    }

    public void setISAPS(String ISAPS) {
        this.ISAPS = ISAPS;
    }

    public String getPARTSDRAWINGNUMBER() {
        return PARTSDRAWINGNUMBER;
    }

    public void setPARTSDRAWINGNUMBER(String PARTSDRAWINGNUMBER) {
        this.PARTSDRAWINGNUMBER = PARTSDRAWINGNUMBER;
    }

    public String getNOS() {
        return NOS;
    }

    public void setNOS(String NOS) {
        this.NOS = NOS;
    }

    public String getMOMISSUED() {
        return MOMISSUED;
    }

    public void setMOMISSUED(String MOMISSUED) {
        this.MOMISSUED = MOMISSUED;
    }

    public String getMOMCLASSESID() {
        return MOMCLASSESID;
    }

    public void setMOMCLASSESID(String MOMCLASSESID) {
        this.MOMCLASSESID = MOMCLASSESID;
    }

    public String getMOMCLASSESNAME() {
        return MOMCLASSESNAME;
    }

    public void setMOMCLASSESNAME(String MOMCLASSESNAME) {
        this.MOMCLASSESNAME = MOMCLASSESNAME;
    }

    public String getMOMCREATEEDIT_CREATEDON() {
        return MOMCREATEEDIT_CREATEDON;
    }

    public void setMOMCREATEEDIT_CREATEDON(String MOMCREATEEDIT_CREATEDON) {
        this.MOMCREATEEDIT_CREATEDON = MOMCREATEEDIT_CREATEDON;
    }

    public String getJID() {
        return JID;
    }

    public void setJID(String JID) {
        this.JID = JID;
    }

    public String getMOMFLAWDETECTIONVERIFICATION() {
        return MOMFLAWDETECTIONVERIFICATION;
    }

    public void setMOMFLAWDETECTIONVERIFICATION(String MOMFLAWDETECTIONVERIFICATION) {
        this.MOMFLAWDETECTIONVERIFICATION = MOMFLAWDETECTIONVERIFICATION;
    }

    public String getMOMPLANID() {
        return MOMPLANID;
    }

    public void setMOMPLANID(String MOMPLANID) {
        this.MOMPLANID = MOMPLANID;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getMOMPLANENDTIME() {
        return MOMPLANENDTIME;
    }

    public void setMOMPLANENDTIME(String MOMPLANENDTIME) {
        this.MOMPLANENDTIME = MOMPLANENDTIME;
    }

    public String getMOMPLANSTARTTIME() {
        return MOMPLANSTARTTIME;
    }

    public void setMOMPLANSTARTTIME(String MOMPLANSTARTTIME) {
        this.MOMPLANSTARTTIME = MOMPLANSTARTTIME;
    }

    public String getCOMPONENTDRAWINGNO() {
        return COMPONENTDRAWINGNO;
    }

    public void setCOMPONENTDRAWINGNO(String COMPONENTDRAWINGNO) {
        this.COMPONENTDRAWINGNO = COMPONENTDRAWINGNO;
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

    public String getSTATUS() {
        return STATUS;
    }

    public void setSTATUS(String STATUS) {
        this.STATUS = STATUS;
    }

    public String getMODES() {
        return MODES;
    }

    public void setMODES(String MODES) {
        this.MODES = MODES;
    }

    public String getPLANDATE() {
        return PLANDATE;
    }

    public void setPLANDATE(String PLANDATE) {
        this.PLANDATE = PLANDATE;
    }

    public String getPRODUCTIONLINE() {
        return PRODUCTIONLINE;
    }

    public void setPRODUCTIONLINE(String PRODUCTIONLINE) {
        this.PRODUCTIONLINE = PRODUCTIONLINE;
    }

    public String getGROUPS() {
        return GROUPS;
    }

    public void setGROUPS(String GROUPS) {
        this.GROUPS = GROUPS;
    }

    public String getCLASSES() {
        return CLASSES;
    }

    public void setCLASSES(String CLASSES) {
        this.CLASSES = CLASSES;
    }

    public String getBLANKINGLISTNO() {
        return BLANKINGLISTNO;
    }

    public void setBLANKINGLISTNO(String BLANKINGLISTNO) {
        this.BLANKINGLISTNO = BLANKINGLISTNO;
    }

    public String getSPELLING() {
        return SPELLING;
    }

    public void setSPELLING(String SPELLING) {
        this.SPELLING = SPELLING;
    }

    public BigDecimal getPLANQUANTITY() {
        return PLANQUANTITY;
    }

    public void setPLANQUANTITY(BigDecimal PLANQUANTITY) {
        this.PLANQUANTITY = PLANQUANTITY;
    }

    public BigDecimal getCOMPLETEQUANTITY() {
        return COMPLETEQUANTITY;
    }

    public void setCOMPLETEQUANTITY(BigDecimal COMPLETEQUANTITY) {
        this.COMPLETEQUANTITY = COMPLETEQUANTITY;
    }

    public BigDecimal getUNCOMPLETEQUANTITY() {
        return UNCOMPLETEQUANTITY;
    }

    public void setUNCOMPLETEQUANTITY(BigDecimal UNCOMPLETEQUANTITY) {
        this.UNCOMPLETEQUANTITY = UNCOMPLETEQUANTITY;
    }

    public String getJOBNUMBER() {
        return JOBNUMBER;
    }

    public void setJOBNUMBER(String JOBNUMBER) {
        this.JOBNUMBER = JOBNUMBER;
    }

    public String getPROJECTNAME() {
        return PROJECTNAME;
    }

    public void setPROJECTNAME(String PROJECTNAME) {
        this.PROJECTNAME = PROJECTNAME;
    }

    public String getPARTDRAWINGNUMBER() {
        return PARTDRAWINGNUMBER;
    }

    public void setPARTDRAWINGNUMBER(String PARTDRAWINGNUMBER) {
        this.PARTDRAWINGNUMBER = PARTDRAWINGNUMBER;
    }

    public String getPARTNAME() {
        return PARTNAME;
    }

    public void setPARTNAME(String PARTNAME) {
        this.PARTNAME = PARTNAME;
    }

    public List<InventoryDetails> getInventoryDetails() {
        return inventoryDetails;
    }

    public void setInventoryDetails(List<InventoryDetails> inventoryDetails) {
        this.inventoryDetails = inventoryDetails;
    }
}
