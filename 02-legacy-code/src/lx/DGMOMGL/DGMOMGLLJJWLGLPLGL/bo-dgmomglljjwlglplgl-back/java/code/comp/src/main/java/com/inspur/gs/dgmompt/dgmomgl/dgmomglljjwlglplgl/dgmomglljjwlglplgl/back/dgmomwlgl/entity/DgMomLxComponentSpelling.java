package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 零件拼法表表头
 */
public class DgMomLxComponentSpelling {
    /**
     * id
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
     * 零件图号
     */
    private String momcomponentdrawingno;
    /**
     * 生产订单ID（管圈ID）
     */
    private String momproductionorderid;
    /**
     * NO号（管圈拼法的区分）
     */
    private String momnonumber;
    /**
     * 根数
     */
    private BigDecimal momrootnumber;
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
     * 材质
     */
    private String mommaterial;
    /**
     * 规格
     */
    private String momspecification;
    /**
     * 零件长度
     */
    private BigDecimal momblankinglength;
    /**
     * 原料长度（逗号拼接）
     */
    private String momlengthes;
    /**
     * 材质/规格（逗号拼接）MomPLJLBId
     */
    private String mommaterials;
    /**
     * 排料记录表id
     */
    private String mompljlbid;
    /**
     * 落料单id（备料、弯管）
     */
    private String momblankingid;
    /**
     * 零件id
     */
    private String momcomponentid;
    /**
     * 管屏图号
     */
    private String tubepaneldrawingno;
    /**
     * 拼法形式
     *
     */
    private String spellingform;
    /**
     * 部件类型id
     */
    private String partstypeid;
    private String momworkshopld;
    /**
     * 零件编码
     */
    private String compcode;
    /**
     * 弯管半径
     */
    private String mombendradius;
    /**
     * 通球直径
     */
    private BigDecimal momballdiameter;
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
    private List<DgMomLxComponentSpellingDetail> detailList;
    /**
     * 标准工序模板id
     */
    private String momprocesstemplateid;
    /**
     * 弯管头数
     */
    private BigDecimal mombendnumber;
    /**
     * 分批订单id
     */
    private String momcomponentbatchid;
    /**
     * 合并分批订单id
     */
    private String momcomponentbatchid1;
    private String mombhbzmxid;
    private String mombhbzmxid1;
    private String momdbhh;
    private String momishpxl;
    private String codes;
    private BigDecimal momtotalweight;
    private String mommarker;
    private String momtypes;
    private List<String> momnotes;
    private String momHFQty;
    /**
     * 导入类型(0:整体导入，1: 单材质规格导入)
     */
    private String importType;

    public String getMomHFQty() {
        return momHFQty;
    }

    public void setMomHFQty(String momHFQty) {
        this.momHFQty = momHFQty;
    }

    public String getMomtypes() {
        return momtypes;
    }

    public void setMomtypes(String momtypes) {
        this.momtypes = momtypes;
    }

    public List<String> getMomnotes() {
        return momnotes;
    }

    public void setMomnotes(List<String> momnotes) {
        this.momnotes = momnotes;
    }

    public String getMommarker() {
        return mommarker;
    }

    public void setMommarker(String mommarker) {
        this.mommarker = mommarker;
    }

    public BigDecimal getMomtotalweight() {
        return momtotalweight;
    }

    public void setMomtotalweight(BigDecimal momtotalweight) {
        this.momtotalweight = momtotalweight;
    }

    public String getCodes() {
        return codes;
    }

    public void setCodes(String codes) {
        this.codes = codes;
    }

    public String getMomcomponentbatchid1() {
        return momcomponentbatchid1;
    }

    public void setMomcomponentbatchid1(String momcomponentbatchid1) {
        this.momcomponentbatchid1 = momcomponentbatchid1;
    }

    public String getMomishpxl() {
        return momishpxl;
    }

    public void setMomishpxl(String momishpxl) {
        this.momishpxl = momishpxl;
    }

    public String getMombhbzmxid1() {
        return mombhbzmxid1;
    }

