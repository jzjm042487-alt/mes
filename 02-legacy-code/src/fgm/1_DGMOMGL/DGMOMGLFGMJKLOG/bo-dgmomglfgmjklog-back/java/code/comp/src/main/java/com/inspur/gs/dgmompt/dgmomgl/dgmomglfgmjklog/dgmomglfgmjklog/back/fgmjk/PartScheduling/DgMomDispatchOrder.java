package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.PartScheduling;

import java.math.BigDecimal;
import java.util.Date;

public class DgMomDispatchOrder {

    private static final long serialVersionUID = 1L;

    private String ENDDATESTR;

    private String WORKGROUPID;

    /**
     * 物料ID(关联DgFgmBzComponent : 物料管理实体 的ID)
     */
    private String MATERIALID;

    /**
     *
     */
    private String MOMCREATEEDIT_CREATEDBY;

    /**
     *
     */
    private Date MOMCREATEEDIT_CREATEDON;

    /**
     *
     */
    private String MOMCREATEEDIT_LASTCHANGEDBY;

    /**
     *
     */
    private Date MOMCREATEEDIT_LASTCHANGEDON;

    /**
     * 所属车间
     */
    private String MOMWORKSHOPLD;

    /**
     * 部件订单ID
     */
    private String PARTORDERPLANID;

    /**
     * 部件名称
     */
    private String PARTSDRAWINGNAME;

    /**
     * 部件图号
     */
    private String PARTSDRAWINGNUMBER;

    /**
     * 班计划状态-0: 未做计划,1: 已做部分计划,2: 已完成计划,
     */
    private String PLANSTATUS;

    /**
     * 工序内容
     */
    private String PROCESSCONTENT;

    /**
     * 工序名称
     */
    private String PROCESSNAME;

    /**
     * 工序编码
     */
    private String PROCESSNO;

    /**
     * 工序序号
     */
    private String PROCESSSERIALNUMBER;

    /**
     * 派工单生产状态(0:未开工,1:已开工,2:已完工,11:已暂停)-0: 未开工,1: 已开工,2: 已完工,11: 已暂停,
     */
    private String PRODUCTIONSTATUS;

    /**
     * 项目名称
     */
    private String PROJECTNAME;

    /**
     * 质检表单ID
     */
    private String QCFORMID;

    /**
     * 计划数量
     */
    private BigDecimal QTY;

    /**
     * 准结工时(分钟)
     */
    private BigDecimal QUASIMANHOUR;

    /**
     * 工艺路线明细ID
     */
    private String ROUTINGDETAILID;

    /**
     * 单件工时(分钟)
     */
    private BigDecimal SINGLEMANHOUR;

    /**
     * 已完成班计划数量
     */
    private BigDecimal TEAMPLANFINISHQTY;

    /**
     * 工装ID
     */
    private String TOOLINGID;

    /**
     * 工种ID
     */
    private String TYPEWORKID;

    /**
     * 版本
     */
    private Date VERSION;

    /**
     * 报废数量
     */
    private BigDecimal WASTEQTY;

    /**
     * 焊接任务ID
     */
    private String WELDINGTASKID;

    /**
     * WI文件ID
     */
    private String WIFILEID;

    /**
     * aps当前排产数量
     */
    private BigDecimal APSCURRENTNUM;

    /**
     * 结算状态-0: 未结算,1: 已结算,2: 已驳回,
     */
    private String SETTLEACCOUNTSTATUS;

    /**
     * 主键
     */
    private String ID;

    /**
     * 平衡状态（1：已平衡，2：未平衡）-1: 已平衡,2: 未平衡,
     */
    private String BALANCESTATUS;

    /**
     * 合计工时(分钟)
     */
    private BigDecimal BASETOTALMANHOUR;

    /**
     * 零件订单分批ID
     */
    private String BATCHCOMPONENTORDERID;

    /**
     * 批次号
     */
    private String BATCHNO;

    /**
     * 计划开始时间
     */
    private Date BEGINDATE;

