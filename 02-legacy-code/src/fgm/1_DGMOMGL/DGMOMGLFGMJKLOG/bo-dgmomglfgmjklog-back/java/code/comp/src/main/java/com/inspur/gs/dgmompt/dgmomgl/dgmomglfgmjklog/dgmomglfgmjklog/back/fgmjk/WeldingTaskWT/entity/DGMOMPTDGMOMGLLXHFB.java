package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.WeldingTaskWT.entity;

import java.util.Date;
import java.math.BigDecimal;

/**
 * 焊缝表（主表）
 * <p>与 {@link DGMOMPTDGMOMGLLXHFMXB} 为一对多主子关系，见 {@link WeldingTaskTableRelation}</p>
 * <p>对应表：{@value #TABLE_NAME}</p>
 */
public class DGMOMPTDGMOMGLLXHFB {

    public static final String TABLE_NAME = "DGMOMPTDGMOMGLLXHFB";

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String ID;

    /**
     * 生产订单分批id
     */
    private String MOMBATCHCOMPONENTORDERID;

    /**
     * 零件图号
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

    private String MOMCREATEEDIT_CREATEDBY;

    private Date MOMCREATEEDIT_CREATEDON;

    private String MOMCREATEEDIT_LASTCHANGEDBY;

    private Date MOMCREATEEDIT_LASTCHANGEDON;

    /**
     * 数据状态(0:有效，1:无效)-0: 有效,1: 无效,
     */
    private String MOMDATASTATE;

    /**
     * 坡口形式
     */
    private String MOMGROOVETYPE;

    /**
     * 是否弃用(0:否，1: 是)-0: 否,1: 是,
     */
    private String MOMLSABANDON;

    /**
     * 母材id
     */
    private String MOMPARENTCOMPONENTID;

    /**
     * 母材材质
     */
    private String MOMPARENTMATERIAL;

    /**
     * 母材外径
     */
    private String MOMPARENTOUTSIDEDIAMETER;

    /**
     * 母材壁厚
     */
    private String MOMPARENTWALLTHICKNESS;

    /**
     * 部件计划id
     */
    private String MOMPARTORDERPLANID;

    /**
     * 排料主表id
     */
    private String MOMPLJLBID;

    /**
     * 子材id
     */
    private String MOMSUBCOMPONENTID;

    /**
     * 子材材质
     */
    private String MOMSUBMATERIAL;

    /**
     * 子材外径
     */
    private String MOMSUBOUTSIDEDIAMETER;

    /**
     * 子材壁厚
     */
    private String MOMSUBWALLTHICKNESS;

    /**
     * 焊缝编码范围
     */
    private String MOMWELDCODINGRANGE;

    /**
     * 焊接方法
     */
    private String MOMWELDINGMETHOD;

    /**
     * 焊缝数量
     */
    private BigDecimal MOMWELDINGNUMBER;

    /**
     * 焊缝执行工序id
     */
    private String MOMWELDINGPROCESSID;

    /**
     * 焊缝生产进度
     */
    private BigDecimal MOMWELDINGPROGRESS;

    /**
     * 焊缝类型id
     */
    private String MOMWELDTYPEID;

    /**
     * 版本
     */
    private Date VERSION;

    /**
     * 数据所属车间
     */
    private String WORKSHOPID;

    /**
     * 该焊缝可能最大编号
     */
    private BigDecimal MOMMAXWELDCODE;

    /**
     * 派工单id
     */
    private String DISPATCHORDERID;

    private String QCSYNCWELD;

    private String MOMPROCESSNO;

    private String MOMWELDTYPE;

    private String MOMHANDARGONMANHOURS;

    private String MOMMACHINEWELDMANHOURS;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getMOMBATCHCOMPONENTORDERID() {
        return MOMBATCHCOMPONENTORDERID;
    }

