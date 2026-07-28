package com.yuejun.springboot.wjjk.tool.dao;


import io.swagger.annotations.ApiModelProperty;

import java.math.BigDecimal;

public class OutWarehouseDao {
    @ApiModelProperty("工具工装出入库id")
    private String ID;
    @ApiModelProperty("单据编号")
    private String MOMDOCUMENTCODE;
    @ApiModelProperty("单据时间")
    private String MOMDOCUMENTTIME;
    @ApiModelProperty("单据状态")
    private String MOMDOCUMENTSTATUS;
    @ApiModelProperty("物料类型")
    private String MOMMATERIALTYPE;
    @ApiModelProperty("物料名称")
    private String MOMMATERIALNAME;
    @ApiModelProperty("物料编码/图号")
    private String MOMMATERIALCODE;
    @ApiModelProperty("出库类型")
    private String MOMENTERWAREHOUSETYPE;
    @ApiModelProperty("规格")
    private String MOMSPECIFICATION;
    @ApiModelProperty("型号")
    private String MOMMODELNUMBER;
    @ApiModelProperty("生产管理id")
    private String SCGLID;
    @ApiModelProperty("工号")
    private String MOMJOBNUMBER;
    @ApiModelProperty("部件图号")
    private String MOMPARTDRAWINGNUMBER;
    @ApiModelProperty("工序名称")
    private String MOMPROCESSNAME;
    @ApiModelProperty("单位")
    private String MOMUNIT;
    @ApiModelProperty("货位id")
    private String MOMFREIGHTSPACE;
    @ApiModelProperty("货位名称")
    private String MOMFREIGHTSPACENAME;
    @ApiModelProperty("库区ID")
    private String MOMRESERVOIRAREA;
    @ApiModelProperty("库区名称")
    private String MOMRESERVOIRAREANAME;
    @ApiModelProperty("申请人")
    private String MOMAPPLICANT;
    @ApiModelProperty("经手人")
    private String MOMOPERATINGPERSON;
    @ApiModelProperty("出库时间")
    private String MOMTIME;
    @ApiModelProperty("备注")
    private String MOMREMARK;
    @ApiModelProperty("红冲人员")
    private String MOMREDPUNCHPERSON;
    @ApiModelProperty("红冲时间")
    private String MOMREDPUNCHTIME;
    @ApiModelProperty("生产计划id")
    private String MOMSCJHID;
    @ApiModelProperty("仓库id")
    private String MOMWAREHOUSEID;
    @ApiModelProperty("仓库名称")
    private String MOMWAREHOUSENAME;
    @ApiModelProperty("入库数量")
    private BigDecimal MOMNUMBER;
    @ApiModelProperty("班组id")
    private String MOMTEAM;
    @ApiModelProperty("班组名称")
    private String MOMTEAMNAME;

    public OutWarehouseDao() {
    }

    public String getMOMFREIGHTSPACENAME() {
        return this.MOMFREIGHTSPACENAME;
    }

    public void setMOMFREIGHTSPACENAME(String MOMFREIGHTSPACENAME) {
        this.MOMFREIGHTSPACENAME = MOMFREIGHTSPACENAME;
    }

    public String getMOMRESERVOIRAREANAME() {
        return this.MOMRESERVOIRAREANAME;
    }

    public void setMOMRESERVOIRAREANAME(String MOMRESERVOIRAREANAME) {
        this.MOMRESERVOIRAREANAME = MOMRESERVOIRAREANAME;
    }

    public String getSCGLID() {
        return this.SCGLID;
    }

    public void setSCGLID(String SCGLID) {
        this.SCGLID = SCGLID;
    }

    public BigDecimal getMOMNUMBER() {
        return this.MOMNUMBER;
    }

    public void setMOMNUMBER(BigDecimal MOMNUMBER) {
        this.MOMNUMBER = MOMNUMBER;
    }

    public String getMOMMODELNUMBER() {
        return this.MOMMODELNUMBER;
    }

    public void setMOMMODELNUMBER(String MOMMODELNUMBER) {
        this.MOMMODELNUMBER = MOMMODELNUMBER;
    }

    public String getMOMMATERIALTYPE() {
        return this.MOMMATERIALTYPE;
    }

    public void setMOMMATERIALTYPE(String MOMMATERIALTYPE) {
        this.MOMMATERIALTYPE = MOMMATERIALTYPE;
    }

    public String getMOMTEAM() {
        return this.MOMTEAM;
    }

    public void setMOMTEAM(String MOMTEAM) {
        this.MOMTEAM = MOMTEAM;
    }

    public String getMOMTEAMNAME() {
        return this.MOMTEAMNAME;
    }

    public void setMOMTEAMNAME(String MOMTEAMNAME) {
        this.MOMTEAMNAME = MOMTEAMNAME;
    }

