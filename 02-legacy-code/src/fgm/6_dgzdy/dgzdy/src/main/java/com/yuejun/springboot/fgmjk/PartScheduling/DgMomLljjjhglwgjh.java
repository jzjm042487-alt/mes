package com.yuejun.springboot.fgmjk.PartScheduling;

import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * DGMOMPTDGMOMGLLJJJHGLWGJH(弯管计划表)
 *
 */
public class DgMomLljjjhglwgjh {

    private String PROJECTNAME;
    private BigDecimal MOMLENGTHNUMBER;
    private String XFZT;


    private String UID;

    private static final long serialVersionUID = 1L;

    private String ELBOWCONTENT;

    private String LENGTH;


    private String MOMPLANSTARTTIMESTR1;

    private String MOMPLANSTARTTIMESTR2;

    private String MOMPLANENDTIMESTR1;

    private String MOMPLANENDTIMESTR2;

    /**
     * 产线名称
     */
    private String MOMLINENAME;

    private String MOMLINEID;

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
     * 零件订单id
     */
    private String MOMCOMPONENTORDERID;

    /**
     * null
     */
    private String MOMCREATEEDIT_CREATEDBY;

    /**
     * null
     */
    private Date MOMCREATEEDIT_CREATEDON;

    /**
     * null
     */
    private String MOMCREATEEDIT_LASTCHANGEDBY;

    /**
     * null
     */
    private Date MOMCREATEEDIT_LASTCHANGEDON;

    /**
     * 数据状态(0:有效，1:无效)-0: 有效,1: 无效,
     */
    private String MOMDATASTATE;

    /**
     * 需求数量
     */
    private BigDecimal MOMDEMANDQTY;

    /**
     * 派工单明细id
     */
    private String MOMDISPATCHINGDETAILORDERID;

    /**
     * 派发班组
     */
    private String MOMDISPATCHINGGROUP;

    /**
     * 派发数量
     */
    private BigDecimal MOMDISTRIBUTIONQTY;

    /**
     * 交货周期
     */
    private String MOMLEADTIME;

    /**
     * 是否弃用(0:否，1: 是)-0: 否,1: 是,
     */
    private String MOMLSABANDON;

    /**
     * 计划开始时间
     */
    private Date MOMPLANSTARTTIME;

    /**
     * 版本
     */
    private Date VERSION;

    /**
     * 数据所属车间
     */
    private String WORKSHOPLD;

    /**
     * 完成数量
     */
    private BigDecimal MOMCOMPLETEQTY;

    /**
     * 计划完成时间
     */
    private Date MOMCOMPLETETIME;



    private  String PRODUCTIONLINEID;

    private  String SEQUENCENO;

    private  String COMPONENTDRAWINGNUMBER;

    private  String BATCHCOMPONENTORDERID;

    private  String BEGINDATESTR;

    private  String ENDDATESTR;

    private  String PARTSDRAWINGNUMBER;

    private  String JOBNUMBER;

    /**
     * 管屏图号
     */

    private  String PANEDRAWING;

    /**
     * 循序号
     */

    private  String COILSORT;

    /**
     * 是否是外圈
     */

    private  String ISOUTRING;

    public String getPANEDRAWING() {
        return PANEDRAWING;
    }

    public void setPANEDRAWING(String PANEDRAWING) {
        this.PANEDRAWING = PANEDRAWING;
    }

    public String getCOILSORT() {
        return COILSORT;
    }

    public void setCOILSORT(String COILSORT) {
        this.COILSORT = COILSORT;
    }

    public String getISOUTRING() {
        return ISOUTRING;
    }

    public void setISOUTRING(String ISOUTRING) {
        this.ISOUTRING = ISOUTRING;
    }

    public String getPRODUCTIONLINEID() {
        return PRODUCTIONLINEID;
    }

    public void setPRODUCTIONLINEID(String PRODUCTIONLINEID) {
        this.PRODUCTIONLINEID = PRODUCTIONLINEID;
    }

    public String getSEQUENCENO() {
        return SEQUENCENO;
    }

    public void setSEQUENCENO(String SEQUENCENO) {
        this.SEQUENCENO = SEQUENCENO;
    }

    public String getCOMPONENTDRAWINGNUMBER() {
        return COMPONENTDRAWINGNUMBER;
    }

    public void setCOMPONENTDRAWINGNUMBER(String COMPONENTDRAWINGNUMBER) {
        this.COMPONENTDRAWINGNUMBER = COMPONENTDRAWINGNUMBER;
    }

    public String getBATCHCOMPONENTORDERID() {
        return BATCHCOMPONENTORDERID;
    }

    public void setBATCHCOMPONENTORDERID(String BATCHCOMPONENTORDERID) {
        this.BATCHCOMPONENTORDERID = BATCHCOMPONENTORDERID;
    }

    public String getBEGINDATESTR() {
        return BEGINDATESTR;
    }

    public void setBEGINDATESTR(String BEGINDATESTR) {
        this.BEGINDATESTR = BEGINDATESTR;
    }

    public String getENDDATESTR() {
        return ENDDATESTR;
    }

    public void setENDDATESTR(String ENDDATESTR) {
        this.ENDDATESTR = ENDDATESTR;
    }

    public String getPARTSDRAWINGNUMBER() {
        return PARTSDRAWINGNUMBER;
    }