    public void setMombhbzmxid1(String mombhbzmxid1) {
        this.mombhbzmxid1 = mombhbzmxid1;
    }

    public String getMomdbhh() {
        return momdbhh;
    }

    public void setMomdbhh(String momdbhh) {
        this.momdbhh = momdbhh;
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

    public String getMomcomponentdrawingno() {
        return momcomponentdrawingno;
    }

    public void setMomcomponentdrawingno(String momcomponentdrawingno) {
        this.momcomponentdrawingno = momcomponentdrawingno;
    }

    public String getMomproductionorderid() {
        return momproductionorderid;
    }

    public void setMomproductionorderid(String momproductionorderid) {
        this.momproductionorderid = momproductionorderid;
    }

    public String getMomnonumber() {
        return momnonumber;
    }

    public void setMomnonumber(String momnonumber) {
        this.momnonumber = momnonumber;
    }

    public BigDecimal getMomrootnumber() {
        return momrootnumber;
    }

    public void setMomrootnumber(BigDecimal momrootnumber) {
        this.momrootnumber = momrootnumber;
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

    public BigDecimal getMomblankinglength() {
        return momblankinglength;
    }

    public void setMomblankinglength(BigDecimal momblankinglength) {
        this.momblankinglength = momblankinglength;
    }

    public String getMomlengthes() {
        return momlengthes;
    }

    public void setMomlengthes(String momlengthes) {
        this.momlengthes = momlengthes;
    }

    public String getMommaterials() {
        return mommaterials;
    }

    public void setMommaterials(String mommaterials) {
        this.mommaterials = mommaterials;
    }

    public String getMompljlbid() {
        return mompljlbid;
    }

    public void setMompljlbid(String mompljlbid) {
        this.mompljlbid = mompljlbid;
    }

    public String getMomblankingid() {
        return momblankingid;
    }

    public void setMomblankingid(String momblankingid) {
        this.momblankingid = momblankingid;
    }

    public String getMomcomponentid() {
        return momcomponentid;
    }

    public void setMomcomponentid(String momcomponentid) {
        this.momcomponentid = momcomponentid;
    }

    public String getTubepaneldrawingno() {
        return tubepaneldrawingno;
    }

    public void setTubepaneldrawingno(String tubepaneldrawingno) {
        this.tubepaneldrawingno = tubepaneldrawingno;
    }

    public String getSpellingform() {
        return spellingform;
    }

    public void setSpellingform(String spellingform) {
        this.spellingform = spellingform;
    }

    public String getPartstypeid() {
        return partstypeid;
    }

    public void setPartstypeid(String partstypeid) {
        this.partstypeid = partstypeid;
    }

    public String getMomworkshopld() {
        return momworkshopld;
    }

    public void setMomworkshopld(String momworkshopld) {
        this.momworkshopld = momworkshopld;
    }

    public String getCompcode() {
        return compcode;
    }

    public void setCompcode(String compcode) {
        this.compcode = compcode;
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

    public List<DgMomLxComponentSpellingDetail> getDetailList() {
        return detailList;
    }

    public void setDetailList(List<DgMomLxComponentSpellingDetail> detailList) {
        this.detailList = detailList;
    }

    public String getMomprocesstemplateid() {
        return momprocesstemplateid;
    }

    public void setMomprocesstemplateid(String momprocesstemplateid) {
        this.momprocesstemplateid = momprocesstemplateid;
    }

    public BigDecimal getMombendnumber() {
        return mombendnumber;
    }

    public void setMombendnumber(BigDecimal mombendnumber) {
        this.mombendnumber = mombendnumber;
    }

    public String getMomcomponentbatchid() {
        return momcomponentbatchid;
    }

    public void setMomcomponentbatchid(String momcomponentbatchid) {
        this.momcomponentbatchid = momcomponentbatchid;
    }

    public String getMombhbzmxid() {
        return mombhbzmxid;
    }

    public void setMombhbzmxid(String mombhbzmxid) {
        this.mombhbzmxid = mombhbzmxid;
    }

    public String getImportType() {
        return importType;
    }

    public void setImportType(String importType) {
        this.importType = importType;
    }
}
