package com.yuejun.springboot.fgmjk.WallThickness;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel(description = "材质信息实体")
public class MaterialInfo {

    /**
     * 材质名称
     */
    @ApiModelProperty(value = "材质名称", required = false)
    private String MOMMATERIAL;

    public String getMOMMATERIAL() {
        return MOMMATERIAL;
    }

    public void setMOMMATERIAL(String MOMMATERIAL) {
        this.MOMMATERIAL = MOMMATERIAL;
    }
}
