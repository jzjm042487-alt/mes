package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wj.reportLossreportoverflow.dao;

import io.swagger.annotations.ApiModelProperty;

import java.util.Date;
import java.util.List;

public class AddReportOverflowIntoStorageDao {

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
        @ApiModelProperty("工艺路线")
        private String ROUTELINE;
        @ApiModelProperty("经手人id")
        private String MOMHANDLEDBYID;
        @ApiModelProperty("经手人")
        private String MOMHANDLEDBY;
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
        @ApiModelProperty("生产计划")
        private String MOMPRODUCTIONPLAN;
        @ApiModelProperty("是否红冲")
        private String MOMREDRUSH;
        @ApiModelProperty("零件出入库id")
        private String PARENTID;
        @ApiModelProperty("是否红冲")
        private String isRed;
        @ApiModelProperty("零件出入库明细id")
        private String ljccrkmxId;
        @ApiModelProperty("零件出入库明细参数")
        private List<ReportOverflowIntoStorageDao> reportOverflowIntoStorageDao;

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

        public String getMOMPRODUCTIONPLAN() {
                return MOMPRODUCTIONPLAN;
        }

        public void setMOMPRODUCTIONPLAN(String MOMPRODUCTIONPLAN) {
                this.MOMPRODUCTIONPLAN = MOMPRODUCTIONPLAN;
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

        public String getLjccrkmxId() {
                return ljccrkmxId;
        }

        public void setLjccrkmxId(String ljccrkmxId) {
                this.ljccrkmxId = ljccrkmxId;
        }

        public List<ReportOverflowIntoStorageDao> getReportOverflowIntoStorageDao() {
                return reportOverflowIntoStorageDao;
        }

        public void setReportOverflowIntoStorageDao(List<ReportOverflowIntoStorageDao> reportOverflowIntoStorageDao) {
                this.reportOverflowIntoStorageDao = reportOverflowIntoStorageDao;
        }
}
