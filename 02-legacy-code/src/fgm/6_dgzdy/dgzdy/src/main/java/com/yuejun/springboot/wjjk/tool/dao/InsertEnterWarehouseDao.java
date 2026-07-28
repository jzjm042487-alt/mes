package com.yuejun.springboot.wjjk.tool.dao;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

@ApiModel(
        description = "新增入库明细信息"
)
public class InsertEnterWarehouseDao {
    @ApiModelProperty("工具工装出入库ID")
    private String ID;
    @ApiModelProperty("单据编号")
    private String MOMDOCUMENTCODE;
    @ApiModelProperty("单据时间")
    private String MOMDOCUMENTTIME;
    @ApiModelProperty("入库仓库")
    private String MOMENTERWAREHOUSE;
    @ApiModelProperty("单据状态")
    private String MOMDOCUMENTSTATUS;
    @ApiModelProperty("入库类型")
    private String MOMENTERWAREHOUSETYPE;
    @ApiModelProperty("单据备注")
    private String MOMDOCUMENREMARK;
    @ApiModelProperty("生产计划id")
    private String scjhId;
    @ApiModelProperty("所属班组")
    private String team;
    @ApiModelProperty("申请人")
    private String applicant;
    @ApiModelProperty("新增入库明细信息dao")
    private List<InsertEnterWarehousMxDao> InsertEnterWarehousMxList;

    public InsertEnterWarehouseDao() {
    }

    public String getMOMDOCUMENTCODE() {
        return this.MOMDOCUMENTCODE;
    }

    public void setMOMDOCUMENTCODE(String MOMDOCUMENTCODE) {
        this.MOMDOCUMENTCODE = MOMDOCUMENTCODE;
    }

    public String getApplicant() {
        return this.applicant;
    }

    public void setApplicant(String applicant) {
        this.applicant = applicant;
    }

    public String getScjhId() {
        return this.scjhId;
    }

    public void setScjhId(String scjhId) {
        this.scjhId = scjhId;
    }

    public String getTeam() {
        return this.team;
    }

    public void setTeam(String team) {
        this.team = team;
    }

    public String getID() {
        return this.ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getMOMDOCUMENTTIME() {
        return this.MOMDOCUMENTTIME;
    }

    public void setMOMDOCUMENTTIME(String MOMDOCUMENTTIME) {
        this.MOMDOCUMENTTIME = MOMDOCUMENTTIME;
    }

    public String getMOMENTERWAREHOUSE() {
        return this.MOMENTERWAREHOUSE;
    }

    public void setMOMENTERWAREHOUSE(String MOMENTERWAREHOUSE) {
        this.MOMENTERWAREHOUSE = MOMENTERWAREHOUSE;
    }

    public String getMOMDOCUMENTSTATUS() {
        return this.MOMDOCUMENTSTATUS;
    }

    public void setMOMDOCUMENTSTATUS(String MOMDOCUMENTSTATUS) {
        this.MOMDOCUMENTSTATUS = MOMDOCUMENTSTATUS;
    }

    public String getMOMENTERWAREHOUSETYPE() {
        return this.MOMENTERWAREHOUSETYPE;
    }

    public void setMOMENTERWAREHOUSETYPE(String MOMENTERWAREHOUSETYPE) {
        this.MOMENTERWAREHOUSETYPE = MOMENTERWAREHOUSETYPE;
    }

    public String getMOMDOCUMENREMARK() {
        return this.MOMDOCUMENREMARK;
    }

    public void setMOMDOCUMENREMARK(String MOMDOCUMENREMARK) {
        this.MOMDOCUMENREMARK = MOMDOCUMENREMARK;
    }

    public List<InsertEnterWarehousMxDao> getInsertEnterWarehousMxList() {
        return this.InsertEnterWarehousMxList;
    }

    public void setInsertEnterWarehousMxList(List<InsertEnterWarehousMxDao> insertEnterWarehousMxList) {
        this.InsertEnterWarehousMxList = insertEnterWarehousMxList;
    }
}

