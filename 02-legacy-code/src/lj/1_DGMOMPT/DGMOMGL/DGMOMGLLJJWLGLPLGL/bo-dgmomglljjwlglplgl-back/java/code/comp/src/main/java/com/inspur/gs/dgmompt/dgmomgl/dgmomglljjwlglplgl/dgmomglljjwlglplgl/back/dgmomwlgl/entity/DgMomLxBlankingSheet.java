package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 落料单表头
 */
public class DgMomLxBlankingSheet {
    /**
     * 落料单id
     */
    private String id;
    /**
     * 版本
     */
    private Date version;
    /**
     * 部件计划id
     */
    private String mompartorderplanid;
    /**
     * 工号
     */
    private String momjobnumber;
    /**
     * 部件图号
     */
    private String mompartdrawingno;
    /**
     * 部件名称
     */
    private String mompartdrawingname;
    /**
     * 是否弃用
     */
    private String momlsabandon;
    /**
     * 数据状态
     */
    private String momdatastate;
    /**
     * 数据所属车间
     */
    private String workshopid;
    /**
     *
     */
    private String momcreateedit_createdby;

    /**
     *
     */
    private Date momcreateedit_createdon;
    private List<DgMomLxBlankingSheetWg> wgList;
    private List<DgMomLxBlankingSheetBl> blList;
    private List<DgMomLxBlankingSheetZdh> zdhList;
    private List<DgMomLxBlankingSheetKzj> kzjList;
    /**
     * 材质
     */
    private String mommaterial;
    /**
     * 壁厚
     */
    private String momwallthickness;
    /**
     * 外径
     */
    private String momdiameter;
    private String ssbjid;
    /**
     * 编制状态
     *
     */
    private String momcompilationstatus;
    private String momcomponentdrawingno;
    /**
     * 所需长度
     */
    private BigDecimal momrequiredlength;
    private String searchType;
    /**
     * 添加来源（0：画图  1：行添加）
     */
    private String source;
    /**
     * 总对接焊口数
     */
    private BigDecimal totalbuttwelds;
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Date getVersion() {
        return version;
    }

    public void setVersion(Date version) {
        this.version = version;
    }

    public String getMompartorderplanid() {
        return mompartorderplanid;
    }

    public void setMompartorderplanid(String mompartorderplanid) {
        this.mompartorderplanid = mompartorderplanid;
    }

    public String getMomjobnumber() {
        return momjobnumber;
    }

    public void setMomjobnumber(String momjobnumber) {
        this.momjobnumber = momjobnumber;
    }

    public String getMompartdrawingno() {
        return mompartdrawingno;
    }

    public void setMompartdrawingno(String mompartdrawingno) {
        this.mompartdrawingno = mompartdrawingno;
    }

    public String getMompartdrawingname() {
        return mompartdrawingname;
    }

    public void setMompartdrawingname(String mompartdrawingname) {
        this.mompartdrawingname = mompartdrawingname;
    }

    public String getMomlsabandon() {
        return momlsabandon;
    }

    public void setMomlsabandon(String momlsabandon) {
        this.momlsabandon = momlsabandon;
    }

    public String getMomdatastate() {
        return momdatastate;
    }

    public void setMomdatastate(String momdatastate) {
        this.momdatastate = momdatastate;
    }

    public String getWorkshopid() {
        return workshopid;
    }

    public void setWorkshopid(String workshopid) {
        this.workshopid = workshopid;
    }

    public String getMomcreateedit_createdby() {
        return momcreateedit_createdby;
    }

    public void setMomcreateedit_createdby(String momcreateedit_createdby) {
        this.momcreateedit_createdby = momcreateedit_createdby;
    }

    public Date getMomcreateedit_createdon() {
        return momcreateedit_createdon;
    }

    public void setMomcreateedit_createdon(Date momcreateedit_createdon) {
        this.momcreateedit_createdon = momcreateedit_createdon;
    }

    public List<DgMomLxBlankingSheetWg> getWgList() {
        return wgList;
    }

    public void setWgList(List<DgMomLxBlankingSheetWg> wgList) {
        this.wgList = wgList;
    }

    public List<DgMomLxBlankingSheetBl> getBlList() {
        return blList;
    }

    public void setBlList(List<DgMomLxBlankingSheetBl> blList) {
        this.blList = blList;
    }

    public List<DgMomLxBlankingSheetZdh> getZdhList() {
        return zdhList;
    }

    public void setZdhList(List<DgMomLxBlankingSheetZdh> zdhList) {
        this.zdhList = zdhList;
    }

    public String getMommaterial() {
        return mommaterial;
    }

    public void setMommaterial(String mommaterial) {
        this.mommaterial = mommaterial;
    }

    public String getMomwallthickness() {
        return momwallthickness;
    }

    public void setMomwallthickness(String momwallthickness) {
        this.momwallthickness = momwallthickness;
    }

    public String getMomdiameter() {
        return momdiameter;
    }

    public void setMomdiameter(String momdiameter) {
        this.momdiameter = momdiameter;
    }

    public String getSsbjid() {
        return ssbjid;
    }

    public void setSsbjid(String ssbjid) {
        this.ssbjid = ssbjid;
    }

    public String getMomcompilationstatus() {
        return momcompilationstatus;
    }

    public void setMomcompilationstatus(String momcompilationstatus) {
        this.momcompilationstatus = momcompilationstatus;
    }

    public List<DgMomLxBlankingSheetKzj> getKzjList() {
        return kzjList;
    }

    public void setKzjList(List<DgMomLxBlankingSheetKzj> kzjList) {
        this.kzjList = kzjList;
    }

    public String getMomcomponentdrawingno() {
        return momcomponentdrawingno;
    }

    public void setMomcomponentdrawingno(String momcomponentdrawingno) {
        this.momcomponentdrawingno = momcomponentdrawingno;
    }

    public BigDecimal getMomrequiredlength() {
        return momrequiredlength;
    }

    public void setMomrequiredlength(BigDecimal momrequiredlength) {
        this.momrequiredlength = momrequiredlength;
    }

    public String getSearchType() {
        return searchType;
    }

    public void setSearchType(String searchType) {
        this.searchType = searchType;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public BigDecimal getTotalbuttwelds() {
        return totalbuttwelds;
    }

    public void setTotalbuttwelds(BigDecimal totalbuttwelds) {
        this.totalbuttwelds = totalbuttwelds;
    }
}
