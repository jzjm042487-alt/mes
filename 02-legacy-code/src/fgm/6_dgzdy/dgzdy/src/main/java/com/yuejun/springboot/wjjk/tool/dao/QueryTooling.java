package com.yuejun.springboot.wjjk.tool.dao;


import io.swagger.annotations.ApiModelProperty;

public class QueryTooling {
    private String materialCode;
    private String materialName;
    private String specification;
    private String MOMMATERIALTYPE;
    private String MOMMODELNUMBER;
    private String MOMTYPE;
    @ApiModelProperty("页码")
    private Integer pageNumber;
    @ApiModelProperty("每页条数")
    private Integer pageSize;

    public QueryTooling() {
    }

    public String getMOMMATERIALTYPE() {
        return this.MOMMATERIALTYPE;
    }

    public void setMOMMATERIALTYPE(String MOMMATERIALTYPE) {
        this.MOMMATERIALTYPE = MOMMATERIALTYPE;
    }

    public String getMOMMODELNUMBER() {
        return this.MOMMODELNUMBER;
    }

    public void setMOMMODELNUMBER(String MOMMODELNUMBER) {
        this.MOMMODELNUMBER = MOMMODELNUMBER;
    }

    public String getMOMTYPE() {
        return this.MOMTYPE;
    }

    public void setMOMTYPE(String MOMTYPE) {
        this.MOMTYPE = MOMTYPE;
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

    public String getMaterialCode() {
        return this.materialCode;
    }

    public void setMaterialCode(String materialCode) {
        this.materialCode = materialCode;
    }

    public String getMaterialName() {
        return this.materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public String getSpecification() {
        return this.specification;
    }

    public void setSpecification(String specification) {
        this.specification = specification;
    }
}

