package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.PartScheduling;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 零件的生产订单分批
 */
public class DgMomComponentBatchOrderPlus {

    private static final long serialVersionUID = 1L;

    private String COMPONENTDRAWINGNUMBER;

    private BigDecimal LLLEN;
    private BigDecimal GPXFSTAUE;

    private BigDecimal WALLTHICK;

    private String MRL;

    private BigDecimal DIAMETER;
    private String PLMGUIGE;

    private String DRAWING;


    //左角度
    private String LEFTCHAMFERANGLE;
    //右角度
    private String RIGHTCHAMFERANGLE;


    /**
     * 主键
     */
    private String ID;

    /**
     * 批次号
     */
    private String BATCHNO;

    /**
     * 分批合批(1:分批,2:合批)-1: 分批,2: 合批,3: 未分合批,
     */
    private String BATCHORCOMBINED;

    /**
     * 计划开始时间
     */
    private String BEGINDATE;

    /**
     * 零件ID(关联DgFgmComponent : 零件清单实体 的ID)
     */
    private String COMPONENTGID;

    /**
     * 零件订单ID(分批)(关联componentOrder : 零件订单 的ID)
     */
    private String COMPONENTORDERID;

    /**
     * 零件订单ID(合批,多个以逗号分隔)
     */
    private String COMPONENTORDERIDS;

    /**
     * 零件父ID
     */
    private String COMPONENTPGID;

    /**
     * 零件订单计划数量
     */
    private BigDecimal COMPONETORDERQTY;

    /**
     * 工艺文件号
     */
    private String CRAFTFILENUMBER;

    /**
     * 计划结束时间
     */
    private String ENDDATE;

    /**
     * 批次完工量
     */
    private BigDecimal FINISHQTY;

    /**
     * 是否已删除
     */
    private String HASDELETED;

    /**
     *
     */
    private String HASDISPATCHED;

    /**
     * 是否下发-0: 未下发,1: 已下发,
     */
    private String HASISSUED;

    /**
     * 是否补料批次(0:否,1:是)-0: 否,1: 是,
     */
    private String HASREPLENISHMENTED;

    /**
     * 工艺是否同步-0: 未同步,1: 已同步,
     */
    private String HASSYNCHRONIZED;

    /**
     * 物料ID(关联DgFgmBzComponent : 物料管理实体 的ID)
     */
    private String MATERIALID;

    /**
     * 备用字段1
     */
    private String MOMBY1;

    /**
     * 备用字段10
     */
    private String MOMBY10;

    /**
     * 备用字段2
     */
    private String MOMBY2;

    /**
     * 备用字段3
     */
    private String MOMBY3;

    /**
     * 备用字段4
     */
    private String MOMBY4;

    /**
     * 备用字段5
     */
    private String MOMBY5;

    /**
     * 备用字段6
     */
    private String MOMBY6;

    /**
     * 备用字段7
     */
    private String MOMBY7;

    /**
     * 备用字段8
     */
    private String MOMBY8;

    /**
     * 备用字段9
     */
    private String MOMBY9;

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
     *
     */
    private String MOMFOUNDER;

    /**
     * 所属车间
     */
    private String MOMWORKSHOPLD;

    /**
     * 工艺未同步原因
     */
    private String NONESYNCREASON;

    /**
     * 订单状态-0: 未开工,1: 已开工,2: 已完工,
     */
    private String ORDERSTATUS;

    /**
     * 生产类型(0:厂内,1:外协,2:外委,3:平衡)-0: 厂内,1: 外协,2: 外委,3: 平衡,
     */
    private String ORDERTYPE;

    /**
     * 部件计划Id(关联DGMOMGLCLFSCGL : 生产管理 的ID)
     */
    private String PARTORDERPLANID;

    /**
     * 本批次数量
     */
    private BigDecimal QTY;

    /**
     * 序号
     */
    private String SEQNUMBER;

    /**
     * 所属部件GUID
     */
    private String SSBJGUID;

    /**
     * 版本
     */
    private Date VERSION;

