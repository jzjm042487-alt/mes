package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.PartScheduling;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 排料记录表
 */
public class DgMomGlljwlglpljlb {


    private static final long serialVersionUID = 1L;

    /**
     * 排料人id
     */
    private String MOMDISCHARGERID;

    /**
     * 审批状态（0：未提交审批；1：提交审批；2：已审批）
     */
    private String MOMAPPROVESTATUS;

    /**
     * 排料动作(0:自动，1:手动)-0: 自动排料,1: 手动排料,
     */
    private String MOMDISCHARGESTATUS;

    /**
     * 主键
     */
    private String ID;

    /**
     * 材质
     */
    private String MOMBY1;

    /**
     * 备用字段10
     */
    private String MOMBY10;

    /**
     * 规格
     */
    private String MOMBY2;

    /**
     * 是否确认（0,1）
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
     * 部件图号
     */
    private String MOMCOMPONENTDRAWINGNO;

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
     * 数据状态(0:有效，1:无效)
     */
    private String MOMDATASTATE;

    /**
     * 排料人
     */
    private String MOMDISCHARGER;

    /**
     * 工号
     */
    private String MOMJOBNUMBER;

    /**
     * 是否弃用(0:否，1: 是)
     */
    private String MOMLSABANDON;

    /**
     * 原材料利用率
     */
    private String MOMMATERIALRATE;

    /**
     * null
     */
    private String MOMPLJGQFBID;

    /**
     * null
     */
    private String MOMPLMXBID;

    /**
     * null
     */
    private String MOMPLYCLBID;

    /**
     * 部件订单id(多个)
     */
    private String MOMPRODUCTIONORDERID;

    /**
     * 版本
     */
    private Date VERSION;

    /**
     * 数据所属车间
     */
    private String WORKSHOPLD;

    /**
     * 导入米数
     */
    private BigDecimal MOMIMPORTMETERS;

    /**
     * 导入重量
     */
    private BigDecimal MOMIMPORTWEIGHT;

    /**
     * 定额长度
     */
    private BigDecimal MOMRATEDLENGTH;

    /**
     * 定额重量
     */
    private BigDecimal MOMRATEDWEIGHT;

    /**
     * 下发状态(FGM)
     */
    private String MOMXFSTATUS;

    /**
     * 排料时间
     */
    private BigDecimal MOMDISCHARGINGTIME;

    /**
     * 是否生成派工单(0:否，1: 是)
     */
    private String MOMISGENERATEDISPATCHORDER;

    /**
     * 是否生成生产订单(0:否，1: 是)
     */
    private String MOMISGENERATEORDER;

    /**
     * 是否生成订单分批(0:否，1: 是)
     */
    private String MOMISGENERATEORDERBATCH;

    /**
     * 原材料实际利用率（排料软件返回）
     */
    private String MOMPRACTICALMATERIALRATE;

    public String getMOMDISCHARGERID() {
        return MOMDISCHARGERID;
    }

    public void setMOMDISCHARGERID(String MOMDISCHARGERID) {
        this.MOMDISCHARGERID = MOMDISCHARGERID;
    }

    public String getMOMAPPROVESTATUS() {
        return MOMAPPROVESTATUS;
    }

    public void setMOMAPPROVESTATUS(String MOMAPPROVESTATUS) {
        this.MOMAPPROVESTATUS = MOMAPPROVESTATUS;
    }

    public String getMOMDISCHARGESTATUS() {
        return MOMDISCHARGESTATUS;
    }

