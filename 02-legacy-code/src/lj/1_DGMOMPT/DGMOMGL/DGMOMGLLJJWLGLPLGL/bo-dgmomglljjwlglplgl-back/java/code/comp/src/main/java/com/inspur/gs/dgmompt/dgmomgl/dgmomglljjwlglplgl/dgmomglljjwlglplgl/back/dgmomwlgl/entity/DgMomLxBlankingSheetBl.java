package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import java.math.BigDecimal;
import java.util.Date;

public class DgMomLxBlankingSheetBl {
    /**
     * 备料id
     */
    private String id;
    /**
     * 落料单id
     */
    private String parentid;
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
     * 材质
     */
    private String mommaterial;
    /**
     * 规格
     */
    private String momspecification;
    /**
     * 制造标准
     */
    private String mommanustandard;
    /**
     * 分组1
     */
    private String momgroup1;
    /**
     * 分组2
     */
    private String momgroup2;
    /**
     * 分组3
     */
    private String momgroup3;
    /**
     * 备用1
     */
    private String momstandby1;
    /**
     * 备用2
     */
    private String momstandby2;
    /**
     * 备用3
     */
    private String momstandby3;
    /**
     * 零件图号
     */
    private String momcomponentdrawingno;
    /**
     * 管屏管子总数
     */
    private BigDecimal momtubenumber;
    /**
     * 设计长度
     */
    private BigDecimal momdesignlength;
    /**
     * 设计数量
     */
    private BigDecimal momdesignnumber;
    /**
     * 倒角
     */
    private String momchamfer;
    /**
     * 正
     */
    private String momobverse;
    /**
     * 反
     */
    private String momreverse;
    /**
     * 落料长度
     */
    private BigDecimal momblankinglength;
    /**
     * 左余量
     */
    private BigDecimal momleftmargin;
    /**
     * 右余量
     */
    private BigDecimal momrightmargin;
    /**
     * 上余量
     */
    private BigDecimal momuppermargin;
    /**
     * 下余量
     */
    private BigDecimal momlowermargin;
    /**
     * 转序1
     */
    private String momconversionseq1;
    /**
     * 转序1数量
     */
    private BigDecimal momconversionseqnumber1;
    /**
     * 转序2
     */
    private String momconversionseq2;
    /**
     * 转序2数量
     */
    private BigDecimal momconversionseqnumber2;
    /**
     * 已排料数量
     */
    private BigDecimal momlayoutednumber;
    /**
     * 合并长度
     */
    private BigDecimal mommergelength;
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
     * 分页使用
     */
    private BigDecimal rn;
    /**
     * 排料主表id
     */
    private String momby1;
    private BigDecimal length;
    /**
     * 零件id
     */
    private String momcomponentid;
    /**
     * 零件名称
     */
    private String mompartname;
    /**
     * 合并下料
     */
    private String mommergeblanking;
    /**
     * 零件长度
     */
    private BigDecimal momcomponentlength;
    /**
     * 合并数量
     */
    private BigDecimal mommergenumber;
    /**
     * 是否对接(0:否，1: 是)
     */
    private String mombuttjoint;
    /**
     * 备注
     */
    private String momremark;
    /**
     * 变更数量
     */
    private BigDecimal changenumber;
    /**
     * 壁厚
     */
    private String momwallthickness;
    /**
     * 外径
     */
    private String momdiameter;
    /**
     * 添加来源（0：画图  1：行添加）
     */
    private String source;
    /**
     * 异种钢自动焊ID
     */
    private String momby2;
    /**
     * 自动焊id（103数据项使用）
     */
    private String momby3;
    /**
     * 屏数
     */
    private BigDecimal momscreennumber;
    /**
     * 需求数量
     */
    private BigDecimal momrequirednumber;
    /**
     * 节距（从自动焊表DGMOMPTDGMOMGLLXLLDZDH查询）
     */
    private BigDecimal momsectiondistance;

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

    public String getMommanustandard() {
        return mommanustandard;
    }

    public void setMommanustandard(String mommanustandard) {
        this.mommanustandard = mommanustandard;
    }

    public String getMomgroup1() {
        return momgroup1;
    }

    public void setMomgroup1(String momgroup1) {
        this.momgroup1 = momgroup1;
    }

    public String getMomgroup2() {
        return momgroup2;
    }

    public void setMomgroup2(String momgroup2) {
        this.momgroup2 = momgroup2;
    }

    public String getMomgroup3() {
        return momgroup3;
    }

    public void setMomgroup3(String momgroup3) {
        this.momgroup3 = momgroup3;
    }

    public String getMomstandby1() {
        return momstandby1;
    }

    public void setMomstandby1(String momstandby1) {
        this.momstandby1 = momstandby1;
    }

    public String getMomstandby2() {
        return momstandby2;
    }

    public void setMomstandby2(String momstandby2) {
        this.momstandby2 = momstandby2;
    }

    public String getMomstandby3() {
        return momstandby3;
    }

    public void setMomstandby3(String momstandby3) {
        this.momstandby3 = momstandby3;
    }

    public String getMomcomponentdrawingno() {
        return momcomponentdrawingno;
    }

    public void setMomcomponentdrawingno(String momcomponentdrawingno) {
        this.momcomponentdrawingno = momcomponentdrawingno;
    }

    public BigDecimal getMomdesignlength() {
        return momdesignlength;
    }

    public void setMomdesignlength(BigDecimal momdesignlength) {
        this.momdesignlength = momdesignlength;
    }

    public BigDecimal getMomdesignnumber() {
        return momdesignnumber;
    }

    public void setMomdesignnumber(BigDecimal momdesignnumber) {
        this.momdesignnumber = momdesignnumber;
    }

