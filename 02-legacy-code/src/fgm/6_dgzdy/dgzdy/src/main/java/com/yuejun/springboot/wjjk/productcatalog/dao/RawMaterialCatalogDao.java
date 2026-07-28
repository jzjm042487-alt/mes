package com.yuejun.springboot.wjjk.productcatalog.dao;

import java.math.BigDecimal;

public class RawMaterialCatalogDao {
    private String itemNo;
    private String billSource = "MOM";
    private String itemName;
    private BigDecimal itemType;
    private String mrl;
    private String length;
    private String externalDiameter;
    private String thickness;
    private String weight;
    private String jobNum;
    private String partdrawNum;
    private String drawingNum;
    private BigDecimal flagProcessed;
    private String remark;

    public String getItemNo() {
        return itemNo;
    }

    public void setItemNo(String itemNo) {
        this.itemNo = itemNo;
    }

    public String getBillSource() {
        return billSource;
    }

    public void setBillSource(String billSource) {
        this.billSource = billSource;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public BigDecimal getItemType() {
        return itemType;
    }

    public void setItemType(BigDecimal itemType) {
        this.itemType = itemType;
    }

    public String getMrl() {
        return mrl;
    }

    public void setMrl(String mrl) {
        this.mrl = mrl;
    }

    public String getLength() {
        return length;
    }

    public void setLength(String length) {
        this.length = length;
    }

    public String getExternalDiameter() {
        return externalDiameter;
    }

    public void setExternalDiameter(String externalDiameter) {
        this.externalDiameter = externalDiameter;
    }

    public String getThickness() {
        return thickness;
    }

    public void setThickness(String thickness) {
        this.thickness = thickness;
    }

    public String getWeight() {
        return weight;
    }

    public void setWeight(String weight) {
        this.weight = weight;
    }

    public String getJobNum() {
        return jobNum;
    }

    public void setJobNum(String jobNum) {
        this.jobNum = jobNum;
    }

    public String getPartdrawNum() {
        return partdrawNum;
    }

    public void setPartdrawNum(String partdrawNum) {
        this.partdrawNum = partdrawNum;
    }

    public String getDrawingNum() {
        return drawingNum;
    }

    public void setDrawingNum(String drawingNum) {
        this.drawingNum = drawingNum;
    }

    public BigDecimal getFlagProcessed() {
        return flagProcessed;
    }

    public void setFlagProcessed(BigDecimal flagProcessed) {
        this.flagProcessed = flagProcessed;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
}
