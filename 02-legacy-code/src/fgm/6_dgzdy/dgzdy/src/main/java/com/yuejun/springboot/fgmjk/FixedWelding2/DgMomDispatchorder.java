package com.yuejun.springboot.fgmjk.FixedWelding2;

import java.math.BigDecimal;
import java.util.Date;

public class DgMomDispatchorder {


    private static final long serialVersionUID = 1L;




    /**
     * 是否需要占用焊口
     * 0不需要，1需要
     */
    private BigDecimal ZYHKZT;


    /**
     * 管屏图号
     */
    private String GPDRAWING;
    private String UDA8;
    private String MOMLEVELCODE;
    /**
     * 焊口总数
     */
    private BigDecimal WELDINGJOINTTOTALNUM;


    /**
     * 新增焊口数
     */
    private BigDecimal ADDWELDSNUMBE;
    /**
     * 焊口是否调整
     */
    private String   REDELIVERYSTATUS;

    /**
     * 年度搜索
     */
    private String SEARCHYEAR;
    /**
     * 月度搜索
     */
    private String SEARCHMONTH;



    private String MOMLONG;
    private String MOMWIDTH;
    private String MOMHEIGHT;

    private String MOMPEPORTINGWORKER;

    /**
     * 撤回数量
     */
    private BigDecimal CHNUMBER;

    /**
     * 任务组
     */
    private String MOMTASKGROUP;

    /**
     * 对接焊口数
     */
    private BigDecimal MOMDJHNUMBER;
    /**
     * 角焊缝焊口数
     */
    private BigDecimal MOMJHFNUMBER;

    /**
     * 焊接长度
     */
    private String MOMWELDLENGTH;

    /**
     * 焊接宽度
     */
    private String MOMWELDWIDTH;

    /**
     * 焊接厚度
     */
    private String MOMWELDTHICKNESS;





    /**
     * 固定焊
     * 计划总量
     */
    private BigDecimal APSCURRENTNUM;


    /**
     * 项目名称
     */
    private String MOMPROJECTNAME;

    /**
     * 项目计划时间
     */
    private String MOMPROJECTPLAN;
    /**
     * 分页使用
     */
    private String SCROLLPLANDATESTR;

    private String SCROLLPLANDATESTR1;
    private String SCROLLPLANDATESTR2;

    private String MOMTOWERDATESTR;
    private BigDecimal RN;
    private String  MOMCREATEEDITCREATED;
    private BigDecimal HKNUMBER;
    private String WELDINGNUMBER;

    private String PROCESSID;

    private String MOMPROCESSNAME;

    /**
     * 搜索关键词
     */
    private String KEY;

    private String SEQNO;

    private String MRL;

    private String WALLTHICK;

    private String DIAMETER;

    /**
     *
     */
    private String SSBJID;

    /**
     *  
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

    private String MOMCREATEEDITDATE;

    /**
     *  
     */
    private String MOMCREATEEDIT_LASTCHANGEDBY;

    /**
     *  
     */
    private Date MOMCREATEEDIT_LASTCHANGEDON;

    /**
     *  
     */
    private String MOMWORKSHOPLD;

    /**
     *  
     */
    private String PARTORDERPLANID;

    /**
     *  
     */
    private String PARTSDRAWINGNAME;

    /**
     *  
     */
    private String PARTSDRAWINGNUMBER;

    /**
     *  
     */
    private String PLANSTATUS;

    /**
     *  
     */
    private String PROCESSCONTENT;

    /**
     *  
     */
    private String PROCESSNAME;

    /**
     *  
     */
    private String PROCESSNO;

    /**
     *  
     */
    private String PROCESSSERIALNUMBER;

    /**
     *  
     */
    private String PRODUCTIONSTATUS;

    /**
     *  
     */
    private String PROJECTNAME;

    /**
     *  
     */
    private String QCFORMID;

    /**
     *  
     */
    private BigDecimal QTY;

    /**
     *  
     */
    private BigDecimal QUASIMANHOUR;

    /**
     *  
     */
    private String ROUTINGDETAILID;

