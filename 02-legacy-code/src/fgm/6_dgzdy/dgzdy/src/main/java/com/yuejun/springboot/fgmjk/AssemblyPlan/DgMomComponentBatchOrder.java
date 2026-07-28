package com.yuejun.springboot.fgmjk.AssemblyPlan;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;

/**
 * 分批后的生产订单
 */
public class DgMomComponentBatchOrder {





    /**
     * 装配转序状态
     * 装配转序 (0:否 1:是)
     */
    private String ASSEMBLYTRANSFER;


    //节距
    private BigDecimal MOMSECTIONDISTANCE;
    //扁钢宽度
    private BigDecimal MOMFLATSTEELWIDTH;
    //斜率
    private BigDecimal MOMSLOPE;






    /**
     * 自动化ID
     */
    private String ZDHID;



    private static final long serialVersionUID = 1L;

    private List<LinkedHashMap<String, Object>>  jkjson2;

    private String MOMMATERIALQUALITY;

    /**
     * 合并长度
     */
    private String MERGELENGTH;

    /**
     * 立库库存
     */
    private String LKKC;

    /**
     * 分组字段（临时）
     */
    private String ZFCFZ;

    /**
     * 管子数量
     */
    private BigDecimal TUBENUM;

    /**
     * 次大屏数量
     */
    private BigDecimal CDPSL;

    /**
     * 材质
     */
    private String MATERIAL;

    /**
     * 规格
     */
    private String SPECIFICATION;

    /**
     * 接长形式
     */
    private String JCXS;

    /**
     * 父级层级码
     */
    private String PCJM;

    /**
     * 自动焊任务ID
     */
    private String ZDHTASKID;

    /**
     * 本次下发量
     */
    private String BCXFNUBER;

    /**
     * 设备ID
     */
    private String DEVICETYPEID;
    /**
     * 设备名称
     */
    private String MOMEQUIPMENTNAME;
    /**
     * 设备编码
     */
    private String MOMEQUIPMENTNUMBER;

    /**
     * 分组字段
     */
    private String FZZD;

    /**
     * 零件类别
     */
    private String LJLB;


    /**
     * 管屏订单ID
     */
    private String GPDDFPID;
    /**
     * 管子长度
     */
    private BigDecimal LENGTHNUM;

    /**
     * 是否存在下级
     */
    private Boolean HASCHILDREN;
    /**
     * 层级码
     */
    private String MOMLEVELCODECJ;
    /**
     * 零件订单分批列表
     */
    private List<DgMomComponentBatchOrder> DGMOMCOMPONENTBATCHORDERLIST;

    /**
     * 次大屏和小屏的下发状态
     * 0未下发，1已下发
     */
    private String DPRCESSID;
    /**
     * 次大屏的下发状态
     */
    private String CDPANDXPSTAUE;
    /**
     * 拼评形式
     */
    private String PPXS;


    private BigDecimal LLLEN;

    /**
     * 管屏下发状态
     */
    private BigDecimal GPXFSTAUE;

    /**
     * 结束时间
     */
    private String ENDDATESTR;

    /**
     * 壁厚
     */
    private String WALLTHICK;

    /**
     * 材质
     */
    private String MRL;

    /**
     * 直径
     */
    private String DIAMETER;

    /**
     * 规格
     */
    private String PLMGUIGE;
    /**
     * 分页使用
     */
    private BigDecimal RN;

    /**
     * 生产执行的状态
     */
    private String PRODUCTIONSTATUS;

    /**
     * 用户名
     */
    private String MOMUSERNAME;

    /**
     * 用户的ID
     */
    private String MOMUSERID;

    /**
     * 等级
     */
    private String MOMGRADE;

    /**
     * 管屏类型
     */
    private String GPLX;
    /**
     * 模板名称
     */
    private String MOMTEMPLATENAME;
    /**
     * 班组名称
     */
    private String MOMTEAMNAME;

    /**
     * 工号
     */
    private String MOMJOBNUMBER;
    /**
     * 项目名称
     */
    private String MOMPROJECTNAME;

    /**
     * 部件名称
     */

    private String MOMPARTSDRAWINGNAME;

    /**
     * 部件图号
     */

    private String MOMPARTSDRAWINGNUMBER;

    /**
     * 图号
     */

    private String DRAWING;

    /**
     * 图号
     */

    private String COMDRAWING;

    /**
     * 零件名称
     */

    private String COMPNAME;

    /**
     * 计划量
     */
    private BigDecimal SCHEDULE;

    /**
     *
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
     * 结束时间
     */
    private String BEGINDATE;


