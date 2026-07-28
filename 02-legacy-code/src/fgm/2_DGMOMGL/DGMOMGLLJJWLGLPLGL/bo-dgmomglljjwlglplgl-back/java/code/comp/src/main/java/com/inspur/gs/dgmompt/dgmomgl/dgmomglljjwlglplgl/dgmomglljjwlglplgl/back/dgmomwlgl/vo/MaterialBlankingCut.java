package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import java.math.BigDecimal;

/**
 * 下料切法参数
 */
public class MaterialBlankingCut {
    /**
     * 备料ids
     */
    private String blIds;
    /**
     * 落料长度
     */
    private BigDecimal momblankinglength;
    /**
     * 落料比例
     */
    private Integer blankingratio;
    /**
     * 数量
     */
    private BigDecimal momdesignnumber;
    /**
     * 零件图号
     */
    private String momcomponentdrawingno;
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
     * 材质
     */
    private String mommaterial;
    /**
     * 规格
     */
    private String momspecification;
    /**
     * 当前零件管段信息
     */
    private String blankingPipesection;
    /**
     * 是否倒角（0：否；1：是）
     */
    private String momischamfer;

    public String getBlIds() {
        return blIds;
    }

    public void setBlIds(String blIds) {
        this.blIds = blIds;
    }

    public BigDecimal getMomblankinglength() {
        return momblankinglength;
    }

    public void setMomblankinglength(BigDecimal momblankinglength) {
        this.momblankinglength = momblankinglength;
    }

    public Integer getBlankingratio() {
        return blankingratio;
    }

    public void setBlankingratio(Integer blankingratio) {
        this.blankingratio = blankingratio;
    }

    public BigDecimal getMomdesignnumber() {
        return momdesignnumber;
    }

    public void setMomdesignnumber(BigDecimal momdesignnumber) {
        this.momdesignnumber = momdesignnumber;
    }

    public String getMomcomponentdrawingno() {
        return momcomponentdrawingno;
    }

    public void setMomcomponentdrawingno(String momcomponentdrawingno) {
        this.momcomponentdrawingno = momcomponentdrawingno;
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

    public String getBlankingPipesection() {
        return blankingPipesection;
    }

    public void setBlankingPipesection(String blankingPipesection) {
        this.blankingPipesection = blankingPipesection;
    }

    public String getMomischamfer() {
        return momischamfer;
    }

    public void setMomischamfer(String momischamfer) {
        this.momischamfer = momischamfer;
    }
}
