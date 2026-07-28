package com.yuejun.springboot.fgmjk.sap;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * sap
 * 部件订单主表数据
 */
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,getterVisibility = JsonAutoDetect.Visibility.NONE)
public class DgMomptdgmomglfgmbjddzb {
    
    private static final long serialVersionUID = 1L;

    private List<DgMomptdgmomglfgmbjddmx> ITEM;



    private String STAT;

    /**
     * 主键
     */
    private String ID;

    /**
     * 生产订单号 （工号+部件号）
     */

    private String AUFNR;

    /**
     * 生产订单类型
     */
    private String AUFART;

    /**
     * 工厂
     */
    private String WERKS;

    /**
     * 顺序编号（生产车间）
     */
    private BigDecimal CY_SEQNR;

    /**
     * 物料编码
     */
    private String MATNR;

    /**
     * 物料描述
     */
    private String MAKTX;

    /**
     * 计划数量
     */
    private BigDecimal GAMNG;

    /**
     * 计量单位
     */
    private String GMEIN;

    /**
     * WBS元素
     */
    private BigDecimal PROJN;

    /**
     * 计划开始日期
     */
    private String GSTRP;

    /**
     * 计划完成日期
     */
    private String GLTRP;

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
     * 数据状态(0:有效，1:无效)
     */
    private String MOMDATASTATE;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getAUFNR() {
        return AUFNR;
    }

    public void setAUFNR(String AUFNR) {
        this.AUFNR = AUFNR;
    }

    public String getAUFART() {
        return AUFART;
    }

    public void setAUFART(String AUFART) {
        this.AUFART = AUFART;
    }

    public String getWERKS() {
        return WERKS;
    }

    public void setWERKS(String WERKS) {
        this.WERKS = WERKS;
    }

    public BigDecimal getCY_SEQNR() {
        return CY_SEQNR;
    }

    public void setCY_SEQNR(BigDecimal CY_SEQNR) {
        this.CY_SEQNR = CY_SEQNR;
    }

    public String getMATNR() {
        return MATNR;
    }

    public void setMATNR(String MATNR) {
        this.MATNR = MATNR;
    }

    public String getMAKTX() {
        return MAKTX;
    }

    public void setMAKTX(String MAKTX) {
        this.MAKTX = MAKTX;
    }

    public BigDecimal getGAMNG() {
        return GAMNG;
    }

    public void setGAMNG(BigDecimal GAMNG) {
        this.GAMNG = GAMNG;
    }

    public String getGMEIN() {
        return GMEIN;
    }

    public void setGMEIN(String GMEIN) {
        this.GMEIN = GMEIN;
    }

    public BigDecimal getPROJN() {
        return PROJN;
    }

    public void setPROJN(BigDecimal PROJN) {
        this.PROJN = PROJN;
    }

    public String getGSTRP() {
        return GSTRP;
    }

    public void setGSTRP(String GSTRP) {
        this.GSTRP = GSTRP;
    }

    public String getGLTRP() {
        return GLTRP;
    }

    public void setGLTRP(String GLTRP) {
        this.GLTRP = GLTRP;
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

    public List<DgMomptdgmomglfgmbjddmx> getITEM() {
        return ITEM;
    }

    public void setITEM(List<DgMomptdgmomglfgmbjddmx> ITEM) {
        this.ITEM = ITEM;
    }

    public String getSTAT() {
        return STAT;
    }

    public void setSTAT(String STAT) {
        this.STAT = STAT;
    }


}
