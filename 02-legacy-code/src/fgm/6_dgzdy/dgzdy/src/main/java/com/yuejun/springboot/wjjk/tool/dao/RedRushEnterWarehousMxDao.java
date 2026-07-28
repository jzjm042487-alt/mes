package com.yuejun.springboot.wjjk.tool.dao;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.math.BigDecimal;

@ApiModel(
        description = "红冲入库明细信息dao"
)
public class RedRushEnterWarehousMxDao {
    @ApiModelProperty("出入库Id")
    private String crkId;
    @ApiModelProperty("仓库Id")
    private String warehouse;
    @ApiModelProperty("出入库明细Id")
    private String crkmxId;
    @ApiModelProperty("物料ID")
    private String MOMMATERIALID;
    @ApiModelProperty("入库数量")
    private BigDecimal MOMNUMBER;
    @ApiModelProperty("入库货位")
    private String MOMFREIGHTSPACE;
    @ApiModelProperty("入库库区")
    private String MOMRESERVOIRAREA;
    @ApiModelProperty("经手人")
    private String MOMOPERATINGPERSON;
    @ApiModelProperty("入库时间")
    private String MOMTIME;
    @ApiModelProperty("检修时间")
    private String MOMMAINTENANCETIME;
    @ApiModelProperty("备注")
    private String MOMREMARK;
    @ApiModelProperty("退库数量")
    private BigDecimal MOMRETUTNQUANTITY;

    public RedRushEnterWarehousMxDao() {
    }

    public BigDecimal getMOMRETUTNQUANTITY() {
        return this.MOMRETUTNQUANTITY;
    }

    public void setMOMRETUTNQUANTITY(BigDecimal MOMRETUTNQUANTITY) {
        this.MOMRETUTNQUANTITY = MOMRETUTNQUANTITY;
    }

    public String getWarehouse() {
        return this.warehouse;
    }

    public void setWarehouse(String warehouse) {
        this.warehouse = warehouse;
    }

    public String getCrkId() {
        return this.crkId;
    }

    public void setCrkId(String crkId) {
        this.crkId = crkId;
    }

    public String getCrkmxId() {
        return this.crkmxId;
    }

    public void setCrkmxId(String crkmxId) {
        this.crkmxId = crkmxId;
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

    public String getMOMOPERATINGPERSON() {
        return this.MOMOPERATINGPERSON;
    }

    public void setMOMOPERATINGPERSON(String MOMOPERATINGPERSON) {
        this.MOMOPERATINGPERSON = MOMOPERATINGPERSON;
    }

    public String getMOMTIME() {
        return this.MOMTIME;
    }

    public void setMOMTIME(String MOMTIME) {
        this.MOMTIME = MOMTIME;
    }

    public String getMOMMAINTENANCETIME() {
        return this.MOMMAINTENANCETIME;
    }

    public void setMOMMAINTENANCETIME(String MOMMAINTENANCETIME) {
        this.MOMMAINTENANCETIME = MOMMAINTENANCETIME;
    }

    public String getMOMREMARK() {
        return this.MOMREMARK;
    }

    public void setMOMREMARK(String MOMREMARK) {
        this.MOMREMARK = MOMREMARK;
    }
}

