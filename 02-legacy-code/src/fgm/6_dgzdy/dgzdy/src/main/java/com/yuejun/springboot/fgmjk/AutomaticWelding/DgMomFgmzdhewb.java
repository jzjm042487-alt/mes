package com.yuejun.springboot.fgmjk.AutomaticWelding;

import java.math.BigDecimal;
import java.util.Date;

public class DgMomFgmzdhewb {


    private static final long serialVersionUID = 1L;

    private BigDecimal QTY;

    /**
     * 合并长度(103)
     */
    private String MERGELENGTH;

    /**
     * 零件订单id（管屏订单id）
     */
    private String MOMCOMPONENTORDERIDP;

    /**
     * 根数
     */
    private BigDecimal MOMROOTNUMBER;

    /**
     * 部件计划id
     */
    private String PARTORDERPLANID;

    /**
     * 订单层级码
     */
    private String MOMLEVELCODECJ;

    /**
     * 工号
     */
    private String JOBNUMBER;

    /**
     * 零件清单ID(关联DgFgmComponent : 零件清单实体 的ID)
     */
    private String COMPONENTGID;

    /**
     * 零件图号
     */
    private String COMPONENTDRAWINGNUMBER;

    /**
     * 部件图号
     */
    private String PARTSDRAWINGNUMBER;

    /**
     * 工作中心
     */
    private String WORKCENTER;

    /**
     * 管子长度(103)
     */
    private BigDecimal TUBELENGTH;

    /**
     * 管子根数(103)
     */
    private BigDecimal TUBENUM;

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
     * 完成数量
     */
    private String MOMCOMPLETEQTY;

    /**
     * 零件订单id（管屏订单）
     */
    private String MOMCOMPONENTORDERID;

    /**
     * 零件订单id（管屏订单）
     */
    private String COMPONENTORDERID;


    private String MOMCREATEEDIT;

    /**
     * 创建人
     */
    private String MOMCREATEEDIT_CREATEDBY;

    /**
     * 创建时间
     */
    private Date MOMCREATEEDIT_CREATEDON;

    /**
     * 修改人
     */
    private String MOMCREATEEDIT_LASTCHANGEDBY;

    /**
     * 修改时间
     */
    private Date MOMCREATEEDIT_LASTCHANGEDON;

    /**
     * 数据状态(0:有效，1:无效)
     */
    private String MOMDATASTATE;

    /**
     * 订单数量
     */
    private String MOMDEMANDQTY;

    /**
     * 下发班组
     */
    private String MOMDISPATCHINGGROUP;

    /**
     * 计划完成时间
     */
    private String MOMLEADTIME;

    /**
     * 是否弃用(0:否，1: 是)
     */
    private String MOMLSABANDON;

    /**
     * 部件订单ID
     */
    private String MOMPARTORDERID;

    /**
     * 计划开始时间
     */
    private String MOMPLANSTARTTIME;

    /**
     * 计划状态(0:未开工,1:已开工,2:已完工)
     */
    private String MOMPLANSTATUS;

    /**
     * 版本
     */
    private Date VERSION;

    /**
     * 数据所属车间
     */
    private String WORKSHOPLD;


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

    public String getMOMCOMPLETEQTY() {
        return MOMCOMPLETEQTY;
    }

    public void setMOMCOMPLETEQTY(String MOMCOMPLETEQTY) {
        this.MOMCOMPLETEQTY = MOMCOMPLETEQTY;
    }

    public String getMOMCOMPONENTORDERID() {
        return MOMCOMPONENTORDERID;
    }

    public void setMOMCOMPONENTORDERID(String MOMCOMPONENTORDERID) {
        this.MOMCOMPONENTORDERID = MOMCOMPONENTORDERID;
    }

    public String getMOMCREATEEDIT() {
        return MOMCREATEEDIT;
    }

