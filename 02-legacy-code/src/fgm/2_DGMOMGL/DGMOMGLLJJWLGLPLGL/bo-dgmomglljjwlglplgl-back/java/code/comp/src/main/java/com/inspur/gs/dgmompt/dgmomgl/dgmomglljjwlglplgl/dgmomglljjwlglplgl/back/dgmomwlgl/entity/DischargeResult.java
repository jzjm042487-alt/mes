package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 切法主表
 * @author LJ
 * @date 2023/7/15$
 * @see
 */
public class DischargeResult {
    private String id;
    private String mompljlbid;
    /**
     * 用料长度
     */
    private String momlength;
    /**
     * 用料数量
     */
    private String momnumber;
    private String mompipesection;
    /**
     * 材质
     */
    private String mommaterialquality;
    private String momstockdemand;
    private String momstocklength;
    private String momblademargin;
    private String momresultrate;
    /**
     * 规格
     */
    private String momspecifications;
    private String momproductionorderid;
    /**
     * 切法数量
     */
    private String momcuttingnumber;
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
     * 部件计划id(多个)
     */
    private String mompartorderplanids;
    /**
     * 零件图号
     */
    private String momcomponentdrawingno;
    /**
     * 切法数量及长度
     */
    private String momcutcomment;
    /**
     * 套下1零件图号
     */
    private String momcomponentdrawingno1;
    /**
     * 套下1切法数量及长度
     */
    private String momcutcomment1;
    /**
     * 套下2零件图号
     */
    private String momcomponentdrawingno2;
    /**
     * 套下2切法数量及长度
     */
    private String momcutcomment2;
    /**
     * 套下3零件图号
     */
    private String momcomponentdrawingno3;
    /**
     * 套下3切法数量及长度
     */
    private String momcutcomment3;
    /**
     * 套下4零件图号
     */
    private String momcomponentdrawingno4;
    /**
     * 套下4切法数量及长度
     */
    private String momcutcomment4;
    /**
     * 原料数量及长度
     */
    private String momrawmaterialcomment;
    private Date version;
    /**
     * 原料id
     */
    private String mommaterialid;
    /**
     * 废料长度
     */
    private String momby1;
    /**
     * 使用原料id
     */
    private String momrawmaterialid;
    /**
     * 外径
     */
    private String momoutsidediameter;
    /**
     * 壁厚
     */
    private String momwallthickness;
    /**
     * 变更前切法信息
     */
    private DischargeResult oldDischargeResult;
    /**
     * 真实材质
     */
    private String momSubMaterialQuality;
    /**
     * 真实规格
     */
    private String momSubSpecifications;
    /**
     * 是否代用(0:否，1: 是)
     */
    private String momIsSubstitute;
    /**
     * 长度1
     */
    private BigDecimal length1;
    /**
     * 数量1
     */
    private Integer number1;
    /**
     * 长度2
     */
    private BigDecimal length2;
    /**
     * 数量2
     */
    private Integer number2;
    /**
     * 长度3
     */
    private BigDecimal length3;
    /**
     * 数量3
     */
    private Integer number3;
    /**
     * 长度4
     */
    private BigDecimal length4;
    /**
     * 数量4
     */
    private Integer number4;
    /**
     * 长度5
     */
    private BigDecimal length5;
    /**
     * 数量5
     */
    private Integer number5;
    /**
     * 长度1
     */
    private BigDecimal length6;
    /**
     * 数量1
     */
    private Integer number6;
    /**
     * 检验编码
     */
    private String mominspectioncode;
    /**
     * 实际管段信息
     */
    private String mompracticalpipesection;
    private String momjobnumber;
    private BigDecimal momactuallength;//实际使用长度
    private BigDecimal momquotalength;//定额长度
    private BigDecimal momquotaqty;//定额量
    private String momrate;//原材料利用率

    public BigDecimal getMomactuallength() {
        return momactuallength;
    }

    public void setMomactuallength(BigDecimal momactuallength) {
        this.momactuallength = momactuallength;
    }

    public BigDecimal getMomquotalength() {
        return momquotalength;
    }

    public void setMomquotalength(BigDecimal momquotalength) {
        this.momquotalength = momquotalength;
    }

    public BigDecimal getMomquotaqty() {
        return momquotaqty;
    }

    public void setMomquotaqty(BigDecimal momquotaqty) {
        this.momquotaqty = momquotaqty;
    }

    public String getMomrate() {
        return momrate;
    }

