package com.yuejun.springboot.wjjk.inventoryInquiry.dao;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel(
        description = "库存查询入参"
)
public class PartInputDao {

    @ApiModelProperty("零件名称")
    private String ljmc;
    @ApiModelProperty("零件图号")
    private String ljth;
    @ApiModelProperty("页码")
    private Integer pageNumber;
    @ApiModelProperty("每页条数")
    private Integer pageSize;
    @ApiModelProperty("材质")
    private String cz;
    @ApiModelProperty("仓库名称")
    private String ckmc;

    public String getLjmc() {
        return ljmc;
    }

    public void setLjmc(String ljmc) {
        this.ljmc = ljmc;
    }

    public String getLjth() {
        return ljth;
    }

    public void setLjth(String ljth) {
        this.ljth = ljth;
    }

    public Integer getPageNumber() {
        return pageNumber;
    }

    public void setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public String getCz() {
        return cz;
    }

    public void setCz(String cz) {
        this.cz = cz;
    }

    public String getCkmc() {
        return ckmc;
    }

    public void setCkmc(String ckmc) {
        this.ckmc = ckmc;
    }
}