    /**
     * 计划开始时间
     * 搜索开始
     */
    private String SEARCHBEGINDATE1;

    /**
     * 计划开始时间
     * 搜索结束
     */
    private String SEARCHBEGINDATE2;

    /**
     * 零件清单ID
     */
    private String COMPONENTGID;

    /**
     * 物料id
     */
    private String COMPONENTORDERID;

    /**
     * 零件订单ID
     */
    private String COMPONENTORDERIDS;

    /**
     * 零件父ID（零件清单）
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
     * 结束时间
     */
    private String ENDDATE;

    /**
     * 计划完成时间
     * 搜索开始
     */
    private String SEARCHENDDATE1;
    /**
     * 计划完成时间
     * 搜索开始结束
     */
    private String SEARCHENDDATE2;

    /**
     * 完成量
     */
    private BigDecimal FINISHQTY;

    /**
     * 是否删除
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
     * 备用字段
     */
    private String MOMBY1;

    /**
     * 备用字段
     */
    private String MOMBY10;

    /**
     * 备用字段
     */
    private String MOMBY2;

    /**
     * 备用字段
     */
    private String MOMBY3;

    /**
     * 备用字段
     */
    private String MOMBY4;

    /**
     * 备用字段
     */
    private String MOMBY5;

    /**
     * 备用字段
     */
    private String MOMBY6;

    /**
     * 备用字段
     */
    private String MOMBY7;

    /**
     * 备用字段
     */
    private String MOMBY8;

    /**
     * 备用字段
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
     * 车间
     */
    private String MOMWORKSHOPLD;


    /**
     * 车间
     */
    private String WORKSHOPLD;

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
     *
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
     * 作业组(关联DGMOMGLHQYBZGL : 班组管理 的ID)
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

    public String getMOMJOBNUMBER() {
        return MOMJOBNUMBER;
    }

    public void setMOMJOBNUMBER(String MOMJOBNUMBER) {
        this.MOMJOBNUMBER = MOMJOBNUMBER;
    }

    public String getMOMPROJECTNAME() {
        return MOMPROJECTNAME;
    }

    public void setMOMPROJECTNAME(String MOMPROJECTNAME) {
        this.MOMPROJECTNAME = MOMPROJECTNAME;
    }

    public String getMOMPARTSDRAWINGNAME() {
        return MOMPARTSDRAWINGNAME;
    }

