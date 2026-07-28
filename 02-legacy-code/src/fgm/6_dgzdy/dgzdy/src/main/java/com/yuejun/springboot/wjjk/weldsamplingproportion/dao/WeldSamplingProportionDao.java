package com.yuejun.springboot.wjjk.weldsamplingproportion.dao;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.math.BigDecimal;

@ApiModel(
        description = "焊缝抽检比例查询"
)
public class WeldSamplingProportionDao {
    @ApiModelProperty("id")
    private String ID;
    @ApiModelProperty("部件类型id")
    private String PARTTYPEID;
    @ApiModelProperty("部件类型")
    private String MOMPARTTYPE;
    @ApiModelProperty("焊缝类型id")
    private String MOMWELDTYPE;
    @ApiModelProperty("焊缝类型")
    private String MOMWELDTYPENAME;
    @ApiModelProperty("状态")
    private String MOMSTATE;
    @ApiModelProperty("排序序号")
    private BigDecimal MOMORDERNUMBER;
    @ApiModelProperty("焊缝编码")
    private String MOMWELDINGCODE;
    @ApiModelProperty("焊接工序")
    private String MOMWELDPROCESSES;
    @ApiModelProperty("焊接工序名字")
    private String MOMPROCESSNAME;
    @ApiModelProperty("重复范围")
    private String MOMREPEATINGRANGE;
    @ApiModelProperty("创建人")
    private String MOMCREATEEDIT_CREATEDBY;
    @ApiModelProperty("创建时间")
    private String MOMCREATEEDIT_CREATEDON;
    @ApiModelProperty("更新人")
    private String MOMCREATEEDIT_LASTCHANGEDBY;
    @ApiModelProperty("更新时间")
    private String MOMCREATEEDIT_LASTCHANGEDON;
    @ApiModelProperty("分页")
    private BigDecimal RN;

    public WeldSamplingProportionDao() {
    }

    public String getID() {
        return this.ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getPARTTYPEID() {
        return this.PARTTYPEID;
    }

    public void setPARTTYPEID(String PARTTYPEID) {
        this.PARTTYPEID = PARTTYPEID;
    }

    public String getMOMPARTTYPE() {
        return this.MOMPARTTYPE;
    }

    public void setMOMPARTTYPE(String MOMPARTTYPE) {
        this.MOMPARTTYPE = MOMPARTTYPE;
    }

    public String getMOMWELDTYPE() {
        return this.MOMWELDTYPE;
    }

    public void setMOMWELDTYPE(String MOMWELDTYPE) {
        this.MOMWELDTYPE = MOMWELDTYPE;
    }

    public String getMOMWELDTYPENAME() {
        return this.MOMWELDTYPENAME;
    }

    public void setMOMWELDTYPENAME(String MOMWELDTYPENAME) {
        this.MOMWELDTYPENAME = MOMWELDTYPENAME;
    }

    public String getMOMSTATE() {
        return this.MOMSTATE;
    }

    public void setMOMSTATE(String MOMSTATE) {
        this.MOMSTATE = MOMSTATE;
    }

    public BigDecimal getMOMORDERNUMBER() {
        return this.MOMORDERNUMBER;
    }

    public void setMOMORDERNUMBER(BigDecimal MOMORDERNUMBER) {
        this.MOMORDERNUMBER = MOMORDERNUMBER;
    }

    public String getMOMWELDINGCODE() {
        return this.MOMWELDINGCODE;
    }

    public void setMOMWELDINGCODE(String MOMWELDINGCODE) {
        this.MOMWELDINGCODE = MOMWELDINGCODE;
    }

    public String getMOMWELDPROCESSES() {
        return this.MOMWELDPROCESSES;
    }

    public void setMOMWELDPROCESSES(String MOMWELDPROCESSES) {
        this.MOMWELDPROCESSES = MOMWELDPROCESSES;
    }

    public String getMOMPROCESSNAME() {
        return this.MOMPROCESSNAME;
    }

    public void setMOMPROCESSNAME(String MOMPROCESSNAME) {
        this.MOMPROCESSNAME = MOMPROCESSNAME;
    }

    public String getMOMREPEATINGRANGE() {
        return this.MOMREPEATINGRANGE;
    }

    public void setMOMREPEATINGRANGE(String MOMREPEATINGRANGE) {
        this.MOMREPEATINGRANGE = MOMREPEATINGRANGE;
    }

    public String getMOMCREATEEDIT_CREATEDBY() {
        return this.MOMCREATEEDIT_CREATEDBY;
    }

    public void setMOMCREATEEDIT_CREATEDBY(String MOMCREATEEDIT_CREATEDBY) {
        this.MOMCREATEEDIT_CREATEDBY = MOMCREATEEDIT_CREATEDBY;
    }

    public String getMOMCREATEEDIT_CREATEDON() {
        return this.MOMCREATEEDIT_CREATEDON;
    }

    public void setMOMCREATEEDIT_CREATEDON(String MOMCREATEEDIT_CREATEDON) {
        this.MOMCREATEEDIT_CREATEDON = MOMCREATEEDIT_CREATEDON;
    }

    public String getMOMCREATEEDIT_LASTCHANGEDBY() {
        return this.MOMCREATEEDIT_LASTCHANGEDBY;
    }

    public void setMOMCREATEEDIT_LASTCHANGEDBY(String MOMCREATEEDIT_LASTCHANGEDBY) {
        this.MOMCREATEEDIT_LASTCHANGEDBY = MOMCREATEEDIT_LASTCHANGEDBY;
    }

    public String getMOMCREATEEDIT_LASTCHANGEDON() {
        return this.MOMCREATEEDIT_LASTCHANGEDON;
    }

    public void setMOMCREATEEDIT_LASTCHANGEDON(String MOMCREATEEDIT_LASTCHANGEDON) {
        this.MOMCREATEEDIT_LASTCHANGEDON = MOMCREATEEDIT_LASTCHANGEDON;
    }

    public BigDecimal getRN() {
        return this.RN;
    }

    public void setRN(BigDecimal RN) {
        this.RN = RN;
    }
}

