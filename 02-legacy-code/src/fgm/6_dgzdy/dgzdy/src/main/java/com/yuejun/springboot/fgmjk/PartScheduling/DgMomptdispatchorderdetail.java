package com.yuejun.springboot.fgmjk.PartScheduling;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 派工单明细
 */
public class DgMomptdispatchorderdetail {

    private static final long serialVersionUID = 1L;

    private String MERGELENGTH;
    private String JKSTATUS;

    /**
     * 切法明细的零件长度
     */
    private BigDecimal QFMXLENGTH;
    private String JOBNUMBER;

    private BigDecimal PARTQUANTITY;

    private BigDecimal MOMBLXFS;

    private String PARTSDRAWINGNUMBER;

    //左倒角
    private String LEFTCHAMFER;
    //左内镗
    private String LEFTINSIDEBORING;
    //右倒角
    private String RIGHTCHAMFER;
    //右内镗
    private String RIGHTLNSIDEBORING;

    //左磨光(102)
    private String LEFTPOLISH;
    //右磨光(102)
    private String RIGHTPOLISH;








    private String PLANDATESTR;

    private String PLANENDDATESTR;

    //MomQfbMxIds：切法表明细ID（多个用逗号隔开）
    private String MOMQFBMXIDS;

    private String MOMQFBMXID;

    private String PROCESSNAME;

    private String FZZD;

    private String ERFZZD;

    private String QFBID;

    private String QFBMOMLENGTH;

    private String QFBMOMMATERIALQUALITY;

    private String QFBMOMNUMBER;

    private String QFBMOMPIPESECTION;

    private String QFBMOMPLJLBID;

    private String QFBMOMSPECIFICATIONS;

    private String QFBMOMPARTORDERPLANIDS;

    private String QFBMOMRAWMATERIALID;

    private String QFBMOMOUTSIDEDIAMETER;

    private String QFBMOMWALLTHICKNESS;

    /**
     * 生产订单分批表的零件长度
     */
    private BigDecimal LENGTHNUM;
    /**
     * 生产订单分批ID
     */
    private String BATCHCOMPONENTORDERID;
    /**
     * 班次名称
     */
    private String MOMCLASSESNAME;
    /**
     * 报工数量
     */
    private BigDecimal REPORTQTY;

    /**
     * 分组号(aps)
     */
    private String GROUPNO;

    /**
     * 生产线ID(aps)(关联DgYjylineManagement : 产线管理 的ID)
     */
    private String PRODUCTIONLINEID;

    /**
     * 顺序号(aps)
     */
    private String SEQUENCENO;

    /**
     * 平衡单号
     */
    private String BALANCEORDERNUMBER;

    /**
     * 平衡单顺序号
     */
    private String BALANCESEQUENCENUMBER;

    /**
     * 结算状态-0: 未结算,1: 已结算,2: 已驳回,
     */
    private String SETTLEACCOUNTSTATUS;

    /**
     * 集控锁定-1: 未锁定,2: 锁定,
     */
    private String CENTRALIZEDLOCKING;

    /**
     * 是否为原料-0: 否,1: 是,
     */
    private String RAWMATERIAL;

    /**
     * 是否为APS生成-0: 否,1: 是,
     */
    private String APSGENERATE;

    /**
     * 切法ID(aps)
     */
    private String CUTTINGWAYID;

    /**
     * 主键
     */
    private String ID;

    /**
     * 派工时间
     */
    private Date DISPATCHDATE;

    /**
     * 派工数量(班计划数量)
     */
    private BigDecimal DISPATCHNUMBER;

    /**
     * 派工单ID(关联DGMOMGLDispatchOrder : 班组派工单派工 的ID)
     */
    private String DISPATCHORDERID;

    /**
     * 派工单生产类型(1手动派工（工艺工序）,2:排料(备料工序)，3:外协，4：外委,5:焊接)-1: 手动派工,2: 外协,3: 外委,4: 焊接,
     */
    private String DISPATCHTYPE;

    /**
     * 派工人ID(关联GspUser : 用户 的ID)
     */
    private String DISPATCHWORKERID;

    /**
     * 是否已删除
     */
    private String HASDELETED;

    /**
     * 物料规格(来源于物料基础数据表)(关联DgFgmBzComponent : 物料管理实体 的ID)
     */
    private String MATERIALSPECIFICATION;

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
     * 计划日期
     */
    private Date PLANDATE;