    /**
     * 批次报废量
     */
    private BigDecimal WASTEQTY;

    /**
     * 排料状态-0: 未排料,1: 已排料,
     */
    private String LAYOUTSTATUS;

    /**
     * 部件类型(价值等级定义实体)(关联DGMOMGLLJCSJJZDJDY : 价值等级定义 的ID)
     */
    private String PARTTYPEID;

    /**
     * 管屏类型(价值等级定义子表实体)(关联DGMOMGLLJCSJJZDJDY : 价值等级定义 的ID)
     */
    private String TUBEPANEL;

    /**
     * 管屏等级(关联DGMOMGLLJJCSJGPJGDJ : 管屏加工等级 的ID)
     */
    private String TUBEPANELLV;

    /**
     * 作业组(关联DGMOMGLYJYZZJGZYZ : 作业组管理 的ID)
     */
    private String WORKGROUPID;

    /**
     * 管屏工段计划ID(关联WorkshopSection : 部件工段计划 的ID)
     */
    private String WORKSHOPSECTIONID;

    /**
     * 工段计划状态-0: 未计划,1: 已计划,
     */
    private String SECTIONSTATUS;

    /**
     * 排料主表ID
     */
    private String MOMDISCHARGEID;

    /**
     * 弯管图号(103)
     */
    private String ELBOWDRAWINGNUMBER;

    /**
     * 弯管ID
     */
    private String ELBOWID;

    /**
     *
     */
    private String LEFTCHAMFER;

    /**
     *
     */
    private String LEFTINSIDEBORING;

    /**
     *
     */
    private String LEFTNECKING;

    /**
     *
     */
    private String LEFTPOLISH;

    /**
     *
     */
    private String LEFTWELD;

    /**
     *
     */
    private BigDecimal LENGTHNUM;

    /**
     *
     */
    private String MATERIAL;

    /**
     *
     */
    private String RIGHTCHAMFER;

    /**
     *
     */
    private String RIGHTLNSIDEBORING;

    /**
     *
     */
    private String RIGHTNECKING;

    /**
     *
     */
    private String RIGHTPOLISH;

    /**
     *
     */
    private String RIGHTWELD;

    /**
     *
     */
    private String SPECIFICATION;

    /**
     *
     */
    private BigDecimal OUTDIAMETER;

    /**
     *
     */
    private BigDecimal WALLTHICKNESS;

    /**
     *
     */
    private String LJLB;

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

    public String getBATCHORCOMBINED() {
        return BATCHORCOMBINED;
    }

    public void setBATCHORCOMBINED(String BATCHORCOMBINED) {
        this.BATCHORCOMBINED = BATCHORCOMBINED;
    }

    public String getBEGINDATE() {
        return BEGINDATE;
    }

    public void setBEGINDATE(String BEGINDATE) {
        this.BEGINDATE = BEGINDATE;
    }

    public String getCOMPONENTGID() {
        return COMPONENTGID;
    }

    public void setCOMPONENTGID(String COMPONENTGID) {
        this.COMPONENTGID = COMPONENTGID;
    }

    public String getCOMPONENTORDERID() {
        return COMPONENTORDERID;
    }

    public void setCOMPONENTORDERID(String COMPONENTORDERID) {
        this.COMPONENTORDERID = COMPONENTORDERID;
    }

    public String getCOMPONENTORDERIDS() {
        return COMPONENTORDERIDS;
    }

    public void setCOMPONENTORDERIDS(String COMPONENTORDERIDS) {
        this.COMPONENTORDERIDS = COMPONENTORDERIDS;
    }

    public String getCOMPONENTPGID() {
        return COMPONENTPGID;
    }

    public void setCOMPONENTPGID(String COMPONENTPGID) {
        this.COMPONENTPGID = COMPONENTPGID;
    }

    public BigDecimal getCOMPONETORDERQTY() {
        return COMPONETORDERQTY;
    }

    public void setCOMPONETORDERQTY(BigDecimal COMPONETORDERQTY) {
        this.COMPONETORDERQTY = COMPONETORDERQTY;
    }

