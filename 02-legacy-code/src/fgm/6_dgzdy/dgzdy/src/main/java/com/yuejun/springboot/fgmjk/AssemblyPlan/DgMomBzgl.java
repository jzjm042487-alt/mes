package com.yuejun.springboot.fgmjk.AssemblyPlan;

import java.util.Date;

/**
 * 班组管理
 */
public class DgMomBzgl {

    private static final long serialVersionUID = 1L;


    /**
     * 用户名
     */
    private String MOMUSERNAME;
    /**
     *
     */
    private String ID;

    /**
     * 状态-: 制单,: 提交审批,: 审批通过,: 审批不通过,
     */
    private String BILLSTATUS;

    /**
     * 所属工厂
     */
    private String MOMAFFFACTORY;

    /**
     * 工作中心
     */
    private String MOMAFFWORKCENTER;

    /**
     * 备用字段
     */
    private String MOMBY1;

    /**
     * 备用字段
     */
    private String MOMBY10;

    /**
     * 备用字段
     */
    private String MOMBY2;

    /**
     * 备用字段
     */
    private String MOMBY3;

    /**
     * 备用字段
     */
    private String MOMBY4;

    /**
     * 备用字段
     */
    private String MOMBY5;

    /**
     * 备用字段
     */
    private String MOMBY6;
    /**
     * 备用字段
     */
    private String MOMBY7;

    /**
     * 备用字段
     */
    private String MOMBY8;

    /**
     * 备用字段
     */
    private String MOMBY9;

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
     *
     */
    private String MOMDATASTATE;

    /**
     * 是否弃用(0:否，1: 是)-0: 是,1: 否,
     */
    private String MOMLSABANDON;

    /**
     * 备注
     */
    private String MOMREMARKS;

    /**
     * 班组编码
     */
    private String MOMTEAMCODE;

    /**
     * 班组名称
     */
    private String MOMTEAMNAME;

    /**
     * 流程实例
     */
    private String PROCESSINSTANCE;

    /**
     * 版本
     */
    private Date VERSION;

    /**
     * 关联工厂(关联GCJMSYMGCGL : 工厂管理 的ID)
     */
    private String MOMASSOCIATEDFACTORY;

    /**
     * 关联工作中心(关联GCJMHQYGZZXGL : 工作中心管理 的ID)
     */
    private String MOMASSOCIATEDWORKCENTER;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getBILLSTATUS() {
        return BILLSTATUS;
    }

    public void setBILLSTATUS(String BILLSTATUS) {
        this.BILLSTATUS = BILLSTATUS;
    }

    public String getMOMAFFFACTORY() {
        return MOMAFFFACTORY;
    }

    public void setMOMAFFFACTORY(String MOMAFFFACTORY) {
        this.MOMAFFFACTORY = MOMAFFFACTORY;
    }

    public String getMOMAFFWORKCENTER() {
        return MOMAFFWORKCENTER;
    }

    public void setMOMAFFWORKCENTER(String MOMAFFWORKCENTER) {
        this.MOMAFFWORKCENTER = MOMAFFWORKCENTER;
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

    public String getMOMLSABANDON() {
        return MOMLSABANDON;
    }

    public void setMOMLSABANDON(String MOMLSABANDON) {
        this.MOMLSABANDON = MOMLSABANDON;
    }

    public String getMOMREMARKS() {
        return MOMREMARKS;
    }

    public void setMOMREMARKS(String MOMREMARKS) {
        this.MOMREMARKS = MOMREMARKS;
    }

    public String getMOMTEAMCODE() {
        return MOMTEAMCODE;
    }

    public void setMOMTEAMCODE(String MOMTEAMCODE) {
        this.MOMTEAMCODE = MOMTEAMCODE;
    }

    public String getMOMTEAMNAME() {
        return MOMTEAMNAME;
    }

    public void setMOMTEAMNAME(String MOMTEAMNAME) {
        this.MOMTEAMNAME = MOMTEAMNAME;
    }

    public String getPROCESSINSTANCE() {
        return PROCESSINSTANCE;
    }

    public void setPROCESSINSTANCE(String PROCESSINSTANCE) {
        this.PROCESSINSTANCE = PROCESSINSTANCE;
    }

    public Date getVERSION() {
        return VERSION;
    }

    public void setVERSION(Date VERSION) {
        this.VERSION = VERSION;
    }

    public String getMOMASSOCIATEDFACTORY() {
        return MOMASSOCIATEDFACTORY;
    }

    public void setMOMASSOCIATEDFACTORY(String MOMASSOCIATEDFACTORY) {
        this.MOMASSOCIATEDFACTORY = MOMASSOCIATEDFACTORY;
    }

    public String getMOMASSOCIATEDWORKCENTER() {
        return MOMASSOCIATEDWORKCENTER;
    }

    public void setMOMASSOCIATEDWORKCENTER(String MOMASSOCIATEDWORKCENTER) {
        this.MOMASSOCIATEDWORKCENTER = MOMASSOCIATEDWORKCENTER;
    }

    public String getMOMUSERNAME() {
        return MOMUSERNAME;
    }

    public void setMOMUSERNAME(String MOMUSERNAME) {
        this.MOMUSERNAME = MOMUSERNAME;
    }

    @Override
    public String toString() {
        return "DgMomBzgl{" +
                "MOMUSERNAME='" + MOMUSERNAME + '\'' +
                ", ID='" + ID + '\'' +
                ", BILLSTATUS='" + BILLSTATUS + '\'' +
                ", MOMAFFFACTORY='" + MOMAFFFACTORY + '\'' +
                ", MOMAFFWORKCENTER='" + MOMAFFWORKCENTER + '\'' +
                ", MOMBY1='" + MOMBY1 + '\'' +
                ", MOMBY10='" + MOMBY10 + '\'' +
                ", MOMBY2='" + MOMBY2 + '\'' +
                ", MOMBY3='" + MOMBY3 + '\'' +
                ", MOMBY4='" + MOMBY4 + '\'' +
                ", MOMBY5='" + MOMBY5 + '\'' +
                ", MOMBY6='" + MOMBY6 + '\'' +
                ", MOMBY7='" + MOMBY7 + '\'' +
                ", MOMBY8='" + MOMBY8 + '\'' +
                ", MOMBY9='" + MOMBY9 + '\'' +
                ", MOMCREATEEDIT_CREATEDBY='" + MOMCREATEEDIT_CREATEDBY + '\'' +
                ", MOMCREATEEDIT_CREATEDON=" + MOMCREATEEDIT_CREATEDON +
                ", MOMCREATEEDIT_LASTCHANGEDBY='" + MOMCREATEEDIT_LASTCHANGEDBY + '\'' +
                ", MOMCREATEEDIT_LASTCHANGEDON=" + MOMCREATEEDIT_LASTCHANGEDON +
                ", MOMDATASTATE='" + MOMDATASTATE + '\'' +
                ", MOMLSABANDON='" + MOMLSABANDON + '\'' +
                ", MOMREMARKS='" + MOMREMARKS + '\'' +
                ", MOMTEAMCODE='" + MOMTEAMCODE + '\'' +
                ", MOMTEAMNAME='" + MOMTEAMNAME + '\'' +
                ", PROCESSINSTANCE='" + PROCESSINSTANCE + '\'' +
                ", VERSION=" + VERSION +
                ", MOMASSOCIATEDFACTORY='" + MOMASSOCIATEDFACTORY + '\'' +
                ", MOMASSOCIATEDWORKCENTER='" + MOMASSOCIATEDWORKCENTER + '\'' +
                '}';
    }
}
