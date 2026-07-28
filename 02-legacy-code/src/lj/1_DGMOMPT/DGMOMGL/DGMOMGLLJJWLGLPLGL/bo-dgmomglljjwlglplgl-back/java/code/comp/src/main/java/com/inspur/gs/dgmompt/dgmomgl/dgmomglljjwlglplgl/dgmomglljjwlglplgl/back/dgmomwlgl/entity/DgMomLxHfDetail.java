package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import java.util.Date;

/**
 * 焊缝明细表
 */
public class DgMomLxHfDetail {
    /**
     * id
     */
    private String id;
    /**
     * 主表id
     */
    private String parentid;
    /**
     * 焊缝编号
     */
    private String momweldcode;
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
     * 创建人
     */
    private String momcreateedit_createdby;
    /**
     * 创建时间
     */
    private Date momcreateedit_createdon;
    /**
     * 版本
     */
    private Date version;
    /**
     * 拼法id
     */
    private String momspellingid;
    /**
     * 流程号id
     */
    private String mombhbzmxid;
    /**
     * 流程号
     */
    private String momprocessno;

    /**
     * 焊缝总数（用于校验查询）
     */
    private java.math.BigDecimal totalCount;

    /**
     * 已占用焊缝数（用于校验查询）
     */
    private java.math.BigDecimal occupyCount;

    public String getMomspellingid() {
        return momspellingid;
    }

    public void setMomspellingid(String momspellingid) {
        this.momspellingid = momspellingid;
    }

    public String getMombhbzmxid() {
        return mombhbzmxid;
    }

    public void setMombhbzmxid(String mombhbzmxid) {
        this.mombhbzmxid = mombhbzmxid;
    }

    public String getMomprocessno() {
        return momprocessno;
    }

    public void setMomprocessno(String momprocessno) {
        this.momprocessno = momprocessno;
    }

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

    public String getMomweldcode() {
        return momweldcode;
    }

    public void setMomweldcode(String momweldcode) {
        this.momweldcode = momweldcode;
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

    public Date getVersion() {
        return version;
    }

    public void setVersion(Date version) {
        this.version = version;
    }

    public java.math.BigDecimal getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(java.math.BigDecimal totalCount) {
        this.totalCount = totalCount;
    }

    public java.math.BigDecimal getOccupyCount() {
        return occupyCount;
    }

    public void setOccupyCount(java.math.BigDecimal occupyCount) {
        this.occupyCount = occupyCount;
    }
}
