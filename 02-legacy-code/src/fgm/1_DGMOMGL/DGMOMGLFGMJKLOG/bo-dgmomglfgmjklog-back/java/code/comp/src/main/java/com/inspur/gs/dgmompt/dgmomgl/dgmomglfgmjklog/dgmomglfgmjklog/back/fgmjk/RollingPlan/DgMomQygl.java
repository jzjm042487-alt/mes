package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.RollingPlan;

import java.util.Date;

/**
 * 区域管理
 */

public class DgMomQygl {


    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String ID;

    private String MOMAREAID;

    /**
     * 状态-: 制单,: 提交审批,: 审批通过,: 审批不通过,
     */
    private String BILLSTATUS;

    /**
     * 区域名称
     */
    private String MOMAREANAME;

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
    private Double MOMDATASTATE;

    /**
     * 数据类型（备用）
     */
    private String MOMDATATYPE;

    /**
     * 负责人
     */
    private String MOMHEAD;

    /**
     * 所属厂区(弃用)
     */
    private String MOMPLANTAREA;

    /**
     * 区域编码
     */
    private String MOMREGIONCODE;

    /**
     * 备注
     */
    private String MOMREMARKS;

    /**
     * 流程实例
     */
    private String PROCESSINSTANCE;

    /**
     * 版本
     */
    private Date VERSION;

    /**
     * 关联厂区(关联GCJMSYMCQGL : 厂区管理 的ID)
     */
    private String MOMASSOCIATEDPLANT;

    /**
     * 关联基地(关联GCJMHQYJDGL : 基地管理 的ID)
     */
    private String ASSOCIATEDAREA;

    /**
     * 关联公司(关联GCJMHQYGSGL : 公司管理 的ID)
     */
    private String ASSOCIATEDCOMPANY;

    /**
     * 关联工厂(关联GCJMSYMGCGL : 工厂管理 的ID)
     */
    private String MOMASSOCIATEDFACTORY;

    /**
     * 逻辑删除状态
     */
    private String MOMDATASTATUS;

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

    public String getMOMAREANAME() {
        return MOMAREANAME;
    }

    public void setMOMAREANAME(String MOMAREANAME) {
        this.MOMAREANAME = MOMAREANAME;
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

    public Double getMOMDATASTATE() {
        return MOMDATASTATE;
    }

    public void setMOMDATASTATE(Double MOMDATASTATE) {
        this.MOMDATASTATE = MOMDATASTATE;
    }

    public String getMOMDATATYPE() {
        return MOMDATATYPE;
    }

    public void setMOMDATATYPE(String MOMDATATYPE) {
        this.MOMDATATYPE = MOMDATATYPE;
    }

    public String getMOMHEAD() {
        return MOMHEAD;
    }

    public void setMOMHEAD(String MOMHEAD) {
        this.MOMHEAD = MOMHEAD;
    }

    public String getMOMPLANTAREA() {
        return MOMPLANTAREA;
    }

    public void setMOMPLANTAREA(String MOMPLANTAREA) {
        this.MOMPLANTAREA = MOMPLANTAREA;
    }

    public String getMOMREGIONCODE() {
        return MOMREGIONCODE;
    }

    public void setMOMREGIONCODE(String MOMREGIONCODE) {
        this.MOMREGIONCODE = MOMREGIONCODE;
    }

    public String getMOMREMARKS() {
        return MOMREMARKS;
    }

    public void setMOMREMARKS(String MOMREMARKS) {
        this.MOMREMARKS = MOMREMARKS;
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

    public String getMOMASSOCIATEDPLANT() {
        return MOMASSOCIATEDPLANT;
    }

    public void setMOMASSOCIATEDPLANT(String MOMASSOCIATEDPLANT) {
        this.MOMASSOCIATEDPLANT = MOMASSOCIATEDPLANT;
    }

    public String getASSOCIATEDAREA() {
        return ASSOCIATEDAREA;
    }

    public void setASSOCIATEDAREA(String ASSOCIATEDAREA) {
        this.ASSOCIATEDAREA = ASSOCIATEDAREA;
    }

    public String getASSOCIATEDCOMPANY() {
        return ASSOCIATEDCOMPANY;
    }

    public void setASSOCIATEDCOMPANY(String ASSOCIATEDCOMPANY) {
        this.ASSOCIATEDCOMPANY = ASSOCIATEDCOMPANY;
    }

    public String getMOMASSOCIATEDFACTORY() {
        return MOMASSOCIATEDFACTORY;
    }

    public void setMOMASSOCIATEDFACTORY(String MOMASSOCIATEDFACTORY) {
        this.MOMASSOCIATEDFACTORY = MOMASSOCIATEDFACTORY;
    }

    public String getMOMDATASTATUS() {
        return MOMDATASTATUS;
    }

    public void setMOMDATASTATUS(String MOMDATASTATUS) {
        this.MOMDATASTATUS = MOMDATASTATUS;
    }

    public String getMOMAREAID() {
        return MOMAREAID;
    }

    public void setMOMAREAID(String MOMAREAID) {
        this.MOMAREAID = MOMAREAID;
    }
}
