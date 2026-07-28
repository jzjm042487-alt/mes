package com.yuejun.springboot.fgmjk.WallThickness;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel(description = "标准工序实体")
public class StandardProcessInfo {


    /**
     * 标准工序ID
     */
    @ApiModelProperty(value = "标准工序ID", required = false)
    private String ID;

    /**
     * 标准工序编码
     */
    @ApiModelProperty(value = "标准工序编码", required = false)
    private String MOMPROCESSCODE;

    /**
     * 标准工序名称
     */
    @ApiModelProperty(value = "标准工序名称", required = false)
    private String MOMPROCESSNAME;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getMOMPROCESSCODE() {
        return MOMPROCESSCODE;
    }

    public void setMOMPROCESSCODE(String MOMPROCESSCODE) {
        this.MOMPROCESSCODE = MOMPROCESSCODE;
    }

    public String getMOMPROCESSNAME() {
        return MOMPROCESSNAME;
    }

    public void setMOMPROCESSNAME(String MOMPROCESSNAME) {
        this.MOMPROCESSNAME = MOMPROCESSNAME;
    }
}