    /**
     * 计划结束时间
     */
    private Date PLANENDDATE;

    /**
     * 工序备注
     */
    private String PROCESSREMARK;

    /**
     * 返修数量
     */
    private BigDecimal REPAIRQUANTITY;

    /**
     * 报工时间
     */
    private Date REPORTDATE;

    /**
     * 报工人ID(关联GspUser : 用户 的ID)
     */
    private String REPORTERID;

    /**
     * 报工状态-0: 未报工,1: 已报工,2: 已完工,11: 已暂停,
     */
    private String REPORTSTATUS;

    /**
     * 班次(关联DgYjyClassesManage : 班次管理 的ID)
     */
    private String TEAMCLASSES;

    /**
     * 班组(关联DGMOMGLHQYBZGL : 班组管理 的ID)
     */
    private String TEAMID;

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
     * 弯管ID(关联DGMOMGLLXLLDWG : 落料单弯管表 的ID)
     */
    private String ELBOWID;

    /**
     * 划线完工数量
     */
    private BigDecimal LINEATIONFINSHNUM;

    /**
     * 产线明细
     * @return
     */
    private String MOMLINENAME;


    public String getBATCHCOMPONENTORDERID() {
        return BATCHCOMPONENTORDERID;
    }

    public void setBATCHCOMPONENTORDERID(String BATCHCOMPONENTORDERID) {
        this.BATCHCOMPONENTORDERID = BATCHCOMPONENTORDERID;
    }

    public String getMOMLINENAME() {
        return MOMLINENAME;
    }

    public void setMOMLINENAME(String MOMLINENAME) {
        this.MOMLINENAME = MOMLINENAME;
    }

    public BigDecimal getREPORTQTY() {
        return REPORTQTY;
    }

    public void setREPORTQTY(BigDecimal REPORTQTY) {
        this.REPORTQTY = REPORTQTY;
    }

    public String getGROUPNO() {
        return GROUPNO;
    }

    public void setGROUPNO(String GROUPNO) {
        this.GROUPNO = GROUPNO;
    }

    public String getPRODUCTIONLINEID() {
        return PRODUCTIONLINEID;
    }

    public void setPRODUCTIONLINEID(String PRODUCTIONLINEID) {
        this.PRODUCTIONLINEID = PRODUCTIONLINEID;
    }

    public String getSEQUENCENO() {
        return SEQUENCENO;
    }

    public void setSEQUENCENO(String SEQUENCENO) {
        this.SEQUENCENO = SEQUENCENO;
    }

    public String getBALANCEORDERNUMBER() {
        return BALANCEORDERNUMBER;
    }

    public void setBALANCEORDERNUMBER(String BALANCEORDERNUMBER) {
        this.BALANCEORDERNUMBER = BALANCEORDERNUMBER;
    }

    public String getBALANCESEQUENCENUMBER() {
        return BALANCESEQUENCENUMBER;
    }

    public void setBALANCESEQUENCENUMBER(String BALANCESEQUENCENUMBER) {
        this.BALANCESEQUENCENUMBER = BALANCESEQUENCENUMBER;
    }

    public String getSETTLEACCOUNTSTATUS() {
        return SETTLEACCOUNTSTATUS;
    }

    public void setSETTLEACCOUNTSTATUS(String SETTLEACCOUNTSTATUS) {
        this.SETTLEACCOUNTSTATUS = SETTLEACCOUNTSTATUS;
    }

    public String getCENTRALIZEDLOCKING() {
        return CENTRALIZEDLOCKING;
    }

    public void setCENTRALIZEDLOCKING(String CENTRALIZEDLOCKING) {
        this.CENTRALIZEDLOCKING = CENTRALIZEDLOCKING;
    }

    public String getRAWMATERIAL() {
        return RAWMATERIAL;
    }

    public void setRAWMATERIAL(String RAWMATERIAL) {
        this.RAWMATERIAL = RAWMATERIAL;
    }

    public String getAPSGENERATE() {
        return APSGENERATE;
    }

    public void setAPSGENERATE(String APSGENERATE) {
        this.APSGENERATE = APSGENERATE;
    }

    public String getCUTTINGWAYID() {
        return CUTTINGWAYID;
    }

