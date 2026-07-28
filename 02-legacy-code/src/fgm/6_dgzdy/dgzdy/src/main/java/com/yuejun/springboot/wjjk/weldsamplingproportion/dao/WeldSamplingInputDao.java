package com.yuejun.springboot.wjjk.weldsamplingproportion.dao;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

@ApiModel(
        description = "新增焊缝抽检比例"
)
public class WeldSamplingInputDao {
    @ApiModelProperty("部件类型id")
    private String PARTTYPEID;
    @ApiModelProperty("部件类型")
    private String MOMPARTTYPE;
    @ApiModelProperty("新增焊缝类型id")
    private List<String> ADDMOMWELDTYPE;
    @ApiModelProperty("删除焊缝类型id")
    private List<String> DELECTMOMWELDTYPE;

    public WeldSamplingInputDao() {
    }

    public String getPARTTYPEID() {
        return this.PARTTYPEID;
    }

    public void setPARTTYPEID(String PARTTYPEID) {
        this.PARTTYPEID = PARTTYPEID;
    }

    public String getMOMPARTTYPE() {
        return this.MOMPARTTYPE;
    }

    public void setMOMPARTTYPE(String MOMPARTTYPE) {
        this.MOMPARTTYPE = MOMPARTTYPE;
    }

    public List<String> getADDMOMWELDTYPE() {
        return this.ADDMOMWELDTYPE;
    }

    public void setADDMOMWELDTYPE(List<String> ADDMOMWELDTYPE) {
        this.ADDMOMWELDTYPE = ADDMOMWELDTYPE;
    }

    public List<String> getDELECTMOMWELDTYPE() {
        return this.DELECTMOMWELDTYPE;
    }

    public void setDELECTMOMWELDTYPE(List<String> DELECTMOMWELDTYPE) {
        this.DELECTMOMWELDTYPE = DELECTMOMWELDTYPE;
    }
}