    public void setMOMPARTSDRAWINGNAME(String MOMPARTSDRAWINGNAME) {
        this.MOMPARTSDRAWINGNAME = MOMPARTSDRAWINGNAME;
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

    public String getCOMPNAME() {
        return COMPNAME;
    }

    public void setCOMPNAME(String COMPNAME) {
        this.COMPNAME = COMPNAME;
    }

    public String getMOMTEAMNAME() {
        return MOMTEAMNAME;
    }

    public void setMOMTEAMNAME(String MOMTEAMNAME) {
        this.MOMTEAMNAME = MOMTEAMNAME;
    }

    public String getMOMGRADE() {
        return MOMGRADE;
    }

    public void setMOMGRADE(String MOMGRADE) {
        this.MOMGRADE = MOMGRADE;
    }

    public String getGPLX() {
        return GPLX;
    }

    public void setGPLX(String GPLX) {
        this.GPLX = GPLX;
    }

    public String getMOMTEMPLATENAME() {
        return MOMTEMPLATENAME;
    }

    public void setMOMTEMPLATENAME(String MOMTEMPLATENAME) {
        this.MOMTEMPLATENAME = MOMTEMPLATENAME;
    }

    public String getPRODUCTIONSTATUS() {
        return PRODUCTIONSTATUS;
    }

    public void setPRODUCTIONSTATUS(String PRODUCTIONSTATUS) {
        this.PRODUCTIONSTATUS = PRODUCTIONSTATUS;
    }

    public String getSEARCHBEGINDATE1() {
        return SEARCHBEGINDATE1;
    }

    public void setSEARCHBEGINDATE1(String SEARCHBEGINDATE1) {
        this.SEARCHBEGINDATE1 = SEARCHBEGINDATE1;
    }

    public String getSEARCHBEGINDATE2() {
        return SEARCHBEGINDATE2;
    }

    public void setSEARCHBEGINDATE2(String SEARCHBEGINDATE2) {
        this.SEARCHBEGINDATE2 = SEARCHBEGINDATE2;
    }

    public String getSEARCHENDDATE1() {
        return SEARCHENDDATE1;
    }

    public void setSEARCHENDDATE1(String SEARCHENDDATE1) {
        this.SEARCHENDDATE1 = SEARCHENDDATE1;
    }

    public String getSEARCHENDDATE2() {
        return SEARCHENDDATE2;
    }

    public void setSEARCHENDDATE2(String SEARCHENDDATE2) {
        this.SEARCHENDDATE2 = SEARCHENDDATE2;
    }

    public BigDecimal getRN() {
        return RN;
    }

    public void setRN(BigDecimal RN) {
        this.RN = RN;
    }

    public String getMOMUSERNAME() {
        return MOMUSERNAME;
    }

    public void setMOMUSERNAME(String MOMUSERNAME) {
        this.MOMUSERNAME = MOMUSERNAME;
    }

    public String getMOMUSERID() {
        return MOMUSERID;
    }

    public void setMOMUSERID(String MOMUSERID) {
        this.MOMUSERID = MOMUSERID;
    }

    public BigDecimal getSCHEDULE() {
        return SCHEDULE;
    }

    public void setSCHEDULE(BigDecimal SCHEDULE) {
        this.SCHEDULE = SCHEDULE;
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

    public BigDecimal getGPXFSTAUE() {
        return GPXFSTAUE;
    }

    public void setGPXFSTAUE(BigDecimal GPXFSTAUE) {
        this.GPXFSTAUE = GPXFSTAUE;
    }

    public String getDIAMETER() {
        return DIAMETER;
    }

    public void setDIAMETER(String DIAMETER) {
        this.DIAMETER = DIAMETER;
    }

    public String getWALLTHICK() {
        return WALLTHICK;
    }

    public void setWALLTHICK(String WALLTHICK) {
        this.WALLTHICK = WALLTHICK;
    }

    public BigDecimal getLLLEN() {
        return LLLEN;
    }

    public void setLLLEN(BigDecimal LLLEN) {
        this.LLLEN = LLLEN;
    }

    public String getPPXS() {
        return PPXS;
    }

    public void setPPXS(String PPXS) {
        this.PPXS = PPXS;
    }

    public List<DgMomComponentBatchOrder> getDGMOMCOMPONENTBATCHORDERLIST() {
        return DGMOMCOMPONENTBATCHORDERLIST;
    }

    public void setDGMOMCOMPONENTBATCHORDERLIST(List<DgMomComponentBatchOrder> DGMOMCOMPONENTBATCHORDERLIST) {
        this.DGMOMCOMPONENTBATCHORDERLIST = DGMOMCOMPONENTBATCHORDERLIST;
    }

    public String getENDDATESTR() {
        return ENDDATESTR;
    }

    public void setENDDATESTR(String ENDDATESTR) {
        this.ENDDATESTR = ENDDATESTR;
    }

    public String getCDPANDXPSTAUE() {
        return CDPANDXPSTAUE;
    }

    public void setCDPANDXPSTAUE(String CDPANDXPSTAUE) {
        this.CDPANDXPSTAUE = CDPANDXPSTAUE;
    }

    public String getDPRCESSID() {
        return DPRCESSID;
    }

    public void setDPRCESSID(String DPRCESSID) {
        this.DPRCESSID = DPRCESSID;
    }

    public Boolean getHASCHILDREN() {
        return HASCHILDREN;
    }

    public void setHASCHILDREN(Boolean HASCHILDREN) {
        this.HASCHILDREN = HASCHILDREN;
    }

    public BigDecimal getLENGTHNUM() {
        return LENGTHNUM;
    }

    public void setLENGTHNUM(BigDecimal LENGTHNUM) {
        this.LENGTHNUM = LENGTHNUM;
    }

    public String getMOMLEVELCODECJ() {
        return MOMLEVELCODECJ;
    }

    public void setMOMLEVELCODECJ(String MOMLEVELCODECJ) {
        this.MOMLEVELCODECJ = MOMLEVELCODECJ;
    }

    public String getGPDDFPID() {
        return GPDDFPID;
    }

    public void setGPDDFPID(String GPDDFPID) {
        this.GPDDFPID = GPDDFPID;
    }

    public String getLJLB() {
        return LJLB;
    }

    public void setLJLB(String LJLB) {
        this.LJLB = LJLB;
    }

    public String getFZZD() {
        return FZZD;
    }

    public void setFZZD(String FZZD) {
        this.FZZD = FZZD;
    }

    public String getMOMEQUIPMENTNAME() {
        return MOMEQUIPMENTNAME;
    }

    public String getJCXS() {
        return JCXS;
    }

    public void setJCXS(String JCXS) {
        this.JCXS = JCXS;
    }

    public void setMOMEQUIPMENTNAME(String MOMEQUIPMENTNAME) {
        this.MOMEQUIPMENTNAME = MOMEQUIPMENTNAME;
    }

    public String getMOMEQUIPMENTNUMBER() {
        return MOMEQUIPMENTNUMBER;
    }

    public void setMOMEQUIPMENTNUMBER(String MOMEQUIPMENTNUMBER) {
        this.MOMEQUIPMENTNUMBER = MOMEQUIPMENTNUMBER;
    }

    public String getDEVICETYPEID() {
        return DEVICETYPEID;
    }

    public void setDEVICETYPEID(String DEVICETYPEID) {
        this.DEVICETYPEID = DEVICETYPEID;
    }

    public String getBCXFNUBER() {
        return BCXFNUBER;
    }

    public void setBCXFNUBER(String BCXFNUBER) {
        this.BCXFNUBER = BCXFNUBER;
    }

    public String getZDHTASKID() {
        return ZDHTASKID;
    }

    public void setZDHTASKID(String ZDHTASKID) {
        this.ZDHTASKID = ZDHTASKID;
    }

    public String getPCJM() {
        return PCJM;
    }

    public void setPCJM(String PCJM) {
        this.PCJM = PCJM;
    }

    public String getMATERIAL() {
        return MATERIAL;
    }

    public void setMATERIAL(String MATERIAL) {
        this.MATERIAL = MATERIAL;
    }

    public String getSPECIFICATION() {
        return SPECIFICATION;
    }

    public void setSPECIFICATION(String SPECIFICATION) {
        this.SPECIFICATION = SPECIFICATION;
    }

    public BigDecimal getCDPSL() {
        return CDPSL;
    }

    public void setCDPSL(BigDecimal CDPSL) {
        this.CDPSL = CDPSL;
    }

    public BigDecimal getTUBENUM() {
        return TUBENUM;
    }

    public void setTUBENUM(BigDecimal TUBENUM) {
        this.TUBENUM = TUBENUM;
    }

    public String getZFCFZ() {
        return ZFCFZ;
    }

    public void setZFCFZ(String ZFCFZ) {
        this.ZFCFZ = ZFCFZ;
    }

    public String getLKKC() {
        return LKKC;
    }

    public void setLKKC(String LKKC) {
        this.LKKC = LKKC;
    }

    public String getMERGELENGTH() {
        return MERGELENGTH;
    }

    public void setMERGELENGTH(String MERGELENGTH) {
        this.MERGELENGTH = MERGELENGTH;
    }

    public String getCOMDRAWING() {
        return COMDRAWING;
    }

    public void setCOMDRAWING(String COMDRAWING) {
        this.COMDRAWING = COMDRAWING;
    }

    public String getMOMMATERIALQUALITY() {
        return MOMMATERIALQUALITY;
    }

    public void setMOMMATERIALQUALITY(String MOMMATERIALQUALITY) {
        this.MOMMATERIALQUALITY = MOMMATERIALQUALITY;
    }

    public List<LinkedHashMap<String, Object>> getJkjson2() {
        return jkjson2;
    }

    public void setJkjson2(List<LinkedHashMap<String, Object>> jkjson2) {
        this.jkjson2 = jkjson2;
    }

    public String getWORKSHOPLD() {
        return WORKSHOPLD;
    }

    public void setWORKSHOPLD(String WORKSHOPLD) {
        this.WORKSHOPLD = WORKSHOPLD;
    }

    public String getZDHID() {
        return ZDHID;
    }

    public void setZDHID(String ZDHID) {
        this.ZDHID = ZDHID;
    }

    public BigDecimal getMOMSECTIONDISTANCE() {
        return MOMSECTIONDISTANCE;
    }

    public void setMOMSECTIONDISTANCE(BigDecimal MOMSECTIONDISTANCE) {
        this.MOMSECTIONDISTANCE = MOMSECTIONDISTANCE;
    }

    public BigDecimal getMOMFLATSTEELWIDTH() {
        return MOMFLATSTEELWIDTH;
    }

    public void setMOMFLATSTEELWIDTH(BigDecimal MOMFLATSTEELWIDTH) {
        this.MOMFLATSTEELWIDTH = MOMFLATSTEELWIDTH;
    }

    public BigDecimal getMOMSLOPE() {
        return MOMSLOPE;
    }

    public void setMOMSLOPE(BigDecimal MOMSLOPE) {
        this.MOMSLOPE = MOMSLOPE;
    }

    public String getASSEMBLYTRANSFER() {
        return ASSEMBLYTRANSFER;
    }

    public void setASSEMBLYTRANSFER(String ASSEMBLYTRANSFER) {
        this.ASSEMBLYTRANSFER = ASSEMBLYTRANSFER;
    }
}
