package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.FixedWelding2;

import java.math.BigDecimal;
import java.util.Date;

/**
 * DGMOMPTWORKSHOPSECTION(部件工段计划)
 */
public class DgMomGdPlan {


    private static final long serialVersionUID = 1L;

    /**
     * 焊口是否调整
     * 0未调整，1已调整
     */
    private String REDELIVERYSTATUS;
    /**
     * 新增焊口数
     */
    private BigDecimal ADDWELDSNUMBE;

    /**
     * 年度搜索
     */
    private String SEARCHYEAR;
    /**
     * 月度搜索
     */
    private String SEARCHMONTH;
    private String MOMPARTSDRAWINGNUMBER;
    private String PRODUCTIONSTATUS;

    // //未执行0，执行中1，已完成2；
    private Integer EXECUTIONSTATE;

    private String EXECUTIONSTATES;

    private String MOMJOBNUMBER;
    private String COMPONENTTYPE;
    private String CHECKSTATUS;
    private String PARTSDRAWINGNUMBER;

    private String PARTSDRAWINGNAME;

    private String  SSBJID;

    private String MOMPROJECTNAME;

    private String MOMPROJECTPLAN;

    private String JOBNUMBER;

    private BigDecimal MOMDJHNUMBER;

    private BigDecimal MOMJHFNUMBER;

    private String DISPATCHTYPE;

    /**
     * 主键
     */
    private String ID;

    /**
     * 是否对接(0:否,1:是)-0: 否,1: 是,
     */
    private String BUTTJOINT;

    /**
     * 对接数
     */
    private BigDecimal BUTTJOINTNUM;

    /**
     * 是否已删除
     */
    private String HASDELETED;

    /**
     * 是否挖孔(0:否,1:是)-0: 否,1: 是,
     */
    private String HOLEDIGGING;

    /**
     * 挖孔数
     */
    private BigDecimal HOLEDIGGINGNUM;

    /**
     * 工段计划下发状态(0:未下发,1:已下发,2:下发完成)-0: 未下发,1: 部分下发,2: 已下发,
     */
    private String ISSUEDSTATUS;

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
     * 所属车间
     */
    private String MOMWORKSHOPID;

    /**
     * 材质
     */
    private String MRL;

    /**
     * 部件订单ID(关联DGMOMGLCLFSCGL : 生产管理 的ID)
     */
    private String PARTORDERPLANID;

    /**
     * 规格
     */
    private String SPEC;

    /**
     * 总管屏数
     */
    private BigDecimal TUBEPANELTOTALNUM;

    /**
     * 版本
     */
    private Date VERSION;

    /**
     * 总焊口数
     */
    private BigDecimal WELDINGJOINTTOTALNUM;

    /**
     * 总焊口数(备料)
     */
    private BigDecimal BLTOTALNUM;

    /**
     * 完成时间
     */
    private Date FINISHDATE;

    /**
     * 总完成数(备料)
     */
    private BigDecimal FINISHTOTALNUM;

    /**
     * 计划时间(备料)
     */
    private Date PLANDATE;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getBUTTJOINT() {
        return BUTTJOINT;
    }

    public void setBUTTJOINT(String BUTTJOINT) {
        this.BUTTJOINT = BUTTJOINT;
    }

    public BigDecimal getBUTTJOINTNUM() {
        return BUTTJOINTNUM;
    }

    public void setBUTTJOINTNUM(BigDecimal BUTTJOINTNUM) {
        this.BUTTJOINTNUM = BUTTJOINTNUM;
    }

    public String getHASDELETED() {
        return HASDELETED;
    }

    public void setHASDELETED(String HASDELETED) {
        this.HASDELETED = HASDELETED;
    }

    public String getHOLEDIGGING() {
        return HOLEDIGGING;
    }

    public void setHOLEDIGGING(String HOLEDIGGING) {
        this.HOLEDIGGING = HOLEDIGGING;
    }

    public BigDecimal getHOLEDIGGINGNUM() {
        return HOLEDIGGINGNUM;
    }

