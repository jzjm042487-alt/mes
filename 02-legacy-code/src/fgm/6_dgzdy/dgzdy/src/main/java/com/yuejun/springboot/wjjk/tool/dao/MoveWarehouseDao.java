package com.yuejun.springboot.wjjk.tool.dao;


import io.swagger.annotations.ApiModelProperty;

import java.math.BigDecimal;

public class MoveWarehouseDao {
    @ApiModelProperty("移库明细id")
    private String YKMXID;
    @ApiModelProperty("任务编号")
    private String TASKID;
    @ApiModelProperty("仓库id")
    private String WAREHOUSE;
    @ApiModelProperty("仓库名称")
    private String WAREHOUSENAME;
    @ApiModelProperty("报表id")
    private String REPORTID;
    @ApiModelProperty("物料id")
    private String MATERIALID;
    @ApiModelProperty("物料类型")
    private String MATERIALTYPE;
    @ApiModelProperty("物料名称")
    private String MATERIALNAME;
    @ApiModelProperty("物料编码/图号")
    private String MATERIALCODE;
    @ApiModelProperty("规格")
    private String SPECIFICATION;
    @ApiModelProperty("型号")
    private String MODELNUMBER;
    @ApiModelProperty("单位")
    private String UNIT;
    @ApiModelProperty("移库数量")
    private BigDecimal MOVENUMBER;
    @ApiModelProperty("操作人员id")
    private String USERS;
    @ApiModelProperty("操作人员")
    private String USERNAME;
    @ApiModelProperty("移库时间")
    private String DATATIME;
    @ApiModelProperty("移入库区")
    private String RESERVOIRAREA;
    @ApiModelProperty("移入库区名字")
    private String RESERVOIRAREANAME;
    @ApiModelProperty("移出库区")
    private String RESERVOIRAREAOUT;
    @ApiModelProperty("移出库区名字")
    private String RESERVOIRAREANAMEOUT;
    @ApiModelProperty("移出货位")
    private String FREIGHTSPACEOUT;
    @ApiModelProperty("移出货位名字")
    private String FREIGHTSPACEOUTNAME;
    @ApiModelProperty("移入货位")
    private String FREIGHTSPACEIN;
    @ApiModelProperty("移入货位名字")
    private String FREIGHTSPACENAME;

    public MoveWarehouseDao() {
    }

    public String getYKMXID() {
        return this.YKMXID;
    }

    public void setYKMXID(String YKMXID) {
        this.YKMXID = YKMXID;
    }

    public String getTASKID() {
        return this.TASKID;
    }

    public void setTASKID(String TASKID) {
        this.TASKID = TASKID;
    }

    public String getWAREHOUSE() {
        return this.WAREHOUSE;
    }

    public void setWAREHOUSE(String WAREHOUSE) {
        this.WAREHOUSE = WAREHOUSE;
    }

    public String getWAREHOUSENAME() {
        return this.WAREHOUSENAME;
    }

    public void setWAREHOUSENAME(String WAREHOUSENAME) {
        this.WAREHOUSENAME = WAREHOUSENAME;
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

    public String getMATERIALTYPE() {
        return this.MATERIALTYPE;
    }

    public void setMATERIALTYPE(String MATERIALTYPE) {
        this.MATERIALTYPE = MATERIALTYPE;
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

    public String getSPECIFICATION() {
        return this.SPECIFICATION;
    }

    public void setSPECIFICATION(String SPECIFICATION) {
        this.SPECIFICATION = SPECIFICATION;
    }

    public String getMODELNUMBER() {
        return this.MODELNUMBER;
    }

    public void setMODELNUMBER(String MODELNUMBER) {
        this.MODELNUMBER = MODELNUMBER;
    }

    public String getUNIT() {
        return this.UNIT;
    }

    public void setUNIT(String UNIT) {
        this.UNIT = UNIT;
    }

    public BigDecimal getMOVENUMBER() {
        return this.MOVENUMBER;
    }

    public void setMOVENUMBER(BigDecimal MOVENUMBER) {
        this.MOVENUMBER = MOVENUMBER;
    }

    public String getUSERS() {
        return this.USERS;
    }

    public void setUSERS(String USERS) {
        this.USERS = USERS;
    }

    public String getUSERNAME() {
        return this.USERNAME;
    }

    public void setUSERNAME(String USERNAME) {
        this.USERNAME = USERNAME;
    }

    public String getDATATIME() {
        return this.DATATIME;
    }

    public void setDATATIME(String DATATIME) {
        this.DATATIME = DATATIME;
    }

    public String getRESERVOIRAREA() {
        return this.RESERVOIRAREA;
    }

    public void setRESERVOIRAREA(String RESERVOIRAREA) {
        this.RESERVOIRAREA = RESERVOIRAREA;
    }

    public String getRESERVOIRAREANAME() {
        return this.RESERVOIRAREANAME;
    }

    public void setRESERVOIRAREANAME(String RESERVOIRAREANAME) {
        this.RESERVOIRAREANAME = RESERVOIRAREANAME;
    }

    public String getRESERVOIRAREAOUT() {
        return this.RESERVOIRAREAOUT;
    }

    public void setRESERVOIRAREAOUT(String RESERVOIRAREAOUT) {
        this.RESERVOIRAREAOUT = RESERVOIRAREAOUT;
    }

    public String getRESERVOIRAREANAMEOUT() {
        return this.RESERVOIRAREANAMEOUT;
    }

    public void setRESERVOIRAREANAMEOUT(String RESERVOIRAREANAMEOUT) {
        this.RESERVOIRAREANAMEOUT = RESERVOIRAREANAMEOUT;
    }

    public String getFREIGHTSPACEOUT() {
        return this.FREIGHTSPACEOUT;
    }

    public void setFREIGHTSPACEOUT(String FREIGHTSPACEOUT) {
        this.FREIGHTSPACEOUT = FREIGHTSPACEOUT;
    }

    public String getFREIGHTSPACEOUTNAME() {
        return this.FREIGHTSPACEOUTNAME;
    }

    public void setFREIGHTSPACEOUTNAME(String FREIGHTSPACEOUTNAME) {
        this.FREIGHTSPACEOUTNAME = FREIGHTSPACEOUTNAME;
    }

    public String getFREIGHTSPACEIN() {
        return this.FREIGHTSPACEIN;
    }

    public void setFREIGHTSPACEIN(String FREIGHTSPACEIN) {
        this.FREIGHTSPACEIN = FREIGHTSPACEIN;
    }

    public String getFREIGHTSPACENAME() {
        return this.FREIGHTSPACENAME;
    }

    public void setFREIGHTSPACENAME(String FREIGHTSPACENAME) {
        this.FREIGHTSPACENAME = FREIGHTSPACENAME;
    }
}

