package com.yuejun.springboot.wjjk.tool.dao;


import io.swagger.annotations.ApiModelProperty;

public class QueryLendWarehouseDao {
    @ApiModelProperty("单据编号")
    private String documentCode;
    @ApiModelProperty("单据开始时间")
    private String documentOnTime;
    @ApiModelProperty("单据结束时间")
    private String documentOffTime;
    @ApiModelProperty("仓库")
    private String warehouse;
    @ApiModelProperty("单据状态")
    private String documentStatus;
    @ApiModelProperty("入库类型")
    private String warehouseType;
    @ApiModelProperty("物料名称")
    private String materialName;
    @ApiModelProperty("物料编码/图号")
    private String materialCode;
    @ApiModelProperty("申请人")
    private String applicant;
    @ApiModelProperty("经手人")
    private String operatingPerson;
    @ApiModelProperty("所属班组")
    private String team;
    @ApiModelProperty("规格")
    private String specification;
    @ApiModelProperty("页码")
    private Integer pageNumber;
    @ApiModelProperty("条数")
    private Integer pageSize;

    public QueryLendWarehouseDao() {
    }

    public String getWarehouseType() {
        return this.warehouseType;
    }

    public void setWarehouseType(String warehouseType) {
        this.warehouseType = warehouseType;
    }

    public String getOperatingPerson() {
        return this.operatingPerson;
    }

    public void setOperatingPerson(String operatingPerson) {
        this.operatingPerson = operatingPerson;
    }

    public String getSpecification() {
        return this.specification;
    }

    public void setSpecification(String specification) {
        this.specification = specification;
    }

    public String getTeam() {
        return this.team;
    }

    public void setTeam(String team) {
        this.team = team;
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

    public String getWarehouse() {
        return this.warehouse;
    }

    public void setWarehouse(String warehouse) {
        this.warehouse = warehouse;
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

    public String getApplicant() {
        return this.applicant;
    }

    public void setApplicant(String applicant) {
        this.applicant = applicant;
    }
}

