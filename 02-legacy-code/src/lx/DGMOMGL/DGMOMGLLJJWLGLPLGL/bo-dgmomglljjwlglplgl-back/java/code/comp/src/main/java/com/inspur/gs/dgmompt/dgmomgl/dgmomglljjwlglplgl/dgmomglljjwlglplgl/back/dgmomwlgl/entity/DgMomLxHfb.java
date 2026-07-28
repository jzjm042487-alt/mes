package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 焊缝表
 */
public class DgMomLxHfb {
    /**
     * id
     */
    private String id;
    /**
     * 部件计划id
     */
    private String mompartorderplanid;
    /**
     * 生产订单分批id
     */
    private String mombatchcomponentorderid;
    /**
     * 排料主表id
     */
    private String mompljlbid;
    /**
     * 焊缝类型id
     */
    private String momweldtypeid;
    /**
     * 母材id
     */
    private String momparentcomponentid;
    /**
     * 子材id
     */
    private String momsubcomponentid;
    /**
     * 母材材质
     */
    private String momparentmaterial;
    /**
     * 母材规格
     */
    private String momparentspecification;
    /**
     * 母材外径
     */
    private String momparentoutsidediameter;
    /**
     * 母材壁厚
     */
    private String momparentwallthickness;
    /**
     * 子材材质
     */
    private String momsubmaterial;
    /**
     * 子材规格
     */
    private String momsubspecification;
    /**
     * 子材外径
     */
    private String momsuboutsidediameter;
    /**
     * 子材壁厚
     */
    private String momsubwallthickness;
    /**
     * 坡口形式
     */
    private String momgroovetype;
    /**
     * 焊接方法
     */
    private String momweldingmethod;
    /**
     * 焊缝执行工序id
     */
    private String momweldingprocessid;
    /**
     * 焊缝数量
     */
    private BigDecimal momweldingnumber;
    /**
     * 焊缝生产进度
     */
    private BigDecimal momweldingprogress;
    /**
     * 焊缝编码范围
     */
    private String momweldcodingrange;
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
     * 该焊缝可能最大编号
     */
    private BigDecimal mommaxweldcode;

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
     * 焊缝类别: 0-备料焊缝，1-总装焊缝
     */
    private String momweldtype;
    /**
     * 机焊单件工时
     */
    private String mommachineweldmanhours;
    /**
     * 手氩单件工时
     */
    private String momhandargonmanhours;
    private String momby1;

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

    public String getMompartorderplanid() {
        return mompartorderplanid;
    }

    public void setMompartorderplanid(String mompartorderplanid) {
        this.mompartorderplanid = mompartorderplanid;
    }

    public String getMombatchcomponentorderid() {
        return mombatchcomponentorderid;
    }

    public void setMombatchcomponentorderid(String mombatchcomponentorderid) {
        this.mombatchcomponentorderid = mombatchcomponentorderid;
    }

    public String getMompljlbid() {
        return mompljlbid;
    }

    public void setMompljlbid(String mompljlbid) {
        this.mompljlbid = mompljlbid;
    }

    public String getMomweldtypeid() {
        return momweldtypeid;
    }

    public void setMomweldtypeid(String momweldtypeid) {
        this.momweldtypeid = momweldtypeid;
    }

    public String getMomparentcomponentid() {
        return momparentcomponentid;
    }

    public void setMomparentcomponentid(String momparentcomponentid) {
        this.momparentcomponentid = momparentcomponentid;
    }

    public String getMomsubcomponentid() {
        return momsubcomponentid;
    }

    public void setMomsubcomponentid(String momsubcomponentid) {
        this.momsubcomponentid = momsubcomponentid;
    }

    public String getMomparentmaterial() {
        return momparentmaterial;
    }

    public void setMomparentmaterial(String momparentmaterial) {
        this.momparentmaterial = momparentmaterial;
    }

    public String getMomparentspecification() {
        return momparentspecification;
    }

    public void setMomparentspecification(String momparentspecification) {
        this.momparentspecification = momparentspecification;
    }

    public String getMomparentoutsidediameter() {
        return momparentoutsidediameter;
    }

    public void setMomparentoutsidediameter(String momparentoutsidediameter) {
        this.momparentoutsidediameter = momparentoutsidediameter;
    }

    public String getMomparentwallthickness() {
        return momparentwallthickness;
    }

    public void setMomparentwallthickness(String momparentwallthickness) {
        this.momparentwallthickness = momparentwallthickness;
    }

    public String getMomsubmaterial() {
        return momsubmaterial;
    }

    public void setMomsubmaterial(String momsubmaterial) {
        this.momsubmaterial = momsubmaterial;
    }

    public String getMomsubspecification() {
        return momsubspecification;
    }

    public void setMomsubspecification(String momsubspecification) {
        this.momsubspecification = momsubspecification;
    }

    public String getMomsuboutsidediameter() {
        return momsuboutsidediameter;
    }

    public void setMomsuboutsidediameter(String momsuboutsidediameter) {
        this.momsuboutsidediameter = momsuboutsidediameter;
    }

    public String getMomsubwallthickness() {
        return momsubwallthickness;
    }

    public void setMomsubwallthickness(String momsubwallthickness) {
        this.momsubwallthickness = momsubwallthickness;
    }

    public String getMomgroovetype() {
        return momgroovetype;
    }

    public void setMomgroovetype(String momgroovetype) {
        this.momgroovetype = momgroovetype;
    }

    public String getMomweldingmethod() {
        return momweldingmethod;
    }

    public void setMomweldingmethod(String momweldingmethod) {
        this.momweldingmethod = momweldingmethod;
    }

    public String getMomweldingprocessid() {
        return momweldingprocessid;
    }

    public void setMomweldingprocessid(String momweldingprocessid) {
        this.momweldingprocessid = momweldingprocessid;
    }

    public BigDecimal getMomweldingnumber() {
        return momweldingnumber;
    }

    public void setMomweldingnumber(BigDecimal momweldingnumber) {
        this.momweldingnumber = momweldingnumber;
    }

    public BigDecimal getMomweldingprogress() {
        return momweldingprogress;
    }

    public void setMomweldingprogress(BigDecimal momweldingprogress) {
        this.momweldingprogress = momweldingprogress;
    }

    public String getMomweldcodingrange() {
        return momweldcodingrange;
    }

    public void setMomweldcodingrange(String momweldcodingrange) {
        this.momweldcodingrange = momweldcodingrange;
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

    public BigDecimal getMommaxweldcode() {
        return mommaxweldcode;
    }

    public void setMommaxweldcode(BigDecimal mommaxweldcode) {
        this.mommaxweldcode = mommaxweldcode;
    }

    public String getMomweldtype() {
        return momweldtype;
    }

    public void setMomweldtype(String momweldtype) {
        this.momweldtype = momweldtype;
    }

    public String getMommachineweldmanhours() {
        return mommachineweldmanhours;
    }

    public void setMommachineweldmanhours(String mommachineweldmanhours) {
        this.mommachineweldmanhours = mommachineweldmanhours;
    }

    public String getMomhandargonmanhours() {
        return momhandargonmanhours;
    }

    public void setMomhandargonmanhours(String momhandargonmanhours) {
        this.momhandargonmanhours = momhandargonmanhours;
    }

    public String getMomby1() {
        return momby1;
    }

    public void setMomby1(String momby1) {
        this.momby1 = momby1;
    }
}
