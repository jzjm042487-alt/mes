package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.WeldingTaskWT.entity;

import java.util.Date;
import java.math.BigDecimal;

/**
 * 焊缝探伤任务
 * <p>与 {@link DGMOMPTDGMOMGLLXHFMXB} 为平级一一对应，见 {@link WeldingTaskTableRelation}</p>
 * <p>对应表：{@value #TABLE_NAME}</p>
 */
public class DGMOMPTWELDQCTASK {

    public static final String TABLE_NAME = "DGMOMPTWELDQCTASK";

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String ID;

    /**
     * 实际探伤方式
     */
    private String ACTUALFLAWTYPE;

    /**
     * 母材材质
     */
    private String BASEMETAL;

    /**
     * 母材外径
     */
    private String BASEMETALDIAMETER;

    /**
     * 母材ID(零件清单)
     */
    private String BASEMETALID;

    /**
     * 母材壁厚
     */
    private String BASEMETALTHICKNESS;

    /**
     * 当前执行人
     */
    private String CURRENTWORKER;

    /**
     * 报检人
     */
    private String DECLARANTER;

    /**
     * 报检时间
     */
    private Date DECLARANTTIME;

    /**
     * 派工时间
     */
    private Date DISPATCHTIME;

    /**
     * 派工人
     */
    private String DISPATCHWORKER;

    /**
     * 探伤节点
     */
    private String FLAWNODE;

    /**
     * 探伤工序ID
     */
    private String FLAWPROCESSID;

    /**
     * 探伤工序名称
     */
    private String FLAWPROCESSNAME;

    /**
     * 探伤方式
     */
    private String FLAWTYPE;

    /**
     * 坡口形式
     */
    private String GROOVE;

    /**
     * 工号
     */
    private String JOBNUMBER;

    private String MOMCREATEEDIT_CREATEDBY;

    private Date MOMCREATEEDIT_CREATEDON;

    private String MOMCREATEEDIT_LASTCHANGEDBY;

    private Date MOMCREATEEDIT_LASTCHANGEDON;

    /**
     * 所属车间
     */
    private String MOMWORKSHOPID;

    /**
     * 部件图号
     */
    private String PARTDRAWINGNUMBER;

    /**
     * 质检表单ID
     */
    private String QCFORMTEMPLATEID;

    /**
     * 质检表单名称
     */
    private String QCFORMTEMPLATENAME;

    /**
     * 检验标准ID
     */
    private String QCSTANDARDID;

    /**
     * 检验标准名称
     */
    private String QCSTANDARDNAME;

    /**
     * 是否合格(0:合格,1:不合格)-0: 合格,1: 不合格,2: 未检,
     */
    private String QUALIFIED;

    /**
     * 派工单报工时间
     */
    private Date REPORTTIME;

    /**
     * 抽检比例
     */
    private BigDecimal SAMPLINGPROPORTION;

    /**
     * 子材材质
     */
    private String SONMETAL;

    /**
     * 子材外径
     */
    private String SONMETALDIAMETER;

    /**
     * 子材ID(零件清单)
     */
    private String SONMETALID;

    /**
     * 子材壁厚
     */
    private String SONMETALTHICKNESS;

    /**
     * 任务状态-0: 待报检,1: 待派工,2: 已报工,3: 录入完成,4: 评片完成,11: 生产未完工,
     */
    private String TASKSTATUS;

    /**
     * 版本
     */
    private Date VERSION;

    /**
     * 焊缝编号
     */
    private String WELDCODE;

    /**
     * 焊缝编号合集
     */
    private String WELDCODES;

    /**
     * 焊缝明细ID，平级一一对应 DGMOMPTDGMOMGLLXHFMXB.ID
     */
    private String WELDDETAILID;

    /**
     * 焊缝ID，关联 DGMOMPTDGMOMGLLXHFB.ID
     */
    private String WELDID;

    /**
     * 焊接方法
     */
    private String WELDINGMETHOD;

    /**
     * 焊接工序ID
     */
    private String WELDPROCESSID;

    /**
     * 焊接工序名称
     */
    private String WELDPROCESSNAME;

    /**
     * 焊缝条数
     */
    private BigDecimal WELDTOTALNUM;

    /**
     * 焊缝类型ID
     */
    private String WELDTYPEID;

    /**
     * 焊缝类型名称
     */
    private String WELDTYPENAME;