    /**
     * 零件名称
     */
    private String COMPONENTDRAWINGNAME;

    /**
     * 零件图号
     */
    private String COMPONENTDRAWINGNUMBER;

    /**
     * 零件清单ID
     */
    private String COMPONENTGID;

    /**
     * 设备类型ID
     */
    private String DEVICETYPEID;

    /**
     * 派工单生产类型(1手动派工（工艺工序）,2:APS，3:外协，4：外委,5:焊接)-1: 手动派工,2: 外协,3: 外委,4: 焊接,
     */
    private String DISPATCHTYPE;

    /**
     * 计划结束时间
     */
    private Date ENDDATE;

    /**
     * 已报数量
     */
    private BigDecimal FINISHEDNUM;

    /**
     * 是否已删除
     */
    private String HASDELETED;

    /**
     * 热处理文件ID
     */
    private String HEATTREATMENTID;

    /**
     * 检验标准ID
     */
    private String INSPECTIONSTANDARDSID;

    /**
     * 工号
     */
    private String JOBNUMBER;

    /**
     * 审批状态-0: 待审核,1: 撤销,2: 驳回,3: 生产中,4: 已完成,
     */
    private String CHECKSTATUS;

    /**
     * 驳回原因
     */
    private String REASON;

    /**
     * 备注
     */
    private String REMARK;

    /**
     * 零件订单类型-0: 常规,1: 次大屏,2: 小屏,3: 孔组件,4: 挖孔,5: 备料,6: 拼法订单,7: 备用-暂无,8: 固定焊订单,
     */
    private String COMPONENTTYPE;

    /**
     * 弯管图号
     */
    private String ELBOWDRAWINGNUMBER;

    /**
     * 弯管ID
     */
    private String ELBOWID;

    /**
     * 直径(人工设置)
     */
    private String DIAMETER;

    /**
     * 材质(人工设置)
     */
    private String MRL;

    /**
     * 壁厚(人工设置)
     */
    private String WALLTHICK;

    /**
     * 质检点类型(H/W)-0: H,1: W,
     */
    private String QCPOINTTYPE;

    /**
     * 首检质检表单id
     */
    private String FIRSTQCTEMPLATEID;

    /**
     * 互检质检表单id
     */
    private String MUTUALQCTEMPLATEID;

    /**
     * 自检质检表单id
     */
    private String SELFQCTEMPLATEID;

    /**
     * 专检质检表单id
     */
    private String SPECIALQCTEMPLATEID;

    /**
     * 抽检质检表单id
     */
    private String SPOTQCTEMPLATEID;

    public String getMATERIALID() {
        return MATERIALID;
    }

