package com.yuejun.springboot.wjjk.inventoryInquiry.dao;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel(
        description = "货位库存查询入参"
)
public class SpaceInventoryInputDao {
    @ApiModelProperty("零件名称")
    private String partName;
    @ApiModelProperty("零件图号")
    private String partCode;
    @ApiModelProperty("材质")
    private String material;
    @ApiModelProperty("所属仓库")
    private String owningWarehouse;
    @ApiModelProperty("工号")
    private String jobNumber;
    @ApiModelProperty("部件图号")
    private String unitNumber;
    @ApiModelProperty("零件图号")
    private String partDrawingNumber;
    @ApiModelProperty("货位")
    private String freightLocation;
    @ApiModelProperty("所属库区")
    private String reservoirArea;
    @ApiModelProperty("页码")
    private Integer pageNumber;
    @ApiModelProperty("每页条数")
    private Integer pageSize;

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

    public String getJobNumber() {
        return jobNumber;
    }

    public void setJobNumber(String jobNumber) {
        this.jobNumber = jobNumber;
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

    public String getFreightLocation() {
        return freightLocation;
    }

    public void setFreightLocation(String freightLocation) {
        this.freightLocation = freightLocation;
    }

    public String getReservoirArea() {
        return reservoirArea;
    }

    public void setReservoirArea(String reservoirArea) {
        this.reservoirArea = reservoirArea;
    }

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
}
