package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmscadatomom.dgmomglfgmscadatomom.back.fgmjk.DispatchOrderSettleAccounts;


import java.math.BigDecimal;


/**
 * 派工单结算信息
 */

public class DispatchOrderSettleAccount extends BaseBean{

    /**
     * 分页使用
     */
    private BigDecimal RN;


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
}
