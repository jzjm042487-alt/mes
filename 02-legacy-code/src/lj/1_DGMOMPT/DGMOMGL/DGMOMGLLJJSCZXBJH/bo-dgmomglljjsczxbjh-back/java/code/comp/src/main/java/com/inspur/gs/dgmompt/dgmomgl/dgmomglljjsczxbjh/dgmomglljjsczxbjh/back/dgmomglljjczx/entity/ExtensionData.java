package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.entity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author LJ
 * @date 2023/10/3$
 * @see
 */
public class ExtensionData {
    private static final long serialVersionUID = 1L;
    /**      * null      */
    private String ID;
    /**      * null      */
    private String MOMBATCHPRODUCTIONORDERID;
    /**      * null      */
    private String MOMBLANKINGLISTID;
    /**      * null      */
    private String MOMBY1;
    /**      * null      */
    private String MOMBY10;
    /**      * null      */
    private String MOMBY2;
    /**      * null      */
    private String MOMBY3;
    /**      * null      */
    private String MOMBY4;
    /**      * null      */
    private String MOMBY5;
    /**      * null      */
    private String MOMBY6;
    /**      * null      */
    private String MOMBY7;
    /**      * null      */
    private String MOMBY8;
    /**      * null      */
    private String MOMBY9;
    /**      * null      */
    private String MOMCLASSESID;
    /**      * null      */
    private Double MOMCOMPLETEQUANTITY;
    /**      * null      */
    private String MOMCOMPULSORYCHECKSPELLING;
    /**      * null      */
    private String MOMCREATEEDIT_CREATEDBY;
    /**      * null      */
    private Date MOMCREATEEDIT_CREATEDON;
    /**      * null      */
    private String MOMCREATEEDIT_LASTCHANGEDBY;
    /**      * null      */
    private Date MOMCREATEEDIT_LASTCHANGEDON;
    /**      * null      */
    private String MOMDATASTATE;
    /**      * null      */
    private String MOMDISPATCHLISTDETAILID;
    /**      * null      */
    private String MOMDISPATCHLISTID;
    /**      * null      */
    private String MOMISFULLTURN;
    /**      * null      */
    private String MOMLSABANDON;
    /**      * null      */
    private Double MOMONEWELDJUNCTION;
    /**      * null      */
    private String MOMPARTID;
    /**      * null      */
    private String MOMPLANENDTIME;
    /**      * null      */
    private Integer MOMPLANQUANTITY;
    /**      * null      */
    private String MOMPLANSTARTTIME;
    /**      * null      */
    private String MOMPRODUCTIONLINESID;
    /**      * null      */
    private String MOMPROJECTID;
    /**      * null      */
    private Double MOMREPAIRQUANTITY;
    /**      * null      */
    private Double MOMSCRAPQUANTITY;
    /**      * null      */
    private String MOMSHIFTPLANSTATUS;
    /**      * null      */
    private String MOMSPELLINGDETAIL;
    /**      * null      */
    private String MOMSPELLINGID;
    /**      * null      */
    private String MOMSTATUS;
    /**      * null      */
    private Double MOMTOTALWELDJUNCTION;
    /**      * null      */
    private String MOMUNITID;
    /**      * null      */
    private Date VERSION;
    /**      * null      */
    private String WORKSHOPLD;
    private Double MOMSCHEDULEDPRODUCTION;//已排产量
    private BigDecimal TEAMPLANFINISHQTY;
    private String MOMDISPATCHINGDETAILORDERID;//派工单明细id
    private String MOMPRODUCTIONORDERID;//零件订单id
    private BigDecimal QTY;
    private BigDecimal MOMLENGTH;//长度
    private String MOMATYPEOFSTEEL;//是否异种钢
    private BigDecimal MOMSCHEDULEPRODUCTION;//待排产量
    private BigDecimal MOMDISCHARGELENGTH;//排料长度
    private String MOMCLASSESNAME;//班次名称
    private String NOS;
    private String MOMWELDTYPE;//焊接类型
    private String MOMMACHINEWELDTYPE;//机焊类型
    private String YJTH;//元件图号
    private BigDecimal syQty;//剩余数量
    private String dispDetailId;
    private String compOrderId;
    private String batchOrderId;
    private String momBatNo;
    private String momRepairWeld;//是否补焊
    private String momLineName;//产线名称

    public String getMomLineName() {
        return momLineName;
    }

    public void setMomLineName(String momLineName) {
        this.momLineName = momLineName;
    }
    public String getMomRepairWeld() {
        return momRepairWeld;
    }

    public void setMomRepairWeld(String momRepairWeld) {
        this.momRepairWeld = momRepairWeld;
    }
    public String getMomBatNo() {
        return momBatNo;
    }