    public void setCUTTINGWAYID(String CUTTINGWAYID) {
        this.CUTTINGWAYID = CUTTINGWAYID;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public Date getDISPATCHDATE() {
        return DISPATCHDATE;
    }

    public void setDISPATCHDATE(Date DISPATCHDATE) {
        this.DISPATCHDATE = DISPATCHDATE;
    }

    public BigDecimal getDISPATCHNUMBER() {
        return DISPATCHNUMBER;
    }

    public void setDISPATCHNUMBER(BigDecimal DISPATCHNUMBER) {
        this.DISPATCHNUMBER = DISPATCHNUMBER;
    }

    public String getDISPATCHORDERID() {
        return DISPATCHORDERID;
    }

    public void setDISPATCHORDERID(String DISPATCHORDERID) {
        this.DISPATCHORDERID = DISPATCHORDERID;
    }

    public String getDISPATCHTYPE() {
        return DISPATCHTYPE;
    }

    public void setDISPATCHTYPE(String DISPATCHTYPE) {
        this.DISPATCHTYPE = DISPATCHTYPE;
    }

    public String getDISPATCHWORKERID() {
        return DISPATCHWORKERID;
    }

    public void setDISPATCHWORKERID(String DISPATCHWORKERID) {
        this.DISPATCHWORKERID = DISPATCHWORKERID;
    }

    public String getHASDELETED() {
        return HASDELETED;
    }

    public void setHASDELETED(String HASDELETED) {
        this.HASDELETED = HASDELETED;
    }

    public String getMATERIALSPECIFICATION() {
        return MATERIALSPECIFICATION;
    }

    public void setMATERIALSPECIFICATION(String MATERIALSPECIFICATION) {
        this.MATERIALSPECIFICATION = MATERIALSPECIFICATION;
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

    public Date getPLANDATE() {
        return PLANDATE;
    }

    public void setPLANDATE(Date PLANDATE) {
        this.PLANDATE = PLANDATE;
    }

    public Date getPLANENDDATE() {
        return PLANENDDATE;
    }

    public void setPLANENDDATE(Date PLANENDDATE) {
        this.PLANENDDATE = PLANENDDATE;
    }

    public String getPROCESSREMARK() {
        return PROCESSREMARK;
    }

    public void setPROCESSREMARK(String PROCESSREMARK) {
        this.PROCESSREMARK = PROCESSREMARK;
    }

    public BigDecimal getREPAIRQUANTITY() {
        return REPAIRQUANTITY;
    }

    public void setREPAIRQUANTITY(BigDecimal REPAIRQUANTITY) {
        this.REPAIRQUANTITY = REPAIRQUANTITY;
    }

    public Date getREPORTDATE() {
        return REPORTDATE;
    }

    public void setREPORTDATE(Date REPORTDATE) {
        this.REPORTDATE = REPORTDATE;
    }

    public String getREPORTERID() {
        return REPORTERID;
    }

    public void setREPORTERID(String REPORTERID) {
        this.REPORTERID = REPORTERID;
    }

    public String getREPORTSTATUS() {
        return REPORTSTATUS;
    }

    public void setREPORTSTATUS(String REPORTSTATUS) {
        this.REPORTSTATUS = REPORTSTATUS;
    }

    public String getTEAMCLASSES() {
        return TEAMCLASSES;
    }

    public void setTEAMCLASSES(String TEAMCLASSES) {
        this.TEAMCLASSES = TEAMCLASSES;
    }

    public String getTEAMID() {
        return TEAMID;
    }

    public void setTEAMID(String TEAMID) {
        this.TEAMID = TEAMID;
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

    public String getELBOWID() {
        return ELBOWID;
    }

    public void setELBOWID(String ELBOWID) {
        this.ELBOWID = ELBOWID;
    }

    public BigDecimal getLINEATIONFINSHNUM() {
        return LINEATIONFINSHNUM;
    }

    public void setLINEATIONFINSHNUM(BigDecimal LINEATIONFINSHNUM) {
        this.LINEATIONFINSHNUM = LINEATIONFINSHNUM;
    }

    public String getMOMCLASSESNAME() {
        return MOMCLASSESNAME;
    }

    public void setMOMCLASSESNAME(String MOMCLASSESNAME) {
        this.MOMCLASSESNAME = MOMCLASSESNAME;
    }

    public BigDecimal getLENGTHNUM() {
        return LENGTHNUM;
    }

    public void setLENGTHNUM(BigDecimal LENGTHNUM) {
        this.LENGTHNUM = LENGTHNUM;
    }

    public String getQFBID() {
        return QFBID;
    }

    public void setQFBID(String QFBID) {
        this.QFBID = QFBID;
    }

    public String getQFBMOMLENGTH() {
        return QFBMOMLENGTH;
    }

    public void setQFBMOMLENGTH(String QFBMOMLENGTH) {
        this.QFBMOMLENGTH = QFBMOMLENGTH;
    }

    public String getQFBMOMMATERIALQUALITY() {
        return QFBMOMMATERIALQUALITY;
    }

    public void setQFBMOMMATERIALQUALITY(String QFBMOMMATERIALQUALITY) {
        this.QFBMOMMATERIALQUALITY = QFBMOMMATERIALQUALITY;
    }

    public String getQFBMOMNUMBER() {
        return QFBMOMNUMBER;
    }

    public void setQFBMOMNUMBER(String QFBMOMNUMBER) {
        this.QFBMOMNUMBER = QFBMOMNUMBER;
    }

    public String getQFBMOMPIPESECTION() {
        return QFBMOMPIPESECTION;
    }

    public void setQFBMOMPIPESECTION(String QFBMOMPIPESECTION) {
        this.QFBMOMPIPESECTION = QFBMOMPIPESECTION;
    }

    public String getQFBMOMPLJLBID() {
        return QFBMOMPLJLBID;
    }

    public void setQFBMOMPLJLBID(String QFBMOMPLJLBID) {
        this.QFBMOMPLJLBID = QFBMOMPLJLBID;
    }

    public String getQFBMOMSPECIFICATIONS() {
        return QFBMOMSPECIFICATIONS;
    }

    public void setQFBMOMSPECIFICATIONS(String QFBMOMSPECIFICATIONS) {
        this.QFBMOMSPECIFICATIONS = QFBMOMSPECIFICATIONS;
    }

    public String getQFBMOMPARTORDERPLANIDS() {
        return QFBMOMPARTORDERPLANIDS;
    }

    public void setQFBMOMPARTORDERPLANIDS(String QFBMOMPARTORDERPLANIDS) {
        this.QFBMOMPARTORDERPLANIDS = QFBMOMPARTORDERPLANIDS;
    }

    public String getQFBMOMRAWMATERIALID() {
        return QFBMOMRAWMATERIALID;
    }

    public void setQFBMOMRAWMATERIALID(String QFBMOMRAWMATERIALID) {
        this.QFBMOMRAWMATERIALID = QFBMOMRAWMATERIALID;
    }

    public String getQFBMOMOUTSIDEDIAMETER() {
        return QFBMOMOUTSIDEDIAMETER;
    }

    public void setQFBMOMOUTSIDEDIAMETER(String QFBMOMOUTSIDEDIAMETER) {
        this.QFBMOMOUTSIDEDIAMETER = QFBMOMOUTSIDEDIAMETER;
    }

    public String getQFBMOMWALLTHICKNESS() {
        return QFBMOMWALLTHICKNESS;
    }

    public void setQFBMOMWALLTHICKNESS(String QFBMOMWALLTHICKNESS) {
        this.QFBMOMWALLTHICKNESS = QFBMOMWALLTHICKNESS;
    }

    public String getFZZD() {
        return FZZD;
    }

    public void setFZZD(String FZZD) {
        this.FZZD = FZZD;
    }

    public String getMOMQFBMXIDS() {
        return MOMQFBMXIDS;
    }

    public void setMOMQFBMXIDS(String MOMQFBMXIDS) {
        this.MOMQFBMXIDS = MOMQFBMXIDS;
    }

    public String getMOMQFBMXID() {
        return MOMQFBMXID;
    }

    public void setMOMQFBMXID(String MOMQFBMXID) {
        this.MOMQFBMXID = MOMQFBMXID;
    }

    public String getERFZZD() {
        return ERFZZD;
    }

    public void setERFZZD(String ERFZZD) {
        this.ERFZZD = ERFZZD;
    }

    public String getPROCESSNAME() {
        return PROCESSNAME;
    }

    public void setPROCESSNAME(String PROCESSNAME) {
        this.PROCESSNAME = PROCESSNAME;
    }

    public String getPLANDATESTR() {
        return PLANDATESTR;
    }

    public void setPLANDATESTR(String PLANDATESTR) {
        this.PLANDATESTR = PLANDATESTR;
    }

    public String getPLANENDDATESTR() {
        return PLANENDDATESTR;
    }

    public void setPLANENDDATESTR(String PLANENDDATESTR) {
        this.PLANENDDATESTR = PLANENDDATESTR;
    }

    public String getLEFTCHAMFER() {
        return LEFTCHAMFER;
    }

    public void setLEFTCHAMFER(String LEFTCHAMFER) {
        this.LEFTCHAMFER = LEFTCHAMFER;
    }

    public String getLEFTINSIDEBORING() {
        return LEFTINSIDEBORING;
    }

    public void setLEFTINSIDEBORING(String LEFTINSIDEBORING) {
        this.LEFTINSIDEBORING = LEFTINSIDEBORING;
    }

    public String getRIGHTCHAMFER() {
        return RIGHTCHAMFER;
    }

    public void setRIGHTCHAMFER(String RIGHTCHAMFER) {
        this.RIGHTCHAMFER = RIGHTCHAMFER;
    }

    public String getRIGHTLNSIDEBORING() {
        return RIGHTLNSIDEBORING;
    }

    public void setRIGHTLNSIDEBORING(String RIGHTLNSIDEBORING) {
        this.RIGHTLNSIDEBORING = RIGHTLNSIDEBORING;
    }

    public String getLEFTPOLISH() {
        return LEFTPOLISH;
    }

    public void setLEFTPOLISH(String LEFTPOLISH) {
        this.LEFTPOLISH = LEFTPOLISH;
    }

    public String getRIGHTPOLISH() {
        return RIGHTPOLISH;
    }

    public void setRIGHTPOLISH(String RIGHTPOLISH) {
        this.RIGHTPOLISH = RIGHTPOLISH;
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

    public BigDecimal getPARTQUANTITY() {
        return PARTQUANTITY;
    }

    public void setPARTQUANTITY(BigDecimal PARTQUANTITY) {
        this.PARTQUANTITY = PARTQUANTITY;
    }

    public BigDecimal getMOMBLXFS() {
        return MOMBLXFS;
    }

    public void setMOMBLXFS(BigDecimal MOMBLXFS) {
        this.MOMBLXFS = MOMBLXFS;
    }

    public BigDecimal getQFMXLENGTH() {
        return QFMXLENGTH;
    }

    public void setQFMXLENGTH(BigDecimal QFMXLENGTH) {
        this.QFMXLENGTH = QFMXLENGTH;
    }

    public String getJKSTATUS() {
        return JKSTATUS;
    }

    public void setJKSTATUS(String JKSTATUS) {
        this.JKSTATUS = JKSTATUS;
    }

    public String getMERGELENGTH() {
        return MERGELENGTH;
    }

    public void setMERGELENGTH(String MERGELENGTH) {
        this.MERGELENGTH = MERGELENGTH;
    }

    @Override
    public String toString() {
        return "DgMomptdispatchorderdetail{" +
                "MERGELENGTH='" + MERGELENGTH + '\'' +
                ", JKSTATUS='" + JKSTATUS + '\'' +
                ", QFMXLENGTH=" + QFMXLENGTH +
                ", JOBNUMBER='" + JOBNUMBER + '\'' +
                ", PARTQUANTITY=" + PARTQUANTITY +
                ", MOMBLXFS=" + MOMBLXFS +
                ", PARTSDRAWINGNUMBER='" + PARTSDRAWINGNUMBER + '\'' +
                ", LEFTCHAMFER='" + LEFTCHAMFER + '\'' +
                ", LEFTINSIDEBORING='" + LEFTINSIDEBORING + '\'' +
                ", RIGHTCHAMFER='" + RIGHTCHAMFER + '\'' +
                ", RIGHTLNSIDEBORING='" + RIGHTLNSIDEBORING + '\'' +
                ", LEFTPOLISH='" + LEFTPOLISH + '\'' +
                ", RIGHTPOLISH='" + RIGHTPOLISH + '\'' +
                ", PLANDATESTR='" + PLANDATESTR + '\'' +
                ", PLANENDDATESTR='" + PLANENDDATESTR + '\'' +
                ", MOMQFBMXIDS='" + MOMQFBMXIDS + '\'' +
                ", MOMQFBMXID='" + MOMQFBMXID + '\'' +
                ", PROCESSNAME='" + PROCESSNAME + '\'' +
                ", FZZD='" + FZZD + '\'' +
                ", ERFZZD='" + ERFZZD + '\'' +
                ", QFBID='" + QFBID + '\'' +
                ", QFBMOMLENGTH='" + QFBMOMLENGTH + '\'' +
                ", QFBMOMMATERIALQUALITY='" + QFBMOMMATERIALQUALITY + '\'' +
                ", QFBMOMNUMBER='" + QFBMOMNUMBER + '\'' +
                ", QFBMOMPIPESECTION='" + QFBMOMPIPESECTION + '\'' +
                ", QFBMOMPLJLBID='" + QFBMOMPLJLBID + '\'' +
                ", QFBMOMSPECIFICATIONS='" + QFBMOMSPECIFICATIONS + '\'' +
                ", QFBMOMPARTORDERPLANIDS='" + QFBMOMPARTORDERPLANIDS + '\'' +
                ", QFBMOMRAWMATERIALID='" + QFBMOMRAWMATERIALID + '\'' +
                ", QFBMOMOUTSIDEDIAMETER='" + QFBMOMOUTSIDEDIAMETER + '\'' +
                ", QFBMOMWALLTHICKNESS='" + QFBMOMWALLTHICKNESS + '\'' +
                ", LENGTHNUM=" + LENGTHNUM +
                ", BATCHCOMPONENTORDERID='" + BATCHCOMPONENTORDERID + '\'' +
                ", MOMCLASSESNAME='" + MOMCLASSESNAME + '\'' +
                ", REPORTQTY=" + REPORTQTY +
                ", GROUPNO='" + GROUPNO + '\'' +
                ", PRODUCTIONLINEID='" + PRODUCTIONLINEID + '\'' +
                ", SEQUENCENO='" + SEQUENCENO + '\'' +
                ", BALANCEORDERNUMBER='" + BALANCEORDERNUMBER + '\'' +
                ", BALANCESEQUENCENUMBER='" + BALANCESEQUENCENUMBER + '\'' +
                ", SETTLEACCOUNTSTATUS='" + SETTLEACCOUNTSTATUS + '\'' +
                ", CENTRALIZEDLOCKING='" + CENTRALIZEDLOCKING + '\'' +
                ", RAWMATERIAL='" + RAWMATERIAL + '\'' +
                ", APSGENERATE='" + APSGENERATE + '\'' +
                ", CUTTINGWAYID='" + CUTTINGWAYID + '\'' +
                ", ID='" + ID + '\'' +
                ", DISPATCHDATE=" + DISPATCHDATE +
                ", DISPATCHNUMBER=" + DISPATCHNUMBER +
                ", DISPATCHORDERID='" + DISPATCHORDERID + '\'' +
                ", DISPATCHTYPE='" + DISPATCHTYPE + '\'' +
                ", DISPATCHWORKERID='" + DISPATCHWORKERID + '\'' +
                ", HASDELETED='" + HASDELETED + '\'' +
                ", MATERIALSPECIFICATION='" + MATERIALSPECIFICATION + '\'' +
                ", MOMCREATEEDIT_CREATEDBY='" + MOMCREATEEDIT_CREATEDBY + '\'' +
                ", MOMCREATEEDIT_CREATEDON=" + MOMCREATEEDIT_CREATEDON +
                ", MOMCREATEEDIT_LASTCHANGEDBY='" + MOMCREATEEDIT_LASTCHANGEDBY + '\'' +
                ", MOMCREATEEDIT_LASTCHANGEDON=" + MOMCREATEEDIT_LASTCHANGEDON +
                ", MOMWORKSHOPLD='" + MOMWORKSHOPLD + '\'' +
                ", PLANDATE=" + PLANDATE +
                ", PLANENDDATE=" + PLANENDDATE +
                ", PROCESSREMARK='" + PROCESSREMARK + '\'' +
                ", REPAIRQUANTITY=" + REPAIRQUANTITY +
                ", REPORTDATE=" + REPORTDATE +
                ", REPORTERID='" + REPORTERID + '\'' +
                ", REPORTSTATUS='" + REPORTSTATUS + '\'' +
                ", TEAMCLASSES='" + TEAMCLASSES + '\'' +
                ", TEAMID='" + TEAMID + '\'' +
                ", VERSION=" + VERSION +
                ", WASTEQTY=" + WASTEQTY +
                ", WELDINGTASKID='" + WELDINGTASKID + '\'' +
                ", ELBOWID='" + ELBOWID + '\'' +
                ", LINEATIONFINSHNUM=" + LINEATIONFINSHNUM +
                ", MOMLINENAME='" + MOMLINENAME + '\'' +
                '}';
    }
}
