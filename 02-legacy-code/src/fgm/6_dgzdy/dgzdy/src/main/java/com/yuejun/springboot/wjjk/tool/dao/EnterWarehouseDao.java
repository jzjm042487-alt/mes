package com.yuejun.springboot.wjjk.tool.dao;

import io.swagger.annotations.ApiModelProperty;

import java.math.BigDecimal;

public class EnterWarehouseDao {
    @ApiModelProperty("工具工装ID")
    private String ID;
    @ApiModelProperty("工具工装出入库明细ID")
    private String CRKMXID;
    @ApiModelProperty("单据编号")
    private String MOMDOCUMENTCODE;
    @ApiModelProperty("单据时间")
    private String MOMDOCUMENTTIME;
    @ApiModelProperty("仓库id")
    private String MOMENTERWAREHOUSE;
    @ApiModelProperty("仓库名称")
    private String MOMWAREHOUSENAME;
    @ApiModelProperty("单据状态")
    private String MOMDOCUMENTSTATUS;
    @ApiModelProperty("物料ID")
    private String MOMMATERIALID;
    @ApiModelProperty("物料类型")
    private String MOMMATERIALTYPE;
    @ApiModelProperty("物料名称")
    private String MOMMATERIALNAME;
    @ApiModelProperty("物料编码/图号")
    private String MOMMATERIALCODE;
    @ApiModelProperty("入库类型")
    private String MOMENTERWAREHOUSETYPE;
    @ApiModelProperty("规格")
    private String MOMSPECIFICATION;
    @ApiModelProperty("型号")
    private String MOMMODELNUMBER;
    @ApiModelProperty("单位")
    private String MOMUNIT;
    @ApiModelProperty("入库数量")
    private BigDecimal MOMNUMBER;
    @ApiModelProperty("实物库存")
    private BigDecimal MOMACTUALINVENTORY;
    @ApiModelProperty("退库数量")
    private BigDecimal MOMRETUTNQUANTITY;
    @ApiModelProperty("货位id")
    private String MOMFREIGHTSPACE;
    @ApiModelProperty("货位名称")
    private String MOMFREIGHTSPACENAME;
    @ApiModelProperty("库区ID")
    private String MOMRESERVOIRAREA;
    @ApiModelProperty("库区名称")
    private String MOMRESERVOIRAREANAME;
    @ApiModelProperty("经手人id")
    private String MOMOPERATINGPERSONID;
    @ApiModelProperty("经手人")
    private String MOMOPERATINGPERSON;
    @ApiModelProperty("申请人")
    private String MOMAPPLICANTID;
    @ApiModelProperty("申请人")
    private String MOMAPPLICANT;
    @ApiModelProperty("创建人")
    private String MOMCREATEEDIT;
    @ApiModelProperty("入库时间")
    private String MOMTIME;
    @ApiModelProperty("检修时间")
    private String MOMMAINTENANCETIME;
    @ApiModelProperty("备注")
    private String MOMREMARK;
    @ApiModelProperty("单据备注")
    private String MOMDOCUMENREMARK;
    @ApiModelProperty("红冲人员")
    private String MOMREDPUNCHPERSON;
    @ApiModelProperty("红冲时间")
    private String MOMREDPUNCHTIME;
    @ApiModelProperty("是否红冲-0: 未红冲,1: 已红冲,")
    private String MOMREDRUSH;
    @ApiModelProperty("红冲明细id")
    private String MOMFLAG;
    @ApiModelProperty("借出还回数")
    private String MOMLENDRETURNNUMBER;
    @ApiModelProperty("借出未还回数")
    private String MOMLENDNORETURNNUMBER;
    @ApiModelProperty("预计还回时间")
    private String MOMRETURNTIME;
    @ApiModelProperty("生产管理id")
    private String SCGLID;
    @ApiModelProperty("工号")
    private String MOMJOBNUMBER;
    @ApiModelProperty("部件图号")
    private String MOMPARTDRAWINGNUMBER;
    @ApiModelProperty("班组id")
    private String MOMTEAM;
    @ApiModelProperty("班组名称")
    private String MOMTEAMNAME;
    @ApiModelProperty("关联单据")
    private String MOMRELEVANCYDOCUMENT;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getCRKMXID() {
        return CRKMXID;
    }

    public void setCRKMXID(String CRKMXID) {
        this.CRKMXID = CRKMXID;
    }

    public String getMOMDOCUMENTCODE() {
        return MOMDOCUMENTCODE;
    }

    public void setMOMDOCUMENTCODE(String MOMDOCUMENTCODE) {
        this.MOMDOCUMENTCODE = MOMDOCUMENTCODE;
    }

    public String getMOMDOCUMENTTIME() {
        return MOMDOCUMENTTIME;
    }

    public void setMOMDOCUMENTTIME(String MOMDOCUMENTTIME) {
        this.MOMDOCUMENTTIME = MOMDOCUMENTTIME;
    }

    public String getMOMENTERWAREHOUSE() {
        return MOMENTERWAREHOUSE;
    }

