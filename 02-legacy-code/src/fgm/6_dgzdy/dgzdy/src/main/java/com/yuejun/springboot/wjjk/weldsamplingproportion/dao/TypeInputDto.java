package com.yuejun.springboot.wjjk.weldsamplingproportion.dao;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel(
        description = "类型查询入参"
)
public class TypeInputDto {
    @ApiModelProperty("部件类型id")
    private String partTypeId;
    @ApiModelProperty("焊缝类型id")
    private String weldTypeId;
    @ApiModelProperty("页码")
    private Integer limitLength;
    @ApiModelProperty("每页条数")
    private Integer startPage;

    public TypeInputDto() {
    }

    public Integer getLimitLength() {
        return this.limitLength;
    }

    public void setLimitLength(Integer limitLength) {
        this.limitLength = limitLength;
    }

    public Integer getStartPage() {
        return this.startPage;
    }

    public void setStartPage(Integer startPage) {
        this.startPage = startPage;
    }

    public String getPartTypeId() {
        return this.partTypeId;
    }

    public void setPartTypeId(String partTypeId) {
        this.partTypeId = partTypeId;
    }

    public String getWeldTypeId() {
        return this.weldTypeId;
    }

    public void setWeldTypeId(String weldTypeId) {
        this.weldTypeId = weldTypeId;
    }
}