    /**
     *  
     */
    private BigDecimal SINGLEMANHOUR;

    /**
     *  
     */
    private BigDecimal TEAMPLANFINISHQTY;

    /**
     *  
     */
    private String TOOLINGID;

    /**
     *  
     */
    private String TYPEWORKID;

    /**
     *  
     */
    private Date VERSION;

    /**
     *  
     */
    private BigDecimal WASTEQTY;

    /**
     *  
     */
    private String WELDINGTASKID;

    /**
     *  
     */
    private String WIFILEID;


    /**
     *  
     */
    private String SETTLEACCOUNTSTATUS;

    /**
     *  
     */
    private String ID;

    /**
     *  
     */
    private String BALANCESTATUS;

    /**
     *  
     */
    private BigDecimal BASETOTALMANHOUR;

    /**
     *  
     */
    private String BATCHCOMPONENTORDERID;

    /**
     *  
     */
    private String BATCHNO;

    /**
     *  
     */
    private Date BEGINDATE;

    /**
     *  
     */
    private String COMPONENTDRAWINGNAME;

    /**
     *  
     */
    private String COMPONENTDRAWINGNUMBER;

    /**
     *  
     */
    private String COMPONENTGID;

    /**
     *  
     */
    private String DEVICETYPEID;

    /**
     *  
     */
    private String DISPATCHTYPE;

    /**
     *  
     */
    private Date ENDDATE;

    /**
     *  
     */
    private BigDecimal FINISHEDNUM;

    /**
     *  
     */
    private String HASDELETED;

    /**
     *  
     */
    private String HEATTREATMENTID;

    /**
     *  
     */
    private String INSPECTIONSTANDARDSID;

    /**
     *  
     */
    private String JOBNUMBER;

    /**
     *    <span v-if="row.checkStatus==0"> 待审核</span>
     *    <span v-if="row.checkStatus==1" >撤销</span>
     *    <span v-if="row.checkStatus==2"> 驳回</span>
     *    <span v-if="row.checkStatus==3"> 生产中</span>
     *    <span v-if="row.checkStatus==4"> 已完成</span>
     *    <span v-if="row.checkStatus==5"> 已审核</span>
     */
    private String CHECKSTATUS;

    /**
     *  
     */
    private String REASON;

    /**
     *  
     */
    private String REMARK;

    /**
     *  
     */
    private String COMPONENTTYPE;

    /**
     *  
     */
    private String ELBOWDRAWINGNUMBER;

    /**
     *  
     */
    private String ELBOWID;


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

    public String getKEY() {
        return KEY;
    }

    public void setKEY(String KEY) {
        this.KEY = KEY;
    }

    public String getSSBJID() {
        return SSBJID;
    }

    public void setSSBJID(String SSBJID) {
        this.SSBJID = SSBJID;
    }

    public String getSEQNO() {
        return SEQNO;
    }

