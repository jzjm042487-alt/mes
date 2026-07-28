package com.yuejun.springboot.wjjk.inventoryInquiry.dao;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel("零件清单库存查询入参")
public class PartsListInventoryInputDao {
    @ApiModelProperty("页码")
    private Integer pageNumber;
    @ApiModelProperty("每页条数")
    private Integer pageSize;
    @ApiModelProperty("零件Id")
    private String partId;
    @ApiModelProperty("零件名称")
    private String partName;
    @ApiModelProperty("零件图号")
    private String partCode;
    @ApiModelProperty("材质")
    private String material;
    @ApiModelProperty("仓库Id")
    private String warehouseId;
    @ApiModelProperty("所属仓库")
    private String owningWarehouse;
    @ApiModelProperty("工号")
    private String number;
    @ApiModelProperty("部件图号")
    private String unitNumber;
    @ApiModelProperty("生产计划Id")
    private String scjhId;
    @ApiModelProperty("零件图号")
    private String partDrawingNumber;

    public Integer getPageNumber() {
        return pageNumber;
    }

    public void setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public String getPartId() {
        return partId;
    }

    public void setPartId(String partId) {
        this.partId = partId;
    }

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

    public String getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(String warehouseId) {
        this.warehouseId = warehouseId;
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

    public String getScjhId() {
        return scjhId;
    }

    public void setScjhId(String scjhId) {
        this.scjhId = scjhId;
    }

    public String getPartDrawingNumber() {
        return partDrawingNumber;
    }

    public void setPartDrawingNumber(String partDrawingNumber) {
        this.partDrawingNumber = partDrawingNumber;
    }
}