    public void setPARTSDRAWINGNUMBER(String PARTSDRAWINGNUMBER) {
        this.PARTSDRAWINGNUMBER = PARTSDRAWINGNUMBER;
    }

    public String getJOBNUMBER() {
        return JOBNUMBER;
    }

    public void setJOBNUMBER(String JOBNUMBER) {
        this.JOBNUMBER = JOBNUMBER;
    }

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

    public String getMOMCOMPONENTORDERID() {
        return MOMCOMPONENTORDERID;
    }

    public void setMOMCOMPONENTORDERID(String MOMCOMPONENTORDERID) {
        this.MOMCOMPONENTORDERID = MOMCOMPONENTORDERID;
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

    public BigDecimal getMOMDEMANDQTY() {
        return MOMDEMANDQTY;
    }

    public void setMOMDEMANDQTY(BigDecimal MOMDEMANDQTY) {
        this.MOMDEMANDQTY = MOMDEMANDQTY;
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

    public BigDecimal getMOMDISTRIBUTIONQTY() {
        return MOMDISTRIBUTIONQTY;
    }

    public void setMOMDISTRIBUTIONQTY(BigDecimal MOMDISTRIBUTIONQTY) {
        this.MOMDISTRIBUTIONQTY = MOMDISTRIBUTIONQTY;
    }

    public String getMOMLEADTIME() {
        return MOMLEADTIME;
    }

    public void setMOMLEADTIME(String MOMLEADTIME) {
        this.MOMLEADTIME = MOMLEADTIME;
    }

    public String getMOMLSABANDON() {
        return MOMLSABANDON;
    }

    public void setMOMLSABANDON(String MOMLSABANDON) {
        this.MOMLSABANDON = MOMLSABANDON;
    }

    public Date getMOMPLANSTARTTIME() {
        return MOMPLANSTARTTIME;
    }

    public void setMOMPLANSTARTTIME(Date MOMPLANSTARTTIME) {
        this.MOMPLANSTARTTIME = MOMPLANSTARTTIME;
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

    public BigDecimal getMOMCOMPLETEQTY() {
        return MOMCOMPLETEQTY;
    }

    public void setMOMCOMPLETEQTY(BigDecimal MOMCOMPLETEQTY) {
        this.MOMCOMPLETEQTY = MOMCOMPLETEQTY;
    }

    public Date getMOMCOMPLETETIME() {
        return MOMCOMPLETETIME;
    }

    public void setMOMCOMPLETETIME(Date MOMCOMPLETETIME) {
        this.MOMCOMPLETETIME = MOMCOMPLETETIME;
    }

    public String getMOMLINENAME() {
        return MOMLINENAME;
    }

    public void setMOMLINENAME(String MOMLINENAME) {
        this.MOMLINENAME = MOMLINENAME;
    }

    public String getMOMLINEID() {
        return MOMLINEID;
    }

    public void setMOMLINEID(String MOMLINEID) {
        this.MOMLINEID = MOMLINEID;
    }

    public String getMOMPLANSTARTTIMESTR1() {
        return MOMPLANSTARTTIMESTR1;
    }

    public void setMOMPLANSTARTTIMESTR1(String MOMPLANSTARTTIMESTR1) {
        this.MOMPLANSTARTTIMESTR1 = MOMPLANSTARTTIMESTR1;
    }

    public String getMOMPLANSTARTTIMESTR2() {
        return MOMPLANSTARTTIMESTR2;
    }

    public void setMOMPLANSTARTTIMESTR2(String MOMPLANSTARTTIMESTR2) {
        this.MOMPLANSTARTTIMESTR2 = MOMPLANSTARTTIMESTR2;
    }

    public String getMOMPLANENDTIMESTR1() {
        return MOMPLANENDTIMESTR1;
    }

    public void setMOMPLANENDTIMESTR1(String MOMPLANENDTIMESTR1) {
        this.MOMPLANENDTIMESTR1 = MOMPLANENDTIMESTR1;
    }

    public String getMOMPLANENDTIMESTR2() {
        return MOMPLANENDTIMESTR2;
    }

    public void setMOMPLANENDTIMESTR2(String MOMPLANENDTIMESTR2) {
        this.MOMPLANENDTIMESTR2 = MOMPLANENDTIMESTR2;
    }

    public String getELBOWCONTENT() {
        return ELBOWCONTENT;
    }

    public void setELBOWCONTENT(String ELBOWCONTENT) {
        this.ELBOWCONTENT = ELBOWCONTENT;
    }

    public String getLENGTH() {
        return LENGTH;
    }

    public void setLENGTH(String LENGTH) {
        this.LENGTH = LENGTH;
    }


    public String getUID() {
        return UID;
    }

    public void setUID(String UID) {
        this.UID = UID;
    }

    public String getXFZT() {
        return XFZT;
    }

    public void setXFZT(String XFZT) {
        this.XFZT = XFZT;
    }

    public BigDecimal getMOMLENGTHNUMBER() {
        return MOMLENGTHNUMBER;
    }

    public void setMOMLENGTHNUMBER(BigDecimal MOMLENGTHNUMBER) {
        this.MOMLENGTHNUMBER = MOMLENGTHNUMBER;
    }

    public String getPROJECTNAME() {
        return PROJECTNAME;
    }

    public void setPROJECTNAME(String PROJECTNAME) {
        this.PROJECTNAME = PROJECTNAME;
    }
}