    public void setSEQNO(String SEQNO) {
        this.SEQNO = SEQNO;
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

    public String getDIAMETER() {
        return DIAMETER;
    }

    public void setDIAMETER(String DIAMETER) {
        this.DIAMETER = DIAMETER;
    }

    public String getMOMPROCESSNAME() {
        return MOMPROCESSNAME;
    }

    public void setMOMPROCESSNAME(String MOMPROCESSNAME) {
        this.MOMPROCESSNAME = MOMPROCESSNAME;
    }

    public String getPROCESSID() {
        return PROCESSID;
    }

    public void setPROCESSID(String PROCESSID) {
        this.PROCESSID = PROCESSID;
    }

    public String getMOMCREATEEDITDATE() {
        return MOMCREATEEDITDATE;
    }

    public void setMOMCREATEEDITDATE(String MOMCREATEEDITDATE) {
        this.MOMCREATEEDITDATE = MOMCREATEEDITDATE;
    }

    public String getWELDINGNUMBER() {
        return WELDINGNUMBER;
    }

    public BigDecimal getHKNUMBER() {
        return HKNUMBER;
    }

    public void setHKNUMBER(BigDecimal HKNUMBER) {
        this.HKNUMBER = HKNUMBER;
    }

    public void setWELDINGNUMBER(String WELDINGNUMBER) {
        this.WELDINGNUMBER = WELDINGNUMBER;
    }

    public String getMOMCREATEEDITCREATED() {
        return MOMCREATEEDITCREATED;
    }

    public void setMOMCREATEEDITCREATED(String MOMCREATEEDITCREATED) {
        this.MOMCREATEEDITCREATED = MOMCREATEEDITCREATED;
    }

    public BigDecimal getRN() {
        return RN;
    }

    public void setRN(BigDecimal RN) {
        this.RN = RN;
    }

    public String getMOMTOWERDATESTR() {
        return MOMTOWERDATESTR;
    }

    public void setMOMTOWERDATESTR(String MOMTOWERDATESTR) {
        this.MOMTOWERDATESTR = MOMTOWERDATESTR;
    }

    public String getSCROLLPLANDATESTR() {
        return SCROLLPLANDATESTR;
    }

    public void setSCROLLPLANDATESTR(String SCROLLPLANDATESTR) {
        this.SCROLLPLANDATESTR = SCROLLPLANDATESTR;
    }

    public String getSCROLLPLANDATESTR1() {
        return SCROLLPLANDATESTR1;
    }

    public void setSCROLLPLANDATESTR1(String SCROLLPLANDATESTR1) {
        this.SCROLLPLANDATESTR1 = SCROLLPLANDATESTR1;
    }

    public String getSCROLLPLANDATESTR2() {
        return SCROLLPLANDATESTR2;
    }

    public void setSCROLLPLANDATESTR2(String SCROLLPLANDATESTR2) {
        this.SCROLLPLANDATESTR2 = SCROLLPLANDATESTR2;
    }

    public String getMOMPROJECTNAME() {
        return MOMPROJECTNAME;
    }

    public void setMOMPROJECTNAME(String MOMPROJECTNAME) {
        this.MOMPROJECTNAME = MOMPROJECTNAME;
    }

    public String getMOMPROJECTPLAN() {
        return MOMPROJECTPLAN;
    }

    public void setMOMPROJECTPLAN(String MOMPROJECTPLAN) {
        this.MOMPROJECTPLAN = MOMPROJECTPLAN;
    }

    public BigDecimal getMOMDJHNUMBER() {
        return MOMDJHNUMBER;
    }

    public void setMOMDJHNUMBER(BigDecimal MOMDJHNUMBER) {
        this.MOMDJHNUMBER = MOMDJHNUMBER;
    }

    public BigDecimal getMOMJHFNUMBER() {
        return MOMJHFNUMBER;
    }

    public void setMOMJHFNUMBER(BigDecimal MOMJHFNUMBER) {
        this.MOMJHFNUMBER = MOMJHFNUMBER;
    }

    public String getMOMTASKGROUP() {
        return MOMTASKGROUP;
    }

    public void setMOMTASKGROUP(String MOMTASKGROUP) {
        this.MOMTASKGROUP = MOMTASKGROUP;
    }

    public String getMOMWELDLENGTH() {
        return MOMWELDLENGTH;
    }

    public void setMOMWELDLENGTH(String MOMWELDLENGTH) {
        this.MOMWELDLENGTH = MOMWELDLENGTH;
    }

    public String getMOMWELDWIDTH() {
        return MOMWELDWIDTH;
    }

    public void setMOMWELDWIDTH(String MOMWELDWIDTH) {
        this.MOMWELDWIDTH = MOMWELDWIDTH;
    }

    public String getMOMWELDTHICKNESS() {
        return MOMWELDTHICKNESS;
    }

    public void setMOMWELDTHICKNESS(String MOMWELDTHICKNESS) {
        this.MOMWELDTHICKNESS = MOMWELDTHICKNESS;
    }

    public BigDecimal getCHNUMBER() {
        return CHNUMBER;
    }

    public void setCHNUMBER(BigDecimal CHNUMBER) {
        this.CHNUMBER = CHNUMBER;
    }

    public String getMOMPEPORTINGWORKER() {
        return MOMPEPORTINGWORKER;
    }

    public void setMOMPEPORTINGWORKER(String MOMPEPORTINGWORKER) {
        this.MOMPEPORTINGWORKER = MOMPEPORTINGWORKER;
    }

    public String getMOMLONG() {
        return MOMLONG;
    }

    public void setMOMLONG(String MOMLONG) {
        this.MOMLONG = MOMLONG;
    }

    public String getMOMWIDTH() {
        return MOMWIDTH;
    }

    public void setMOMWIDTH(String MOMWIDTH) {
        this.MOMWIDTH = MOMWIDTH;
    }

    public String getMOMHEIGHT() {
        return MOMHEIGHT;
    }

    public void setMOMHEIGHT(String MOMHEIGHT) {
        this.MOMHEIGHT = MOMHEIGHT;
    }

    public String getSEARCHYEAR() {
        return SEARCHYEAR;
    }

    public void setSEARCHYEAR(String SEARCHYEAR) {
        this.SEARCHYEAR = SEARCHYEAR;
    }

    public String getSEARCHMONTH() {
        return SEARCHMONTH;
    }

    public void setSEARCHMONTH(String SEARCHMONTH) {
        this.SEARCHMONTH = SEARCHMONTH;
    }


    public BigDecimal getWELDINGJOINTTOTALNUM() {
        return WELDINGJOINTTOTALNUM;
    }

    public void setWELDINGJOINTTOTALNUM(BigDecimal WELDINGJOINTTOTALNUM) {
        this.WELDINGJOINTTOTALNUM = WELDINGJOINTTOTALNUM;
    }

    public BigDecimal getADDWELDSNUMBE() {
        return ADDWELDSNUMBE;
    }

    public void setADDWELDSNUMBE(BigDecimal ADDWELDSNUMBE) {
        this.ADDWELDSNUMBE = ADDWELDSNUMBE;
    }

    public String getREDELIVERYSTATUS() {
        return REDELIVERYSTATUS;
    }

    public void setREDELIVERYSTATUS(String REDELIVERYSTATUS) {
        this.REDELIVERYSTATUS = REDELIVERYSTATUS;
    }

    public String getMOMLEVELCODE() {
        return MOMLEVELCODE;
    }

    public void setMOMLEVELCODE(String MOMLEVELCODE) {
        this.MOMLEVELCODE = MOMLEVELCODE;
    }

    public String getUDA8() {
        return UDA8;
    }

    public void setUDA8(String UDA8) {
        this.UDA8 = UDA8;
    }

    public String getGPDRAWING() {
        return GPDRAWING;
    }

    public void setGPDRAWING(String GPDRAWING) {
        this.GPDRAWING = GPDRAWING;
    }

    /**
     *  管屏焊缝总数
     */
    private BigDecimal TOTALBUTTWELDS;

    public BigDecimal getTOTALBUTTWELDS() {
        return TOTALBUTTWELDS;
    }

    public void setTOTALBUTTWELDS(BigDecimal TOTALBUTTWELDS) {
        this.TOTALBUTTWELDS = TOTALBUTTWELDS;
    }

    public BigDecimal getZYHKZT() {
        return ZYHKZT;
    }

    public void setZYHKZT(BigDecimal ZYHKZT) {
        this.ZYHKZT = ZYHKZT;
    }

    private String MOMWELDCODE;

    public String getMOMWELDCODE() {
        return MOMWELDCODE;
    }

    public void setMOMWELDCODE(String MOMWELDCODE) {
        this.MOMWELDCODE = MOMWELDCODE;
    }

    private String NEXTSTARTNUMBER;

    public String getNEXTSTARTNUMBER() {
        return NEXTSTARTNUMBER;
    }

    public void setNEXTSTARTNUMBER(String NEXTSTARTNUMBER) {
        this.NEXTSTARTNUMBER = NEXTSTARTNUMBER;
    }

}
