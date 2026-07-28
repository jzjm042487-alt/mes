package com.yuejun.springboot.wjjk.tool.dao;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel(
        description = "货位查询入参"
)
public class QueryFreightSpace {
    @ApiModelProperty("仓库id")
    private String ckId;
    @ApiModelProperty("物料id")
    private String wlId;
    @ApiModelProperty("0：查询入库货位，1：查询出库货位，2：退库 借出 货位")
    private String state;

    public QueryFreightSpace() {
    }

    public String getWlId() {
        return this.wlId;
    }

    public void setWlId(String wlId) {
        this.wlId = wlId;
    }

    public String getCkId() {
        return this.ckId;
    }

    public void setCkId(String ckId) {
        this.ckId = ckId;
    }

    public String getState() {
        return this.state;
    }

    public void setState(String state) {
        this.state = state;
    }
}
