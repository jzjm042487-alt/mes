package com.yuejun.springboot.fgmjk.WallThickness;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;

@ApiModel(description = "仪器配置信息实体")
public class YqPzInfo {

    @ApiModelProperty(value = "主键ID", required = false)
    private String ID;

    @ApiModelProperty(value = "检测仪器编码", required = false)
    private String TESTINGINSTRUMCODE;

    @ApiModelProperty(value = "有效期", required = false)
    private Date VALIDITYPERIOD;

    @ApiModelProperty(value = "有效期(字符串格式)", required = false)
    private String VALIDITYPERIOD2;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getTESTINGINSTRUMCODE() {
        return TESTINGINSTRUMCODE;
    }

    public void setTESTINGINSTRUMCODE(String TESTINGINSTRUMCODE) {
        this.TESTINGINSTRUMCODE = TESTINGINSTRUMCODE;
    }

    public Date getVALIDITYPERIOD() {
        return VALIDITYPERIOD;
    }

    public void setVALIDITYPERIOD(Date VALIDITYPERIOD) {
        this.VALIDITYPERIOD = VALIDITYPERIOD;
    }

    public String getVALIDITYPERIOD2() {
        return VALIDITYPERIOD2;
    }

    public void setVALIDITYPERIOD2(String VALIDITYPERIOD2) {
        this.VALIDITYPERIOD2 = VALIDITYPERIOD2;
    }
}