    public void setMOMENTERWAREHOUSE(String MOMENTERWAREHOUSE) {
        this.MOMENTERWAREHOUSE = MOMENTERWAREHOUSE;
    }

    public String getMOMWAREHOUSENAME() {
        return MOMWAREHOUSENAME;
    }

    public void setMOMWAREHOUSENAME(String MOMWAREHOUSENAME) {
        this.MOMWAREHOUSENAME = MOMWAREHOUSENAME;
    }

    public String getMOMDOCUMENTSTATUS() {
        return MOMDOCUMENTSTATUS;
    }

    public void setMOMDOCUMENTSTATUS(String MOMDOCUMENTSTATUS) {
        this.MOMDOCUMENTSTATUS = MOMDOCUMENTSTATUS;
    }

    public String getMOMMATERIALID() {
        return MOMMATERIALID;
    }

    public void setMOMMATERIALID(String MOMMATERIALID) {
        this.MOMMATERIALID = MOMMATERIALID;
    }

    public String getMOMMATERIALTYPE() {
        return MOMMATERIALTYPE;
    }

    public void setMOMMATERIALTYPE(String MOMMATERIALTYPE) {
        this.MOMMATERIALTYPE = MOMMATERIALTYPE;
    }

    public String getMOMMATERIALNAME() {
        return MOMMATERIALNAME;
    }

    public void setMOMMATERIALNAME(String MOMMATERIALNAME) {
        this.MOMMATERIALNAME = MOMMATERIALNAME;
    }

    public String getMOMMATERIALCODE() {
        return MOMMATERIALCODE;
    }

    public void setMOMMATERIALCODE(String MOMMATERIALCODE) {
        this.MOMMATERIALCODE = MOMMATERIALCODE;
    }

    public String getMOMENTERWAREHOUSETYPE() {
        return MOMENTERWAREHOUSETYPE;
    }

    public void setMOMENTERWAREHOUSETYPE(String MOMENTERWAREHOUSETYPE) {
        this.MOMENTERWAREHOUSETYPE = MOMENTERWAREHOUSETYPE;
    }

    public String getMOMSPECIFICATION() {
        return MOMSPECIFICATION;
    }

    public void setMOMSPECIFICATION(String MOMSPECIFICATION) {
        this.MOMSPECIFICATION = MOMSPECIFICATION;
    }

    public String getMOMMODELNUMBER() {
        return MOMMODELNUMBER;
    }

    public void setMOMMODELNUMBER(String MOMMODELNUMBER) {
        this.MOMMODELNUMBER = MOMMODELNUMBER;
    }

    public String getMOMUNIT() {
        return MOMUNIT;
    }

    public void setMOMUNIT(String MOMUNIT) {
        this.MOMUNIT = MOMUNIT;
    }

    public BigDecimal getMOMNUMBER() {
        return MOMNUMBER;
    }

    public void setMOMNUMBER(BigDecimal MOMNUMBER) {
        this.MOMNUMBER = MOMNUMBER;
    }

    public BigDecimal getMOMACTUALINVENTORY() {
        return MOMACTUALINVENTORY;
    }

    public void setMOMACTUALINVENTORY(BigDecimal MOMACTUALINVENTORY) {
        this.MOMACTUALINVENTORY = MOMACTUALINVENTORY;
    }

    public BigDecimal getMOMRETUTNQUANTITY() {
        return MOMRETUTNQUANTITY;
    }

    public void setMOMRETUTNQUANTITY(BigDecimal MOMRETUTNQUANTITY) {
        this.MOMRETUTNQUANTITY = MOMRETUTNQUANTITY;
    }

    public String getMOMFREIGHTSPACE() {
        return MOMFREIGHTSPACE;
    }

    public void setMOMFREIGHTSPACE(String MOMFREIGHTSPACE) {
        this.MOMFREIGHTSPACE = MOMFREIGHTSPACE;
    }

    public String getMOMFREIGHTSPACENAME() {
        return MOMFREIGHTSPACENAME;
    }

    public void setMOMFREIGHTSPACENAME(String MOMFREIGHTSPACENAME) {
        this.MOMFREIGHTSPACENAME = MOMFREIGHTSPACENAME;
    }

    public String getMOMRESERVOIRAREA() {
        return MOMRESERVOIRAREA;
    }

    public void setMOMRESERVOIRAREA(String MOMRESERVOIRAREA) {
        this.MOMRESERVOIRAREA = MOMRESERVOIRAREA;
    }

    public String getMOMRESERVOIRAREANAME() {
        return MOMRESERVOIRAREANAME;
    }

    public void setMOMRESERVOIRAREANAME(String MOMRESERVOIRAREANAME) {
        this.MOMRESERVOIRAREANAME = MOMRESERVOIRAREANAME;
    }

    public String getMOMOPERATINGPERSONID() {
        return MOMOPERATINGPERSONID;
    }

    public void setMOMOPERATINGPERSONID(String MOMOPERATINGPERSONID) {
        this.MOMOPERATINGPERSONID = MOMOPERATINGPERSONID;
    }

    public String getMOMOPERATINGPERSON() {
        return MOMOPERATINGPERSON;
    }

