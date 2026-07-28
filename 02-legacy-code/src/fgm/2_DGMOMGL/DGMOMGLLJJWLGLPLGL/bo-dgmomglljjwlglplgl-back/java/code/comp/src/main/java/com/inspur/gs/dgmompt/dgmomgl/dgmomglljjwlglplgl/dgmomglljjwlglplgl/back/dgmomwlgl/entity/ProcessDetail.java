package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;


public class ProcessDetail {
    private String id;
    private String parentid;
    /**
     * 工序编码
     */
    private String momprocesscode;
    /**
     * 工序编码
     */
    private String momprocessname;
    /**
     * 质检点
     */
    private String momqualitypoint;
    /**
     * 工序id
     */
    private String momprocessid;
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
    private String workshopld;
    /**
     *  创建人
     */
    private String momcreateedit_createdby;

    /**
     *  创建时间
     */
    private Date momcreateedit_createdon;
    /**
     * 版本
     */
    private Date version;
    /**
     * 序列号
     */
    private String momserialnumber;
    /**
     * 是否需要下发集控-0: 否,1: 是,
     */
    private String momneeddistributecontrol;
    private String momprocesscontent;
    private String momControlPoint;
    /**
     * 工序序号
     */
    private BigDecimal momprocedurenumber;

    /**
     *零件清单id
     */
    private String momcomponentgid;
    /**
     * 长度
     */
    private BigDecimal momlength;
    /**
     * 工时
     */
    private BigDecimal momhjmanhour;

    /**
     * 材质
     *
     */
    private String mommaterial;

    public String getMommaterial() {
        return mommaterial;
    }

    public void setMommaterial(String mommaterial) {
        this.mommaterial = mommaterial;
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

    public String getMomprocesscode() {
        return momprocesscode;
    }

    public void setMomprocesscode(String momprocesscode) {
        this.momprocesscode = momprocesscode;
    }

    public String getMomprocessname() {
        return momprocessname;
    }

    public void setMomprocessname(String momprocessname) {
        this.momprocessname = momprocessname;
    }

    public String getMomqualitypoint() {
        return momqualitypoint;
    }

    public void setMomqualitypoint(String momqualitypoint) {
        this.momqualitypoint = momqualitypoint;
    }

    public String getMomprocessid() {
        return momprocessid;
    }

    public void setMomprocessid(String momprocessid) {
        this.momprocessid = momprocessid;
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

    public String getWorkshopld() {
        return workshopld;
    }

    public void setWorkshopld(String workshopld) {
        this.workshopld = workshopld;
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

    public String getMomserialnumber() {
        return momserialnumber;
    }

    public void setMomserialnumber(String momserialnumber) {
        this.momserialnumber = momserialnumber;
    }

    public String getMomneeddistributecontrol() {
        return momneeddistributecontrol;
    }

    public void setMomneeddistributecontrol(String momneeddistributecontrol) {
        this.momneeddistributecontrol = momneeddistributecontrol;
    }

    public String getMomprocesscontent() {
        return momprocesscontent;
    }

    public void setMomprocesscontent(String momprocesscontent) {
        this.momprocesscontent = momprocesscontent;
    }

    public String getMomControlPoint() {
        return momControlPoint;
    }

    public void setMomControlPoint(String momControlPoint) {
        this.momControlPoint = momControlPoint;
    }

    public BigDecimal getMomprocedurenumber() {
        return momprocedurenumber;
    }

    public void setMomprocedurenumber(BigDecimal momprocedurenumber) {
        this.momprocedurenumber = momprocedurenumber;
    }

    public String getMomcomponentgid() {
        return momcomponentgid;
    }

    public void setMomcomponentgid(String momcomponentgid) {
        this.momcomponentgid = momcomponentgid;
    }

    public BigDecimal getMomlength() {
        return momlength;
    }

    public void setMomlength(BigDecimal momlength) {
        this.momlength = momlength;
    }

    public BigDecimal getMomhjmanhour() {
        return momhjmanhour;
    }

    public void setMomhjmanhour(BigDecimal momhjmanhour) {
        this.momhjmanhour = momhjmanhour;
    }
}
