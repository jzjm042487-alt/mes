package com.yuejun.springboot.fgmjk.WallThickness;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel(description = "部件类型实体")
public class PartTypeInfo {

    /**
     * 部件ID
     */
    @ApiModelProperty(value = "部件ID", required = false)
    private String ID;
    /**
     * 部件类型名称
     */
    @ApiModelProperty(value = "部件类型名称", required = false)
    private String MOMPARTTYPE;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getMOMPARTTYPE() {
        return MOMPARTTYPE;
    }

    public void setMOMPARTTYPE(String MOMPARTTYPE) {
        this.MOMPARTTYPE = MOMPARTTYPE;
    }
}