    public void setMomBatNo(String momBatNo) {
        this.momBatNo = momBatNo;
    }
    public String getBatchOrderId() {
        return batchOrderId;
    }

    public void setBatchOrderId(String batchOrderId) {
        this.batchOrderId = batchOrderId;
    }

    public String getDispDetailId() {
        return dispDetailId;
    }

    public void setDispDetailId(String dispDetailId) {
        this.dispDetailId = dispDetailId;
    }

    public String getCompOrderId() {
        return compOrderId;
    }

    public void setCompOrderId(String compOrderId) {
        this.compOrderId = compOrderId;
    }

    public BigDecimal getSyQty() {
        return syQty;
    }

    public void setSyQty(BigDecimal syQty) {
        this.syQty = syQty;
    }

    public String getYJTH() {
        return YJTH;
    }

    public void setYJTH(String YJTH) {
        this.YJTH = YJTH;
    }

    public String getMOMWELDTYPE() {
        return MOMWELDTYPE;
    }

    public void setMOMWELDTYPE(String MOMWELDTYPE) {
        this.MOMWELDTYPE = MOMWELDTYPE;
    }

    public String getMOMMACHINEWELDTYPE() {
        return MOMMACHINEWELDTYPE;
    }

    public void setMOMMACHINEWELDTYPE(String MOMMACHINEWELDTYPE) {
        this.MOMMACHINEWELDTYPE = MOMMACHINEWELDTYPE;
    }

    public String getNOS() {
        return NOS;
    }

    public void setNOS(String NOS) {
        this.NOS = NOS;
    }

    public String getMOMCLASSESNAME() {
        return MOMCLASSESNAME;
    }

    public void setMOMCLASSESNAME(String MOMCLASSESNAME) {
        this.MOMCLASSESNAME = MOMCLASSESNAME;
    }

    public BigDecimal getMOMDISCHARGELENGTH() {
        return MOMDISCHARGELENGTH;
    }

    public void setMOMDISCHARGELENGTH(BigDecimal MOMDISCHARGELENGTH) {
        this.MOMDISCHARGELENGTH = MOMDISCHARGELENGTH;
    }

    public BigDecimal getMOMSCHEDULEPRODUCTION() {
        return MOMSCHEDULEPRODUCTION;
    }

    public void setMOMSCHEDULEPRODUCTION(BigDecimal MOMSCHEDULEPRODUCTION) {
        this.MOMSCHEDULEPRODUCTION = MOMSCHEDULEPRODUCTION;
    }

    public BigDecimal getMOMLENGTH() {
        return MOMLENGTH;
    }

    public void setMOMLENGTH(BigDecimal MOMLENGTH) {
        this.MOMLENGTH = MOMLENGTH;
    }

    public String getMOMATYPEOFSTEEL() {
        return MOMATYPEOFSTEEL;
    }

    public void setMOMATYPEOFSTEEL(String MOMATYPEOFSTEEL) {
        this.MOMATYPEOFSTEEL = MOMATYPEOFSTEEL;
    }

    public BigDecimal getQTY() {
        return QTY;
    }

    public void setQTY(BigDecimal QTY) {
        this.QTY = QTY;
    }

    public String getMOMDISPATCHINGDETAILORDERID() {
        return MOMDISPATCHINGDETAILORDERID;
    }

    public void setMOMDISPATCHINGDETAILORDERID(String MOMDISPATCHINGDETAILORDERID) {
        this.MOMDISPATCHINGDETAILORDERID = MOMDISPATCHINGDETAILORDERID;
    }

    public String getMOMPRODUCTIONORDERID() {
        return MOMPRODUCTIONORDERID;
    }

    public void setMOMPRODUCTIONORDERID(String MOMPRODUCTIONORDERID) {
        this.MOMPRODUCTIONORDERID = MOMPRODUCTIONORDERID;
    }

    public BigDecimal getTEAMPLANFINISHQTY() {
        return TEAMPLANFINISHQTY;
    }

    public void setTEAMPLANFINISHQTY(BigDecimal TEAMPLANFINISHQTY) {
        this.TEAMPLANFINISHQTY = TEAMPLANFINISHQTY;
    }

    public Double getMOMSCHEDULEDPRODUCTION() {
        return MOMSCHEDULEDPRODUCTION;
    }