    public String getMomchamfer() {
        return momchamfer;
    }

    public void setMomchamfer(String momchamfer) {
        this.momchamfer = momchamfer;
    }

    public String getMomobverse() {
        return momobverse;
    }

    public void setMomobverse(String momobverse) {
        this.momobverse = momobverse;
    }

    public String getMomreverse() {
        return momreverse;
    }

    public void setMomreverse(String momreverse) {
        this.momreverse = momreverse;
    }

    public BigDecimal getMomblankinglength() {
        return momblankinglength;
    }

    public void setMomblankinglength(BigDecimal momblankinglength) {
        this.momblankinglength = momblankinglength;
    }

    public BigDecimal getMomleftmargin() {
        return momleftmargin;
    }

    public void setMomleftmargin(BigDecimal momleftmargin) {
        this.momleftmargin = momleftmargin;
    }

    public BigDecimal getMomrightmargin() {
        return momrightmargin;
    }

    public void setMomrightmargin(BigDecimal momrightmargin) {
        this.momrightmargin = momrightmargin;
    }

    public BigDecimal getMomuppermargin() {
        return momuppermargin;
    }

    public void setMomuppermargin(BigDecimal momuppermargin) {
        this.momuppermargin = momuppermargin;
    }

    public BigDecimal getMomlowermargin() {
        return momlowermargin;
    }

    public void setMomlowermargin(BigDecimal momlowermargin) {
        this.momlowermargin = momlowermargin;
    }

    public String getMomconversionseq1() {
        return momconversionseq1;
    }

    public void setMomconversionseq1(String momconversionseq1) {
        this.momconversionseq1 = momconversionseq1;
    }

    public String getMomconversionseq2() {
        return momconversionseq2;
    }

    public void setMomconversionseq2(String momconversionseq2) {
        this.momconversionseq2 = momconversionseq2;
    }

    public BigDecimal getMommergelength() {
        return mommergelength;
    }

    public void setMommergelength(BigDecimal mommergelength) {
        this.mommergelength = mommergelength;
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

    public BigDecimal getMomlayoutednumber() {
        return momlayoutednumber;
    }

    public void setMomlayoutednumber(BigDecimal momlayoutednumber) {
        this.momlayoutednumber = momlayoutednumber;
    }

    public BigDecimal getRn() {
        return rn;
    }

    public void setRn(BigDecimal rn) {
        this.rn = rn;
    }

    public BigDecimal getMomtubenumber() {
        return momtubenumber;
    }

    public void setMomtubenumber(BigDecimal momtubenumber) {
        this.momtubenumber = momtubenumber;
    }

    public BigDecimal getMomconversionseqnumber1() {
        return momconversionseqnumber1;
    }

    public void setMomconversionseqnumber1(BigDecimal momconversionseqnumber1) {
        this.momconversionseqnumber1 = momconversionseqnumber1;
    }

    public BigDecimal getMomconversionseqnumber2() {
        return momconversionseqnumber2;
    }

    public void setMomconversionseqnumber2(BigDecimal momconversionseqnumber2) {
        this.momconversionseqnumber2 = momconversionseqnumber2;
    }

    public String getMomby1() {
        return momby1;
    }

    public void setMomby1(String momby1) {
        this.momby1 = momby1;
    }

    public BigDecimal getLength() {
        return length;
    }

    public void setLength(BigDecimal length) {
        this.length = length;
    }

    public String getMomcomponentid() {
        return momcomponentid;
    }

    public void setMomcomponentid(String momcomponentid) {
        this.momcomponentid = momcomponentid;
    }

    public String getMompartname() {
        return mompartname;
    }

    public void setMompartname(String mompartname) {
        this.mompartname = mompartname;
    }

    public String getMommergeblanking() {
        return mommergeblanking;
    }

    public void setMommergeblanking(String mommergeblanking) {
        this.mommergeblanking = mommergeblanking;
    }

    public BigDecimal getMomcomponentlength() {
        return momcomponentlength;
    }

    public void setMomcomponentlength(BigDecimal momcomponentlength) {
        this.momcomponentlength = momcomponentlength;
    }

    public BigDecimal getMommergenumber() {
        return mommergenumber;
    }

    public void setMommergenumber(BigDecimal mommergenumber) {
        this.mommergenumber = mommergenumber;
    }

    public String getMombuttjoint() {
        return mombuttjoint;
    }

    public void setMombuttjoint(String mombuttjoint) {
        this.mombuttjoint = mombuttjoint;
    }

    public String getMomremark() {
        return momremark;
    }

    public void setMomremark(String momremark) {
        this.momremark = momremark;
    }

    public BigDecimal getChangenumber() {
        return changenumber;
    }

    public void setChangenumber(BigDecimal changenumber) {
        this.changenumber = changenumber;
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

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getMomby2() {
        return momby2;
    }

    public void setMomby2(String momby2) {
        this.momby2 = momby2;
    }

    public String getMomby3() {
        return momby3;
    }

    public void setMomby3(String momby3) {
        this.momby3 = momby3;
    }

    public BigDecimal getMomscreennumber() {
        return momscreennumber;
    }

    public void setMomscreennumber(BigDecimal momscreennumber) {
        this.momscreennumber = momscreennumber;
    }

    public BigDecimal getMomrequirednumber() {
        return momrequirednumber;
    }

    public void setMomrequirednumber(BigDecimal momrequirednumber) {
        this.momrequirednumber = momrequirednumber;
    }

    public BigDecimal getMomsectiondistance() {
        return momsectiondistance;
    }

    public void setMomsectiondistance(BigDecimal momsectiondistance) {
        this.momsectiondistance = momsectiondistance;
    }
}

