package com.yuejun.springboot.wjjk.tool.dao;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

@ApiModel(
        description = "删除出入库明细入参"
)
public class DeleteEnterWarehouseDao {
    @ApiModelProperty("出入库明细Id")
    private List<String> idList;
    @ApiModelProperty("出入库Id")
    private String crkId;

    public DeleteEnterWarehouseDao() {
    }

    public List<String> getIdList() {
        return this.idList;
    }

    public void setIdList(List<String> idList) {
        this.idList = idList;
    }

    public String getCrkId() {
        return this.crkId;
    }

    public void setCrkId(String crkId) {
        this.crkId = crkId;
    }
}