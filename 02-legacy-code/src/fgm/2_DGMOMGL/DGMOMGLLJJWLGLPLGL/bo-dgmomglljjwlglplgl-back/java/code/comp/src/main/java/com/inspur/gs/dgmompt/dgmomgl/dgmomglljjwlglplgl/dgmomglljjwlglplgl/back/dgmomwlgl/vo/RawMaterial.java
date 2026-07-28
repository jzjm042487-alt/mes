package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import java.math.BigDecimal;

public class RawMaterial {
    /**
     * 原料ids
     */
    private String rawMaterialIds;
    /**
     * 数量
     */
    private BigDecimal momnumber;
    /**
     * 原料长度
     */
    private BigDecimal momlength;
    /**
     * 落料比例
     */
    private Integer blankingratio;
    /**
     * 定向
     */
    private String momorientation;
    /**
     * 是否基准段（0：否，1：是）
     */
    private String momisstandardend;
    /**
     * 刀口余量
     */
    private String momblademargin;

    public String getRawMaterialIds() {
        return rawMaterialIds;
    }

    public void setRawMaterialIds(String rawMaterialIds) {
        this.rawMaterialIds = rawMaterialIds;
    }

    public BigDecimal getMomnumber() {
        return momnumber;
    }

    public void setMomnumber(BigDecimal momnumber) {
        this.momnumber = momnumber;
    }

    public BigDecimal getMomlength() {
        return momlength;
    }

    public void setMomlength(BigDecimal momlength) {
        this.momlength = momlength;
    }

    public Integer getBlankingratio() {
        return blankingratio;
    }

    public void setBlankingratio(Integer blankingratio) {
        this.blankingratio = blankingratio;
    }

    public String getMomorientation() {
        return momorientation;
    }

    public void setMomorientation(String momorientation) {
        this.momorientation = momorientation;
    }

    public String getMomisstandardend() {
        return momisstandardend;
    }

    public void setMomisstandardend(String momisstandardend) {
        this.momisstandardend = momisstandardend;
    }

    public String getMomblademargin() {
        return momblademargin;
    }

    public void setMomblademargin(String momblademargin) {
        this.momblademargin = momblademargin;
    }
}
