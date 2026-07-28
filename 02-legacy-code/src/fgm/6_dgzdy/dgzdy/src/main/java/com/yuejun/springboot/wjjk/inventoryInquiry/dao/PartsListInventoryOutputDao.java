package com.yuejun.springboot.wjjk.inventoryInquiry.dao;

import io.swagger.annotations.ApiModel;

@ApiModel(
        description = "零件清单库存查询出参"
)
public class PartsListInventoryOutputDao {

    private String partName;
    private String partCode;
    private String material;
    private String owningWarehouse;
    private String number;
    private String unitNumber;
    private String partDrawingNumber;

    public String getPartName() {
        return partName;
    }

    public void setPartName(String partName) {
        this.partName = partName;
    }

    public String getPartCode() {
        return partCode;
    }

    public void setPartCode(String partCode) {
        this.partCode = partCode;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getOwningWarehouse() {
        return owningWarehouse;
    }

    public void setOwningWarehouse(String owningWarehouse) {
        this.owningWarehouse = owningWarehouse;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getUnitNumber() {
        return unitNumber;
    }

    public void setUnitNumber(String unitNumber) {
        this.unitNumber = unitNumber;
    }

    public String getPartDrawingNumber() {
        return partDrawingNumber;
    }

    public void setPartDrawingNumber(String partDrawingNumber) {
        this.partDrawingNumber = partDrawingNumber;
    }
}
