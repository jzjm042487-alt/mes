package com.yuejun.springboot.wjjk.tool.dao;


import io.swagger.annotations.ApiModelProperty;

public class QueryEnterWarehouseDao {
    @ApiModelProperty("单据编号")
    private String documentCode;
    @ApiModelProperty("单据开始时间")
    private String documentOnTime;
    @ApiModelProperty("单据结束时间")
    private String documentOffTime;
    @ApiModelProperty("入库仓库")
    private String enterWarehouse;
    @ApiModelProperty("单据状态")
    private String documentStatus;
    @ApiModelProperty("物料名称")
    private String materialName;
    @ApiModelProperty("物料类型")
    private String mommaterialtype;
    @ApiModelProperty("仓库名称")
    private String momwarehousename;
    @ApiModelProperty("物料编码/图号")
    private String materialCode;
    @ApiModelProperty("规格")
    private String specification;
    @ApiModelProperty("型号")
    private String modelNumber;
    @ApiModelProperty("经手人")
    private String operatingPerson;
    @ApiModelProperty("页码")
    private Integer pageNumber;
    @ApiModelProperty("条数")
    private Integer pageSize;

    public QueryEnterWarehouseDao() {
    }

    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public void setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
    }

    public Integer getPageSize() {
        return this.pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public String getDocumentCode() {
        return this.documentCode;
    }

    public String getMommaterialtype() {
        return this.mommaterialtype;
    }

    public void setMommaterialtype(String mommaterialtype) {
        this.mommaterialtype = mommaterialtype;
    }

    public String getMomwarehousename() {
        return this.momwarehousename;
    }

    public void setMomwarehousename(String momwarehousename) {
        this.momwarehousename = momwarehousename;
    }

    public void setDocumentCode(String documentCode) {
        this.documentCode = documentCode;
    }

    public String getDocumentOnTime() {
        return this.documentOnTime;
    }

    public void setDocumentOnTime(String documentOnTime) {
        this.documentOnTime = documentOnTime;
    }

    public String getDocumentOffTime() {
        return this.documentOffTime;
    }

    public void setDocumentOffTime(String documentOffTime) {
        this.documentOffTime = documentOffTime;
    }

    public String getEnterWarehouse() {
        return this.enterWarehouse;
    }

    public void setEnterWarehouse(String enterWarehouse) {
        this.enterWarehouse = enterWarehouse;
    }

    public String getDocumentStatus() {
        return this.documentStatus;
    }

    public void setDocumentStatus(String documentStatus) {
        this.documentStatus = documentStatus;
    }

    public String getMaterialName() {
        return this.materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public String getMaterialCode() {
        return this.materialCode;
    }

    public void setMaterialCode(String materialCode) {
        this.materialCode = materialCode;
    }

    public String getSpecification() {
        return this.specification;
    }

    public void setSpecification(String specification) {
        this.specification = specification;
    }

    public String getModelNumber() {
        return this.modelNumber;
    }

    public void setModelNumber(String modelNumber) {
        this.modelNumber = modelNumber;
    }

    public String getOperatingPerson() {
        return this.operatingPerson;
    }

    public void setOperatingPerson(String operatingPerson) {
        this.operatingPerson = operatingPerson;
    }
}