    /**
     * 是否已生成片位-0: 未生成,1: 已生成,
     */
    private String SLICEBITSTATUS;

    /**
     * 焊缝长度
     */
    private BigDecimal WELDLENGTH;

    /**
     * 焊缝长度基数(长度除以基数)
     */
    private BigDecimal WELDSLICEBITCOUNT;

    /**
     * 派工单ID(关联dispatchOrder : 班组派工单派工 的ID)
     */
    private String DISPATCHORDERID;

    /**
     * 母材零件名称
     */
    private String PDRAWINGNAME;

    /**
     * 母材零件图号
     */
    private String PDRAWINGNUMBER;

    /**
     * 质检任务类型-1: 焊缝质检任务,2: 普通质检任务(专检),3: 自检,4: 首检,5: 抽检,6: 互检,7: 非常规探伤,
     */
    private String QCTASKTYPE;

    /**
     * 子材零件图号
     */
    private String SDRAWINGLNUMBER;

    /**
     * 子材零件名称
     */
    private String SDRAWINGNAME;

    /**
     * 普通质检点类型
     */
    private String QCPOINTTYPENAME;

    /**
     * 部件名称
     */
    private String PARTDRAWINGNAME;

    /**
     * 项目名称
     */
    private String PROJECTNAME;

    /**
     * 部件订单ID
     */
    private String PARTORDERID;

    /**
     * 探伤工序编码
     */
    private String FLAWPROCESSCODE;

    /**
     * 报检人ID
     */
    private String DECLARANTERID;

    /**
     * 派工人ID
     */
    private String DISPATCHWORKERID;

    /**
     * 在制品ID
     */
    private String ZZPID;

    /**
     * 生成探伤质检报告-0: 否,1: 是,
     */
    private String GENERATEQCREPORT;

    /**
     * 探伤质检报告ID
     */
    private String WELDQCREPORTID;

    /**
     * 坡口形式id
     */
    private String BEVELFORM;

    /**
     * 已完成长度
     */
    private BigDecimal FINISHSLICEBITSLEN;

    /**
     * 已完成片位数
     */
    private BigDecimal FINISHSLICEBITSNUM;

    /**
     * 指导书ID
     */
    private String GUIDINGID;

    /**
     * 片位数(透照张数)
     */
    private BigDecimal SLICEBITSNUM;

    /**
     * 表面状态
     */
    private String SURFACECONDITION;

    /**
     * 不合格长度
     */
    private BigDecimal UNQUALIFIEDLEN;

    /**
     * 不合格片位数
     */
    private BigDecimal UNQUALIFIEDNUM;

    /**
     * 返修状态-0: 未返修,1: 已返修,
     */
    private String REPAIRSTATUS;

    /**
     * scada报工-0: 否,1: 是,
     */
    private String SCADAREPORT;

    /**
     * scada报工时间
     */
    private Date SCADAREPORTDATE;

    /**
     * 管屏批次号
     */
    private String ASSEMBLYBATCHNO;

    /**
     * 录入(报工)时间
     */
    private Date TYPEINDATE;

    private String PACKAGENOID;

    private String MOMISFILE;

    private String PACKAGENO;

    private String SPECIALQCSTATUS;

    private String QDTDEFAULTID;

    private String ACTUALSTANDARDID;

    private String ACTUALSTANDARDNAME;

    private String REMARK;

    private String WELDPLANID104;

    private String DELEGATEISSUE;

    private String DELEGATEPLAN;

    private String GROOVEPICID;

    private String WELDPICID;

    private String WELDPDFFILEID;

    /**
     * 虚拟，任务状态-0: 待报检,1: 待派工,2: 已报工,3: 录入完成,4: 评片完成,11: 生产未完工,
     */
    private String TASKSTATUSXN;

    private BigDecimal ASSEMBLYBNNUM;

    private BigDecimal COMPONENTNUM;

    private String CXMC;

    private String HFXS;

    private BigDecimal PCOMPONENTNUM;

    private BigDecimal SCOMPONENTNUM;

    private String COMPONENTDRAWINGNUMBER;

    private String ENTRUSTID;

    private String ENTRUSTNO;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getACTUALFLAWTYPE() {
        return ACTUALFLAWTYPE;
    }

    public void setACTUALFLAWTYPE(String ACTUALFLAWTYPE) {
        this.ACTUALFLAWTYPE = ACTUALFLAWTYPE;
    }