    public void setMOMSCHEDULEDPRODUCTION(Double MOMSCHEDULEDPRODUCTION) {
        this.MOMSCHEDULEDPRODUCTION = MOMSCHEDULEDPRODUCTION;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getMOMBATCHPRODUCTIONORDERID() {
        return MOMBATCHPRODUCTIONORDERID;
    }

    public void setMOMBATCHPRODUCTIONORDERID(String MOMBATCHPRODUCTIONORDERID) {
        this.MOMBATCHPRODUCTIONORDERID = MOMBATCHPRODUCTIONORDERID;
    }

    public String getMOMBLANKINGLISTID() {
        return MOMBLANKINGLISTID;
    }

    public void setMOMBLANKINGLISTID(String MOMBLANKINGLISTID) {
        this.MOMBLANKINGLISTID = MOMBLANKINGLISTID;
    }

    public String getMOMBY1() {
        return MOMBY1;
    }

    public void setMOMBY1(String MOMBY1) {
        this.MOMBY1 = MOMBY1;
    }

    public String getMOMBY10() {
        return MOMBY10;
    }

    public void setMOMBY10(String MOMBY10) {
        this.MOMBY10 = MOMBY10;
    }

    public String getMOMBY2() {
        return MOMBY2;
    }

    public void setMOMBY2(String MOMBY2) {
        this.MOMBY2 = MOMBY2;
    }

    public String getMOMBY3() {
        return MOMBY3;
    }

    public void setMOMBY3(String MOMBY3) {
        this.MOMBY3 = MOMBY3;
    }

    public String getMOMBY4() {
        return MOMBY4;
    }

    public void setMOMBY4(String MOMBY4) {
        this.MOMBY4 = MOMBY4;
    }

    public String getMOMBY5() {
        return MOMBY5;
    }

    public void setMOMBY5(String MOMBY5) {
        this.MOMBY5 = MOMBY5;
    }

    public String getMOMBY6() {
        return MOMBY6;
    }

    public void setMOMBY6(String MOMBY6) {
        this.MOMBY6 = MOMBY6;
    }

    public String getMOMBY7() {
        return MOMBY7;
    }

    public void setMOMBY7(String MOMBY7) {
        this.MOMBY7 = MOMBY7;
    }

    public String getMOMBY8() {
        return MOMBY8;
    }

    public void setMOMBY8(String MOMBY8) {
        this.MOMBY8 = MOMBY8;
    }

    public String getMOMBY9() {
        return MOMBY9;
    }

    public void setMOMBY9(String MOMBY9) {
        this.MOMBY9 = MOMBY9;
    }

    public String getMOMCLASSESID() {
        return MOMCLASSESID;
    }

    public void setMOMCLASSESID(String MOMCLASSESID) {
        this.MOMCLASSESID = MOMCLASSESID;
    }

    public Double getMOMCOMPLETEQUANTITY() {
        return MOMCOMPLETEQUANTITY;
    }

    public void setMOMCOMPLETEQUANTITY(Double MOMCOMPLETEQUANTITY) {
        this.MOMCOMPLETEQUANTITY = MOMCOMPLETEQUANTITY;
    }

    public String getMOMCOMPULSORYCHECKSPELLING() {
        return MOMCOMPULSORYCHECKSPELLING;
    }

    public void setMOMCOMPULSORYCHECKSPELLING(String MOMCOMPULSORYCHECKSPELLING) {
        this.MOMCOMPULSORYCHECKSPELLING = MOMCOMPULSORYCHECKSPELLING;
    }

    public String getMOMCREATEEDIT_CREATEDBY() {
        return MOMCREATEEDIT_CREATEDBY;
    }

    public void setMOMCREATEEDIT_CREATEDBY(String MOMCREATEEDIT_CREATEDBY) {
        this.MOMCREATEEDIT_CREATEDBY = MOMCREATEEDIT_CREATEDBY;
    }

    public Date getMOMCREATEEDIT_CREATEDON() {
        return MOMCREATEEDIT_CREATEDON;
    }

    public void setMOMCREATEEDIT_CREATEDON(Date MOMCREATEEDIT_CREATEDON) {
        this.MOMCREATEEDIT_CREATEDON = MOMCREATEEDIT_CREATEDON;
    }

    public String getMOMCREATEEDIT_LASTCHANGEDBY() {
        return MOMCREATEEDIT_LASTCHANGEDBY;
    }

    public void setMOMCREATEEDIT_LASTCHANGEDBY(String MOMCREATEEDIT_LASTCHANGEDBY) {
        this.MOMCREATEEDIT_LASTCHANGEDBY = MOMCREATEEDIT_LASTCHANGEDBY;
    }

    public Date getMOMCREATEEDIT_LASTCHANGEDON() {
        return MOMCREATEEDIT_LASTCHANGEDON;
    }

    public void setMOMCREATEEDIT_LASTCHANGEDON(Date MOMCREATEEDIT_LASTCHANGEDON) {
        this.MOMCREATEEDIT_LASTCHANGEDON = MOMCREATEEDIT_LASTCHANGEDON;
    }

    public String getMOMDATASTATE() {
        return MOMDATASTATE;
    }

    public void setMOMDATASTATE(String MOMDATASTATE) {
        this.MOMDATASTATE = MOMDATASTATE;
    }

    public String getMOMDISPATCHLISTDETAILID() {
        return MOMDISPATCHLISTDETAILID;
    }

    public void setMOMDISPATCHLISTDETAILID(String MOMDISPATCHLISTDETAILID) {
        this.MOMDISPATCHLISTDETAILID = MOMDISPATCHLISTDETAILID;
    }

    public String getMOMDISPATCHLISTID() {
        return MOMDISPATCHLISTID;
    }

    public void setMOMDISPATCHLISTID(String MOMDISPATCHLISTID) {
        this.MOMDISPATCHLISTID = MOMDISPATCHLISTID;
    }

    public String getMOMISFULLTURN() {
        return MOMISFULLTURN;
    }

    public void setMOMISFULLTURN(String MOMISFULLTURN) {
        this.MOMISFULLTURN = MOMISFULLTURN;
    }

    public String getMOMLSABANDON() {
        return MOMLSABANDON;
    }

    public void setMOMLSABANDON(String MOMLSABANDON) {
        this.MOMLSABANDON = MOMLSABANDON;
    }

    public Double getMOMONEWELDJUNCTION() {
        return MOMONEWELDJUNCTION;
    }

    public void setMOMONEWELDJUNCTION(Double MOMONEWELDJUNCTION) {
        this.MOMONEWELDJUNCTION = MOMONEWELDJUNCTION;
    }

    public String getMOMPARTID() {
        return MOMPARTID;
    }

    public void setMOMPARTID(String MOMPARTID) {
        this.MOMPARTID = MOMPARTID;
    }



    public Integer getMOMPLANQUANTITY() {
        return MOMPLANQUANTITY;
    }

    public void setMOMPLANQUANTITY(Integer MOMPLANQUANTITY) {
        this.MOMPLANQUANTITY = MOMPLANQUANTITY;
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

    public String getMOMPRODUCTIONLINESID() {
        return MOMPRODUCTIONLINESID;
    }

    public void setMOMPRODUCTIONLINESID(String MOMPRODUCTIONLINESID) {
        this.MOMPRODUCTIONLINESID = MOMPRODUCTIONLINESID;
    }

    public String getMOMPROJECTID() {
        return MOMPROJECTID;
    }

    public void setMOMPROJECTID(String MOMPROJECTID) {
        this.MOMPROJECTID = MOMPROJECTID;
    }

    public Double getMOMREPAIRQUANTITY() {
        return MOMREPAIRQUANTITY;
    }

    public void setMOMREPAIRQUANTITY(Double MOMREPAIRQUANTITY) {
        this.MOMREPAIRQUANTITY = MOMREPAIRQUANTITY;
    }

    public Double getMOMSCRAPQUANTITY() {
        return MOMSCRAPQUANTITY;
    }

    public void setMOMSCRAPQUANTITY(Double MOMSCRAPQUANTITY) {
        this.MOMSCRAPQUANTITY = MOMSCRAPQUANTITY;
    }

    public String getMOMSHIFTPLANSTATUS() {
        return MOMSHIFTPLANSTATUS;
    }

    public void setMOMSHIFTPLANSTATUS(String MOMSHIFTPLANSTATUS) {
        this.MOMSHIFTPLANSTATUS = MOMSHIFTPLANSTATUS;
    }

    public String getMOMSPELLINGDETAIL() {
        return MOMSPELLINGDETAIL;
    }

    public void setMOMSPELLINGDETAIL(String MOMSPELLINGDETAIL) {
        this.MOMSPELLINGDETAIL = MOMSPELLINGDETAIL;
    }

    public String getMOMSPELLINGID() {
        return MOMSPELLINGID;
    }

    public void setMOMSPELLINGID(String MOMSPELLINGID) {
        this.MOMSPELLINGID = MOMSPELLINGID;
    }

    public String getMOMSTATUS() {
        return MOMSTATUS;
    }

    public void setMOMSTATUS(String MOMSTATUS) {
        this.MOMSTATUS = MOMSTATUS;
    }

    public Double getMOMTOTALWELDJUNCTION() {
        return MOMTOTALWELDJUNCTION;
    }

    public void setMOMTOTALWELDJUNCTION(Double MOMTOTALWELDJUNCTION) {
        this.MOMTOTALWELDJUNCTION = MOMTOTALWELDJUNCTION;
    }

    public String getMOMUNITID() {
        return MOMUNITID;
    }

    public void setMOMUNITID(String MOMUNITID) {
        this.MOMUNITID = MOMUNITID;
    }

    public Date getVERSION() {
        return VERSION;
    }

    public void setVERSION(Date VERSION) {
        this.VERSION = VERSION;
    }

    public String getWORKSHOPLD() {
        return WORKSHOPLD;
    }

    public void setWORKSHOPLD(String WORKSHOPLD) {
        this.WORKSHOPLD = WORKSHOPLD;
    }
}
