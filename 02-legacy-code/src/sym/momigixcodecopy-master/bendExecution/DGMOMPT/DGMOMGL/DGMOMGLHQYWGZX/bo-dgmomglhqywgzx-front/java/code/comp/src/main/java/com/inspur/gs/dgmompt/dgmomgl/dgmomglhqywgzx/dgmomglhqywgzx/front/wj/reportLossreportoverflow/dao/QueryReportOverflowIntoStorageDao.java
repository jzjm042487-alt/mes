package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wj.reportLossreportoverflow.dao;

import io.swagger.annotations.ApiModelProperty;

import java.math.BigDecimal;
import java.util.Date;

public class QueryReportOverflowIntoStorageDao {


    private String LJCRKID;
    @ApiModelProperty("单据编号")
    private String MOMCODE;
    @ApiModelProperty("入库时间")
    private String MOMDOCUMENTTIME;
    @ApiModelProperty("入库仓库id")
    private String MOMWAREHOUSEID;
    @ApiModelProperty("入库仓库名字")
    private String MOMWAREHOUSENAME;
    @ApiModelProperty("单据状态-0: 已完成,1: 存草稿,2: 已红冲,")
    private String MOMDOCUMENTSTATE;
    @ApiModelProperty("单据状态名字")
    private String MOMDOCUMENTSTATENAME;
    @ApiModelProperty("单据类型(单据类型-0: 正常入库,2: 正常出库,3: 退库,4: 报损入库,5: 报溢入库,)")
    private String MOMDOCUMENTTYPE;
    @ApiModelProperty("单据类型名字")
    private String MOMDOCUMENTTYPENAME;
    @ApiModelProperty("工号")
    private String MOMJOBNUMBER;
    @ApiModelProperty("部件图号")
    private String MOMPARTSDRAWINGNUMBER;
    @ApiModelProperty("部件名称")
    private String MOMPARTSDRAWINGNAME;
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
    private BigDecimal MOMNUMBER;
    @ApiModelProperty("入库货位")
    private String MOMGOODSALLOCATION;
    @ApiModelProperty("入库货位名字")
    private String MOMGOODSALLOCATIONNAME;
    @ApiModelProperty("入库库区id")
    private String MOMRESERVOIRAREA;
    @ApiModelProperty("入库库区")
    private String MOMRESERVOIRAREANAME;
    @ApiModelProperty("工艺路线")
    private String ROUTELINE;
    @ApiModelProperty("经手人id")
    private String MOMHANDLEDBYID;
    @ApiModelProperty("经手人")
    private String MOMHANDLEDBY;
    @ApiModelProperty("箱号")
    private String MOMBOXNO;
    @ApiModelProperty("零件出入库明细id")
    private String LJCRKMXID;
    @ApiModelProperty("零件出入库明细备注")
    private String MOMNOTES;
    @ApiModelProperty("零件出入库备注")
    private String MOMREMARK;
    @ApiModelProperty("创建人")
    private String MOMCREATEEDIT_CREATEDBY;
    @ApiModelProperty("创建时间")
    private Date MOMCREATEEDIT_CREATEDON;
    @ApiModelProperty("更新人")
    private String MOMCREATEEDIT_LASTCHANGEDBY;
    @ApiModelProperty("更新时间")
    private Date MOMCREATEEDIT_LASTCHANGEDON;
    @ApiModelProperty("版本")
    private Date VERSION;
    @ApiModelProperty("数据状态")
    private String MOMDATASTATE;
    @ApiModelProperty("数字")
    private String NUMBER;
    @ApiModelProperty("红冲后新数据的id")
    private String MOMFLAG;
    @ApiModelProperty("生产计划")
    private String MOMPRODUCTIONPLAN;
    @ApiModelProperty("当前库存")
    private BigDecimal MOMCURRENTINVENTORY;
    @ApiModelProperty("是否红冲")
    private String MOMREDRUSH;
    @ApiModelProperty("零件出入库id")
    private String PARENTID;
    @ApiModelProperty("是否红冲")
    private String isRed;
    @ApiModelProperty("报损编号")
    private String MOMREPORTLOSSESCODE;
    @ApiModelProperty("报溢编号")
    private String MOMREPORTOVERFLOWCODE;
    @ApiModelProperty("总数")
    private Integer total;
    @ApiModelProperty("分页")
    private BigDecimal RN;