    public void setMomrate(String momrate) {
        this.momrate = momrate;
    }

    public String getMomjobnumber() {
        return momjobnumber;
    }

    public void setMomjobnumber(String momjobnumber) {
        this.momjobnumber = momjobnumber;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMompljlbid() {
        return mompljlbid;
    }

    public void setMompljlbid(String mompljlbid) {
        this.mompljlbid = mompljlbid;
    }

    public String getMomlength() {
        return momlength;
    }

    public void setMomlength(String momlength) {
        this.momlength = momlength;
    }

    public String getMomnumber() {
        return momnumber;
    }

    public void setMomnumber(String momnumber) {
        this.momnumber = momnumber;
    }

    public String getMompipesection() {
        return mompipesection;
    }

    public void setMompipesection(String mompipesection) {
        this.mompipesection = mompipesection;
    }

    public String getMommaterialquality() {
        return mommaterialquality;
    }

    public void setMommaterialquality(String mommaterialquality) {
        this.mommaterialquality = mommaterialquality;
    }

    public String getMomstockdemand() {
        return momstockdemand;
    }

    public void setMomstockdemand(String momstockdemand) {
        this.momstockdemand = momstockdemand;
    }

    public String getMomstocklength() {
        return momstocklength;
    }

    public void setMomstocklength(String momstocklength) {
        this.momstocklength = momstocklength;
    }

    public String getMomblademargin() {
        return momblademargin;
    }

    public void setMomblademargin(String momblademargin) {
        this.momblademargin = momblademargin;
    }

    public String getMomresultrate() {
        return momresultrate;
    }

    public void setMomresultrate(String momresultrate) {
        this.momresultrate = momresultrate;
    }

    public String getMomspecifications() {
        return momspecifications;
    }

    public void setMomspecifications(String momspecifications) {
        this.momspecifications = momspecifications;
    }

    public String getMomproductionorderid() {
        return momproductionorderid;
    }

    public void setMomproductionorderid(String momproductionorderid) {
        this.momproductionorderid = momproductionorderid;
    }

    public String getMomcuttingnumber() {
        return momcuttingnumber;
    }

    public void setMomcuttingnumber(String momcuttingnumber) {
        this.momcuttingnumber = momcuttingnumber;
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

    public String getMompartorderplanids() {
        return mompartorderplanids;
    }

    public void setMompartorderplanids(String mompartorderplanids) {
        this.mompartorderplanids = mompartorderplanids;
    }

    public String getMomcomponentdrawingno() {
        return momcomponentdrawingno;
    }

    public void setMomcomponentdrawingno(String momcomponentdrawingno) {
        this.momcomponentdrawingno = momcomponentdrawingno;
    }

    public String getMomcutcomment() {
        return momcutcomment;
    }

    public void setMomcutcomment(String momcutcomment) {
        this.momcutcomment = momcutcomment;
    }

    public String getMomcomponentdrawingno1() {
        return momcomponentdrawingno1;
    }

    public void setMomcomponentdrawingno1(String momcomponentdrawingno1) {
        this.momcomponentdrawingno1 = momcomponentdrawingno1;
    }

    public String getMomcutcomment1() {
        return momcutcomment1;
    }

    public void setMomcutcomment1(String momcutcomment1) {
        this.momcutcomment1 = momcutcomment1;
    }

    public String getMomcomponentdrawingno2() {
        return momcomponentdrawingno2;
    }

    public void setMomcomponentdrawingno2(String momcomponentdrawingno2) {
        this.momcomponentdrawingno2 = momcomponentdrawingno2;
    }

    public String getMomcutcomment2() {
        return momcutcomment2;
    }

    public void setMomcutcomment2(String momcutcomment2) {
        this.momcutcomment2 = momcutcomment2;
    }

    public String getMomcomponentdrawingno3() {
        return momcomponentdrawingno3;
    }

    public void setMomcomponentdrawingno3(String momcomponentdrawingno3) {
        this.momcomponentdrawingno3 = momcomponentdrawingno3;
    }

    public String getMomcutcomment3() {
        return momcutcomment3;
    }

    public void setMomcutcomment3(String momcutcomment3) {
        this.momcutcomment3 = momcutcomment3;
    }

    public String getMomcomponentdrawingno4() {
        return momcomponentdrawingno4;
    }

    public void setMomcomponentdrawingno4(String momcomponentdrawingno4) {
        this.momcomponentdrawingno4 = momcomponentdrawingno4;
    }

    public String getMomcutcomment4() {
        return momcutcomment4;
    }

    public void setMomcutcomment4(String momcutcomment4) {
        this.momcutcomment4 = momcutcomment4;
    }

    public String getMomrawmaterialcomment() {
        return momrawmaterialcomment;
    }

    public void setMomrawmaterialcomment(String momrawmaterialcomment) {
        this.momrawmaterialcomment = momrawmaterialcomment;
    }

    public Date getVersion() {
        return version;
    }

    public void setVersion(Date version) {
        this.version = version;
    }

    public String getMommaterialid() {
        return mommaterialid;
    }

    public void setMommaterialid(String mommaterialid) {
        this.mommaterialid = mommaterialid;
    }

    public String getMomby1() {
        return momby1;
    }

    public void setMomby1(String momby1) {
        this.momby1 = momby1;
    }

    public String getMomrawmaterialid() {
        return momrawmaterialid;
    }

    public void setMomrawmaterialid(String momrawmaterialid) {
        this.momrawmaterialid = momrawmaterialid;
    }

    public String getMomoutsidediameter() {
        return momoutsidediameter;
    }

    public void setMomoutsidediameter(String momoutsidediameter) {
        this.momoutsidediameter = momoutsidediameter;
    }

    public String getMomwallthickness() {
        return momwallthickness;
    }

    public void setMomwallthickness(String momwallthickness) {
        this.momwallthickness = momwallthickness;
    }

    public DischargeResult getOldDischargeResult() {
        return oldDischargeResult;
    }

    public void setOldDischargeResult(DischargeResult oldDischargeResult) {
        this.oldDischargeResult = oldDischargeResult;
    }

    public String getMomSubMaterialQuality() {
        return momSubMaterialQuality;
    }

    public void setMomSubMaterialQuality(String momSubMaterialQuality) {
        this.momSubMaterialQuality = momSubMaterialQuality;
    }

    public String getMomSubSpecifications() {
        return momSubSpecifications;
    }

    public void setMomSubSpecifications(String momSubSpecifications) {
        this.momSubSpecifications = momSubSpecifications;
    }

    public String getMomIsSubstitute() {
        return momIsSubstitute;
    }

    public void setMomIsSubstitute(String momIsSubstitute) {
        this.momIsSubstitute = momIsSubstitute;
    }

    public BigDecimal getLength1() {
        return length1;
    }

    public void setLength1(BigDecimal length1) {
        this.length1 = length1;
    }

    public Integer getNumber1() {
        return number1;
    }

    public void setNumber1(Integer number1) {
        this.number1 = number1;
    }

    public BigDecimal getLength2() {
        return length2;
    }

    public void setLength2(BigDecimal length2) {
        this.length2 = length2;
    }

    public Integer getNumber2() {
        return number2;
    }

    public void setNumber2(Integer number2) {
        this.number2 = number2;
    }

    public BigDecimal getLength3() {
        return length3;
    }

    public void setLength3(BigDecimal length3) {
        this.length3 = length3;
    }

    public Integer getNumber3() {
        return number3;
    }

    public void setNumber3(Integer number3) {
        this.number3 = number3;
    }

    public BigDecimal getLength4() {
        return length4;
    }

    public void setLength4(BigDecimal length4) {
        this.length4 = length4;
    }

    public Integer getNumber4() {
        return number4;
    }

    public void setNumber4(Integer number4) {
        this.number4 = number4;
    }

    public BigDecimal getLength5() {
        return length5;
    }

    public void setLength5(BigDecimal length5) {
        this.length5 = length5;
    }

    public Integer getNumber5() {
        return number5;
    }

    public void setNumber5(Integer number5) {
        this.number5 = number5;
    }

    public BigDecimal getLength6() {
        return length6;
    }

    public void setLength6(BigDecimal length6) {
        this.length6 = length6;
    }

    public Integer getNumber6() {
        return number6;
    }

    public void setNumber6(Integer number6) {
        this.number6 = number6;
    }

    public String getMominspectioncode() {
        return mominspectioncode;
    }

    public void setMominspectioncode(String mominspectioncode) {
        this.mominspectioncode = mominspectioncode;
    }

    public String getMompracticalpipesection() {
        return mompracticalpipesection;
    }

    public void setMompracticalpipesection(String mompracticalpipesection) {
        this.mompracticalpipesection = mompracticalpipesection;
    }
}