    public void setMATERIALID(String MATERIALID) {
        this.MATERIALID = MATERIALID;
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

    public String getMOMWORKSHOPLD() {
        return MOMWORKSHOPLD;
    }

    public void setMOMWORKSHOPLD(String MOMWORKSHOPLD) {
        this.MOMWORKSHOPLD = MOMWORKSHOPLD;
    }

    public String getPARTORDERPLANID() {
        return PARTORDERPLANID;
    }

    public void setPARTORDERPLANID(String PARTORDERPLANID) {
        this.PARTORDERPLANID = PARTORDERPLANID;
    }

    public String getPARTSDRAWINGNAME() {
        return PARTSDRAWINGNAME;
    }

    public void setPARTSDRAWINGNAME(String PARTSDRAWINGNAME) {
        this.PARTSDRAWINGNAME = PARTSDRAWINGNAME;
    }

    public String getPARTSDRAWINGNUMBER() {
        return PARTSDRAWINGNUMBER;
    }

    public void setPARTSDRAWINGNUMBER(String PARTSDRAWINGNUMBER) {
        this.PARTSDRAWINGNUMBER = PARTSDRAWINGNUMBER;
    }

    public String getPLANSTATUS() {
        return PLANSTATUS;
    }

    public void setPLANSTATUS(String PLANSTATUS) {
        this.PLANSTATUS = PLANSTATUS;
    }

    public String getPROCESSCONTENT() {
        return PROCESSCONTENT;
    }

    public void setPROCESSCONTENT(String PROCESSCONTENT) {
        this.PROCESSCONTENT = PROCESSCONTENT;
    }

    public String getPROCESSNAME() {
        return PROCESSNAME;
    }

    public void setPROCESSNAME(String PROCESSNAME) {
        this.PROCESSNAME = PROCESSNAME;
    }

    public String getPROCESSNO() {
        return PROCESSNO;
    }

    public void setPROCESSNO(String PROCESSNO) {
        this.PROCESSNO = PROCESSNO;
    }

    public String getPROCESSSERIALNUMBER() {
        return PROCESSSERIALNUMBER;
    }

    public void setPROCESSSERIALNUMBER(String PROCESSSERIALNUMBER) {
        this.PROCESSSERIALNUMBER = PROCESSSERIALNUMBER;
    }

    public String getPRODUCTIONSTATUS() {
        return PRODUCTIONSTATUS;
    }

    public void setPRODUCTIONSTATUS(String PRODUCTIONSTATUS) {
        this.PRODUCTIONSTATUS = PRODUCTIONSTATUS;
    }

    public String getPROJECTNAME() {
        return PROJECTNAME;
    }

    public void setPROJECTNAME(String PROJECTNAME) {
        this.PROJECTNAME = PROJECTNAME;
    }

    public String getQCFORMID() {
        return QCFORMID;
    }

    public void setQCFORMID(String QCFORMID) {
        this.QCFORMID = QCFORMID;
    }

    public BigDecimal getQTY() {
        return QTY;
    }

    public void setQTY(BigDecimal QTY) {
        this.QTY = QTY;
    }

    public BigDecimal getQUASIMANHOUR() {
        return QUASIMANHOUR;
    }

    public void setQUASIMANHOUR(BigDecimal QUASIMANHOUR) {
        this.QUASIMANHOUR = QUASIMANHOUR;
    }

    public String getROUTINGDETAILID() {
        return ROUTINGDETAILID;
    }

    public void setROUTINGDETAILID(String ROUTINGDETAILID) {
        this.ROUTINGDETAILID = ROUTINGDETAILID;
    }

    public BigDecimal getSINGLEMANHOUR() {
        return SINGLEMANHOUR;
    }

    public void setSINGLEMANHOUR(BigDecimal SINGLEMANHOUR) {
        this.SINGLEMANHOUR = SINGLEMANHOUR;
    }

    public BigDecimal getTEAMPLANFINISHQTY() {
        return TEAMPLANFINISHQTY;
    }

    public void setTEAMPLANFINISHQTY(BigDecimal TEAMPLANFINISHQTY) {
        this.TEAMPLANFINISHQTY = TEAMPLANFINISHQTY;
    }

    public String getTOOLINGID() {
        return TOOLINGID;
    }

    public void setTOOLINGID(String TOOLINGID) {
        this.TOOLINGID = TOOLINGID;
    }

    public String getTYPEWORKID() {
        return TYPEWORKID;
    }

    public void setTYPEWORKID(String TYPEWORKID) {
        this.TYPEWORKID = TYPEWORKID;
    }

    public Date getVERSION() {
        return VERSION;
    }

    public void setVERSION(Date VERSION) {
        this.VERSION = VERSION;
    }

    public BigDecimal getWASTEQTY() {
        return WASTEQTY;
    }

    public void setWASTEQTY(BigDecimal WASTEQTY) {
        this.WASTEQTY = WASTEQTY;
    }

    public String getWELDINGTASKID() {
        return WELDINGTASKID;
    }

    public void setWELDINGTASKID(String WELDINGTASKID) {
        this.WELDINGTASKID = WELDINGTASKID;
    }

    public String getWIFILEID() {
        return WIFILEID;
    }

    public void setWIFILEID(String WIFILEID) {
        this.WIFILEID = WIFILEID;
    }

    public BigDecimal getAPSCURRENTNUM() {
        return APSCURRENTNUM;
    }

    public void setAPSCURRENTNUM(BigDecimal APSCURRENTNUM) {
        this.APSCURRENTNUM = APSCURRENTNUM;
    }

    public String getSETTLEACCOUNTSTATUS() {
        return SETTLEACCOUNTSTATUS;
    }

    public void setSETTLEACCOUNTSTATUS(String SETTLEACCOUNTSTATUS) {
        this.SETTLEACCOUNTSTATUS = SETTLEACCOUNTSTATUS;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getBALANCESTATUS() {
        return BALANCESTATUS;
    }

    public void setBALANCESTATUS(String BALANCESTATUS) {
        this.BALANCESTATUS = BALANCESTATUS;
    }

    public BigDecimal getBASETOTALMANHOUR() {
        return BASETOTALMANHOUR;
    }

    public void setBASETOTALMANHOUR(BigDecimal BASETOTALMANHOUR) {
        this.BASETOTALMANHOUR = BASETOTALMANHOUR;
    }

    public String getBATCHCOMPONENTORDERID() {
        return BATCHCOMPONENTORDERID;
    }

    public void setBATCHCOMPONENTORDERID(String BATCHCOMPONENTORDERID) {
        this.BATCHCOMPONENTORDERID = BATCHCOMPONENTORDERID;
    }

    public String getBATCHNO() {
        return BATCHNO;
    }

    public void setBATCHNO(String BATCHNO) {
        this.BATCHNO = BATCHNO;
    }

    public Date getBEGINDATE() {
        return BEGINDATE;
    }

    public void setBEGINDATE(Date BEGINDATE) {
        this.BEGINDATE = BEGINDATE;
    }

    public String getCOMPONENTDRAWINGNAME() {
        return COMPONENTDRAWINGNAME;
    }

    public void setCOMPONENTDRAWINGNAME(String COMPONENTDRAWINGNAME) {
        this.COMPONENTDRAWINGNAME = COMPONENTDRAWINGNAME;
    }

    public String getCOMPONENTDRAWINGNUMBER() {
        return COMPONENTDRAWINGNUMBER;
    }

    public void setCOMPONENTDRAWINGNUMBER(String COMPONENTDRAWINGNUMBER) {
        this.COMPONENTDRAWINGNUMBER = COMPONENTDRAWINGNUMBER;
    }

    public String getCOMPONENTGID() {
        return COMPONENTGID;
    }

    public void setCOMPONENTGID(String COMPONENTGID) {
        this.COMPONENTGID = COMPONENTGID;
    }

    public String getDEVICETYPEID() {
        return DEVICETYPEID;
    }

    public void setDEVICETYPEID(String DEVICETYPEID) {
        this.DEVICETYPEID = DEVICETYPEID;
    }

    public String getDISPATCHTYPE() {
        return DISPATCHTYPE;
    }

    public void setDISPATCHTYPE(String DISPATCHTYPE) {
        this.DISPATCHTYPE = DISPATCHTYPE;
    }

    public Date getENDDATE() {
        return ENDDATE;
    }

    public void setENDDATE(Date ENDDATE) {
        this.ENDDATE = ENDDATE;
    }

    public BigDecimal getFINISHEDNUM() {
        return FINISHEDNUM;
    }

    public void setFINISHEDNUM(BigDecimal FINISHEDNUM) {
        this.FINISHEDNUM = FINISHEDNUM;
    }

    public String getHASDELETED() {
        return HASDELETED;
    }

    public void setHASDELETED(String HASDELETED) {
        this.HASDELETED = HASDELETED;
    }

    public String getHEATTREATMENTID() {
        return HEATTREATMENTID;
    }

    public void setHEATTREATMENTID(String HEATTREATMENTID) {
        this.HEATTREATMENTID = HEATTREATMENTID;
    }

    public String getINSPECTIONSTANDARDSID() {
        return INSPECTIONSTANDARDSID;
    }

    public void setINSPECTIONSTANDARDSID(String INSPECTIONSTANDARDSID) {
        this.INSPECTIONSTANDARDSID = INSPECTIONSTANDARDSID;
    }

    public String getJOBNUMBER() {
        return JOBNUMBER;
    }

    public void setJOBNUMBER(String JOBNUMBER) {
        this.JOBNUMBER = JOBNUMBER;
    }

    public String getCHECKSTATUS() {
        return CHECKSTATUS;
    }

    public void setCHECKSTATUS(String CHECKSTATUS) {
        this.CHECKSTATUS = CHECKSTATUS;
    }

    public String getREASON() {
        return REASON;
    }

    public void setREASON(String REASON) {
        this.REASON = REASON;
    }

    public String getREMARK() {
        return REMARK;
    }

    public void setREMARK(String REMARK) {
        this.REMARK = REMARK;
    }

    public String getCOMPONENTTYPE() {
        return COMPONENTTYPE;
    }

    public void setCOMPONENTTYPE(String COMPONENTTYPE) {
        this.COMPONENTTYPE = COMPONENTTYPE;
    }

    public String getELBOWDRAWINGNUMBER() {
        return ELBOWDRAWINGNUMBER;
    }

    public void setELBOWDRAWINGNUMBER(String ELBOWDRAWINGNUMBER) {
        this.ELBOWDRAWINGNUMBER = ELBOWDRAWINGNUMBER;
    }

    public String getELBOWID() {
        return ELBOWID;
    }

    public void setELBOWID(String ELBOWID) {
        this.ELBOWID = ELBOWID;
    }

    public String getDIAMETER() {
        return DIAMETER;
    }

    public void setDIAMETER(String DIAMETER) {
        this.DIAMETER = DIAMETER;
    }

    public String getMRL() {
        return MRL;
    }

    public void setMRL(String MRL) {
        this.MRL = MRL;
    }

    public String getWALLTHICK() {
        return WALLTHICK;
    }

    public void setWALLTHICK(String WALLTHICK) {
        this.WALLTHICK = WALLTHICK;
    }

    public String getQCPOINTTYPE() {
        return QCPOINTTYPE;
    }

    public void setQCPOINTTYPE(String QCPOINTTYPE) {
        this.QCPOINTTYPE = QCPOINTTYPE;
    }

    public String getFIRSTQCTEMPLATEID() {
        return FIRSTQCTEMPLATEID;
    }

    public void setFIRSTQCTEMPLATEID(String FIRSTQCTEMPLATEID) {
        this.FIRSTQCTEMPLATEID = FIRSTQCTEMPLATEID;
    }

    public String getMUTUALQCTEMPLATEID() {
        return MUTUALQCTEMPLATEID;
    }

    public void setMUTUALQCTEMPLATEID(String MUTUALQCTEMPLATEID) {
        this.MUTUALQCTEMPLATEID = MUTUALQCTEMPLATEID;
    }

    public String getSELFQCTEMPLATEID() {
        return SELFQCTEMPLATEID;
    }

    public void setSELFQCTEMPLATEID(String SELFQCTEMPLATEID) {
        this.SELFQCTEMPLATEID = SELFQCTEMPLATEID;
    }

    public String getSPECIALQCTEMPLATEID() {
        return SPECIALQCTEMPLATEID;
    }

    public void setSPECIALQCTEMPLATEID(String SPECIALQCTEMPLATEID) {
        this.SPECIALQCTEMPLATEID = SPECIALQCTEMPLATEID;
    }

    public String getSPOTQCTEMPLATEID() {
        return SPOTQCTEMPLATEID;
    }

    public void setSPOTQCTEMPLATEID(String SPOTQCTEMPLATEID) {
        this.SPOTQCTEMPLATEID = SPOTQCTEMPLATEID;
    }

    public String getWORKGROUPID() {
        return WORKGROUPID;
    }

    public void setWORKGROUPID(String WORKGROUPID) {
        this.WORKGROUPID = WORKGROUPID;
    }

    public String getENDDATESTR() {
        return ENDDATESTR;
    }

    public void setENDDATESTR(String ENDDATESTR) {
        this.ENDDATESTR = ENDDATESTR;
    }

}
