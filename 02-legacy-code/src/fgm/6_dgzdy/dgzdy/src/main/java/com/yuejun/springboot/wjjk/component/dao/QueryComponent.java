package com.yuejun.springboot.wjjk.component.dao;

import io.swagger.annotations.ApiModelProperty;

public class QueryComponent {

    @ApiModelProperty("部件代号")
    private String SSBJDH;
    @ApiModelProperty("部件版本")
    private String SSBJBB;
    @ApiModelProperty("零件图号")
    private String DRAWING;
    @ApiModelProperty("零件名称")
    private String COMPNAME;

    public String getSSBJDH() {
        return SSBJDH;
    }

    public void setSSBJDH(String SSBJDH) {
        this.SSBJDH = SSBJDH;
    }

    public String getSSBJBB() {
        return SSBJBB;
    }

    public void setSSBJBB(String SSBJBB) {
        this.SSBJBB = SSBJBB;
    }

    public String getDRAWING() {
        return DRAWING;
    }

    public void setDRAWING(String DRAWING) {
        this.DRAWING = DRAWING;
    }

    public String getCOMPNAME() {
        return COMPNAME;
    }

    public void setCOMPNAME(String COMPNAME) {
        this.COMPNAME = COMPNAME;
    }
}
