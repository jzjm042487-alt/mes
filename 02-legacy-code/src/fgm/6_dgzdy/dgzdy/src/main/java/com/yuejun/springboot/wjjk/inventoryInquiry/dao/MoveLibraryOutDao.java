package com.yuejun.springboot.wjjk.inventoryInquiry.dao;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.math.BigDecimal;

@ApiModel(
        description = "移库入参"
)
public class MoveLibraryOutDao {

    @ApiModelProperty("移库明细id")
    private String YKMXID;
    @ApiModelProperty("任务编号")
    private String MOMTASKID;
    @ApiModelProperty("仓库id")
    private String MOMWAREHOUSEID;
    @ApiModelProperty("仓库名称")
    private String MOMWAREHOUSENAME;
    @ApiModelProperty("零件清单id")
    private String MOMPARTLIST;
    @ApiModelProperty("操作人员")
    private String MOMHANDLEDBY;
    @ApiModelProperty("移库时间")
    private String MOMDATATIME;
    @ApiModelProperty("移入库区")
    private String MOMRESERVOIRAREAIN;
    @ApiModelProperty("移出库区")
    private String MOMRESERVOIRAREAOUT;
    @ApiModelProperty("移入货位")
    private String MOMGOODSALLOCATIONIN;
    @ApiModelProperty("移出货位")
    private String MOMGOODSALLOCATIONOUT;
    @ApiModelProperty("移库数量")
    private BigDecimal TOTALNUMBER;
    @ApiModelProperty("工号")
    private String MOMJOBNUMBER;
    @ApiModelProperty("部件名称")
    private String MOMPARTSDRAWINGNAME;
    @ApiModelProperty("部件图号")
    private String MOMPARTSDRAWINGNUMBER;
    @ApiModelProperty("零件编号")
    private String COMPCODE;
    @ApiModelProperty("零件图号")
    private String DRAWING;
    @ApiModelProperty("零件名称")
    private String COMPNAME;
    @ApiModelProperty("移出箱号")
    private String MOMBOXNOOUT;
    @ApiModelProperty("移入箱号")
    private String MOMBOXNOIN;

    public String getYKMXID() {
        return YKMXID;
    }

    public void setYKMXID(String YKMXID) {
        this.YKMXID = YKMXID;
    }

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

    public String getMOMWAREHOUSENAME() {
        return MOMWAREHOUSENAME;
    }

    public void setMOMWAREHOUSENAME(String MOMWAREHOUSENAME) {
        this.MOMWAREHOUSENAME = MOMWAREHOUSENAME;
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

    public String getMOMDATATIME() {
        return MOMDATATIME;
    }

    public void setMOMDATATIME(String MOMDATATIME) {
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

    public BigDecimal getTOTALNUMBER() {
        return TOTALNUMBER;
    }

    public void setTOTALNUMBER(BigDecimal TOTALNUMBER) {
        this.TOTALNUMBER = TOTALNUMBER;
    }

    public String getMOMJOBNUMBER() {
        return MOMJOBNUMBER;
    }

    public void setMOMJOBNUMBER(String MOMJOBNUMBER) {
        this.MOMJOBNUMBER = MOMJOBNUMBER;
    }

    public String getMOMPARTSDRAWINGNAME() {
        return MOMPARTSDRAWINGNAME;
    }

    public void setMOMPARTSDRAWINGNAME(String MOMPARTSDRAWINGNAME) {
        this.MOMPARTSDRAWINGNAME = MOMPARTSDRAWINGNAME;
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