    public void setMOMCREATEEDIT(String MOMCREATEEDIT) {
        this.MOMCREATEEDIT = MOMCREATEEDIT;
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

    public String getMOMDEMANDQTY() {
        return MOMDEMANDQTY;
    }

    public void setMOMDEMANDQTY(String MOMDEMANDQTY) {
        this.MOMDEMANDQTY = MOMDEMANDQTY;
    }

    public String getMOMDISPATCHINGGROUP() {
        return MOMDISPATCHINGGROUP;
    }

    public void setMOMDISPATCHINGGROUP(String MOMDISPATCHINGGROUP) {
        this.MOMDISPATCHINGGROUP = MOMDISPATCHINGGROUP;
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

    public String getMOMPARTORDERID() {
        return MOMPARTORDERID;
    }

    public void setMOMPARTORDERID(String MOMPARTORDERID) {
        this.MOMPARTORDERID = MOMPARTORDERID;
    }

    public String getMOMPLANSTARTTIME() {
        return MOMPLANSTARTTIME;
    }

    public void setMOMPLANSTARTTIME(String MOMPLANSTARTTIME) {
        this.MOMPLANSTARTTIME = MOMPLANSTARTTIME;
    }

    public String getMOMPLANSTATUS() {
        return MOMPLANSTATUS;
    }

    public void setMOMPLANSTATUS(String MOMPLANSTATUS) {
        this.MOMPLANSTATUS = MOMPLANSTATUS;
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

    public String getWORKCENTER() {
        return WORKCENTER;
    }

    public void setWORKCENTER(String WORKCENTER) {
        this.WORKCENTER = WORKCENTER;
    }

    public String getJOBNUMBER() {
        return JOBNUMBER;
    }

    public void setJOBNUMBER(String JOBNUMBER) {
        this.JOBNUMBER = JOBNUMBER;
    }

    public String getCOMPONENTDRAWINGNUMBER() {
        return COMPONENTDRAWINGNUMBER;
    }

    public void setCOMPONENTDRAWINGNUMBER(String COMPONENTDRAWINGNUMBER) {
        this.COMPONENTDRAWINGNUMBER = COMPONENTDRAWINGNUMBER;
    }

    public String getPARTSDRAWINGNUMBER() {
        return PARTSDRAWINGNUMBER;
    }

    public void setPARTSDRAWINGNUMBER(String PARTSDRAWINGNUMBER) {
        this.PARTSDRAWINGNUMBER = PARTSDRAWINGNUMBER;
    }

    public String getCOMPONENTORDERID() {
        return COMPONENTORDERID;
    }

    public void setCOMPONENTORDERID(String COMPONENTORDERID) {
        this.COMPONENTORDERID = COMPONENTORDERID;
    }

    public BigDecimal getTUBELENGTH() {
        return TUBELENGTH;
    }

    public void setTUBELENGTH(BigDecimal TUBELENGTH) {
        this.TUBELENGTH = TUBELENGTH;
    }

    public BigDecimal getTUBENUM() {
        return TUBENUM;
    }

    public void setTUBENUM(BigDecimal TUBENUM) {
        this.TUBENUM = TUBENUM;
    }

    public String getCOMPONENTGID() {
        return COMPONENTGID;
    }

    public void setCOMPONENTGID(String COMPONENTGID) {
        this.COMPONENTGID = COMPONENTGID;
    }

    public String getPARTORDERPLANID() {
        return PARTORDERPLANID;
    }

    public void setPARTORDERPLANID(String PARTORDERPLANID) {
        this.PARTORDERPLANID = PARTORDERPLANID;
    }

    public String getMOMLEVELCODECJ() {
        return MOMLEVELCODECJ;
    }

    public void setMOMLEVELCODECJ(String MOMLEVELCODECJ) {
        this.MOMLEVELCODECJ = MOMLEVELCODECJ;
    }

    public BigDecimal getMOMROOTNUMBER() {
        return MOMROOTNUMBER;
    }

    public void setMOMROOTNUMBER(BigDecimal MOMROOTNUMBER) {
        this.MOMROOTNUMBER = MOMROOTNUMBER;
    }

    public String getMOMCOMPONENTORDERIDP() {
        return MOMCOMPONENTORDERIDP;
    }

    public void setMOMCOMPONENTORDERIDP(String MOMCOMPONENTORDERIDP) {
        this.MOMCOMPONENTORDERIDP = MOMCOMPONENTORDERIDP;
    }

    public String getMERGELENGTH() {
        return MERGELENGTH;
    }

    public void setMERGELENGTH(String MERGELENGTH) {
        this.MERGELENGTH = MERGELENGTH;
    }

    public BigDecimal getQTY() {
        return QTY;
    }

    public void setQTY(BigDecimal QTY) {
        this.QTY = QTY;
    }
}
