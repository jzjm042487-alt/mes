package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import java.math.BigDecimal;

public class QueryRawMaterialVo {
    /**
     * 部件计划id
     */
    private String partplanid;
    /**
     * 材质
     */
    private String mommaterial;
    /**
     * 直径
     */
    private String momdiameter;
    /**
     * 壁厚
     */
    private String momwallthickness;
    /**
     * 每页条数
     */
    private Integer limitlength;
    /**
     * 当前页数
     */
    private Integer startpage;
    /**
     * 取样长度
     */
    private BigDecimal momlength;
    /**
     * 规格
     */
    private String momspecification;
    /**
     * 原料批次
     */
    private String momrawbatch;

    public String getPartplanid() {
        return partplanid;
    }

    public void setPartplanid(String partplanid) {
        this.partplanid = partplanid;
    }

    public String getMommaterial() {
        return mommaterial;
    }

    public void setMommaterial(String mommaterial) {
        this.mommaterial = mommaterial;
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

    public Integer getLimitlength() {
        return limitlength;
    }

    public void setLimitlength(Integer limitlength) {
        this.limitlength = limitlength;
    }

    public Integer getStartpage() {
        return startpage;
    }

    public void setStartpage(Integer startpage) {
        this.startpage = startpage;
    }

    public BigDecimal getMomlength() {
        return momlength;
    }

    public void setMomlength(BigDecimal momlength) {
        this.momlength = momlength;
    }

    public String getMomspecification() {
        return momspecification;
    }

    public void setMomspecification(String momspecification) {
        this.momspecification = momspecification;
    }

    public String getMomrawbatch() {
        return momrawbatch;
    }

    public void setMomrawbatch(String momrawbatch) {
        this.momrawbatch = momrawbatch;
    }
}