    public void setMOMOPERATINGPERSON(String MOMOPERATINGPERSON) {
        this.MOMOPERATINGPERSON = MOMOPERATINGPERSON;
    }

    public String getMOMAPPLICANTID() {
        return MOMAPPLICANTID;
    }

    public void setMOMAPPLICANTID(String MOMAPPLICANTID) {
        this.MOMAPPLICANTID = MOMAPPLICANTID;
    }

    public String getMOMAPPLICANT() {
        return MOMAPPLICANT;
    }

    public void setMOMAPPLICANT(String MOMAPPLICANT) {
        this.MOMAPPLICANT = MOMAPPLICANT;
    }

    public String getMOMCREATEEDIT() {
        return MOMCREATEEDIT;
    }

    public void setMOMCREATEEDIT(String MOMCREATEEDIT) {
        this.MOMCREATEEDIT = MOMCREATEEDIT;
    }

    public String getMOMTIME() {
        return MOMTIME;
    }

    public void setMOMTIME(String MOMTIME) {
        this.MOMTIME = MOMTIME;
    }

    public String getMOMMAINTENANCETIME() {
        return MOMMAINTENANCETIME;
    }

    public void setMOMMAINTENANCETIME(String MOMMAINTENANCETIME) {
        this.MOMMAINTENANCETIME = MOMMAINTENANCETIME;
    }

    public String getMOMREMARK() {
        return MOMREMARK;
    }

    public void setMOMREMARK(String MOMREMARK) {
        this.MOMREMARK = MOMREMARK;
    }

    public String getMOMDOCUMENREMARK() {
        return MOMDOCUMENREMARK;
    }

    public void setMOMDOCUMENREMARK(String MOMDOCUMENREMARK) {
        this.MOMDOCUMENREMARK = MOMDOCUMENREMARK;
    }

    public String getMOMREDPUNCHPERSON() {
        return MOMREDPUNCHPERSON;
    }

    public void setMOMREDPUNCHPERSON(String MOMREDPUNCHPERSON) {
        this.MOMREDPUNCHPERSON = MOMREDPUNCHPERSON;
    }

    public String getMOMREDPUNCHTIME() {
        return MOMREDPUNCHTIME;
    }

    public void setMOMREDPUNCHTIME(String MOMREDPUNCHTIME) {
        this.MOMREDPUNCHTIME = MOMREDPUNCHTIME;
    }

    public String getMOMREDRUSH() {
        return MOMREDRUSH;
    }

    public void setMOMREDRUSH(String MOMREDRUSH) {
        this.MOMREDRUSH = MOMREDRUSH;
    }

    public String getMOMFLAG() {
        return MOMFLAG;
    }

    public void setMOMFLAG(String MOMFLAG) {
        this.MOMFLAG = MOMFLAG;
    }

    public String getMOMLENDRETURNNUMBER() {
        return MOMLENDRETURNNUMBER;
    }

    public void setMOMLENDRETURNNUMBER(String MOMLENDRETURNNUMBER) {
        this.MOMLENDRETURNNUMBER = MOMLENDRETURNNUMBER;
    }

    public String getMOMLENDNORETURNNUMBER() {
        return MOMLENDNORETURNNUMBER;
    }

    public void setMOMLENDNORETURNNUMBER(String MOMLENDNORETURNNUMBER) {
        this.MOMLENDNORETURNNUMBER = MOMLENDNORETURNNUMBER;
    }

    public String getMOMRETURNTIME() {
        return MOMRETURNTIME;
    }

    public void setMOMRETURNTIME(String MOMRETURNTIME) {
        this.MOMRETURNTIME = MOMRETURNTIME;
    }

    public String getSCGLID() {
        return SCGLID;
    }

    public void setSCGLID(String SCGLID) {
        this.SCGLID = SCGLID;
    }

    public String getMOMJOBNUMBER() {
        return MOMJOBNUMBER;
    }

    public void setMOMJOBNUMBER(String MOMJOBNUMBER) {
        this.MOMJOBNUMBER = MOMJOBNUMBER;
    }

    public String getMOMPARTDRAWINGNUMBER() {
        return MOMPARTDRAWINGNUMBER;
    }

    public void setMOMPARTDRAWINGNUMBER(String MOMPARTDRAWINGNUMBER) {
        this.MOMPARTDRAWINGNUMBER = MOMPARTDRAWINGNUMBER;
    }

    public String getMOMTEAM() {
        return MOMTEAM;
    }

    public void setMOMTEAM(String MOMTEAM) {
        this.MOMTEAM = MOMTEAM;
    }

    public String getMOMTEAMNAME() {
        return MOMTEAMNAME;
    }

    public void setMOMTEAMNAME(String MOMTEAMNAME) {
        this.MOMTEAMNAME = MOMTEAMNAME;
    }

    public String getMOMRELEVANCYDOCUMENT() {
        return MOMRELEVANCYDOCUMENT;
    }

    public void setMOMRELEVANCYDOCUMENT(String MOMRELEVANCYDOCUMENT) {
        this.MOMRELEVANCYDOCUMENT = MOMRELEVANCYDOCUMENT;
    }
}
