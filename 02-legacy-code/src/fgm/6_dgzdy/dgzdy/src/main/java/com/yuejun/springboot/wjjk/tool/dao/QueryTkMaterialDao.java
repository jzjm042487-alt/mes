package com.yuejun.springboot.wjjk.tool.dao;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel(
        description = "查询退库物料"
)
public class QueryTkMaterialDao {
    @ApiModelProperty("仓库")
    private String MOMWAREHOUSE;
    @ApiModelProperty("货位")
    private String MOMFREIGHTSPACE;
    @ApiModelProperty("库区")
    private String MOMRESERVOIRAREA;

    public QueryTkMaterialDao() {
    }

    public String getMOMWAREHOUSE() {
        return this.MOMWAREHOUSE;
    }

    public void setMOMWAREHOUSE(String MOMWAREHOUSE) {
        this.MOMWAREHOUSE = MOMWAREHOUSE;
    }

    public String getMOMFREIGHTSPACE() {
        return this.MOMFREIGHTSPACE;
    }

    public void setMOMFREIGHTSPACE(String MOMFREIGHTSPACE) {
        this.MOMFREIGHTSPACE = MOMFREIGHTSPACE;
    }

    public String getMOMRESERVOIRAREA() {
        return this.MOMRESERVOIRAREA;
    }

    public void setMOMRESERVOIRAREA(String MOMRESERVOIRAREA) {
        this.MOMRESERVOIRAREA = MOMRESERVOIRAREA;
    }
}