    public void setMOMDISCHARGESTATUS(String MOMDISCHARGESTATUS) {
        this.MOMDISCHARGESTATUS = MOMDISCHARGESTATUS;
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

    public String getMOMCOMPONENTDRAWINGNO() {
        return MOMCOMPONENTDRAWINGNO;
    }

    public void setMOMCOMPONENTDRAWINGNO(String MOMCOMPONENTDRAWINGNO) {
        this.MOMCOMPONENTDRAWINGNO = MOMCOMPONENTDRAWINGNO;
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

    public String getMOMDISCHARGER() {
        return MOMDISCHARGER;
    }

    public void setMOMDISCHARGER(String MOMDISCHARGER) {
        this.MOMDISCHARGER = MOMDISCHARGER;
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

    public String getMOMMATERIALRATE() {
        return MOMMATERIALRATE;
    }

    public void setMOMMATERIALRATE(String MOMMATERIALRATE) {
        this.MOMMATERIALRATE = MOMMATERIALRATE;
    }

    public String getMOMPLJGQFBID() {
        return MOMPLJGQFBID;
    }

    public void setMOMPLJGQFBID(String MOMPLJGQFBID) {
        this.MOMPLJGQFBID = MOMPLJGQFBID;
    }

    public String getMOMPLMXBID() {
        return MOMPLMXBID;
    }

    public void setMOMPLMXBID(String MOMPLMXBID) {
        this.MOMPLMXBID = MOMPLMXBID;
    }

    public String getMOMPLYCLBID() {
        return MOMPLYCLBID;
    }

    public void setMOMPLYCLBID(String MOMPLYCLBID) {
        this.MOMPLYCLBID = MOMPLYCLBID;
    }

    public String getMOMPRODUCTIONORDERID() {
        return MOMPRODUCTIONORDERID;
    }

    public void setMOMPRODUCTIONORDERID(String MOMPRODUCTIONORDERID) {
        this.MOMPRODUCTIONORDERID = MOMPRODUCTIONORDERID;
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

    public BigDecimal getMOMIMPORTMETERS() {
        return MOMIMPORTMETERS;
    }

    public void setMOMIMPORTMETERS(BigDecimal MOMIMPORTMETERS) {
        this.MOMIMPORTMETERS = MOMIMPORTMETERS;
    }

    public BigDecimal getMOMIMPORTWEIGHT() {
        return MOMIMPORTWEIGHT;
    }

    public void setMOMIMPORTWEIGHT(BigDecimal MOMIMPORTWEIGHT) {
        this.MOMIMPORTWEIGHT = MOMIMPORTWEIGHT;
    }

    public BigDecimal getMOMRATEDLENGTH() {
        return MOMRATEDLENGTH;
    }

    public void setMOMRATEDLENGTH(BigDecimal MOMRATEDLENGTH) {
        this.MOMRATEDLENGTH = MOMRATEDLENGTH;
    }

    public BigDecimal getMOMRATEDWEIGHT() {
        return MOMRATEDWEIGHT;
    }

    public void setMOMRATEDWEIGHT(BigDecimal MOMRATEDWEIGHT) {
        this.MOMRATEDWEIGHT = MOMRATEDWEIGHT;
    }

    public String getMOMXFSTATUS() {
        return MOMXFSTATUS;
    }

    public void setMOMXFSTATUS(String MOMXFSTATUS) {
        this.MOMXFSTATUS = MOMXFSTATUS;
    }

    public BigDecimal getMOMDISCHARGINGTIME() {
        return MOMDISCHARGINGTIME;
    }

    public void setMOMDISCHARGINGTIME(BigDecimal MOMDISCHARGINGTIME) {
        this.MOMDISCHARGINGTIME = MOMDISCHARGINGTIME;
    }

    public String getMOMISGENERATEDISPATCHORDER() {
        return MOMISGENERATEDISPATCHORDER;
    }

    public void setMOMISGENERATEDISPATCHORDER(String MOMISGENERATEDISPATCHORDER) {
        this.MOMISGENERATEDISPATCHORDER = MOMISGENERATEDISPATCHORDER;
    }

    public String getMOMISGENERATEORDER() {
        return MOMISGENERATEORDER;
    }

    public void setMOMISGENERATEORDER(String MOMISGENERATEORDER) {
        this.MOMISGENERATEORDER = MOMISGENERATEORDER;
    }

    public String getMOMISGENERATEORDERBATCH() {
        return MOMISGENERATEORDERBATCH;
    }

    public void setMOMISGENERATEORDERBATCH(String MOMISGENERATEORDERBATCH) {
        this.MOMISGENERATEORDERBATCH = MOMISGENERATEORDERBATCH;
    }

    public String getMOMPRACTICALMATERIALRATE() {
        return MOMPRACTICALMATERIALRATE;
    }

    public void setMOMPRACTICALMATERIALRATE(String MOMPRACTICALMATERIALRATE) {
        this.MOMPRACTICALMATERIALRATE = MOMPRACTICALMATERIALRATE;
    }
}
