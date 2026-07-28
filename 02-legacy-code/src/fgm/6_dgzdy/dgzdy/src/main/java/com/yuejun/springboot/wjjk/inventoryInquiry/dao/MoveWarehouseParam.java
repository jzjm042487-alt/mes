package com.yuejun.springboot.wjjk.inventoryInquiry.dao;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.math.BigDecimal;
import java.util.Date;
@ApiModel(
        description = "移库入参"
)
public class MoveWarehouseParam {
    @ApiModelProperty("任务编号")
    private String MOMTASKID;
    @ApiModelProperty("入库仓库id")
    private String MOMWAREHOUSEID;
    @ApiModelProperty("报表id")
    private String MOMREPORTID;
    @ApiModelProperty("生产计划id")
    private String MOMPRODUCTIONPLAN;
    @ApiModelProperty("零件清单id")
    private String MOMPARTLIST;
    @ApiModelProperty("操作人员")
    private String MOMHANDLEDBY;
    @ApiModelProperty("移库时间")
    private Date MOMDATATIME;
    @ApiModelProperty("移入库区")
    private String MOMRESERVOIRAREAIN;
    @ApiModelProperty("移出库区")
    private String MOMRESERVOIRAREAOUT;
    @ApiModelProperty("移入货位")
    private String MOMGOODSALLOCATIONIN;
    @ApiModelProperty("移出货位")
    private String MOMGOODSALLOCATIONOUT;
    @ApiModelProperty("移库数量")
    private BigDecimal totalNumber;
    @ApiModelProperty("工号")
    private String MOMJOBNUMBER;
    @ApiModelProperty("部件图号")
    private String mompartsdrawingnumber;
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
    @ApiModelProperty("移出箱号")
    private String MOMBOXNOOUT;
    @ApiModelProperty("移入箱号")
    private String MOMBOXNOIN;

    public String getMOMTASKID() {
        return MOMTASKID;
    }

    public void setMOMTASKID(String MOMTASKID) {
        this.MOMTASKID = MOMTASKID;
    }

    public String getMOMWAREHOUSEID() {
        return MOMWAREHOUSEID;
    }

    public void setMOMWAREHOUSEID(String MOMWAREHOUSEID) {
        this.MOMWAREHOUSEID = MOMWAREHOUSEID;
    }

    public String getMOMREPORTID() {
        return MOMREPORTID;
    }

    public void setMOMREPORTID(String MOMREPORTID) {
        this.MOMREPORTID = MOMREPORTID;
    }

    public String getMOMPRODUCTIONPLAN() {
        return MOMPRODUCTIONPLAN;
    }

    public void setMOMPRODUCTIONPLAN(String MOMPRODUCTIONPLAN) {
        this.MOMPRODUCTIONPLAN = MOMPRODUCTIONPLAN;
    }

    public String getMOMPARTLIST() {
        return MOMPARTLIST;
    }

    public void setMOMPARTLIST(String MOMPARTLIST) {
        this.MOMPARTLIST = MOMPARTLIST;
    }

    public String getMOMHANDLEDBY() {
        return MOMHANDLEDBY;
    }

    public void setMOMHANDLEDBY(String MOMHANDLEDBY) {
        this.MOMHANDLEDBY = MOMHANDLEDBY;
    }

    public Date getMOMDATATIME() {
        return MOMDATATIME;
    }

    public void setMOMDATATIME(Date MOMDATATIME) {
        this.MOMDATATIME = MOMDATATIME;
    }

    public String getMOMRESERVOIRAREAIN() {
        return MOMRESERVOIRAREAIN;
    }

    public void setMOMRESERVOIRAREAIN(String MOMRESERVOIRAREAIN) {
        this.MOMRESERVOIRAREAIN = MOMRESERVOIRAREAIN;
    }

    public String getMOMRESERVOIRAREAOUT() {
        return MOMRESERVOIRAREAOUT;
    }

    public void setMOMRESERVOIRAREAOUT(String MOMRESERVOIRAREAOUT) {
        this.MOMRESERVOIRAREAOUT = MOMRESERVOIRAREAOUT;
    }

    public String getMOMGOODSALLOCATIONIN() {
        return MOMGOODSALLOCATIONIN;
    }

    public void setMOMGOODSALLOCATIONIN(String MOMGOODSALLOCATIONIN) {
        this.MOMGOODSALLOCATIONIN = MOMGOODSALLOCATIONIN;
    }

    public String getMOMGOODSALLOCATIONOUT() {
        return MOMGOODSALLOCATIONOUT;
    }

    public void setMOMGOODSALLOCATIONOUT(String MOMGOODSALLOCATIONOUT) {
        this.MOMGOODSALLOCATIONOUT = MOMGOODSALLOCATIONOUT;
    }

    public BigDecimal getTotalNumber() {
        return totalNumber;
    }

    public void setTotalNumber(BigDecimal totalNumber) {
        this.totalNumber = totalNumber;
    }

    public String getMOMJOBNUMBER() {
        return MOMJOBNUMBER;
    }

    public void setMOMJOBNUMBER(String MOMJOBNUMBER) {
        this.MOMJOBNUMBER = MOMJOBNUMBER;
    }

    public String getMompartsdrawingnumber() {
        return mompartsdrawingnumber;
    }

    public void setMompartsdrawingnumber(String mompartsdrawingnumber) {
        this.mompartsdrawingnumber = mompartsdrawingnumber;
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

    public String getMOMBOXNOOUT() {
        return MOMBOXNOOUT;
    }

    public void setMOMBOXNOOUT(String MOMBOXNOOUT) {
        this.MOMBOXNOOUT = MOMBOXNOOUT;
    }

    public String getMOMBOXNOIN() {
        return MOMBOXNOIN;
    }

    public void setMOMBOXNOIN(String MOMBOXNOIN) {
        this.MOMBOXNOIN = MOMBOXNOIN;
    }
}
