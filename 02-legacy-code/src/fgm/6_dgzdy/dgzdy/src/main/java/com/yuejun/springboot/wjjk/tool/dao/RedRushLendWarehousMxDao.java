package com.yuejun.springboot.wjjk.tool.dao;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.math.BigDecimal;

@ApiModel(
        description = "红冲借出明细信息dao"
)
public class RedRushLendWarehousMxDao {
    @ApiModelProperty("出入库Id")
    private String crkid;
    @ApiModelProperty("仓库Id")
    private String warehouse;
    @ApiModelProperty("出入库明细Id")
    private String crkmxid;
    @ApiModelProperty("物料ID")
    private String MOMMATERIALID;
    @ApiModelProperty("数量")
    private BigDecimal MOMNUMBER;
    @ApiModelProperty("货位")
    private String MOMFREIGHTSPACE;
    @ApiModelProperty("库区")
    private String MOMRESERVOIRAREA;
    @ApiModelProperty("入库时间")
    private String MOMTIME;
    @ApiModelProperty("预计还回时间")
    private String MOMRETURNTIME;
    @ApiModelProperty("备注")
    private String MOMREMARK;
    @ApiModelProperty("借出还回数")
    private BigDecimal MOMLENDRETURNNUMBER;
    @ApiModelProperty("借出未还回数")
    private BigDecimal MOMLENDNORETURNNUMBER;

    public RedRushLendWarehousMxDao() {
    }

    public String getWarehouse() {
        return this.warehouse;
    }

    public void setWarehouse(String warehouse) {
        this.warehouse = warehouse;
    }

    public String getCrkid() {
        return this.crkid;
    }

    public void setCrkid(String crkid) {
        this.crkid = crkid;
    }

    public String getCrkmxid() {
        return this.crkmxid;
    }

    public void setCrkmxid(String crkmxid) {
        this.crkmxid = crkmxid;
    }

    public String getMOMMATERIALID() {
        return this.MOMMATERIALID;
    }

    public void setMOMMATERIALID(String MOMMATERIALID) {
        this.MOMMATERIALID = MOMMATERIALID;
    }

    public BigDecimal getMOMNUMBER() {
        return this.MOMNUMBER;
    }

    public void setMOMNUMBER(BigDecimal MOMNUMBER) {
        this.MOMNUMBER = MOMNUMBER;
    }

    public String getMOMFREIGHTSPACE() {
        return this.MOMFREIGHTSPACE;
    }

    public void setMOMFREIGHTSPACE(String MOMFREIGHTSPACE) {
        this.MOMFREIGHTSPACE = MOMFREIGHTSPACE;
    }

    public String getMOMRESERVOIRAREA() {
        return this.MOMRESERVOIRAREA;
    }

    public void setMOMRESERVOIRAREA(String MOMRESERVOIRAREA) {
        this.MOMRESERVOIRAREA = MOMRESERVOIRAREA;
    }

    public String getMOMTIME() {
        return this.MOMTIME;
    }

    public void setMOMTIME(String MOMTIME) {
        this.MOMTIME = MOMTIME;
    }

    public String getMOMREMARK() {
        return this.MOMREMARK;
    }

    public void setMOMREMARK(String MOMREMARK) {
        this.MOMREMARK = MOMREMARK;
    }

    public String getMOMRETURNTIME() {
        return this.MOMRETURNTIME;
    }

    public void setMOMRETURNTIME(String MOMRETURNTIME) {
        this.MOMRETURNTIME = MOMRETURNTIME;
    }

    public BigDecimal getMOMLENDRETURNNUMBER() {
        return this.MOMLENDRETURNNUMBER;
    }

    public void setMOMLENDRETURNNUMBER(BigDecimal MOMLENDRETURNNUMBER) {
        this.MOMLENDRETURNNUMBER = MOMLENDRETURNNUMBER;
    }

    public BigDecimal getMOMLENDNORETURNNUMBER() {
        return this.MOMLENDNORETURNNUMBER;
    }

    public void setMOMLENDNORETURNNUMBER(BigDecimal MOMLENDNORETURNNUMBER) {
        this.MOMLENDNORETURNNUMBER = MOMLENDNORETURNNUMBER;
    }
}