    public String getBASEMETAL() {
        return BASEMETAL;
    }

    public void setBASEMETAL(String BASEMETAL) {
        this.BASEMETAL = BASEMETAL;
    }

    public String getBASEMETALDIAMETER() {
        return BASEMETALDIAMETER;
    }

    public void setBASEMETALDIAMETER(String BASEMETALDIAMETER) {
        this.BASEMETALDIAMETER = BASEMETALDIAMETER;
    }

    public String getBASEMETALID() {
        return BASEMETALID;
    }

    public void setBASEMETALID(String BASEMETALID) {
        this.BASEMETALID = BASEMETALID;
    }

    public String getBASEMETALTHICKNESS() {
        return BASEMETALTHICKNESS;
    }

    public void setBASEMETALTHICKNESS(String BASEMETALTHICKNESS) {
        this.BASEMETALTHICKNESS = BASEMETALTHICKNESS;
    }

    public String getCURRENTWORKER() {
        return CURRENTWORKER;
    }

    public void setCURRENTWORKER(String CURRENTWORKER) {
        this.CURRENTWORKER = CURRENTWORKER;
    }

    public String getDECLARANTER() {
        return DECLARANTER;
    }

    public void setDECLARANTER(String DECLARANTER) {
        this.DECLARANTER = DECLARANTER;
    }

    public Date getDECLARANTTIME() {
        return DECLARANTTIME;
    }

    public void setDECLARANTTIME(Date DECLARANTTIME) {
        this.DECLARANTTIME = DECLARANTTIME;
    }

    public Date getDISPATCHTIME() {
        return DISPATCHTIME;
    }

    public void setDISPATCHTIME(Date DISPATCHTIME) {
        this.DISPATCHTIME = DISPATCHTIME;
    }

    public String getDISPATCHWORKER() {
        return DISPATCHWORKER;
    }

    public void setDISPATCHWORKER(String DISPATCHWORKER) {
        this.DISPATCHWORKER = DISPATCHWORKER;
    }

    public String getFLAWNODE() {
        return FLAWNODE;
    }

    public void setFLAWNODE(String FLAWNODE) {
        this.FLAWNODE = FLAWNODE;
    }

    public String getFLAWPROCESSID() {
        return FLAWPROCESSID;
    }

    public void setFLAWPROCESSID(String FLAWPROCESSID) {
        this.FLAWPROCESSID = FLAWPROCESSID;
    }

    public String getFLAWPROCESSNAME() {
        return FLAWPROCESSNAME;
    }

    public void setFLAWPROCESSNAME(String FLAWPROCESSNAME) {
        this.FLAWPROCESSNAME = FLAWPROCESSNAME;
    }

    public String getFLAWTYPE() {
        return FLAWTYPE;
    }

    public void setFLAWTYPE(String FLAWTYPE) {
        this.FLAWTYPE = FLAWTYPE;
    }

    public String getGROOVE() {
        return GROOVE;
    }

    public void setGROOVE(String GROOVE) {
        this.GROOVE = GROOVE;
    }

    public String getJOBNUMBER() {
        return JOBNUMBER;
    }

