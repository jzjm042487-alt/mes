package com.yuejun.springboot.fgmjk.WallThickness;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel(description = "车间信息实体")
public class CjInfo {

    /**
     * 车间ID
     */
    @ApiModelProperty(value = "车间ID", required = false)
    private String ID;

    /**
     * 车间名称
     */
    @ApiModelProperty(value = "车间名称", required = false)
    private String MOMFACTORYNAME;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getMOMFACTORYNAME() {
        return MOMFACTORYNAME;
    }

    public void setMOMFACTORYNAME(String MOMFACTORYNAME) {
        this.MOMFACTORYNAME = MOMFACTORYNAME;
    }
}
