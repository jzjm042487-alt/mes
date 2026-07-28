package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import java.math.BigDecimal;
import java.util.Date;

public class BlankingSheetTemp {
    private String id;
    /**
     * 版本
     */
    private Date version;
    /**
     * 排料主表id
     */
    private String mompljlbid;
    /**
     * 工号
     */
    private String jobnumber;
    /**
     * 部件图号
     */
    private String partdrawingno;
    /**
     * 零件图号
     */
    private String componentdrawingno;
    /**
     * 元件图号
     */
    private String elementdrawingno;
    /**
     * 段号
     */
    private BigDecimal segmentnumber;
    /**
     * 材质
     */
    private String material;
    /**
     * 规格
     */
    private String specification;
    /**
     * 下料长度
     */
    private BigDecimal blankinglength;
    /**
     * 下料数量
     */
    private BigDecimal blankingnumber;
    /**
     * 管屏图号
     */
    private String tubepaneldrawingno;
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
     * 左焊口
     */
    private String momleftweld;
    /**
     * 右焊口
     */
    private String momrightweld;
    /**
     * 左倒角
     */
    private String momleftchamfer;
    /**
     * 右倒角
     */
    private String momrightchamfer;
    /**
     * 左内镗
     */
    private String momleftinsideboring;
    /**
     * 右内镗
     */
    private String momrightinsideboring;
    /**
     * 左磨光
     */
    private String momleftpolish;
    /**
     * 左磨光
     */
    private String momrightpolish;
    /**
     * 左缩口
     */
    private String momleftnecking;
    /**
     * 右缩口
     */
    private String momrightnecking;
    /**
     * 管圈图号
     */
    private String coildrawingno;
    /**
     * 记录序号
     */
    private String jlxh;
    /**
     * 弯管半径
     */
    private String mombendradius;
    /**
     * 通球直径
     */
    private BigDecimal momballdiameter;
    /**
     * 弯管头
     */
    private BigDecimal mombendnumber;
    /**
     * 挤压数
     */
    private BigDecimal momextrusionnumber;
    /**
     * 备注
     */
    private String momremark;
    /**
     * 是否空间弯(0:否，1: 是)
     */
    private String momisspacebend;
    /**
     * 是否外圈(0:否，1: 是)
     */
    private String momisouterring;
    /**
     * 焊接方向
     */
    private String momweldingdirection;
    /**
     * 是否内圈(0:否，1: 是)
     */
    private String momisinnerring;
    /**
     是否手弯
     */
    private String momishandbend;

    public String getMomishandbend() {
        return momishandbend;
    }

    public void setMomishandbend(String momishandbend) {
        this.momishandbend = momishandbend;
    }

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

    public String getMompljlbid() {
        return mompljlbid;
    }

    public void setMompljlbid(String mompljlbid) {
        this.mompljlbid = mompljlbid;
    }

    public String getJobnumber() {
        return jobnumber;
    }

    public void setJobnumber(String jobnumber) {
        this.jobnumber = jobnumber;
    }

    public String getPartdrawingno() {
        return partdrawingno;
    }

    public void setPartdrawingno(String partdrawingno) {
        this.partdrawingno = partdrawingno;
    }

    public String getComponentdrawingno() {
        return componentdrawingno;
    }

    public void setComponentdrawingno(String componentdrawingno) {
        this.componentdrawingno = componentdrawingno;
    }

    public String getElementdrawingno() {
        return elementdrawingno;
    }

    public void setElementdrawingno(String elementdrawingno) {
        this.elementdrawingno = elementdrawingno;
    }

    public BigDecimal getSegmentnumber() {
        return segmentnumber;
    }