    public String getMOMWAREHOUSEID() {
        return this.MOMWAREHOUSEID;
    }

    public void setMOMWAREHOUSEID(String MOMWAREHOUSEID) {
        this.MOMWAREHOUSEID = MOMWAREHOUSEID;
    }

    public String getMOMWAREHOUSENAME() {
        return this.MOMWAREHOUSENAME;
    }

    public void setMOMWAREHOUSENAME(String MOMWAREHOUSENAME) {
        this.MOMWAREHOUSENAME = MOMWAREHOUSENAME;
    }

    public String getMOMDOCUMENTCODE() {
        return this.MOMDOCUMENTCODE;
    }

    public void setMOMDOCUMENTCODE(String MOMDOCUMENTCODE) {
        this.MOMDOCUMENTCODE = MOMDOCUMENTCODE;
    }

    public String getMOMDOCUMENTTIME() {
        return this.MOMDOCUMENTTIME;
    }

    public void setMOMDOCUMENTTIME(String MOMDOCUMENTTIME) {
        this.MOMDOCUMENTTIME = MOMDOCUMENTTIME;
    }

    public String getMOMDOCUMENTSTATUS() {
        return this.MOMDOCUMENTSTATUS;
    }

    public void setMOMDOCUMENTSTATUS(String MOMDOCUMENTSTATUS) {
        this.MOMDOCUMENTSTATUS = MOMDOCUMENTSTATUS;
    }

    public String getMOMMATERIALNAME() {
        return this.MOMMATERIALNAME;
    }

    public void setMOMMATERIALNAME(String MOMMATERIALNAME) {
        this.MOMMATERIALNAME = MOMMATERIALNAME;
    }

    public String getMOMMATERIALCODE() {
        return this.MOMMATERIALCODE;
    }

    public void setMOMMATERIALCODE(String MOMMATERIALCODE) {
        this.MOMMATERIALCODE = MOMMATERIALCODE;
    }

    public String getMOMENTERWAREHOUSETYPE() {
        return this.MOMENTERWAREHOUSETYPE;
    }

    public void setMOMENTERWAREHOUSETYPE(String MOMENTERWAREHOUSETYPE) {
        this.MOMENTERWAREHOUSETYPE = MOMENTERWAREHOUSETYPE;
    }

    public String getMOMSPECIFICATION() {
        return this.MOMSPECIFICATION;
    }

    public void setMOMSPECIFICATION(String MOMSPECIFICATION) {
        this.MOMSPECIFICATION = MOMSPECIFICATION;
    }

    public String getMOMJOBNUMBER() {
        return this.MOMJOBNUMBER;
    }

    public void setMOMJOBNUMBER(String MOMJOBNUMBER) {
        this.MOMJOBNUMBER = MOMJOBNUMBER;
    }

    public String getMOMPARTDRAWINGNUMBER() {
        return this.MOMPARTDRAWINGNUMBER;
    }

    public void setMOMPARTDRAWINGNUMBER(String MOMPARTDRAWINGNUMBER) {
        this.MOMPARTDRAWINGNUMBER = MOMPARTDRAWINGNUMBER;
    }

    public String getMOMPROCESSNAME() {
        return this.MOMPROCESSNAME;
    }

    public void setMOMPROCESSNAME(String MOMPROCESSNAME) {
        this.MOMPROCESSNAME = MOMPROCESSNAME;
    }

    public String getMOMUNIT() {
        return this.MOMUNIT;
    }

    public void setMOMUNIT(String MOMUNIT) {
        this.MOMUNIT = MOMUNIT;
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

    public String getMOMAPPLICANT() {
        return this.MOMAPPLICANT;
    }

    public void setMOMAPPLICANT(String MOMAPPLICANT) {
        this.MOMAPPLICANT = MOMAPPLICANT;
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

    public String getMOMREMARK() {
        return this.MOMREMARK;
    }

    public void setMOMREMARK(String MOMREMARK) {
        this.MOMREMARK = MOMREMARK;
    }

    public String getMOMREDPUNCHPERSON() {
        return this.MOMREDPUNCHPERSON;
    }

    public void setMOMREDPUNCHPERSON(String MOMREDPUNCHPERSON) {
        this.MOMREDPUNCHPERSON = MOMREDPUNCHPERSON;
    }

    public String getMOMREDPUNCHTIME() {
        return this.MOMREDPUNCHTIME;
    }

    public void setMOMREDPUNCHTIME(String MOMREDPUNCHTIME) {
        this.MOMREDPUNCHTIME = MOMREDPUNCHTIME;
    }

    public String getMOMSCJHID() {
        return this.MOMSCJHID;
    }

    public void setMOMSCJHID(String MOMSCJHID) {
        this.MOMSCJHID = MOMSCJHID;
    }

    public String getID() {
        return this.ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }
}