    public String getCRAFTFILENUMBER() {
        return CRAFTFILENUMBER;
    }

    public void setCRAFTFILENUMBER(String CRAFTFILENUMBER) {
        this.CRAFTFILENUMBER = CRAFTFILENUMBER;
    }

    public String getENDDATE() {
        return ENDDATE;
    }

    public void setENDDATE(String ENDDATE) {
        this.ENDDATE = ENDDATE;
    }

    public BigDecimal getFINISHQTY() {
        return FINISHQTY;
    }

    public void setFINISHQTY(BigDecimal FINISHQTY) {
        this.FINISHQTY = FINISHQTY;
    }

    public String getHASDELETED() {
        return HASDELETED;
    }

    public void setHASDELETED(String HASDELETED) {
        this.HASDELETED = HASDELETED;
    }

    public String getHASDISPATCHED() {
        return HASDISPATCHED;
    }

    public void setHASDISPATCHED(String HASDISPATCHED) {
        this.HASDISPATCHED = HASDISPATCHED;
    }

    public String getHASISSUED() {
        return HASISSUED;
    }

    public void setHASISSUED(String HASISSUED) {
        this.HASISSUED = HASISSUED;
    }

    public String getHASREPLENISHMENTED() {
        return HASREPLENISHMENTED;
    }

    public void setHASREPLENISHMENTED(String HASREPLENISHMENTED) {
        this.HASREPLENISHMENTED = HASREPLENISHMENTED;
    }

    public String getHASSYNCHRONIZED() {
        return HASSYNCHRONIZED;
    }

    public void setHASSYNCHRONIZED(String HASSYNCHRONIZED) {
        this.HASSYNCHRONIZED = HASSYNCHRONIZED;
    }

    public String getMATERIALID() {
        return MATERIALID;
    }

    public void setMATERIALID(String MATERIALID) {
        this.MATERIALID = MATERIALID;
    }

    public String getMOMBY1() {
        return MOMBY1;
    }

    public void setMOMBY1(String MOMBY1) {
        this.MOMBY1 = MOMBY1;
    }

    public String getMOMBY10() {
        return MOMBY10;
    }

    public void setMOMBY10(String MOMBY10) {
        this.MOMBY10 = MOMBY10;
    }

    public String getMOMBY2() {
        return MOMBY2;
    }

    public void setMOMBY2(String MOMBY2) {
        this.MOMBY2 = MOMBY2;
    }

    public String getMOMBY3() {
        return MOMBY3;
    }

    public void setMOMBY3(String MOMBY3) {
        this.MOMBY3 = MOMBY3;
    }

    public String getMOMBY4() {
        return MOMBY4;
    }

    public void setMOMBY4(String MOMBY4) {
        this.MOMBY4 = MOMBY4;
    }

    public String getMOMBY5() {
        return MOMBY5;
    }

    public void setMOMBY5(String MOMBY5) {
        this.MOMBY5 = MOMBY5;
    }

    public String getMOMBY6() {
        return MOMBY6;
    }

    public void setMOMBY6(String MOMBY6) {
        this.MOMBY6 = MOMBY6;
    }

    public String getMOMBY7() {
        return MOMBY7;
    }

    public void setMOMBY7(String MOMBY7) {
        this.MOMBY7 = MOMBY7;
    }

    public String getMOMBY8() {
        return MOMBY8;
    }

    public void setMOMBY8(String MOMBY8) {
        this.MOMBY8 = MOMBY8;
    }

    public String getMOMBY9() {
        return MOMBY9;
    }

