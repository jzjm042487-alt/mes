package com.yuejun.springboot.wjjk.tool.dao;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel(
        description = "查询仓库货位"
)
public class QueryWarehouseSpace {
    @ApiModelProperty("仓库id")
    private String WAREHOUSE;
    @ApiModelProperty("仓库名称")
    private String WAREHOUSENAME;
    @ApiModelProperty("货位id")
    private String FREIGHTSPACE;
    @ApiModelProperty("货位名称")
    private String FREIGHTSPACENAME;
    @ApiModelProperty("库区ID")
    private String RESERVOIRAREA;
    @ApiModelProperty("库区名称")
    private String RESERVOIRAREANAME;

    public QueryWarehouseSpace() {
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

