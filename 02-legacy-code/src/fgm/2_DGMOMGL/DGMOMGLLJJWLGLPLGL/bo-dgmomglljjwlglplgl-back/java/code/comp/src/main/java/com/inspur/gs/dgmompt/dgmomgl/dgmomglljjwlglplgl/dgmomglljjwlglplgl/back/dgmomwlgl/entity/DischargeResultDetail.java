package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 切法明细表
 */
public class DischargeResultDetail {
    private String id;
    /**
     * 切法主表id
     */
    private String parentid;
    /**
     * 长度
     */
    private BigDecimal momlength;
    /**
     * 段号
     */
    private BigDecimal momsegmentnumber;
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

    public String getParentid() {
        return parentid;
    }

    public void setParentid(String parentid) {
        this.parentid = parentid;
    }

    public BigDecimal getMomlength() {
        return momlength;
    }

    public void setMomlength(BigDecimal momlength) {
        this.momlength = momlength;
    }

    public BigDecimal getMomsegmentnumber() {
        return momsegmentnumber;
    }

    public void setMomsegmentnumber(BigDecimal momsegmentnumber) {
        this.momsegmentnumber = momsegmentnumber;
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
