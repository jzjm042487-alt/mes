package com.yuejun.springboot.wjjk.tool.dao;


import io.swagger.annotations.ApiModelProperty;

public class QueryOutWarehouseDao {
    @ApiModelProperty("单据编号")
    private String documentCode;
    @ApiModelProperty("单据开始时间")
    private String documentOnTime;
    @ApiModelProperty("单据结束时间")
    private String documentOffTime;
    @ApiModelProperty("出库仓库")
    private String outWarehouse;
    @ApiModelProperty("单据状态")
    private String documentStatus;
    @ApiModelProperty("物料名称")
    private String materialName;
    @ApiModelProperty("物料编码/图号")
    private String materialCode;
    @ApiModelProperty("工号")
    private String jobNumber;
    @ApiModelProperty("部件图号")
    private String partDrawingNumber;
    @ApiModelProperty("申请人")
    private String applicant;
    @ApiModelProperty("所属班组")
    private String team;
    @ApiModelProperty("页码")
    private Integer pageNumber;
    @ApiModelProperty("条数")
    private Integer pageSize;

    public QueryOutWarehouseDao() {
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

    public String getOutWarehouse() {
        return this.outWarehouse;
    }

    public void setOutWarehouse(String outWarehouse) {
        this.outWarehouse = outWarehouse;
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

    public String getJobNumber() {
        return this.jobNumber;
    }

    public void setJobNumber(String jobNumber) {
        this.jobNumber = jobNumber;
    }

    public String getPartDrawingNumber() {
        return this.partDrawingNumber;
    }

    public void setPartDrawingNumber(String partDrawingNumber) {
        this.partDrawingNumber = partDrawingNumber;
    }

    public String getApplicant() {
        return this.applicant;
    }

    public void setApplicant(String applicant) {
        this.applicant = applicant;
    }
}