    public void setMOMBATCHCOMPONENTORDERID(String MOMBATCHCOMPONENTORDERID) {
        this.MOMBATCHCOMPONENTORDERID = MOMBATCHCOMPONENTORDERID;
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

    public String getMOMGROOVETYPE() {
        return MOMGROOVETYPE;
    }

    public void setMOMGROOVETYPE(String MOMGROOVETYPE) {
        this.MOMGROOVETYPE = MOMGROOVETYPE;
    }

    public String getMOMLSABANDON() {
        return MOMLSABANDON;
    }

    public void setMOMLSABANDON(String MOMLSABANDON) {
        this.MOMLSABANDON = MOMLSABANDON;
    }

    public String getMOMPARENTCOMPONENTID() {
        return MOMPARENTCOMPONENTID;
    }

    public void setMOMPARENTCOMPONENTID(String MOMPARENTCOMPONENTID) {
        this.MOMPARENTCOMPONENTID = MOMPARENTCOMPONENTID;
    }

    public String getMOMPARENTMATERIAL() {
        return MOMPARENTMATERIAL;
    }

    public void setMOMPARENTMATERIAL(String MOMPARENTMATERIAL) {
        this.MOMPARENTMATERIAL = MOMPARENTMATERIAL;
    }

    public String getMOMPARENTOUTSIDEDIAMETER() {
        return MOMPARENTOUTSIDEDIAMETER;
    }

    public void setMOMPARENTOUTSIDEDIAMETER(String MOMPARENTOUTSIDEDIAMETER) {
        this.MOMPARENTOUTSIDEDIAMETER = MOMPARENTOUTSIDEDIAMETER;
    }

    public String getMOMPARENTWALLTHICKNESS() {
        return MOMPARENTWALLTHICKNESS;
    }

    public void setMOMPARENTWALLTHICKNESS(String MOMPARENTWALLTHICKNESS) {
        this.MOMPARENTWALLTHICKNESS = MOMPARENTWALLTHICKNESS;
    }

    public String getMOMPARTORDERPLANID() {
        return MOMPARTORDERPLANID;
    }

    public void setMOMPARTORDERPLANID(String MOMPARTORDERPLANID) {
        this.MOMPARTORDERPLANID = MOMPARTORDERPLANID;
    }

    public String getMOMPLJLBID() {
        return MOMPLJLBID;
    }

    public void setMOMPLJLBID(String MOMPLJLBID) {
        this.MOMPLJLBID = MOMPLJLBID;
    }

    public String getMOMSUBCOMPONENTID() {
        return MOMSUBCOMPONENTID;
    }

    public void setMOMSUBCOMPONENTID(String MOMSUBCOMPONENTID) {
        this.MOMSUBCOMPONENTID = MOMSUBCOMPONENTID;
    }

    public String getMOMSUBMATERIAL() {
        return MOMSUBMATERIAL;
    }

    public void setMOMSUBMATERIAL(String MOMSUBMATERIAL) {
        this.MOMSUBMATERIAL = MOMSUBMATERIAL;
    }

    public String getMOMSUBOUTSIDEDIAMETER() {
        return MOMSUBOUTSIDEDIAMETER;
    }

    public void setMOMSUBOUTSIDEDIAMETER(String MOMSUBOUTSIDEDIAMETER) {
        this.MOMSUBOUTSIDEDIAMETER = MOMSUBOUTSIDEDIAMETER;
    }

    public String getMOMSUBWALLTHICKNESS() {
        return MOMSUBWALLTHICKNESS;
    }

    public void setMOMSUBWALLTHICKNESS(String MOMSUBWALLTHICKNESS) {
        this.MOMSUBWALLTHICKNESS = MOMSUBWALLTHICKNESS;
    }

    public String getMOMWELDCODINGRANGE() {
        return MOMWELDCODINGRANGE;
    }

    public void setMOMWELDCODINGRANGE(String MOMWELDCODINGRANGE) {
        this.MOMWELDCODINGRANGE = MOMWELDCODINGRANGE;
    }

    public String getMOMWELDINGMETHOD() {
        return MOMWELDINGMETHOD;
    }

    public void setMOMWELDINGMETHOD(String MOMWELDINGMETHOD) {
        this.MOMWELDINGMETHOD = MOMWELDINGMETHOD;
    }

    public BigDecimal getMOMWELDINGNUMBER() {
        return MOMWELDINGNUMBER;
    }

    public void setMOMWELDINGNUMBER(BigDecimal MOMWELDINGNUMBER) {
        this.MOMWELDINGNUMBER = MOMWELDINGNUMBER;
    }

    public String getMOMWELDINGPROCESSID() {
        return MOMWELDINGPROCESSID;
    }

    public void setMOMWELDINGPROCESSID(String MOMWELDINGPROCESSID) {
        this.MOMWELDINGPROCESSID = MOMWELDINGPROCESSID;
    }

    public BigDecimal getMOMWELDINGPROGRESS() {
        return MOMWELDINGPROGRESS;
    }

    public void setMOMWELDINGPROGRESS(BigDecimal MOMWELDINGPROGRESS) {
        this.MOMWELDINGPROGRESS = MOMWELDINGPROGRESS;
    }

    public String getMOMWELDTYPEID() {
        return MOMWELDTYPEID;
    }

    public void setMOMWELDTYPEID(String MOMWELDTYPEID) {
        this.MOMWELDTYPEID = MOMWELDTYPEID;
    }

    public Date getVERSION() {
        return VERSION;
    }

    public void setVERSION(Date VERSION) {
        this.VERSION = VERSION;
    }

    public String getWORKSHOPID() {
        return WORKSHOPID;
    }

    public void setWORKSHOPID(String WORKSHOPID) {
        this.WORKSHOPID = WORKSHOPID;
    }

    public BigDecimal getMOMMAXWELDCODE() {
        return MOMMAXWELDCODE;
    }

    public void setMOMMAXWELDCODE(BigDecimal MOMMAXWELDCODE) {
        this.MOMMAXWELDCODE = MOMMAXWELDCODE;
    }

    public String getDISPATCHORDERID() {
        return DISPATCHORDERID;
    }

    public void setDISPATCHORDERID(String DISPATCHORDERID) {
        this.DISPATCHORDERID = DISPATCHORDERID;
    }

    public String getQCSYNCWELD() {
        return QCSYNCWELD;
    }

    public void setQCSYNCWELD(String QCSYNCWELD) {
        this.QCSYNCWELD = QCSYNCWELD;
    }

    public String getMOMPROCESSNO() {
        return MOMPROCESSNO;
    }

    public void setMOMPROCESSNO(String MOMPROCESSNO) {
        this.MOMPROCESSNO = MOMPROCESSNO;
    }

    public String getMOMWELDTYPE() {
        return MOMWELDTYPE;
    }

    public void setMOMWELDTYPE(String MOMWELDTYPE) {
        this.MOMWELDTYPE = MOMWELDTYPE;
    }

    public String getMOMHANDARGONMANHOURS() {
        return MOMHANDARGONMANHOURS;
    }

    public void setMOMHANDARGONMANHOURS(String MOMHANDARGONMANHOURS) {
        this.MOMHANDARGONMANHOURS = MOMHANDARGONMANHOURS;
    }

    public String getMOMMACHINEWELDMANHOURS() {
        return MOMMACHINEWELDMANHOURS;
    }

    public void setMOMMACHINEWELDMANHOURS(String MOMMACHINEWELDMANHOURS) {
        this.MOMMACHINEWELDMANHOURS = MOMMACHINEWELDMANHOURS;
    }

}
