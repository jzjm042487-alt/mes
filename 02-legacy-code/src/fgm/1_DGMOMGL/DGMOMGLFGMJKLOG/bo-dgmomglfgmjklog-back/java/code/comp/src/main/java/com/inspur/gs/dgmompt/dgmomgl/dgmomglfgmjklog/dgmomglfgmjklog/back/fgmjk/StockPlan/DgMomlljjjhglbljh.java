package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.StockPlan;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 备料计划表
 * 自动备料线
 */
public class DgMomlljjjhglbljh {
    
    private static final long serialVersionUID = 1L;

    private String MOMCOMPETETIMESTR;
    private String MOMCREATEEDITCREATEDONSTR;
    /**
     * 主键
     */
    private String ID;

    /**
     * 备用字段1
     */
    private String MOMBY1;

    /**
     * 备用字段10
     */
    private String MOMBY10;

    /**
     * 备用字段2
     */
    private String MOMBY2;

    /**
     * 备用字段3
     */
    private String MOMBY3;

    /**
     * 备用字段4
     */
    private String MOMBY4;

    /**
     * 备用字段5
     */
    private String MOMBY5;

    /**
     * 备用字段6
     */
    private String MOMBY6;

    /**
     * 备用字段7
     */
    private String MOMBY7;

    /**
     * 备用字段8
     */
    private String MOMBY8;

    /**
     * 备用字段9
     */
    private String MOMBY9;

    /**
     * 倒角数
     */
    private BigDecimal MOMCHAMFERQTY;

    /**
     * 计划完成节点
     */
    private Date MOMCOMPETETIME;

    /**
     * 完成数量
     */
    private   BigDecimal MOMCOMPLETEQTY;

    /**
     *  
     */
    private String MOMCREATEEDIT;

    /**
     * 数据状态(0:有效，1:无效)-0: 无效,1: 有效,
     */
    private String MOMDATASTATE;

    /**
     * 派工单明细id
     */
    private String MOMDISPATCHINGDETAILORDERID;

    /**
     * 派发班组
     */
    private String MOMDISPATCHINGGROUP;

    /**
     * 派发班组名称
     */
    private String MOMDISPATCHINGGROUPNAME;

    /**
     * 工号
     */
    private String MOMJOBNUMBER;

    /**
     * 是否弃用(0:否，1: 是)-0: 否,1: 是,
     */
    private String MOMLSABANDON;

    /**
     * 材质
     */
    private String MOMMATERIALQUALITY;

    /**
     * 部件图号
     */
    private String MOMPARTDRAWNO;

    /**
     * 部件名称
     */
    private String MOMPARTNAME;

    /**
     * 部件订单id
     */
    private String MOMPRODUCTIONORDERID;

    /**
     * 规格
     */
    private String MOMSPECIFICATIONS;

    /**
     * 总焊口数
     */
    private   BigDecimal MOMWELDTOTALQTY;

    /**
     * 版本
     */
    private Date VERSION;

    /**
     * 数据所属车间
     */
    private String WORKSHOPLD;

    /**
     *  
     */
    private String MOMCREATEEDIT_CREATEDBY;

    /**
     *  
     */
    private Date MOMCREATEEDIT_CREATEDON;

    /**
     *  
     */
    private String MOMCREATEEDIT_LASTCHANGEDBY;

    /**
     *  
     */
    private Date MOMCREATEEDIT_LASTCHANGEDON;

    /**
     * 零件订单id
     */
    private String MOMCOMPONENTORDERID;

    /**
     * 排料记录id
     */
    private String MOMDISCHARGEID;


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

    public BigDecimal getMOMCHAMFERQTY() {
        return MOMCHAMFERQTY;
    }

    public void setMOMCHAMFERQTY(BigDecimal MOMCHAMFERQTY) {
        this.MOMCHAMFERQTY = MOMCHAMFERQTY;
    }

    public Date getMOMCOMPETETIME() {
        return MOMCOMPETETIME;
    }

    public void setMOMCOMPETETIME(Date MOMCOMPETETIME) {
        this.MOMCOMPETETIME = MOMCOMPETETIME;
    }

    public BigDecimal getMOMCOMPLETEQTY() {
        return MOMCOMPLETEQTY;
    }

    public void setMOMCOMPLETEQTY(BigDecimal MOMCOMPLETEQTY) {
        this.MOMCOMPLETEQTY = MOMCOMPLETEQTY;
    }

    public String getMOMCREATEEDIT() {
        return MOMCREATEEDIT;
    }

    public void setMOMCREATEEDIT(String MOMCREATEEDIT) {
        this.MOMCREATEEDIT = MOMCREATEEDIT;
    }

