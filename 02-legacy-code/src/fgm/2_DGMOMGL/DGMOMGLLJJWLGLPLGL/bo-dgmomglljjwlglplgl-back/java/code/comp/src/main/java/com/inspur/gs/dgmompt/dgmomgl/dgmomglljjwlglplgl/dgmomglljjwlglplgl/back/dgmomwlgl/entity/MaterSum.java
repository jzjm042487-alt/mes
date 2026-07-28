package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import java.math.BigDecimal;

/**
 * 材料汇总QUOTA
 */
public class MaterSum {

    /**
     * 定额
     */
    private BigDecimal momquota2;
    /**
     * 材质
     */
    private String mommrlraw;
    /**
     * 规格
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
    private Double momquota;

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

    public Double getMomquota() {
        return momquota;
    }

    public void setMomquota(Double momquota) {
        this.momquota = momquota;
    }
}