    public void setHOLEDIGGINGNUM(BigDecimal HOLEDIGGINGNUM) {
        this.HOLEDIGGINGNUM = HOLEDIGGINGNUM;
    }

    public String getISSUEDSTATUS() {
        return ISSUEDSTATUS;
    }

    public void setISSUEDSTATUS(String ISSUEDSTATUS) {
        this.ISSUEDSTATUS = ISSUEDSTATUS;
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

    public String getMOMWORKSHOPID() {
        return MOMWORKSHOPID;
    }

    public void setMOMWORKSHOPID(String MOMWORKSHOPID) {
        this.MOMWORKSHOPID = MOMWORKSHOPID;
    }

    public String getMRL() {
        return MRL;
    }

    public void setMRL(String MRL) {
        this.MRL = MRL;
    }

    public String getPARTORDERPLANID() {
        return PARTORDERPLANID;
    }

    public void setPARTORDERPLANID(String PARTORDERPLANID) {
        this.PARTORDERPLANID = PARTORDERPLANID;
    }

    public String getSPEC() {
        return SPEC;
    }

    public void setSPEC(String SPEC) {
        this.SPEC = SPEC;
    }

    public BigDecimal getTUBEPANELTOTALNUM() {
        return TUBEPANELTOTALNUM;
    }

    public void setTUBEPANELTOTALNUM(BigDecimal TUBEPANELTOTALNUM) {
        this.TUBEPANELTOTALNUM = TUBEPANELTOTALNUM;
    }

    public Date getVERSION() {
        return VERSION;
    }

    public void setVERSION(Date VERSION) {
        this.VERSION = VERSION;
    }

    public BigDecimal getWELDINGJOINTTOTALNUM() {
        return WELDINGJOINTTOTALNUM;
    }

    public void setWELDINGJOINTTOTALNUM(BigDecimal WELDINGJOINTTOTALNUM) {
        this.WELDINGJOINTTOTALNUM = WELDINGJOINTTOTALNUM;
    }

    public BigDecimal getBLTOTALNUM() {
        return BLTOTALNUM;
    }

    public void setBLTOTALNUM(BigDecimal BLTOTALNUM) {
        this.BLTOTALNUM = BLTOTALNUM;
    }

    public Date getFINISHDATE() {
        return FINISHDATE;
    }

    public void setFINISHDATE(Date FINISHDATE) {
        this.FINISHDATE = FINISHDATE;
    }

    public BigDecimal getFINISHTOTALNUM() {
        return FINISHTOTALNUM;
    }

    public void setFINISHTOTALNUM(BigDecimal FINISHTOTALNUM) {
        this.FINISHTOTALNUM = FINISHTOTALNUM;
    }

    public Date getPLANDATE() {
        return PLANDATE;
    }

    public void setPLANDATE(Date PLANDATE) {
        this.PLANDATE = PLANDATE;
    }

    public String getPARTSDRAWINGNUMBER() {
        return PARTSDRAWINGNUMBER;
    }

    public void setPARTSDRAWINGNUMBER(String PARTSDRAWINGNUMBER) {
        this.PARTSDRAWINGNUMBER = PARTSDRAWINGNUMBER;
    }

    public String getPARTSDRAWINGNAME() {
        return PARTSDRAWINGNAME;
    }

    public void setPARTSDRAWINGNAME(String PARTSDRAWINGNAME) {
        this.PARTSDRAWINGNAME = PARTSDRAWINGNAME;
    }

    public String getSSBJID() {
        return SSBJID;
    }

    public void setSSBJID(String SSBJID) {
        this.SSBJID = SSBJID;
    }

    public String getMOMPROJECTNAME() {
        return MOMPROJECTNAME;
    }

    public void setMOMPROJECTNAME(String MOMPROJECTNAME) {
        this.MOMPROJECTNAME = MOMPROJECTNAME;
    }

    public String getMOMPROJECTPLAN() {
        return MOMPROJECTPLAN;
    }

    public void setMOMPROJECTPLAN(String MOMPROJECTPLAN) {
        this.MOMPROJECTPLAN = MOMPROJECTPLAN;
    }

    public String getJOBNUMBER() {
        return JOBNUMBER;
    }

    public void setJOBNUMBER(String JOBNUMBER) {
        this.JOBNUMBER = JOBNUMBER;
    }

    public BigDecimal getMOMDJHNUMBER() {
        return MOMDJHNUMBER;
    }

    public void setMOMDJHNUMBER(BigDecimal MOMDJHNUMBER) {
        this.MOMDJHNUMBER = MOMDJHNUMBER;
    }

    public String getDISPATCHTYPE() {
        return DISPATCHTYPE;
    }

    public void setDISPATCHTYPE(String DISPATCHTYPE) {
        this.DISPATCHTYPE = DISPATCHTYPE;
    }

    public BigDecimal getMOMJHFNUMBER() {
        return MOMJHFNUMBER;
    }

    public void setMOMJHFNUMBER(BigDecimal MOMJHFNUMBER) {
        this.MOMJHFNUMBER = MOMJHFNUMBER;
    }

    public String getCHECKSTATUS() {
        return CHECKSTATUS;
    }

    public void setCHECKSTATUS(String CHECKSTATUS) {
        this.CHECKSTATUS = CHECKSTATUS;
    }

    public String getCOMPONENTTYPE() {
        return COMPONENTTYPE;
    }

    public void setCOMPONENTTYPE(String COMPONENTTYPE) {
        this.COMPONENTTYPE = COMPONENTTYPE;
    }

    public String getMOMJOBNUMBER() {
        return MOMJOBNUMBER;
    }

    public void setMOMJOBNUMBER(String MOMJOBNUMBER) {
        this.MOMJOBNUMBER = MOMJOBNUMBER;
    }

    public Integer getEXECUTIONSTATE() {
        return EXECUTIONSTATE;
    }

    public void setEXECUTIONSTATE(Integer EXECUTIONSTATE) {
        this.EXECUTIONSTATE = EXECUTIONSTATE;
    }

    public String getPRODUCTIONSTATUS() {
        return PRODUCTIONSTATUS;
    }

    public void setPRODUCTIONSTATUS(String PRODUCTIONSTATUS) {
        this.PRODUCTIONSTATUS = PRODUCTIONSTATUS;
    }

    public String getEXECUTIONSTATES() {
        return EXECUTIONSTATES;
    }

    public void setEXECUTIONSTATES(String EXECUTIONSTATES) {
        this.EXECUTIONSTATES = EXECUTIONSTATES;
    }

    public String getMOMPARTSDRAWINGNUMBER() {
        return MOMPARTSDRAWINGNUMBER;
    }

    public void setMOMPARTSDRAWINGNUMBER(String MOMPARTSDRAWINGNUMBER) {
        this.MOMPARTSDRAWINGNUMBER = MOMPARTSDRAWINGNUMBER;
    }

    public String getSEARCHYEAR() {
        return SEARCHYEAR;
    }

    public void setSEARCHYEAR(String SEARCHYEAR) {
        this.SEARCHYEAR = SEARCHYEAR;
    }

    public String getSEARCHMONTH() {
        return SEARCHMONTH;
    }

    public void setSEARCHMONTH(String SEARCHMONTH) {
        this.SEARCHMONTH = SEARCHMONTH;
    }

    public String getREDELIVERYSTATUS() {
        return REDELIVERYSTATUS;
    }

    public void setREDELIVERYSTATUS(String REDELIVERYSTATUS) {
        this.REDELIVERYSTATUS = REDELIVERYSTATUS;
    }

    public BigDecimal getADDWELDSNUMBE() {
        return ADDWELDSNUMBE;
    }

    public void setADDWELDSNUMBE(BigDecimal ADDWELDSNUMBE) {
        this.ADDWELDSNUMBE = ADDWELDSNUMBE;
    }
}