    public String getLJCRKID() {
        return LJCRKID;
    }

    public void setLJCRKID(String LJCRKID) {
        this.LJCRKID = LJCRKID;
    }

    public String getMOMCODE() {
        return MOMCODE;
    }

    public void setMOMCODE(String MOMCODE) {
        this.MOMCODE = MOMCODE;
    }

    public String getMOMDOCUMENTTIME() {
        return MOMDOCUMENTTIME;
    }

    public void setMOMDOCUMENTTIME(String MOMDOCUMENTTIME) {
        this.MOMDOCUMENTTIME = MOMDOCUMENTTIME;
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

    public String getMOMDOCUMENTSTATE() {
        return MOMDOCUMENTSTATE;
    }

    public void setMOMDOCUMENTSTATE(String MOMDOCUMENTSTATE) {
        this.MOMDOCUMENTSTATE = MOMDOCUMENTSTATE;
    }

    public String getMOMDOCUMENTSTATENAME() {
        return MOMDOCUMENTSTATENAME;
    }

    public void setMOMDOCUMENTSTATENAME(String MOMDOCUMENTSTATENAME) {
        this.MOMDOCUMENTSTATENAME = MOMDOCUMENTSTATENAME;
    }

    public String getMOMDOCUMENTTYPE() {
        return MOMDOCUMENTTYPE;
    }

    public void setMOMDOCUMENTTYPE(String MOMDOCUMENTTYPE) {
        this.MOMDOCUMENTTYPE = MOMDOCUMENTTYPE;
    }

    public String getMOMDOCUMENTTYPENAME() {
        return MOMDOCUMENTTYPENAME;
    }

    public void setMOMDOCUMENTTYPENAME(String MOMDOCUMENTTYPENAME) {
        this.MOMDOCUMENTTYPENAME = MOMDOCUMENTTYPENAME;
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

    public String getMOMPARTSDRAWINGNAME() {
        return MOMPARTSDRAWINGNAME;
    }

    public void setMOMPARTSDRAWINGNAME(String MOMPARTSDRAWINGNAME) {
        this.MOMPARTSDRAWINGNAME = MOMPARTSDRAWINGNAME;
    }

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

    public BigDecimal getMOMNUMBER() {
        return MOMNUMBER;
    }

    public void setMOMNUMBER(BigDecimal MOMNUMBER) {
        this.MOMNUMBER = MOMNUMBER;
    }

    public String getMOMGOODSALLOCATION() {
        return MOMGOODSALLOCATION;
    }

    public void setMOMGOODSALLOCATION(String MOMGOODSALLOCATION) {
        this.MOMGOODSALLOCATION = MOMGOODSALLOCATION;
    }

    public String getMOMGOODSALLOCATIONNAME() {
        return MOMGOODSALLOCATIONNAME;
    }

    public void setMOMGOODSALLOCATIONNAME(String MOMGOODSALLOCATIONNAME) {
        this.MOMGOODSALLOCATIONNAME = MOMGOODSALLOCATIONNAME;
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

    public String getROUTELINE() {
        return ROUTELINE;
    }

    public void setROUTELINE(String ROUTELINE) {
        this.ROUTELINE = ROUTELINE;
    }

    public String getMOMHANDLEDBYID() {
        return MOMHANDLEDBYID;
    }

    public void setMOMHANDLEDBYID(String MOMHANDLEDBYID) {
        this.MOMHANDLEDBYID = MOMHANDLEDBYID;
    }

    public String getMOMHANDLEDBY() {
        return MOMHANDLEDBY;
    }

    public void setMOMHANDLEDBY(String MOMHANDLEDBY) {
        this.MOMHANDLEDBY = MOMHANDLEDBY;
    }

    public String getMOMBOXNO() {
        return MOMBOXNO;
    }

    public void setMOMBOXNO(String MOMBOXNO) {
        this.MOMBOXNO = MOMBOXNO;
    }

    public String getLJCRKMXID() {
        return LJCRKMXID;
    }

    public void setLJCRKMXID(String LJCRKMXID) {
        this.LJCRKMXID = LJCRKMXID;
    }

    public String getMOMNOTES() {
        return MOMNOTES;
    }

    public void setMOMNOTES(String MOMNOTES) {
        this.MOMNOTES = MOMNOTES;
    }

    public String getMOMREMARK() {
        return MOMREMARK;
    }

    public void setMOMREMARK(String MOMREMARK) {
        this.MOMREMARK = MOMREMARK;
    }

    public String getMOMCREATEEDIT_CREATEDBY() {
        return MOMCREATEEDIT_CREATEDBY;
    }

    public void setMOMCREATEEDIT_CREATEDBY(String MOMCREATEEDIT_CREATEDBY) {
        this.MOMCREATEEDIT_CREATEDBY = MOMCREATEEDIT_CREATEDBY;
    }

    public Date getMOMCREATEEDIT_CREATEDON() {
        return MOMCREATEEDIT_CREATEDON;
    }

    public void setMOMCREATEEDIT_CREATEDON(Date MOMCREATEEDIT_CREATEDON) {
        this.MOMCREATEEDIT_CREATEDON = MOMCREATEEDIT_CREATEDON;
    }

    public String getMOMCREATEEDIT_LASTCHANGEDBY() {
        return MOMCREATEEDIT_LASTCHANGEDBY;
    }

    public void setMOMCREATEEDIT_LASTCHANGEDBY(String MOMCREATEEDIT_LASTCHANGEDBY) {
        this.MOMCREATEEDIT_LASTCHANGEDBY = MOMCREATEEDIT_LASTCHANGEDBY;
    }

    public Date getMOMCREATEEDIT_LASTCHANGEDON() {
        return MOMCREATEEDIT_LASTCHANGEDON;
    }

    public void setMOMCREATEEDIT_LASTCHANGEDON(Date MOMCREATEEDIT_LASTCHANGEDON) {
        this.MOMCREATEEDIT_LASTCHANGEDON = MOMCREATEEDIT_LASTCHANGEDON;
    }

    public Date getVERSION() {
        return VERSION;
    }

    public void setVERSION(Date VERSION) {
        this.VERSION = VERSION;
    }

    public String getMOMDATASTATE() {
        return MOMDATASTATE;
    }

    public void setMOMDATASTATE(String MOMDATASTATE) {
        this.MOMDATASTATE = MOMDATASTATE;
    }

    public String getNUMBER() {
        return NUMBER;
    }

    public void setNUMBER(String NUMBER) {
        this.NUMBER = NUMBER;
    }

    public String getMOMFLAG() {
        return MOMFLAG;
    }

    public void setMOMFLAG(String MOMFLAG) {
        this.MOMFLAG = MOMFLAG;
    }

    public String getMOMPRODUCTIONPLAN() {
        return MOMPRODUCTIONPLAN;
    }

    public void setMOMPRODUCTIONPLAN(String MOMPRODUCTIONPLAN) {
        this.MOMPRODUCTIONPLAN = MOMPRODUCTIONPLAN;
    }

    public BigDecimal getMOMCURRENTINVENTORY() {
        return MOMCURRENTINVENTORY;
    }

    public void setMOMCURRENTINVENTORY(BigDecimal MOMCURRENTINVENTORY) {
        this.MOMCURRENTINVENTORY = MOMCURRENTINVENTORY;
    }

    public String getMOMREDRUSH() {
        return MOMREDRUSH;
    }

    public void setMOMREDRUSH(String MOMREDRUSH) {
        this.MOMREDRUSH = MOMREDRUSH;
    }

    public String getPARENTID() {
        return PARENTID;
    }

    public void setPARENTID(String PARENTID) {
        this.PARENTID = PARENTID;
    }

    public String getIsRed() {
        return isRed;
    }

    public void setIsRed(String isRed) {
        this.isRed = isRed;
    }

    public String getMOMREPORTLOSSESCODE() {
        return MOMREPORTLOSSESCODE;
    }

    public void setMOMREPORTLOSSESCODE(String MOMREPORTLOSSESCODE) {
        this.MOMREPORTLOSSESCODE = MOMREPORTLOSSESCODE;
    }

    public String getMOMREPORTOVERFLOWCODE() {
        return MOMREPORTOVERFLOWCODE;
    }

    public void setMOMREPORTOVERFLOWCODE(String MOMREPORTOVERFLOWCODE) {
        this.MOMREPORTOVERFLOWCODE = MOMREPORTOVERFLOWCODE;
    }

    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    public BigDecimal getRN() {
        return RN;
    }

    public void setRN(BigDecimal RN) {
        this.RN = RN;
    }
}
