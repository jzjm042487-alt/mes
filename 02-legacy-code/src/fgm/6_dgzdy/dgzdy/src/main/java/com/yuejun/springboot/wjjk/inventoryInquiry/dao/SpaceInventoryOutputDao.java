package com.yuejun.springboot.wjjk.inventoryInquiry.dao;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.math.BigDecimal;

@ApiModel(
        description = "货位库存查询出参"
)
public class SpaceInventoryOutputDao {
    @ApiModelProperty("报表id")
    private String BBID;
    @ApiModelProperty("零件id")
    private String LJID;
    @ApiModelProperty("仓库id")
    private String CKID;
    @ApiModelProperty("库区id")
    private String KQID;
    @ApiModelProperty("货位id")
    private String HWID;
    @ApiModelProperty("生产计划id")
    private String SCJHID;
    @ApiModelProperty("仓库名称")
    private String MOMWAREHOUSENAME;
    @ApiModelProperty("库区")
    private String MOMRESERVOIRAREANAME;
    @ApiModelProperty("货位")
    private String MOMGOODSALLOCATION;
    @ApiModelProperty("工号")
    private String MOMJOBNUMBER;
    @ApiModelProperty("部件图号")
    private String MOMPARTSDRAWINGNUMBER;
    @ApiModelProperty("零件编号")
    private String COMPCODE;
    @ApiModelProperty("零件图号")
    private String DRAWING;
    @ApiModelProperty("零件名称")
    private String COMPNAME;
    @ApiModelProperty("材质")
    private String MRL;
    @ApiModelProperty("单重")
    private String SINGLEWEIGHT;
    @ApiModelProperty("直径")
    private String DIAMETER;
    @ApiModelProperty("壁厚")
    private String WALLTHICK;
    @ApiModelProperty("长度")
    private String LEN;
    @ApiModelProperty("高度")
    private String HEIGHT;
    @ApiModelProperty("宽度")
    private String WIDTH;
    @ApiModelProperty("厚度")
    private String THICK;
    @ApiModelProperty("实物库存")
    private BigDecimal MOMTOTALNUMBER;
    @ApiModelProperty("箱号")
    private String MOMBOXNO;
    @ApiModelProperty("工艺路线")
    private String ROUTELINE;
    @ApiModelProperty("出厂车间")
    private String FARM;
    @ApiModelProperty("下料尺寸")
    private String BLANKSIZE;
    @ApiModelProperty("序号")
    private String SEQNO;

    public String getBBID() {
        return BBID;
    }

    public void setBBID(String BBID) {
        this.BBID = BBID;
    }

    public String getLJID() {
        return LJID;
    }

    public void setLJID(String LJID) {
        this.LJID = LJID;
    }

    public String getCKID() {
        return CKID;
    }

    public void setCKID(String CKID) {
        this.CKID = CKID;
    }

    public String getKQID() {
        return KQID;
    }

    public void setKQID(String KQID) {
        this.KQID = KQID;
    }

    public String getHWID() {
        return HWID;
    }

    public void setHWID(String HWID) {
        this.HWID = HWID;
    }

    public String getSCJHID() {
        return SCJHID;
    }

    public void setSCJHID(String SCJHID) {
        this.SCJHID = SCJHID;
    }

    public String getMOMWAREHOUSENAME() {
        return MOMWAREHOUSENAME;
    }

    public void setMOMWAREHOUSENAME(String MOMWAREHOUSENAME) {
        this.MOMWAREHOUSENAME = MOMWAREHOUSENAME;
    }

    public String getMOMRESERVOIRAREANAME() {
        return MOMRESERVOIRAREANAME;
    }

    public void setMOMRESERVOIRAREANAME(String MOMRESERVOIRAREANAME) {
        this.MOMRESERVOIRAREANAME = MOMRESERVOIRAREANAME;
    }

    public String getMOMGOODSALLOCATION() {
        return MOMGOODSALLOCATION;
    }

    public void setMOMGOODSALLOCATION(String MOMGOODSALLOCATION) {
        this.MOMGOODSALLOCATION = MOMGOODSALLOCATION;
    }

    public String getMOMJOBNUMBER() {
        return MOMJOBNUMBER;
    }

    public void setMOMJOBNUMBER(String MOMJOBNUMBER) {
        this.MOMJOBNUMBER = MOMJOBNUMBER;
    }

    public String getMOMPARTSDRAWINGNUMBER() {
        return MOMPARTSDRAWINGNUMBER;
    }

    public void setMOMPARTSDRAWINGNUMBER(String MOMPARTSDRAWINGNUMBER) {
        this.MOMPARTSDRAWINGNUMBER = MOMPARTSDRAWINGNUMBER;
    }

    public String getCOMPCODE() {
        return COMPCODE;
    }

    public void setCOMPCODE(String COMPCODE) {
        this.COMPCODE = COMPCODE;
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

    public String getMRL() {
        return MRL;
    }

    public void setMRL(String MRL) {
        this.MRL = MRL;
    }

    public String getSINGLEWEIGHT() {
        return SINGLEWEIGHT;
    }

    public void setSINGLEWEIGHT(String SINGLEWEIGHT) {
        this.SINGLEWEIGHT = SINGLEWEIGHT;
    }

    public String getDIAMETER() {
        return DIAMETER;
    }

    public void setDIAMETER(String DIAMETER) {
        this.DIAMETER = DIAMETER;
    }

    public String getWALLTHICK() {
        return WALLTHICK;
    }

    public void setWALLTHICK(String WALLTHICK) {
        this.WALLTHICK = WALLTHICK;
    }

    public String getLEN() {
        return LEN;
    }

    public void setLEN(String LEN) {
        this.LEN = LEN;
    }

    public String getHEIGHT() {
        return HEIGHT;
    }

    public void setHEIGHT(String HEIGHT) {
        this.HEIGHT = HEIGHT;
    }

    public String getWIDTH() {
        return WIDTH;
    }

    public void setWIDTH(String WIDTH) {
        this.WIDTH = WIDTH;
    }

    public String getTHICK() {
        return THICK;
    }

    public void setTHICK(String THICK) {
        this.THICK = THICK;
    }

    public BigDecimal getMOMTOTALNUMBER() {
        return MOMTOTALNUMBER;
    }

    public void setMOMTOTALNUMBER(BigDecimal MOMTOTALNUMBER) {
        this.MOMTOTALNUMBER = MOMTOTALNUMBER;
    }

    public String getMOMBOXNO() {
        return MOMBOXNO;
    }

    public void setMOMBOXNO(String MOMBOXNO) {
        this.MOMBOXNO = MOMBOXNO;
    }

    public String getROUTELINE() {
        return ROUTELINE;
    }

    public void setROUTELINE(String ROUTELINE) {
        this.ROUTELINE = ROUTELINE;
    }

    public String getFARM() {
        return FARM;
    }

    public void setFARM(String FARM) {
        this.FARM = FARM;
    }

    public String getBLANKSIZE() {
        return BLANKSIZE;
    }

    public void setBLANKSIZE(String BLANKSIZE) {
        this.BLANKSIZE = BLANKSIZE;
    }

    public String getSEQNO() {
        return SEQNO;
    }

    public void setSEQNO(String SEQNO) {
        this.SEQNO = SEQNO;
    }
}
