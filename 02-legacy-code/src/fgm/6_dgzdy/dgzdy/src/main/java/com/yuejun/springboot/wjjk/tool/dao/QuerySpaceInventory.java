package com.yuejun.springboot.wjjk.tool.dao;


import io.swagger.annotations.ApiModelProperty;

public class QuerySpaceInventory {
    @ApiModelProperty("仓库")
    private String warehouse;
    @ApiModelProperty("物料名称")
    private String materialname;
    @ApiModelProperty("物料编码/图号")
    private String materialcode;
    @ApiModelProperty("规格")
    private String specification;
    @ApiModelProperty("型号")
    private String modelnumber;
    @ApiModelProperty("货位")
    private String freightspace;
    @ApiModelProperty("库区")
    private String reservoirarea;
    @ApiModelProperty("状态：0查询货位,1查询检修")
    private String state;
    @ApiModelProperty("页码")
    private Integer pageNumber;
    @ApiModelProperty("条数")
    private Integer pageSize;

    public QuerySpaceInventory() {
    }

    public String getState() {
        return this.state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getWarehouse() {
        return this.warehouse;
    }

    public void setWarehouse(String warehouse) {
        this.warehouse = warehouse;
    }

    public String getMaterialname() {
        return this.materialname;
    }

    public void setMaterialname(String materialname) {
        this.materialname = materialname;
    }

    public String getMaterialcode() {
        return this.materialcode;
    }

    public void setMaterialcode(String materialcode) {
        this.materialcode = materialcode;
    }

    public String getSpecification() {
        return this.specification;
    }

    public void setSpecification(String specification) {
        this.specification = specification;
    }

    public String getModelnumber() {
        return this.modelnumber;
    }

    public void setModelnumber(String modelnumber) {
        this.modelnumber = modelnumber;
    }

    public String getFreightspace() {
        return this.freightspace;
    }

    public void setFreightspace(String freightspace) {
        this.freightspace = freightspace;
    }

    public String getReservoirarea() {
        return this.reservoirarea;
    }

    public void setReservoirarea(String reservoirarea) {
        this.reservoirarea = reservoirarea;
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
}

