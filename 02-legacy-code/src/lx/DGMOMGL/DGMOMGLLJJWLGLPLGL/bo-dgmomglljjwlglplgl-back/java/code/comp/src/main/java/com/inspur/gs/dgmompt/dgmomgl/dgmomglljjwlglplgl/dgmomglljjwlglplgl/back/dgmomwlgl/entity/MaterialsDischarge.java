package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2023/7/14$
 * @see
 *
 */
//排料库存表
public class MaterialsDischarge {
    private String id;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    private String mompljlbid;
    private String momMaterialQuality;
    private String momSpecifications;
    private String momLength;
    private String momRootNumber;
    private String momIsUse;
    private String momOutsideDiameter;
    private String momWallThickness;
    private String momisextended;
    private String realmaterialquality;
    private String realspecifications;

    public String getRealmaterialquality() {
        return realmaterialquality;
    }

    public void setRealmaterialquality(String realmaterialquality) {
        this.realmaterialquality = realmaterialquality;
    }

    public String getRealspecifications() {
        return realspecifications;
    }

    public void setRealspecifications(String realspecifications) {
        this.realspecifications = realspecifications;
    }

    /**
     * 定额长度
     */
    private BigDecimal momquota2;
    /**
     * 真实材质
     */
    private String momRealMaterialQuality;
    /**
     * 真实规格
     */
    private String momRealSpecifications;
    /**
     * 是否代用(0:否，1: 是)
     */
    private String momIsSubstitute;
    /**
     * 比例
     */
    private String ratio;
    /**
     * 检验编码
     */
    private String mominspectioncode;
    public String getMomisextended() {
        return momisextended;
    }

    public void setMomisextended(String momisextended) {
        this.momisextended = momisextended;
    }

    public String getMomOutsideDiameter() {
        return momOutsideDiameter;
    }

    public void setMomOutsideDiameter(String momOutsideDiameter) {
        this.momOutsideDiameter = momOutsideDiameter;
    }

    public String getMomWallThickness() {
        return momWallThickness;
    }

    public void setMomWallThickness(String momWallThickness) {
        this.momWallThickness = momWallThickness;
    }

    public String getMompljlbid() {
        return mompljlbid;
    }

    public void setMompljlbid(String mompljlbid) {
        this.mompljlbid = mompljlbid;
    }

    public String getMomMaterialQuality() {
        if(momMaterialQuality != null){
            momMaterialQuality = momMaterialQuality.trim();
        }
        return momMaterialQuality;
    }

    public void setMomMaterialQuality(String momMaterialQuality) {
        this.momMaterialQuality = momMaterialQuality;
    }

    public String getMomSpecifications() {
        if(momSpecifications != null){
            momSpecifications = momSpecifications.trim();
        }
        return momSpecifications;
    }

    public void setMomSpecifications(String momSpecifications) {
        this.momSpecifications = momSpecifications;
    }

    public String getMomLength() {
        return momLength;
    }

    public void setMomLength(String momLength) {
        this.momLength = momLength;
    }

    public String getMomRootNumber() {
        return momRootNumber;
    }

    public void setMomRootNumber(String momRootNumber) {
        this.momRootNumber = momRootNumber;
    }

    public String getMomIsUse() {
        return momIsUse;
    }

    public void setMomIsUse(String momIsUse) {
        this.momIsUse = momIsUse;
    }

    public BigDecimal getMomquota2() {
        return momquota2;
    }

    public void setMomquota2(BigDecimal momquota2) {
        this.momquota2 = momquota2;
    }

    public String getMomRealMaterialQuality() {
        if(momRealMaterialQuality != null){
            momRealMaterialQuality = momRealMaterialQuality.trim();
        }
        return momRealMaterialQuality;
    }

    public void setMomRealMaterialQuality(String momRealMaterialQuality) {
        this.momRealMaterialQuality = momRealMaterialQuality;
    }

    public String getMomRealSpecifications() {
        if(momRealSpecifications != null){
            momRealSpecifications = momRealSpecifications.trim();
        }
        return momRealSpecifications;
    }

    public void setMomRealSpecifications(String momRealSpecifications) {
        this.momRealSpecifications = momRealSpecifications;
    }

    public String getMomIsSubstitute() {
        return momIsSubstitute;
    }

    public void setMomIsSubstitute(String momIsSubstitute) {
        this.momIsSubstitute = momIsSubstitute;
    }

    public String getRatio() {
        return ratio;
    }

    public void setRatio(String ratio) {
        this.ratio = ratio;
    }

    public String getMominspectioncode() {
        return mominspectioncode;
    }

    public void setMominspectioncode(String mominspectioncode) {
        this.mominspectioncode = mominspectioncode;
    }
}
