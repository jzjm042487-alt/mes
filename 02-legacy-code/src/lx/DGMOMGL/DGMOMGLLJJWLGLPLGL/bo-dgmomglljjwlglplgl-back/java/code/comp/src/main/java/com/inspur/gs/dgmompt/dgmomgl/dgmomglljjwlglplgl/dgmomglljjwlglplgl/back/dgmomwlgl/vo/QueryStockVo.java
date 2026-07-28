package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import java.math.BigDecimal;

public class QueryStockVo {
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
     * 部件图号
     */
    private String mompartdrawingno;
    /**
     * 长度上限
     */
    private BigDecimal upperLength;
    /**
     * 长度下限
     */
    private BigDecimal lowerLength;
    /**
     * 每页条数
     */
    private Integer limitlength;
    /**
     * 当前页数
     */
    private Integer startpage;
    /**
     * 0或null:否，1:是  2:装配油包
     */
    private Integer isBend;
    /**
     * 零件图号
     */
    private String momcomponentdrawingno;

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

    public String getMompartdrawingno() {
        return mompartdrawingno;
    }

    public void setMompartdrawingno(String mompartdrawingno) {
        this.mompartdrawingno = mompartdrawingno;
    }

    public BigDecimal getUpperLength() {
        return upperLength;
    }

    public void setUpperLength(BigDecimal upperLength) {
        this.upperLength = upperLength;
    }

    public BigDecimal getLowerLength() {
        return lowerLength;
    }

    public void setLowerLength(BigDecimal lowerLength) {
        this.lowerLength = lowerLength;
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

    public Integer getIsBend() {
        return isBend;
    }

    public void setIsBend(Integer isBend) {
        this.isBend = isBend;
    }

    public String getMomcomponentdrawingno() {
        return momcomponentdrawingno;
    }

    public void setMomcomponentdrawingno(String momcomponentdrawingno) {
        this.momcomponentdrawingno = momcomponentdrawingno;
    }
}