    public void setSegmentnumber(BigDecimal segmentnumber) {
        this.segmentnumber = segmentnumber;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getSpecification() {
        return specification;
    }

    public void setSpecification(String specification) {
        this.specification = specification;
    }

    public BigDecimal getBlankinglength() {
        return blankinglength;
    }

    public void setBlankinglength(BigDecimal blankinglength) {
        this.blankinglength = blankinglength;
    }

    public BigDecimal getBlankingnumber() {
        return blankingnumber;
    }

    public void setBlankingnumber(BigDecimal blankingnumber) {
        this.blankingnumber = blankingnumber;
    }

    public String getTubepaneldrawingno() {
        return tubepaneldrawingno;
    }

    public void setTubepaneldrawingno(String tubepaneldrawingno) {
        this.tubepaneldrawingno = tubepaneldrawingno;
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

    public String getMomleftweld() {
        return momleftweld;
    }

    public void setMomleftweld(String momleftweld) {
        this.momleftweld = momleftweld;
    }

    public String getMomrightweld() {
        return momrightweld;
    }

    public void setMomrightweld(String momrightweld) {
        this.momrightweld = momrightweld;
    }

    public String getMomleftchamfer() {
        return momleftchamfer;
    }

    public void setMomleftchamfer(String momleftchamfer) {
        this.momleftchamfer = momleftchamfer;
    }

    public String getMomrightchamfer() {
        return momrightchamfer;
    }

    public void setMomrightchamfer(String momrightchamfer) {
        this.momrightchamfer = momrightchamfer;
    }

    public String getMomleftinsideboring() {
        return momleftinsideboring;
    }

    public void setMomleftinsideboring(String momleftinsideboring) {
        this.momleftinsideboring = momleftinsideboring;
    }

    public String getMomrightinsideboring() {
        return momrightinsideboring;
    }

    public void setMomrightinsideboring(String momrightinsideboring) {
        this.momrightinsideboring = momrightinsideboring;
    }

    public String getMomleftpolish() {
        return momleftpolish;
    }

    public void setMomleftpolish(String momleftpolish) {
        this.momleftpolish = momleftpolish;
    }

    public String getMomrightpolish() {
        return momrightpolish;
    }

    public void setMomrightpolish(String momrightpolish) {
        this.momrightpolish = momrightpolish;
    }

    public String getMomleftnecking() {
        return momleftnecking;
    }

    public void setMomleftnecking(String momleftnecking) {
        this.momleftnecking = momleftnecking;
    }

    public String getMomrightnecking() {
        return momrightnecking;
    }

    public void setMomrightnecking(String momrightnecking) {
        this.momrightnecking = momrightnecking;
    }

    public String getCoildrawingno() {
        return coildrawingno;
    }

    public void setCoildrawingno(String coildrawingno) {
        this.coildrawingno = coildrawingno;
    }

    public String getJlxh() {
        return jlxh;
    }

    public void setJlxh(String jlxh) {
        this.jlxh = jlxh;
    }

    public String getMombendradius() {
        return mombendradius;
    }

    public void setMombendradius(String mombendradius) {
        this.mombendradius = mombendradius;
    }

    public BigDecimal getMomballdiameter() {
        return momballdiameter;
    }

    public void setMomballdiameter(BigDecimal momballdiameter) {
        this.momballdiameter = momballdiameter;
    }

    public BigDecimal getMombendnumber() {
        return mombendnumber;
    }

    public void setMombendnumber(BigDecimal mombendnumber) {
        this.mombendnumber = mombendnumber;
    }

    public BigDecimal getMomextrusionnumber() {
        return momextrusionnumber;
    }

    public void setMomextrusionnumber(BigDecimal momextrusionnumber) {
        this.momextrusionnumber = momextrusionnumber;
    }

    public String getMomremark() {
        return momremark;
    }

    public void setMomremark(String momremark) {
        this.momremark = momremark;
    }

    public String getMomisspacebend() {
        return momisspacebend;
    }

    public void setMomisspacebend(String momisspacebend) {
        this.momisspacebend = momisspacebend;
    }

    public String getMomisouterring() {
        return momisouterring;
    }

    public void setMomisouterring(String momisouterring) {
        this.momisouterring = momisouterring;
    }

    public String getMomweldingdirection() {
        return momweldingdirection;
    }

    public void setMomweldingdirection(String momweldingdirection) {
        this.momweldingdirection = momweldingdirection;
    }

    public String getMomisinnerring() {
        return momisinnerring;
    }

    public void setMomisinnerring(String momisinnerring) {
        this.momisinnerring = momisinnerring;
    }
}
