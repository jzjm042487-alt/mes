package com.yuejun.springboot.fgmjk.DispatchOrderSettleAccounts;


import java.math.BigDecimal;


/**
 * 派工单结算信息
 */

public class DispatchOrderSettleAccount extends BaseBean {

    /**
     * 材质
     */
    private String MOMMATERIALQUALITY;
    /**
     * 规格
     */
    private String SPECIFICATION;

    /**
     * 零件名称
     */
    private String COMPNAME;
    /**
     * 工号
     */
    private String MOMJOBNUMBER;
    /**
     * 零件图号
     */
    private String DRAWING;

    /**
     * 部件图号
     */
    private String MOMPARTSDRAWINGNUMBER;

    /**
     * 数据所属车间
     */
    private String MOMWORKSHOPLD;

    /**
     * 数据所属车间
     */
    private String WORKSHOPLD;

    /**
     * 自动焊任务ID
     */
    private String ZDHTASKID;

    /**
     * 设备类型ID
     */
    private String DEVICETYPEID;

    /**
     * 结束时间
     */

    private String ENDDATESTR;


    /**
     * 结束时间
     */
    private String BEGINDATE;

    /**
     * 本次下发量
     */
    private String BCXFNUBER;
    private BigDecimal RN;

    /**
     * 报工数量
     */
    private BigDecimal REPORTQTY;

    /**
     * 派工单
     */
    private String DISPATCHORDERID;

    /**
     * 分批订单ID
     */

    private String BATCHCOMPONENTORDERID;

    /**
     * 零件订单ID
     */
    private String COMPONENTORDERID;
    /**
     * 派工单完成进度
     */
    private String SCHEDULE;

    /**
     * 派工单完成进度
     */
    private BigDecimal SCHEDULEI;

    /**
     * 结算状态
     */
    private String SETTLEACCOUNTSTATUS;

    /**
     * 派工单ID
     */
    private String ID;

    /**
     * 派工单明细ID
     */
    private String DETAILID;


    /**
     * 部件计划ID
     */
    private String PARTORDERPLANID;

    /**
     * 批次号
     */
    private String BATCHNO;

    /**
     * 工号
     */
    private String JOBNUMBER;

    /**
     * 部件图号
     */
    private String PARTSDRAWINGNUMBER;
    /**
     * 部件名称
     */
    private String PARTSDRAWINGNAME;
    /**
     * 派工单生产状态(0:未开工,1:已开工,2:已完工,11:已暂停)
     */
    private String PRODUCTIONSTATUS;
    /**
     * 工序编码
     */
    private String PROCESSSERIALNUMBER;
    /**
     * 工序序号
     */
    private String PROCESSNO;
    /**
     * 工序名称
     */
    private String PROCESSNAME;
    /**
     * 工序内容
     */
    private String PROCESSCONTENT;
    /**
     * 项目名称
     */
    private String PROJECTNAME;
    /**
     * 零件名称
     */
    private String COMPONENTDRAWINGNAME;
    /**
     * 零件图号
     */
    private String COMPONENTDRAWINGNUMBER;

    /**
     * 标准产品ID，物料ID
     */
    private String MATERIALID;

    /**
     * 计划数量
     */
    private BigDecimal QTY;

    /**
     * 完成数量
     */
    private BigDecimal FINISHEDNUM;


    /**
     * 单件工时
     */
    private BigDecimal SINGLEMANHOUR;

    /**
     * 准结工时
     */
    private BigDecimal QUASIMANHOUR;

    /**
     * 合计工时
     */
    private BigDecimal BASETOTALMANHOUR;

    /**
     * 合计工时
     */
    private String BASETOTALMANHOURSTR;


    /**
     * 派工时间
     * @return
     */
    private String DISPATCHDATE;

    /**
     * 报工状态
     */
    private String REPORTSTATUS;

    /**
     * 派工数量
     */
    private BigDecimal DISPATCHNUMBER;


    /**
     * 班组名称
     */
    private String MOMTEAMNAME;

    /**
     * 班组ID
     */
    private String TEAMID;

    public String getMOMTEAMNAME() {
        return MOMTEAMNAME;
    }

    public void setMOMTEAMNAME(String MOMTEAMNAME) {
        this.MOMTEAMNAME = MOMTEAMNAME;
    }

    public String getTEAMID() {
        return TEAMID;
    }

    public void setTEAMID(String TEAMID) {
        this.TEAMID = TEAMID;
    }

    public String getDISPATCHDATE() {
        return DISPATCHDATE;
    }

    public void setDISPATCHDATE(String DISPATCHDATE) {
        this.DISPATCHDATE = DISPATCHDATE;
    }

    public String getREPORTSTATUS() {
        return REPORTSTATUS;
    }

