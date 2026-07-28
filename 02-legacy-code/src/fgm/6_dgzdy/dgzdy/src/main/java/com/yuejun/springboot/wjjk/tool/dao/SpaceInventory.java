package com.yuejun.springboot.wjjk.tool.dao;


import io.swagger.annotations.ApiModelProperty;

import java.math.BigDecimal;

public class SpaceInventory {
    @ApiModelProperty("工具工装报表ID")
    private String REPORTID;
    @ApiModelProperty("仓库id")
    private String WAREHOUSE;
    @ApiModelProperty("仓库名称")
    private String WAREHOUSENAME;
    @ApiModelProperty("物料ID")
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
    @ApiModelProperty("实物库存")
    private BigDecimal ACTUALINVENTORY;
    @ApiModelProperty("可用库存")
    private BigDecimal CURRENTINVENTORY;
    @ApiModelProperty("维修库存")
    private BigDecimal REPAIRINVENTORY = new BigDecimal("0");
    @ApiModelProperty("库存下限")
    private BigDecimal INVENTORYFLOOR;
    @ApiModelProperty("补货数量")
    private BigDecimal REPLENISHMENTQUANTITY;
    @ApiModelProperty("货位id")
    private String FREIGHTSPACE;
    @ApiModelProperty("货位名称")
    private String FREIGHTSPACENAME;
    @ApiModelProperty("库区ID")
    private String RESERVOIRAREA;
    @ApiModelProperty("库区名称")
    private String RESERVOIRAREANAME;
    @ApiModelProperty("检修时间")
    private String TIMES;

    public SpaceInventory() {
    }

    public BigDecimal getINVENTORYFLOOR() {
        return this.INVENTORYFLOOR;
    }

    public BigDecimal getREPLENISHMENTQUANTITY() {
        return this.REPLENISHMENTQUANTITY;
    }

    public void setREPLENISHMENTQUANTITY(BigDecimal REPLENISHMENTQUANTITY) {
        this.REPLENISHMENTQUANTITY = REPLENISHMENTQUANTITY;
    }

    public void setINVENTORYFLOOR(BigDecimal INVENTORYFLOOR) {
        this.INVENTORYFLOOR = INVENTORYFLOOR;
    }

    public BigDecimal getREPAIRINVENTORY() {
        return this.REPAIRINVENTORY;
    }

    public void setREPAIRINVENTORY(BigDecimal REPAIRINVENTORY) {
        this.REPAIRINVENTORY = REPAIRINVENTORY;
    }

    public BigDecimal getCURRENTINVENTORY() {
        return this.CURRENTINVENTORY;
    }

    public void setCURRENTINVENTORY(BigDecimal CURRENTINVENTORY) {
        this.CURRENTINVENTORY = CURRENTINVENTORY;
    }

    public String getTIMES() {
        return this.TIMES;
    }

    public void setTIMES(String TIMES) {
        this.TIMES = TIMES;
    }

    public String getREPORTID() {
        return this.REPORTID;
    }

    public void setREPORTID(String REPORTID) {
        this.REPORTID = REPORTID;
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

    public BigDecimal getACTUALINVENTORY() {
        return this.ACTUALINVENTORY;
    }

    public void setACTUALINVENTORY(BigDecimal ACTUALINVENTORY) {
        this.ACTUALINVENTORY = ACTUALINVENTORY;
    }

    public String getFREIGHTSPACE() {
        return this.FREIGHTSPACE;
    }

    public void setFREIGHTSPACE(String FREIGHTSPACE) {
        this.FREIGHTSPACE = FREIGHTSPACE;
    }

    public String getFREIGHTSPACENAME() {
        return this.FREIGHTSPACENAME;
    }

    public void setFREIGHTSPACENAME(String FREIGHTSPACENAME) {
        this.FREIGHTSPACENAME = FREIGHTSPACENAME;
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
}