    public void setJOBNUMBER(String JOBNUMBER) {
        this.JOBNUMBER = JOBNUMBER;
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

    public String getMOMWORKSHOPID() {
        return MOMWORKSHOPID;
    }

    public void setMOMWORKSHOPID(String MOMWORKSHOPID) {
        this.MOMWORKSHOPID = MOMWORKSHOPID;
    }

    public String getPARTDRAWINGNUMBER() {
        return PARTDRAWINGNUMBER;
    }

    public void setPARTDRAWINGNUMBER(String PARTDRAWINGNUMBER) {
        this.PARTDRAWINGNUMBER = PARTDRAWINGNUMBER;
    }

    public String getQCFORMTEMPLATEID() {
        return QCFORMTEMPLATEID;
    }

    public void setQCFORMTEMPLATEID(String QCFORMTEMPLATEID) {
        this.QCFORMTEMPLATEID = QCFORMTEMPLATEID;
    }

    public String getQCFORMTEMPLATENAME() {
        return QCFORMTEMPLATENAME;
    }

    public void setQCFORMTEMPLATENAME(String QCFORMTEMPLATENAME) {
        this.QCFORMTEMPLATENAME = QCFORMTEMPLATENAME;
    }

    public String getQCSTANDARDID() {
        return QCSTANDARDID;
    }

    public void setQCSTANDARDID(String QCSTANDARDID) {
        this.QCSTANDARDID = QCSTANDARDID;
    }

    public String getQCSTANDARDNAME() {
        return QCSTANDARDNAME;
    }

    public void setQCSTANDARDNAME(String QCSTANDARDNAME) {
        this.QCSTANDARDNAME = QCSTANDARDNAME;
    }

    public String getQUALIFIED() {
        return QUALIFIED;
    }

    public void setQUALIFIED(String QUALIFIED) {
        this.QUALIFIED = QUALIFIED;
    }

    public Date getREPORTTIME() {
        return REPORTTIME;
    }

    public void setREPORTTIME(Date REPORTTIME) {
        this.REPORTTIME = REPORTTIME;
    }

    public BigDecimal getSAMPLINGPROPORTION() {
        return SAMPLINGPROPORTION;
    }

    public void setSAMPLINGPROPORTION(BigDecimal SAMPLINGPROPORTION) {
        this.SAMPLINGPROPORTION = SAMPLINGPROPORTION;
    }

    public String getSONMETAL() {
        return SONMETAL;
    }

    public void setSONMETAL(String SONMETAL) {
        this.SONMETAL = SONMETAL;
    }

    public String getSONMETALDIAMETER() {
        return SONMETALDIAMETER;
    }

    public void setSONMETALDIAMETER(String SONMETALDIAMETER) {
        this.SONMETALDIAMETER = SONMETALDIAMETER;
    }

    public String getSONMETALID() {
        return SONMETALID;
    }

    public void setSONMETALID(String SONMETALID) {
        this.SONMETALID = SONMETALID;
    }

    public String getSONMETALTHICKNESS() {
        return SONMETALTHICKNESS;
    }

    public void setSONMETALTHICKNESS(String SONMETALTHICKNESS) {
        this.SONMETALTHICKNESS = SONMETALTHICKNESS;
    }

    public String getTASKSTATUS() {
        return TASKSTATUS;
    }

    public void setTASKSTATUS(String TASKSTATUS) {
        this.TASKSTATUS = TASKSTATUS;
    }

    public Date getVERSION() {
        return VERSION;
    }

    public void setVERSION(Date VERSION) {
        this.VERSION = VERSION;
    }

    public String getWELDCODE() {
        return WELDCODE;
    }

    public void setWELDCODE(String WELDCODE) {
        this.WELDCODE = WELDCODE;
    }

    public String getWELDCODES() {
        return WELDCODES;
    }

    public void setWELDCODES(String WELDCODES) {
        this.WELDCODES = WELDCODES;
    }

    public String getWELDDETAILID() {
        return WELDDETAILID;
    }

    public void setWELDDETAILID(String WELDDETAILID) {
        this.WELDDETAILID = WELDDETAILID;
    }

    public String getWELDID() {
        return WELDID;
    }

    public void setWELDID(String WELDID) {
        this.WELDID = WELDID;
    }

    public String getWELDINGMETHOD() {
        return WELDINGMETHOD;
    }

    public void setWELDINGMETHOD(String WELDINGMETHOD) {
        this.WELDINGMETHOD = WELDINGMETHOD;
    }

    public String getWELDPROCESSID() {
        return WELDPROCESSID;
    }

    public void setWELDPROCESSID(String WELDPROCESSID) {
        this.WELDPROCESSID = WELDPROCESSID;
    }

    public String getWELDPROCESSNAME() {
        return WELDPROCESSNAME;
    }

    public void setWELDPROCESSNAME(String WELDPROCESSNAME) {
        this.WELDPROCESSNAME = WELDPROCESSNAME;
    }

    public BigDecimal getWELDTOTALNUM() {
        return WELDTOTALNUM;
    }

    public void setWELDTOTALNUM(BigDecimal WELDTOTALNUM) {
        this.WELDTOTALNUM = WELDTOTALNUM;
    }

    public String getWELDTYPEID() {
        return WELDTYPEID;
    }

    public void setWELDTYPEID(String WELDTYPEID) {
        this.WELDTYPEID = WELDTYPEID;
    }

    public String getWELDTYPENAME() {
        return WELDTYPENAME;
    }

    public void setWELDTYPENAME(String WELDTYPENAME) {
        this.WELDTYPENAME = WELDTYPENAME;
    }

    public String getSLICEBITSTATUS() {
        return SLICEBITSTATUS;
    }

    public void setSLICEBITSTATUS(String SLICEBITSTATUS) {
        this.SLICEBITSTATUS = SLICEBITSTATUS;
    }

    public BigDecimal getWELDLENGTH() {
        return WELDLENGTH;
    }

    public void setWELDLENGTH(BigDecimal WELDLENGTH) {
        this.WELDLENGTH = WELDLENGTH;
    }

    public BigDecimal getWELDSLICEBITCOUNT() {
        return WELDSLICEBITCOUNT;
    }

    public void setWELDSLICEBITCOUNT(BigDecimal WELDSLICEBITCOUNT) {
        this.WELDSLICEBITCOUNT = WELDSLICEBITCOUNT;
    }

    public String getDISPATCHORDERID() {
        return DISPATCHORDERID;
    }

    public void setDISPATCHORDERID(String DISPATCHORDERID) {
        this.DISPATCHORDERID = DISPATCHORDERID;
    }

    public String getPDRAWINGNAME() {
        return PDRAWINGNAME;
    }

    public void setPDRAWINGNAME(String PDRAWINGNAME) {
        this.PDRAWINGNAME = PDRAWINGNAME;
    }

    public String getPDRAWINGNUMBER() {
        return PDRAWINGNUMBER;
    }

    public void setPDRAWINGNUMBER(String PDRAWINGNUMBER) {
        this.PDRAWINGNUMBER = PDRAWINGNUMBER;
    }

    public String getQCTASKTYPE() {
        return QCTASKTYPE;
    }

    public void setQCTASKTYPE(String QCTASKTYPE) {
        this.QCTASKTYPE = QCTASKTYPE;
    }

    public String getSDRAWINGLNUMBER() {
        return SDRAWINGLNUMBER;
    }

    public void setSDRAWINGLNUMBER(String SDRAWINGLNUMBER) {
        this.SDRAWINGLNUMBER = SDRAWINGLNUMBER;
    }

    public String getSDRAWINGNAME() {
        return SDRAWINGNAME;
    }

    public void setSDRAWINGNAME(String SDRAWINGNAME) {
        this.SDRAWINGNAME = SDRAWINGNAME;
    }

    public String getQCPOINTTYPENAME() {
        return QCPOINTTYPENAME;
    }

    public void setQCPOINTTYPENAME(String QCPOINTTYPENAME) {
        this.QCPOINTTYPENAME = QCPOINTTYPENAME;
    }

    public String getPARTDRAWINGNAME() {
        return PARTDRAWINGNAME;
    }

    public void setPARTDRAWINGNAME(String PARTDRAWINGNAME) {
        this.PARTDRAWINGNAME = PARTDRAWINGNAME;
    }

    public String getPROJECTNAME() {
        return PROJECTNAME;
    }

    public void setPROJECTNAME(String PROJECTNAME) {
        this.PROJECTNAME = PROJECTNAME;
    }

    public String getPARTORDERID() {
        return PARTORDERID;
    }

    public void setPARTORDERID(String PARTORDERID) {
        this.PARTORDERID = PARTORDERID;
    }

    public String getFLAWPROCESSCODE() {
        return FLAWPROCESSCODE;
    }

    public void setFLAWPROCESSCODE(String FLAWPROCESSCODE) {
        this.FLAWPROCESSCODE = FLAWPROCESSCODE;
    }

    public String getDECLARANTERID() {
        return DECLARANTERID;
    }

    public void setDECLARANTERID(String DECLARANTERID) {
        this.DECLARANTERID = DECLARANTERID;
    }

    public String getDISPATCHWORKERID() {
        return DISPATCHWORKERID;
    }

    public void setDISPATCHWORKERID(String DISPATCHWORKERID) {
        this.DISPATCHWORKERID = DISPATCHWORKERID;
    }

    public String getZZPID() {
        return ZZPID;
    }

    public void setZZPID(String ZZPID) {
        this.ZZPID = ZZPID;
    }

    public String getGENERATEQCREPORT() {
        return GENERATEQCREPORT;
    }

    public void setGENERATEQCREPORT(String GENERATEQCREPORT) {
        this.GENERATEQCREPORT = GENERATEQCREPORT;
    }

    public String getWELDQCREPORTID() {
        return WELDQCREPORTID;
    }

    public void setWELDQCREPORTID(String WELDQCREPORTID) {
        this.WELDQCREPORTID = WELDQCREPORTID;
    }

    public String getBEVELFORM() {
        return BEVELFORM;
    }

    public void setBEVELFORM(String BEVELFORM) {
        this.BEVELFORM = BEVELFORM;
    }

    public BigDecimal getFINISHSLICEBITSLEN() {
        return FINISHSLICEBITSLEN;
    }

    public void setFINISHSLICEBITSLEN(BigDecimal FINISHSLICEBITSLEN) {
        this.FINISHSLICEBITSLEN = FINISHSLICEBITSLEN;
    }

    public BigDecimal getFINISHSLICEBITSNUM() {
        return FINISHSLICEBITSNUM;
    }

    public void setFINISHSLICEBITSNUM(BigDecimal FINISHSLICEBITSNUM) {
        this.FINISHSLICEBITSNUM = FINISHSLICEBITSNUM;
    }

    public String getGUIDINGID() {
        return GUIDINGID;
    }

    public void setGUIDINGID(String GUIDINGID) {
        this.GUIDINGID = GUIDINGID;
    }

    public BigDecimal getSLICEBITSNUM() {
        return SLICEBITSNUM;
    }

    public void setSLICEBITSNUM(BigDecimal SLICEBITSNUM) {
        this.SLICEBITSNUM = SLICEBITSNUM;
    }

    public String getSURFACECONDITION() {
        return SURFACECONDITION;
    }

    public void setSURFACECONDITION(String SURFACECONDITION) {
        this.SURFACECONDITION = SURFACECONDITION;
    }

    public BigDecimal getUNQUALIFIEDLEN() {
        return UNQUALIFIEDLEN;
    }

    public void setUNQUALIFIEDLEN(BigDecimal UNQUALIFIEDLEN) {
        this.UNQUALIFIEDLEN = UNQUALIFIEDLEN;
    }

    public BigDecimal getUNQUALIFIEDNUM() {
        return UNQUALIFIEDNUM;
    }

    public void setUNQUALIFIEDNUM(BigDecimal UNQUALIFIEDNUM) {
        this.UNQUALIFIEDNUM = UNQUALIFIEDNUM;
    }

    public String getREPAIRSTATUS() {
        return REPAIRSTATUS;
    }

    public void setREPAIRSTATUS(String REPAIRSTATUS) {
        this.REPAIRSTATUS = REPAIRSTATUS;
    }

    public String getSCADAREPORT() {
        return SCADAREPORT;
    }

    public void setSCADAREPORT(String SCADAREPORT) {
        this.SCADAREPORT = SCADAREPORT;
    }

    public Date getSCADAREPORTDATE() {
        return SCADAREPORTDATE;
    }

    public void setSCADAREPORTDATE(Date SCADAREPORTDATE) {
        this.SCADAREPORTDATE = SCADAREPORTDATE;
    }

    public String getASSEMBLYBATCHNO() {
        return ASSEMBLYBATCHNO;
    }

    public void setASSEMBLYBATCHNO(String ASSEMBLYBATCHNO) {
        this.ASSEMBLYBATCHNO = ASSEMBLYBATCHNO;
    }

    public Date getTYPEINDATE() {
        return TYPEINDATE;
    }

    public void setTYPEINDATE(Date TYPEINDATE) {
        this.TYPEINDATE = TYPEINDATE;
    }

    public String getPACKAGENOID() {
        return PACKAGENOID;
    }

    public void setPACKAGENOID(String PACKAGENOID) {
        this.PACKAGENOID = PACKAGENOID;
    }

    public String getMOMISFILE() {
        return MOMISFILE;
    }

    public void setMOMISFILE(String MOMISFILE) {
        this.MOMISFILE = MOMISFILE;
    }

    public String getPACKAGENO() {
        return PACKAGENO;
    }

    public void setPACKAGENO(String PACKAGENO) {
        this.PACKAGENO = PACKAGENO;
    }

    public String getSPECIALQCSTATUS() {
        return SPECIALQCSTATUS;
    }

    public void setSPECIALQCSTATUS(String SPECIALQCSTATUS) {
        this.SPECIALQCSTATUS = SPECIALQCSTATUS;
    }

    public String getQDTDEFAULTID() {
        return QDTDEFAULTID;
    }

    public void setQDTDEFAULTID(String QDTDEFAULTID) {
        this.QDTDEFAULTID = QDTDEFAULTID;
    }

    public String getACTUALSTANDARDID() {
        return ACTUALSTANDARDID;
    }

    public void setACTUALSTANDARDID(String ACTUALSTANDARDID) {
        this.ACTUALSTANDARDID = ACTUALSTANDARDID;
    }

    public String getACTUALSTANDARDNAME() {
        return ACTUALSTANDARDNAME;
    }

    public void setACTUALSTANDARDNAME(String ACTUALSTANDARDNAME) {
        this.ACTUALSTANDARDNAME = ACTUALSTANDARDNAME;
    }

    public String getREMARK() {
        return REMARK;
    }

    public void setREMARK(String REMARK) {
        this.REMARK = REMARK;
    }

    public String getWELDPLANID104() {
        return WELDPLANID104;
    }

    public void setWELDPLANID104(String WELDPLANID104) {
        this.WELDPLANID104 = WELDPLANID104;
    }

    public String getDELEGATEISSUE() {
        return DELEGATEISSUE;
    }

    public void setDELEGATEISSUE(String DELEGATEISSUE) {
        this.DELEGATEISSUE = DELEGATEISSUE;
    }

    public String getDELEGATEPLAN() {
        return DELEGATEPLAN;
    }

    public void setDELEGATEPLAN(String DELEGATEPLAN) {
        this.DELEGATEPLAN = DELEGATEPLAN;
    }

    public String getGROOVEPICID() {
        return GROOVEPICID;
    }

    public void setGROOVEPICID(String GROOVEPICID) {
        this.GROOVEPICID = GROOVEPICID;
    }

    public String getWELDPICID() {
        return WELDPICID;
    }

    public void setWELDPICID(String WELDPICID) {
        this.WELDPICID = WELDPICID;
    }

    public String getWELDPDFFILEID() {
        return WELDPDFFILEID;
    }

    public void setWELDPDFFILEID(String WELDPDFFILEID) {
        this.WELDPDFFILEID = WELDPDFFILEID;
    }

    public String getTASKSTATUSXN() {
        return TASKSTATUSXN;
    }

    public void setTASKSTATUSXN(String TASKSTATUSXN) {
        this.TASKSTATUSXN = TASKSTATUSXN;
    }

    public BigDecimal getASSEMBLYBNNUM() {
        return ASSEMBLYBNNUM;
    }

    public void setASSEMBLYBNNUM(BigDecimal ASSEMBLYBNNUM) {
        this.ASSEMBLYBNNUM = ASSEMBLYBNNUM;
    }

    public BigDecimal getCOMPONENTNUM() {
        return COMPONENTNUM;
    }

    public void setCOMPONENTNUM(BigDecimal COMPONENTNUM) {
        this.COMPONENTNUM = COMPONENTNUM;
    }

    public String getCXMC() {
        return CXMC;
    }

    public void setCXMC(String CXMC) {
        this.CXMC = CXMC;
    }

    public String getHFXS() {
        return HFXS;
    }

    public void setHFXS(String HFXS) {
        this.HFXS = HFXS;
    }

    public BigDecimal getPCOMPONENTNUM() {
        return PCOMPONENTNUM;
    }

    public void setPCOMPONENTNUM(BigDecimal PCOMPONENTNUM) {
        this.PCOMPONENTNUM = PCOMPONENTNUM;
    }

    public BigDecimal getSCOMPONENTNUM() {
        return SCOMPONENTNUM;
    }

    public void setSCOMPONENTNUM(BigDecimal SCOMPONENTNUM) {
        this.SCOMPONENTNUM = SCOMPONENTNUM;
    }

    public String getCOMPONENTDRAWINGNUMBER() {
        return COMPONENTDRAWINGNUMBER;
    }

    public void setCOMPONENTDRAWINGNUMBER(String COMPONENTDRAWINGNUMBER) {
        this.COMPONENTDRAWINGNUMBER = COMPONENTDRAWINGNUMBER;
    }

    public String getENTRUSTID() {
        return ENTRUSTID;
    }

    public void setENTRUSTID(String ENTRUSTID) {
        this.ENTRUSTID = ENTRUSTID;
    }

    public String getENTRUSTNO() {
        return ENTRUSTNO;
    }

    public void setENTRUSTNO(String ENTRUSTNO) {
        this.ENTRUSTNO = ENTRUSTNO;
    }

}