    public void setREPORTSTATUS(String REPORTSTATUS) {
        this.REPORTSTATUS = REPORTSTATUS;
    }

    public BigDecimal getDISPATCHNUMBER() {
        return DISPATCHNUMBER;
    }

    public void setDISPATCHNUMBER(BigDecimal DISPATCHNUMBER) {
        this.DISPATCHNUMBER = DISPATCHNUMBER;
    }

    public String getBASETOTALMANHOURSTR() {
        return BASETOTALMANHOURSTR;
    }

    public void setBASETOTALMANHOURSTR(String BASETOTALMANHOURSTR) {
        this.BASETOTALMANHOURSTR = BASETOTALMANHOURSTR;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getBATCHNO() {
        return BATCHNO;
    }

    public void setBATCHNO(String BATCHNO) {
        this.BATCHNO = BATCHNO;
    }

    public String getJOBNUMBER() {
        return JOBNUMBER;
    }

    public void setJOBNUMBER(String JOBNUMBER) {
        this.JOBNUMBER = JOBNUMBER;
    }

    public String getPARTSDRAWINGNUMBER() {
        return PARTSDRAWINGNUMBER;
    }

    public void setPARTSDRAWINGNUMBER(String PARTSDRAWINGNUMBER) {
        this.PARTSDRAWINGNUMBER = PARTSDRAWINGNUMBER;
    }

    public String getPARTSDRAWINGNAME() {
        return PARTSDRAWINGNAME;
    }

    public void setPARTSDRAWINGNAME(String PARTSDRAWINGNAME) {
        this.PARTSDRAWINGNAME = PARTSDRAWINGNAME;
    }

    public String getPRODUCTIONSTATUS() {
        return PRODUCTIONSTATUS;
    }

    public void setPRODUCTIONSTATUS(String PRODUCTIONSTATUS) {
        this.PRODUCTIONSTATUS = PRODUCTIONSTATUS;
    }

    public String getPROCESSSERIALNUMBER() {
        return PROCESSSERIALNUMBER;
    }

    public void setPROCESSSERIALNUMBER(String PROCESSSERIALNUMBER) {
        this.PROCESSSERIALNUMBER = PROCESSSERIALNUMBER;
    }

    public String getPROCESSNO() {
        return PROCESSNO;
    }

    public void setPROCESSNO(String PROCESSNO) {
        this.PROCESSNO = PROCESSNO;
    }

    public String getPROCESSNAME() {
        return PROCESSNAME;
    }

    public void setPROCESSNAME(String PROCESSNAME) {
        this.PROCESSNAME = PROCESSNAME;
    }

    public String getPROCESSCONTENT() {
        return PROCESSCONTENT;
    }

    public void setPROCESSCONTENT(String PROCESSCONTENT) {
        this.PROCESSCONTENT = PROCESSCONTENT;
    }

    public String getPROJECTNAME() {
        return PROJECTNAME;
    }

    public void setPROJECTNAME(String PROJECTNAME) {
        this.PROJECTNAME = PROJECTNAME;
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

    public String getMATERIALID() {
        return MATERIALID;
    }

    public void setMATERIALID(String MATERIALID) {
        this.MATERIALID = MATERIALID;
    }

    public BigDecimal getQTY() {
        return QTY;
    }

    public void setQTY(BigDecimal QTY) {
        this.QTY = QTY;
    }

    public BigDecimal getFINISHEDNUM() {
        return FINISHEDNUM;
    }

    public void setFINISHEDNUM(BigDecimal FINISHEDNUM) {
        this.FINISHEDNUM = FINISHEDNUM;
    }

    public BigDecimal getSINGLEMANHOUR() {
        return SINGLEMANHOUR;
    }

    public void setSINGLEMANHOUR(BigDecimal SINGLEMANHOUR) {
        this.SINGLEMANHOUR = SINGLEMANHOUR;
    }

    public BigDecimal getQUASIMANHOUR() {
        return QUASIMANHOUR;
    }

    public void setQUASIMANHOUR(BigDecimal QUASIMANHOUR) {
        this.QUASIMANHOUR = QUASIMANHOUR;
    }

    public BigDecimal getBASETOTALMANHOUR() {
        return BASETOTALMANHOUR;
    }

    public void setBASETOTALMANHOUR(BigDecimal BASETOTALMANHOUR) {
        this.BASETOTALMANHOUR = BASETOTALMANHOUR;
    }


    public String getPARTORDERPLANID() {
        return PARTORDERPLANID;
    }

    public void setPARTORDERPLANID(String PARTORDERPLANID) {
        this.PARTORDERPLANID = PARTORDERPLANID;
    }

    public String getDETAILID() {
        return DETAILID;
    }

    public void setDETAILID(String DETAILID) {
        this.DETAILID = DETAILID;
    }

    public BigDecimal getRN() {
        return RN;
    }

    public void setRN(BigDecimal RN) {
        this.RN = RN;
    }

    public String getSETTLEACCOUNTSTATUS() {
        return SETTLEACCOUNTSTATUS;
    }

    public void setSETTLEACCOUNTSTATUS(String SETTLEACCOUNTSTATUS) {
        this.SETTLEACCOUNTSTATUS = SETTLEACCOUNTSTATUS;
    }

    public String getSCHEDULE() {
        return SCHEDULE;
    }

    public void setSCHEDULE(String SCHEDULE) {
        this.SCHEDULE = SCHEDULE;
    }

    public String getDISPATCHORDERID() {
        return DISPATCHORDERID;
    }

    public void setDISPATCHORDERID(String DISPATCHORDERID) {
        this.DISPATCHORDERID = DISPATCHORDERID;
    }

    public BigDecimal getSCHEDULEI() {
        return SCHEDULEI;
    }

    public void setSCHEDULEI(BigDecimal SCHEDULEI) {
        this.SCHEDULEI = SCHEDULEI;
    }

    public BigDecimal getREPORTQTY() {
        return REPORTQTY;
    }

    public void setREPORTQTY(BigDecimal REPORTQTY) {
        this.REPORTQTY = REPORTQTY;
    }

    public String getBATCHCOMPONENTORDERID() {
        return BATCHCOMPONENTORDERID;
    }

    public void setBATCHCOMPONENTORDERID(String BATCHCOMPONENTORDERID) {
        this.BATCHCOMPONENTORDERID = BATCHCOMPONENTORDERID;
    }

    public String getCOMPONENTORDERID() {
        return COMPONENTORDERID;
    }

    public void setCOMPONENTORDERID(String COMPONENTORDERID) {
        this.COMPONENTORDERID = COMPONENTORDERID;
    }

    public String getBCXFNUBER() {
        return BCXFNUBER;
    }

    public void setBCXFNUBER(String BCXFNUBER) {
        this.BCXFNUBER = BCXFNUBER;
    }

    public String getENDDATESTR() {
        return ENDDATESTR;
    }

    public void setENDDATESTR(String ENDDATESTR) {
        this.ENDDATESTR = ENDDATESTR;
    }

    public String getBEGINDATE() {
        return BEGINDATE;
    }

    public void setBEGINDATE(String BEGINDATE) {
        this.BEGINDATE = BEGINDATE;
    }

    public String getDEVICETYPEID() {
        return DEVICETYPEID;
    }

    public void setDEVICETYPEID(String DEVICETYPEID) {
        this.DEVICETYPEID = DEVICETYPEID;
    }

    public String getZDHTASKID() {
        return ZDHTASKID;
    }

    public void setZDHTASKID(String ZDHTASKID) {
        this.ZDHTASKID = ZDHTASKID;
    }

    public String getWORKSHOPLD() {
        return WORKSHOPLD;
    }

    public void setWORKSHOPLD(String WORKSHOPLD) {
        this.WORKSHOPLD = WORKSHOPLD;
    }

    public String getMOMWORKSHOPLD() {
        return MOMWORKSHOPLD;
    }

    public void setMOMWORKSHOPLD(String MOMWORKSHOPLD) {
        this.MOMWORKSHOPLD = MOMWORKSHOPLD;
    }

    public String getMOMPARTSDRAWINGNUMBER() {
        return MOMPARTSDRAWINGNUMBER;
    }

    public void setMOMPARTSDRAWINGNUMBER(String MOMPARTSDRAWINGNUMBER) {
        this.MOMPARTSDRAWINGNUMBER = MOMPARTSDRAWINGNUMBER;
    }

    public String getDRAWING() {
        return DRAWING;
    }

    public void setDRAWING(String DRAWING) {
        this.DRAWING = DRAWING;
    }

    public String getMOMJOBNUMBER() {
        return MOMJOBNUMBER;
    }

    public void setMOMJOBNUMBER(String MOMJOBNUMBER) {
        this.MOMJOBNUMBER = MOMJOBNUMBER;
    }

    public String getCOMPNAME() {
        return COMPNAME;
    }

    public void setCOMPNAME(String COMPNAME) {
        this.COMPNAME = COMPNAME;
    }

    public String getMOMMATERIALQUALITY() {
        return MOMMATERIALQUALITY;
    }

    public void setMOMMATERIALQUALITY(String MOMMATERIALQUALITY) {
        this.MOMMATERIALQUALITY = MOMMATERIALQUALITY;
    }

    public String getSPECIFICATION() {
        return SPECIFICATION;
    }

    public void setSPECIFICATION(String SPECIFICATION) {
        this.SPECIFICATION = SPECIFICATION;
    }
}
