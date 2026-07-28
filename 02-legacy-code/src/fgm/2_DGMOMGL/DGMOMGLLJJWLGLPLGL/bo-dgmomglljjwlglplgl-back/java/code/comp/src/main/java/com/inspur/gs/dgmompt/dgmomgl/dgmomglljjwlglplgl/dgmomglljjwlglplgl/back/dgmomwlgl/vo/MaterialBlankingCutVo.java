package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

/**
 * 下料切法参数
 */
public class MaterialBlankingCutVo {
    /**
     * 已选择图号数据
     */
    private MaterialBlankingCut blankingCut;
    /**
     * 套下1数据
     */
    private MaterialBlankingCut blankingCut1;
    /**
     * 套下2数据
     */
    private MaterialBlankingCut blankingCut2;
    /**
     * 套下3数据
     */
    private MaterialBlankingCut blankingCut3;
    /**
     * 套下4数据
     */
    private MaterialBlankingCut blankingCut4;
    /**
     * 原料信息
     */
    private RawMaterial rawMaterial;
    /**
     * 剩余长度
     */
    private Double momstocklength;
    /**
     * 是否余料
     */
    private String momissurplus;
    /**
     * 部件计划id
     */
    private String partplanids;
    /**
     * 直径
     */
    private String momdiameter;
    /**
     * 壁厚
     */
    private String momwallthickness;
    /**
     * 材质
     */
    private String mommaterial;
    /**
     * 刀口余量
     */
    private String momblademargin;

    public MaterialBlankingCut getBlankingCut() {
        return blankingCut;
    }

    public void setBlankingCut(MaterialBlankingCut blankingCut) {
        this.blankingCut = blankingCut;
    }

    public MaterialBlankingCut getBlankingCut1() {
        return blankingCut1;
    }

    public void setBlankingCut1(MaterialBlankingCut blankingCut1) {
        this.blankingCut1 = blankingCut1;
    }

    public MaterialBlankingCut getBlankingCut2() {
        return blankingCut2;
    }

    public void setBlankingCut2(MaterialBlankingCut blankingCut2) {
        this.blankingCut2 = blankingCut2;
    }

    public MaterialBlankingCut getBlankingCut3() {
        return blankingCut3;
    }

    public void setBlankingCut3(MaterialBlankingCut blankingCut3) {
        this.blankingCut3 = blankingCut3;
    }

    public MaterialBlankingCut getBlankingCut4() {
        return blankingCut4;
    }

    public void setBlankingCut4(MaterialBlankingCut blankingCut4) {
        this.blankingCut4 = blankingCut4;
    }

    public Double getMomstocklength() {
        return momstocklength;
    }

    public void setMomstocklength(Double momstocklength) {
        this.momstocklength = momstocklength;
    }

    public String getMomissurplus() {
        return momissurplus;
    }

    public void setMomissurplus(String momissurplus) {
        this.momissurplus = momissurplus;
    }

    public RawMaterial getRawMaterial() {
        return rawMaterial;
    }

    public void setRawMaterial(RawMaterial rawMaterial) {
        this.rawMaterial = rawMaterial;
    }

    public String getPartplanids() {
        return partplanids;
    }

    public void setPartplanids(String partplanids) {
        this.partplanids = partplanids;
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

    public String getMommaterial() {
        return mommaterial;
    }

    public void setMommaterial(String mommaterial) {
        this.mommaterial = mommaterial;
    }

    public String getMomblademargin() {
        return momblademargin;
    }

    public void setMomblademargin(String momblademargin) {
        this.momblademargin = momblademargin;
    }
}