    public String getMOMDATASTATE() {
        return MOMDATASTATE;
    }

    public void setMOMDATASTATE(String MOMDATASTATE) {
        this.MOMDATASTATE = MOMDATASTATE;
    }

    public String getMOMDISPATCHINGDETAILORDERID() {
        return MOMDISPATCHINGDETAILORDERID;
    }

    public void setMOMDISPATCHINGDETAILORDERID(String MOMDISPATCHINGDETAILORDERID) {
        this.MOMDISPATCHINGDETAILORDERID = MOMDISPATCHINGDETAILORDERID;
    }

    public String getMOMDISPATCHINGGROUP() {
        return MOMDISPATCHINGGROUP;
    }

    public void setMOMDISPATCHINGGROUP(String MOMDISPATCHINGGROUP) {
        this.MOMDISPATCHINGGROUP = MOMDISPATCHINGGROUP;
    }

    public String getMOMDISPATCHINGGROUPNAME() {
        return MOMDISPATCHINGGROUPNAME;
    }

    public void setMOMDISPATCHINGGROUPNAME(String MOMDISPATCHINGGROUPNAME) {
        this.MOMDISPATCHINGGROUPNAME = MOMDISPATCHINGGROUPNAME;
    }

    public String getMOMJOBNUMBER() {
        return MOMJOBNUMBER;
    }

    public void setMOMJOBNUMBER(String MOMJOBNUMBER) {
        this.MOMJOBNUMBER = MOMJOBNUMBER;
    }

    public String getMOMLSABANDON() {
        return MOMLSABANDON;
    }

    public void setMOMLSABANDON(String MOMLSABANDON) {
        this.MOMLSABANDON = MOMLSABANDON;
    }

    public String getMOMMATERIALQUALITY() {
        return MOMMATERIALQUALITY;
    }

    public void setMOMMATERIALQUALITY(String MOMMATERIALQUALITY) {
        this.MOMMATERIALQUALITY = MOMMATERIALQUALITY;
    }

    public String getMOMPARTDRAWNO() {
        return MOMPARTDRAWNO;
    }

    public void setMOMPARTDRAWNO(String MOMPARTDRAWNO) {
        this.MOMPARTDRAWNO = MOMPARTDRAWNO;
    }

    public String getMOMPARTNAME() {
        return MOMPARTNAME;
    }

    public void setMOMPARTNAME(String MOMPARTNAME) {
        this.MOMPARTNAME = MOMPARTNAME;
    }

    public String getMOMPRODUCTIONORDERID() {
        return MOMPRODUCTIONORDERID;
    }

    public void setMOMPRODUCTIONORDERID(String MOMPRODUCTIONORDERID) {
        this.MOMPRODUCTIONORDERID = MOMPRODUCTIONORDERID;
    }

    public String getMOMSPECIFICATIONS() {
        return MOMSPECIFICATIONS;
    }

    public void setMOMSPECIFICATIONS(String MOMSPECIFICATIONS) {
        this.MOMSPECIFICATIONS = MOMSPECIFICATIONS;
    }

    public BigDecimal getMOMWELDTOTALQTY() {
        return MOMWELDTOTALQTY;
    }

    public void setMOMWELDTOTALQTY(BigDecimal MOMWELDTOTALQTY) {
        this.MOMWELDTOTALQTY = MOMWELDTOTALQTY;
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

    public String getMOMCOMPONENTORDERID() {
        return MOMCOMPONENTORDERID;
    }

    public void setMOMCOMPONENTORDERID(String MOMCOMPONENTORDERID) {
        this.MOMCOMPONENTORDERID = MOMCOMPONENTORDERID;
    }

    public String getMOMDISCHARGEID() {
        return MOMDISCHARGEID;
    }

    public void setMOMDISCHARGEID(String MOMDISCHARGEID) {
        this.MOMDISCHARGEID = MOMDISCHARGEID;
    }

    public String getMOMCOMPETETIMESTR() {
        return MOMCOMPETETIMESTR;
    }

    public void setMOMCOMPETETIMESTR(String MOMCOMPETETIMESTR) {
        this.MOMCOMPETETIMESTR = MOMCOMPETETIMESTR;
    }

    public String getMOMCREATEEDITCREATEDONSTR() {
        return MOMCREATEEDITCREATEDONSTR;
    }

    public void setMOMCREATEEDITCREATEDONSTR(String MOMCREATEEDITCREATEDONSTR) {
        this.MOMCREATEEDITCREATEDONSTR = MOMCREATEEDITCREATEDONSTR;
    }
}
