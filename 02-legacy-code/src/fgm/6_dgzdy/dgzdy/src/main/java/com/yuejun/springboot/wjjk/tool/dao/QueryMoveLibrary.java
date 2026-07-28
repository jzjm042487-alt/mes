package com.yuejun.springboot.wjjk.tool.dao;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel(
        description = "查询移库明细入参"
)
public class QueryMoveLibrary {
    @ApiModelProperty("任务编号")
    private String TASKID;
    @ApiModelProperty("仓库名称")
    private String WAREHOUSENAME;
    @ApiModelProperty("物料名称")
    private String MATERIALNAME;
    @ApiModelProperty("物料编码/图号")
    private String MATERIALCODE;
    @ApiModelProperty("操作人员")
    private String username;
    @ApiModelProperty("开始时间")
    private String starttime;
    @ApiModelProperty("结束时间")
    private String endtime;
    @ApiModelProperty("页码")
    private Integer pageNumber;
    @ApiModelProperty("每页条数")
    private Integer pageSize;

    public QueryMoveLibrary() {
    }

    public String getTASKID() {
        return this.TASKID;
    }

    public void setTASKID(String TASKID) {
        this.TASKID = TASKID;
    }

    public String getWAREHOUSENAME() {
        return this.WAREHOUSENAME;
    }

    public void setWAREHOUSENAME(String WAREHOUSENAME) {
        this.WAREHOUSENAME = WAREHOUSENAME;
    }

    public String getMATERIALNAME() {
        return this.MATERIALNAME;
    }

    public void setMATERIALNAME(String MATERIALNAME) {
        this.MATERIALNAME = MATERIALNAME;
    }

    public String getMATERIALCODE() {
        return this.MATERIALCODE;
    }

    public void setMATERIALCODE(String MATERIALCODE) {
        this.MATERIALCODE = MATERIALCODE;
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getStarttime() {
        return this.starttime;
    }

    public void setStarttime(String starttime) {
        this.starttime = starttime;
    }

    public String getEndtime() {
        return this.endtime;
    }

    public void setEndtime(String endtime) {
        this.endtime = endtime;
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

