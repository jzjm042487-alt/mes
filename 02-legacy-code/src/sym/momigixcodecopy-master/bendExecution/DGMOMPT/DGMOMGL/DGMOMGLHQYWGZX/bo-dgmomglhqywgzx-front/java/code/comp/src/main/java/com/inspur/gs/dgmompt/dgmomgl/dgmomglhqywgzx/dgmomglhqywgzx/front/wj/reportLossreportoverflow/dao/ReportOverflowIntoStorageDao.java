package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wj.reportLossreportoverflow.dao;

import io.swagger.annotations.ApiModelProperty;

public class ReportOverflowIntoStorageDao {
    @ApiModelProperty("零件id")
    private String MOMPARTLIST;
    @ApiModelProperty("零件编号")
    private String COMPCODE;
    @ApiModelProperty("零件名字")
    private String COMPNAME;
    @ApiModelProperty("零件图号")
    private String DRAWING;
    @ApiModelProperty("材质")
    private String MRL;
    @ApiModelProperty("重量/kg")
    private String SUMWEIGHT;
    @ApiModelProperty("入库数量")
    private String MOMNUMBER;
    @ApiModelProperty("入库货位")
    private String MOMGOODSALLOCATION;
    @ApiModelProperty("入库货位id")
    private String FREIGHTID;
    @ApiModelProperty("入库库区id")
    private String MOMRESERVOIRAREA;
    @ApiModelProperty("入库库区")
    private String MOMRESERVOIRAREANAME;
    @ApiModelProperty("箱号")
    private String MOMBOXNO;
    @ApiModelProperty("零件出入库明细备注")
    private String MOMNOTES;
    @ApiModelProperty("当前库存")
    private String MOMCURRENTINVENTORY;
    @ApiModelProperty("零件出入库id")
    private String PARENTID;
    @ApiModelProperty("零件出入库明细id")
    private String ljccrkmxId;
    @ApiModelProperty("零件出入库报表idid")
    private String bbId;

    public String getMOMPARTLIST() {
        return MOMPARTLIST;
    }

    public void setMOMPARTLIST(String MOMPARTLIST) {
        this.MOMPARTLIST = MOMPARTLIST;
    }

    public String getCOMPCODE() {
        return COMPCODE;
    }

    public void setCOMPCODE(String COMPCODE) {
        this.COMPCODE = COMPCODE;
    }

    public String getCOMPNAME() {
        return COMPNAME;
    }

    public void setCOMPNAME(String COMPNAME) {
        this.COMPNAME = COMPNAME;
    }

    public String getDRAWING() {
        return DRAWING;
    }

    public void setDRAWING(String DRAWING) {
        this.DRAWING = DRAWING;
    }

    public String getMRL() {
        return MRL;
    }

    public void setMRL(String MRL) {
        this.MRL = MRL;
    }

    public String getSUMWEIGHT() {
        return SUMWEIGHT;
    }

    public void setSUMWEIGHT(String SUMWEIGHT) {
        this.SUMWEIGHT = SUMWEIGHT;
    }

    public String getMOMNUMBER() {
        return MOMNUMBER;
    }

    public void setMOMNUMBER(String MOMNUMBER) {
        this.MOMNUMBER = MOMNUMBER;
    }

    public String getMOMGOODSALLOCATION() {
        return MOMGOODSALLOCATION;
    }

    public void setMOMGOODSALLOCATION(String MOMGOODSALLOCATION) {
        this.MOMGOODSALLOCATION = MOMGOODSALLOCATION;
    }

    public String getFREIGHTID() {
        return FREIGHTID;
    }

    public void setFREIGHTID(String FREIGHTID) {
        this.FREIGHTID = FREIGHTID;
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

    public String getMOMBOXNO() {
        return MOMBOXNO;
    }

    public void setMOMBOXNO(String MOMBOXNO) {
        this.MOMBOXNO = MOMBOXNO;
    }

    public String getMOMNOTES() {
        return MOMNOTES;
    }

    public void setMOMNOTES(String MOMNOTES) {
        this.MOMNOTES = MOMNOTES;
    }

    public String getMOMCURRENTINVENTORY() {
        return MOMCURRENTINVENTORY;
    }

    public void setMOMCURRENTINVENTORY(String MOMCURRENTINVENTORY) {
        this.MOMCURRENTINVENTORY = MOMCURRENTINVENTORY;
    }

    public String getPARENTID() {
        return PARENTID;
    }

    public void setPARENTID(String PARENTID) {
        this.PARENTID = PARENTID;
    }

    public String getLjccrkmxId() {
        return ljccrkmxId;
    }

    public void setLjccrkmxId(String ljccrkmxId) {
        this.ljccrkmxId = ljccrkmxId;
    }

    public String getBbId() {
        return bbId;
    }

    public void setBbId(String bbId) {
        this.bbId = bbId;
    }
}
