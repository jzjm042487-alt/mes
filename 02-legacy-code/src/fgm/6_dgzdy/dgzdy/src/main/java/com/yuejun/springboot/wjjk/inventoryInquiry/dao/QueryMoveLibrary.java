package com.yuejun.springboot.wjjk.inventoryInquiry.dao;


import io.swagger.annotations.ApiModelProperty;

public class QueryMoveLibrary {
    @ApiModelProperty("任务编号")
    private String MOMTASKID;
    @ApiModelProperty("仓库名称")
    private String MOMWAREHOUSENAME;
    @ApiModelProperty("操作人员")
    private String MOMHANDLEDBY;
    @ApiModelProperty("开始时间")
    private String KSSJ;
    @ApiModelProperty("结束时间")
    private String JSSJ;
    @ApiModelProperty("工号")
    private String MOMJOBNUMBER;
    @ApiModelProperty("部件图号")
    private String mompartsdrawingnumber;
    @ApiModelProperty("零件编号")
    private String COMPCODE;
    @ApiModelProperty("零件图号")
    private String DRAWING;
    @ApiModelProperty("页码")
    private Integer pageNumber;
    @ApiModelProperty("每页条数")
    private Integer pageSize;

    public String getMOMTASKID() {
        return MOMTASKID;
    }

    public void setMOMTASKID(String MOMTASKID) {
        this.MOMTASKID = MOMTASKID;
    }

    public String getMOMWAREHOUSENAME() {
        return MOMWAREHOUSENAME;
    }

    public void setMOMWAREHOUSENAME(String MOMWAREHOUSENAME) {
        this.MOMWAREHOUSENAME = MOMWAREHOUSENAME;
    }

    public String getMOMHANDLEDBY() {
        return MOMHANDLEDBY;
    }

    public void setMOMHANDLEDBY(String MOMHANDLEDBY) {
        this.MOMHANDLEDBY = MOMHANDLEDBY;
    }

    public String getKSSJ() {
        return KSSJ;
    }

    public void setKSSJ(String KSSJ) {
        this.KSSJ = KSSJ;
    }

    public String getJSSJ() {
        return JSSJ;
    }

    public void setJSSJ(String JSSJ) {
        this.JSSJ = JSSJ;
    }

    public String getMOMJOBNUMBER() {
        return MOMJOBNUMBER;
    }

    public void setMOMJOBNUMBER(String MOMJOBNUMBER) {
        this.MOMJOBNUMBER = MOMJOBNUMBER;
    }

    public String getMompartsdrawingnumber() {
        return mompartsdrawingnumber;
    }

    public void setMompartsdrawingnumber(String mompartsdrawingnumber) {
        this.mompartsdrawingnumber = mompartsdrawingnumber;
    }

    public String getCOMPCODE() {
        return COMPCODE;
    }

    public void setCOMPCODE(String COMPCODE) {
        this.COMPCODE = COMPCODE;
    }

    public String getDRAWING() {
        return DRAWING;
    }

    public void setDRAWING(String DRAWING) {
        this.DRAWING = DRAWING;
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
}
