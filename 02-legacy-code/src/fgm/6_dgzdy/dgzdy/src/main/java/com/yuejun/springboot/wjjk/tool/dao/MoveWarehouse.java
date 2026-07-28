package com.yuejun.springboot.wjjk.tool.dao;


import io.swagger.annotations.ApiModelProperty;

import java.math.BigDecimal;
import java.util.Date;

public class MoveWarehouse {
    @ApiModelProperty("任务编号")
    private String TASKID;
    @ApiModelProperty("仓库id")
    private String WAREHOUSEID;
    @ApiModelProperty("报表id")
    private String REPORTID;
    @ApiModelProperty("物料id")
    private String MATERIALID;
    @ApiModelProperty("操作人员")
    private String HANDLEDBY;
    @ApiModelProperty("移库时间")
    private Date DATATIME;
    @ApiModelProperty("移入库区")
    private String RESERVOIRAREAIN;
    @ApiModelProperty("移出库区")
    private String RESERVOIRAREAOUT;
    @ApiModelProperty("移入货位")
    private String FREIGHTSPACEIN;
    @ApiModelProperty("移出货位")
    private String FREIGHTSPACEOUT;
    @ApiModelProperty("移库数量")
    private BigDecimal MOVENUMBER;

    public MoveWarehouse() {
    }

    public String getTASKID() {
        return this.TASKID;
    }

    public void setTASKID(String TASKID) {
        this.TASKID = TASKID;
    }

    public String getWAREHOUSEID() {
        return this.WAREHOUSEID;
    }

    public void setWAREHOUSEID(String WAREHOUSEID) {
        this.WAREHOUSEID = WAREHOUSEID;
    }

    public String getREPORTID() {
        return this.REPORTID;
    }

    public void setREPORTID(String REPORTID) {
        this.REPORTID = REPORTID;
    }

    public String getMATERIALID() {
        return this.MATERIALID;
    }

    public void setMATERIALID(String MATERIALID) {
        this.MATERIALID = MATERIALID;
    }

    public String getHANDLEDBY() {
        return this.HANDLEDBY;
    }

    public void setHANDLEDBY(String HANDLEDBY) {
        this.HANDLEDBY = HANDLEDBY;
    }

    public Date getDATATIME() {
        return this.DATATIME;
    }

    public void setDATATIME(Date DATATIME) {
        this.DATATIME = DATATIME;
    }

    public String getRESERVOIRAREAIN() {
        return this.RESERVOIRAREAIN;
    }

    public void setRESERVOIRAREAIN(String RESERVOIRAREAIN) {
        this.RESERVOIRAREAIN = RESERVOIRAREAIN;
    }

    public String getRESERVOIRAREAOUT() {
        return this.RESERVOIRAREAOUT;
    }

    public void setRESERVOIRAREAOUT(String RESERVOIRAREAOUT) {
        this.RESERVOIRAREAOUT = RESERVOIRAREAOUT;
    }

    public String getFREIGHTSPACEIN() {
        return this.FREIGHTSPACEIN;
    }

    public void setFREIGHTSPACEIN(String FREIGHTSPACEIN) {
        this.FREIGHTSPACEIN = FREIGHTSPACEIN;
    }

    public String getFREIGHTSPACEOUT() {
        return this.FREIGHTSPACEOUT;
    }

    public void setFREIGHTSPACEOUT(String FREIGHTSPACEOUT) {
        this.FREIGHTSPACEOUT = FREIGHTSPACEOUT;
    }

    public BigDecimal getMOVENUMBER() {
        return this.MOVENUMBER;
    }

    public void setMOVENUMBER(BigDecimal NUMBER) {
        this.MOVENUMBER = NUMBER;
    }
}

