package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import java.util.Date;

public class DgMomLxMaterialBatch {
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
     * 外径
     */
    private String momdiameter;
    /**
     * 壁厚
     */
    private String momwallthickness;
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
     *  创建人
     */
    private String momcreateedit_createdby;

    /**
     *  创建时间
     */
    private Date momcreateedit_createdon;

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

    public String getMomdiameter() {
        return momdiameter;
    }

    public void setMomdiameter(String momdiameter) {
        this.momdiameter = momdiameter;
    }

    public String getMomwallthickness() {
        return momwallthickness;
    }

    public void setMomwallthickness(String momwallthickness) {
        this.momwallthickness = momwallthickness;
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
}
