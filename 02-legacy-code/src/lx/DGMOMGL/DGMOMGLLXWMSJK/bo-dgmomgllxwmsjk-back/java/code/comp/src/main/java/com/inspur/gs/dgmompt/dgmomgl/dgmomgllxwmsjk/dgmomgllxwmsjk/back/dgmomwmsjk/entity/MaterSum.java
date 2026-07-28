package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxwmsjk.dgmomgllxwmsjk.back.dgmomwmsjk.entity;

import java.math.BigDecimal;

/**
 * 材料汇总
 */
public class MaterSum {

    /**
     * 定额
     */
    private BigDecimal momquota2;
    /**
     * 材料牌号
     */
    private String mommrlraw;
    /**
     * 材料规格
     */
    private String mommrlspec;
    /**
     * 定额1
     */
    private BigDecimal momquota1;
    /**
     * 主单位
     */
    private String momlon;
    /**
     * 辅单位
     */
    private String momkilo;
    private BigDecimal momquota;
    /**
     * 材料编码
     */
    private String mommrlcode;
    /**
     * WMS库存
     */
    private BigDecimal stockLength;
    /**
     * 材料名称
     */
    private String mommrlname;
    /**
     * 单位
     */
    private String dw;

    /**
     * 消耗定额
     */
    private BigDecimal quota;
    /**
     * 是否齐套 0：否  1：是
     */
    private String isComplete;
    /**
     * 长度
     */
    private String momlength;
    /**
     * 根数
     */
    private BigDecimal momrootnumber;
    /**
     * 库存数量
     */
    private BigDecimal quantity;
    /**
     * 排料主表id
     */
    private String mompljlbid;

    public BigDecimal getMomquota2() {
        return momquota2;
    }

    public void setMomquota2(BigDecimal momquota2) {
        this.momquota2 = momquota2;
    }

    public String getMommrlraw() {
        return mommrlraw;
    }

    public void setMommrlraw(String mommrlraw) {
        this.mommrlraw = mommrlraw;
    }

    public String getMommrlspec() {
        return mommrlspec;
    }

    public void setMommrlspec(String mommrlspec) {
        this.mommrlspec = mommrlspec;
    }

    public BigDecimal getMomquota1() {
        return momquota1;
    }

    public void setMomquota1(BigDecimal momquota1) {
        this.momquota1 = momquota1;
    }

    public String getMomlon() {
        return momlon;
    }

    public void setMomlon(String momlon) {
        this.momlon = momlon;
    }

    public String getMomkilo() {
        return momkilo;
    }

    public void setMomkilo(String momkilo) {
        this.momkilo = momkilo;
    }

    public BigDecimal getMomquota() {
        return momquota;
    }

    public void setMomquota(BigDecimal momquota) {
        this.momquota = momquota;
    }

    public String getMommrlcode() {
        return mommrlcode;
    }

    public void setMommrlcode(String mommrlcode) {
        this.mommrlcode = mommrlcode;
    }

    public BigDecimal getStockLength() {
        return stockLength;
    }

    public void setStockLength(BigDecimal stockLength) {
        this.stockLength = stockLength;
    }

    public String getMommrlname() {
        return mommrlname;
    }

    public void setMommrlname(String mommrlname) {
        this.mommrlname = mommrlname;
    }

    public String getDw() {
        return dw;
    }

    public void setDw(String dw) {
        this.dw = dw;
    }

    public BigDecimal getQuota() {
        return quota;
    }

    public void setQuota(BigDecimal quota) {
        this.quota = quota;
    }

    public String getIsComplete() {
        return isComplete;
    }

    public void setIsComplete(String isComplete) {
        this.isComplete = isComplete;
    }

    public String getMomlength() {
        return momlength;
    }

    public void setMomlength(String momlength) {
        this.momlength = momlength;
    }

    public BigDecimal getMomrootnumber() {
        return momrootnumber;
    }

    public void setMomrootnumber(BigDecimal momrootnumber) {
        this.momrootnumber = momrootnumber;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public String getMompljlbid() {
        return mompljlbid;
    }

    public void setMompljlbid(String mompljlbid) {
        this.mompljlbid = mompljlbid;
    }
}
