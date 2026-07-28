package com.yuejun.springboot.wjjk.tool.dao;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.math.BigDecimal;

@ApiModel(
        description = "新增入库明细信息"
)
public class InsertEnterWarehousMxDao {
    @ApiModelProperty("出入库明细Id")
    private String crkmxId;
    @ApiModelProperty("物料ID")
    private String MOMMATERIALID;
    @ApiModelProperty("入库数量")
    private BigDecimal MOMNUMBER;
    @ApiModelProperty("退库数量")
    private BigDecimal MOMRETUTNQUANTITY;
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
    @ApiModelProperty("借出还回数")
    private BigDecimal MOMLENDRETURNNUMBER;
    @ApiModelProperty("借出未还回数")
    private BigDecimal MOMLENDNORETURNNUMBER;
    @ApiModelProperty("预计还回时间")
    private String MOMRETURNTIME;
    @ApiModelProperty("关联单据")
    private String MOMRELEVANCYDOCUMENT;

    public InsertEnterWarehousMxDao() {
    }

    public String getMOMRELEVANCYDOCUMENT() {
        return this.MOMRELEVANCYDOCUMENT;
    }

    public void setMOMRELEVANCYDOCUMENT(String MOMRELEVANCYDOCUMENT) {
        this.MOMRELEVANCYDOCUMENT = MOMRELEVANCYDOCUMENT;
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

    public String getMOMRETURNTIME() {
        return this.MOMRETURNTIME;
    }

    public void setMOMRETURNTIME(String MOMRETURNTIME) {
        this.MOMRETURNTIME = MOMRETURNTIME;
    }

    public BigDecimal getMOMRETUTNQUANTITY() {
        return this.MOMRETUTNQUANTITY;
    }

    public void setMOMRETUTNQUANTITY(BigDecimal MOMRETUTNQUANTITY) {
        this.MOMRETUTNQUANTITY = MOMRETUTNQUANTITY;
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