    public void setMOMBY9(String MOMBY9) {
        this.MOMBY9 = MOMBY9;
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

    public String getMOMFOUNDER() {
        return MOMFOUNDER;
    }

    public void setMOMFOUNDER(String MOMFOUNDER) {
        this.MOMFOUNDER = MOMFOUNDER;
    }

    public String getMOMWORKSHOPLD() {
        return MOMWORKSHOPLD;
    }

    public void setMOMWORKSHOPLD(String MOMWORKSHOPLD) {
        this.MOMWORKSHOPLD = MOMWORKSHOPLD;
    }

    public String getNONESYNCREASON() {
        return NONESYNCREASON;
    }

    public void setNONESYNCREASON(String NONESYNCREASON) {
        this.NONESYNCREASON = NONESYNCREASON;
    }

    public String getORDERSTATUS() {
        return ORDERSTATUS;
    }

    public void setORDERSTATUS(String ORDERSTATUS) {
        this.ORDERSTATUS = ORDERSTATUS;
    }

    public String getORDERTYPE() {
        return ORDERTYPE;
    }

    public void setORDERTYPE(String ORDERTYPE) {
        this.ORDERTYPE = ORDERTYPE;
    }

    public String getPARTORDERPLANID() {
        return PARTORDERPLANID;
    }

    public void setPARTORDERPLANID(String PARTORDERPLANID) {
        this.PARTORDERPLANID = PARTORDERPLANID;
    }

    public BigDecimal getQTY() {
        return QTY;
    }

    public void setQTY(BigDecimal QTY) {
        this.QTY = QTY;
    }

    public String getSEQNUMBER() {
        return SEQNUMBER;
    }

    public void setSEQNUMBER(String SEQNUMBER) {
        this.SEQNUMBER = SEQNUMBER;
    }

    public String getSSBJGUID() {
        return SSBJGUID;
    }

    public void setSSBJGUID(String SSBJGUID) {
        this.SSBJGUID = SSBJGUID;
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

    public String getLAYOUTSTATUS() {
        return LAYOUTSTATUS;
    }

    public void setLAYOUTSTATUS(String LAYOUTSTATUS) {
        this.LAYOUTSTATUS = LAYOUTSTATUS;
    }

    public String getPARTTYPEID() {
        return PARTTYPEID;
    }

    public void setPARTTYPEID(String PARTTYPEID) {
        this.PARTTYPEID = PARTTYPEID;
    }

    public String getTUBEPANEL() {
        return TUBEPANEL;
    }

    public void setTUBEPANEL(String TUBEPANEL) {
        this.TUBEPANEL = TUBEPANEL;
    }

    public String getTUBEPANELLV() {
        return TUBEPANELLV;
    }

    public void setTUBEPANELLV(String TUBEPANELLV) {
        this.TUBEPANELLV = TUBEPANELLV;
    }

    public String getWORKGROUPID() {
        return WORKGROUPID;
    }

    public void setWORKGROUPID(String WORKGROUPID) {
        this.WORKGROUPID = WORKGROUPID;
    }

    public String getWORKSHOPSECTIONID() {
        return WORKSHOPSECTIONID;
    }

    public void setWORKSHOPSECTIONID(String WORKSHOPSECTIONID) {
        this.WORKSHOPSECTIONID = WORKSHOPSECTIONID;
    }

    public String getSECTIONSTATUS() {
        return SECTIONSTATUS;
    }

    public void setSECTIONSTATUS(String SECTIONSTATUS) {
        this.SECTIONSTATUS = SECTIONSTATUS;
    }

    public String getMOMDISCHARGEID() {
        return MOMDISCHARGEID;
    }

    public void setMOMDISCHARGEID(String MOMDISCHARGEID) {
        this.MOMDISCHARGEID = MOMDISCHARGEID;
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

    public String getLEFTNECKING() {
        return LEFTNECKING;
    }

    public void setLEFTNECKING(String LEFTNECKING) {
        this.LEFTNECKING = LEFTNECKING;
    }

    public String getLEFTPOLISH() {
        return LEFTPOLISH;
    }

    public void setLEFTPOLISH(String LEFTPOLISH) {
        this.LEFTPOLISH = LEFTPOLISH;
    }

    public String getLEFTWELD() {
        return LEFTWELD;
    }

    public void setLEFTWELD(String LEFTWELD) {
        this.LEFTWELD = LEFTWELD;
    }

    public BigDecimal getLENGTHNUM() {
        return LENGTHNUM;
    }

    public void setLENGTHNUM(BigDecimal LENGTHNUM) {
        this.LENGTHNUM = LENGTHNUM;
    }

    public String getMATERIAL() {
        return MATERIAL;
    }

    public void setMATERIAL(String MATERIAL) {
        this.MATERIAL = MATERIAL;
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

    public String getRIGHTNECKING() {
        return RIGHTNECKING;
    }

    public void setRIGHTNECKING(String RIGHTNECKING) {
        this.RIGHTNECKING = RIGHTNECKING;
    }

    public String getRIGHTPOLISH() {
        return RIGHTPOLISH;
    }

    public void setRIGHTPOLISH(String RIGHTPOLISH) {
        this.RIGHTPOLISH = RIGHTPOLISH;
    }

    public String getRIGHTWELD() {
        return RIGHTWELD;
    }

    public void setRIGHTWELD(String RIGHTWELD) {
        this.RIGHTWELD = RIGHTWELD;
    }

    public String getSPECIFICATION() {
        return SPECIFICATION;
    }

    public void setSPECIFICATION(String SPECIFICATION) {
        this.SPECIFICATION = SPECIFICATION;
    }

    public BigDecimal getOUTDIAMETER() {
        return OUTDIAMETER;
    }

    public void setOUTDIAMETER(BigDecimal OUTDIAMETER) {
        this.OUTDIAMETER = OUTDIAMETER;
    }

    public BigDecimal getWALLTHICKNESS() {
        return WALLTHICKNESS;
    }

    public void setWALLTHICKNESS(BigDecimal WALLTHICKNESS) {
        this.WALLTHICKNESS = WALLTHICKNESS;
    }

    public String getLJLB() {
        return LJLB;
    }

    public void setLJLB(String LJLB) {
        this.LJLB = LJLB;
    }

    public BigDecimal getLLLEN() {
        return LLLEN;
    }

    public void setLLLEN(BigDecimal LLLEN) {
        this.LLLEN = LLLEN;
    }

    public BigDecimal getGPXFSTAUE() {
        return GPXFSTAUE;
    }

    public void setGPXFSTAUE(BigDecimal GPXFSTAUE) {
        this.GPXFSTAUE = GPXFSTAUE;
    }

    public BigDecimal getWALLTHICK() {
        return WALLTHICK;
    }

    public void setWALLTHICK(BigDecimal WALLTHICK) {
        this.WALLTHICK = WALLTHICK;
    }

    public String getMRL() {
        return MRL;
    }

    public void setMRL(String MRL) {
        this.MRL = MRL;
    }

    public String getPLMGUIGE() {
        return PLMGUIGE;
    }

    public void setPLMGUIGE(String PLMGUIGE) {
        this.PLMGUIGE = PLMGUIGE;
    }

    public String getDRAWING() {
        return DRAWING;
    }

    public void setDRAWING(String DRAWING) {
        this.DRAWING = DRAWING;
    }

    public String getLEFTCHAMFERANGLE() {
        return LEFTCHAMFERANGLE;
    }

    public void setLEFTCHAMFERANGLE(String LEFTCHAMFERANGLE) {
        this.LEFTCHAMFERANGLE = LEFTCHAMFERANGLE;
    }

    public String getRIGHTCHAMFERANGLE() {
        return RIGHTCHAMFERANGLE;
    }

    public void setRIGHTCHAMFERANGLE(String RIGHTCHAMFERANGLE) {
        this.RIGHTCHAMFERANGLE = RIGHTCHAMFERANGLE;
    }

    public BigDecimal getDIAMETER() {
        return DIAMETER;
    }

    public void setDIAMETER(BigDecimal DIAMETER) {
        this.DIAMETER = DIAMETER;
    }

    public String getCOMPONENTDRAWINGNUMBER() {
        return COMPONENTDRAWINGNUMBER;
    }

    public void setCOMPONENTDRAWINGNUMBER(String COMPONENTDRAWINGNUMBER) {
        this.COMPONENTDRAWINGNUMBER = COMPONENTDRAWINGNUMBER;
    }
}
