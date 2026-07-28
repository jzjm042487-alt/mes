package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import java.math.BigDecimal;
import java.util.Date;

public class DgMomLxRawMaterial {
    /**
     * 原材料id
     */
    private String id;
    /**
     * 版本
     */
    private Date version;
    /**
     * 原料批次
     */
    private String momrawbatch;
    /**
     * 材质
     */
    private String mommaterial;
    /**
     * 规格
     */
    private String momspecification;
    /**
     * 长度
     */
    private BigDecimal momlength;
    /**
     * 数量
     */
    private BigDecimal momnumber;
    /**
     * 取样长度
     */
    private BigDecimal momsamplinglength;
    /**
     * 取样数量
     */
    private BigDecimal momsamplingnumber;
    /**
     * 米数
     */
    private BigDecimal mommeter;
    /**
     * 重量
     */
    private BigDecimal momweight;
    /**
     * 钢厂
     */
    private String momsteelmill;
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
    /**
     * 是否余料
     */
    private String momissurplus;
    /**
     * 分页使用
     */
    private BigDecimal rn;
    /**
     * 切法表id
     */
    private String cutid;
    /**
     * 切法管段
     */
    private String mompipesection;
    /**
     * 切法余料长度
     */
    private String momstocklength;
    /**
     * 切法表原料数量
     */
    private String cutmomnumber;
    /**
     * 是否余料
     */
    private String momstockdemand;
    /**
     * 排料主表id
     */
    private String momby1;
    /**
     * 已用支数
     */
    private BigDecimal momusednumber;
    /**
     * 拼法表id
     */
    private String momproductionorderid;
    /**
     * 变更数量
     */
    private BigDecimal changenumber;
    /**
     * 原先长度
     */
    private BigDecimal oldlength;
    /**
     * 切法id(管段可能对应多个)
     */
    private String momqfids;
    /**
     * 原先切法id(供撤回使用)
     */
    private String oldqfids;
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

    public String getMomrawbatch() {
        return momrawbatch;
    }

    public void setMomrawbatch(String momrawbatch) {
        this.momrawbatch = momrawbatch;
    }

    public String getMommaterial() {
        return mommaterial;
    }

    public void setMommaterial(String mommaterial) {
        this.mommaterial = mommaterial;
    }

    public String getMomspecification() {
        return momspecification;
    }

    public void setMomspecification(String momspecification) {
        this.momspecification = momspecification;
    }

    public BigDecimal getMomlength() {
        return momlength;
    }

    public void setMomlength(BigDecimal momlength) {
        this.momlength = momlength;
    }

    public void setMomsamplinglength(BigDecimal momsamplinglength) {
        this.momsamplinglength = momsamplinglength;
    }

    public void setMommeter(BigDecimal mommeter) {
        this.mommeter = mommeter;
    }

    public BigDecimal getMomnumber() {
        return momnumber;
    }

    public void setMomnumber(BigDecimal momnumber) {
        this.momnumber = momnumber;
    }

    public BigDecimal getMomsamplingnumber() {
        return momsamplingnumber;
    }

    public void setMomsamplingnumber(BigDecimal momsamplingnumber) {
        this.momsamplingnumber = momsamplingnumber;
    }

    public BigDecimal getMomsamplinglength() {
        return momsamplinglength;
    }

    public BigDecimal getMommeter() {
        return mommeter;
    }

    public BigDecimal getMomweight() {
        return momweight;
    }

    public void setMomweight(BigDecimal momweight) {
        this.momweight = momweight;
    }

    public String getMomsteelmill() {
        return momsteelmill;
    }

    public void setMomsteelmill(String momsteelmill) {
        this.momsteelmill = momsteelmill;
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

    public String getMomissurplus() {
        return momissurplus;
    }

    public void setMomissurplus(String momissurplus) {
        this.momissurplus = momissurplus;
    }

    public BigDecimal getRn() {
        return rn;
    }

    public void setRn(BigDecimal rn) {
        this.rn = rn;
    }

    public String getCutid() {
        return cutid;
    }

    public void setCutid(String cutid) {
        this.cutid = cutid;
    }

    public String getMompipesection() {
        return mompipesection;
    }

    public void setMompipesection(String mompipesection) {
        this.mompipesection = mompipesection;
    }

    public String getMomstocklength() {
        return momstocklength;
    }

    public void setMomstocklength(String momstocklength) {
        this.momstocklength = momstocklength;
    }

    public String getCutmomnumber() {
        return cutmomnumber;
    }

    public void setCutmomnumber(String cutmomnumber) {
        this.cutmomnumber = cutmomnumber;
    }

    public String getMomstockdemand() {
        return momstockdemand;
    }

    public void setMomstockdemand(String momstockdemand) {
        this.momstockdemand = momstockdemand;
    }

    public String getMomby1() {
        return momby1;
    }

    public void setMomby1(String momby1) {
        this.momby1 = momby1;
    }

    public BigDecimal getMomusednumber() {
        return momusednumber;
    }

    public void setMomusednumber(BigDecimal momusednumber) {
        this.momusednumber = momusednumber;
    }

    public String getMomproductionorderid() {
        return momproductionorderid;
    }

    public void setMomproductionorderid(String momproductionorderid) {
        this.momproductionorderid = momproductionorderid;
    }

    public BigDecimal getChangenumber() {
        return changenumber;
    }

    public void setChangenumber(BigDecimal changenumber) {
        this.changenumber = changenumber;
    }

    public BigDecimal getOldlength() {
        return oldlength;
    }

    public void setOldlength(BigDecimal oldlength) {
        this.oldlength = oldlength;
    }

    public String getMomqfids() {
        return momqfids;
    }

    public void setMomqfids(String momqfids) {
        this.momqfids = momqfids;
    }

    public String getOldqfids() {
        return oldqfids;
    }

    public void setOldqfids(String oldqfids) {
        this.oldqfids = oldqfids;
    }
}
