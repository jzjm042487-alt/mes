package com.yuejun.springboot.fgmjk.PartScheduling;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

public class DgMomPartPlanInfo {


    /**
     * 产线名称
     */
    private String LINENAME;

    private String ORGCODE;

    private String USERNAME;

    private Timestamp GDJHTIME;


    /**
     * 派工单明细ID
     */
    private String PGDID;

    /**
     * 切法消耗数
     */
    private String XQS;

    /**
     * 切法ID
     */
    private String QFID;


    private String UID;
    private static final long serialVersionUID = 1L;

    private String MOMPROCESSCODE;

    private String MOMPROCESSNAME;
    //切管头数 qgnumber
    private BigDecimal QGNUMBER;

    //倒角头数 djnumber
    private BigDecimal DJNUMBER;

    //磨光头数 mgnumber
    private BigDecimal MGNUMBER;

    //机焊头数 jhnumber
    private BigDecimal JHNUMBER;

    //弯管头数 wgnumber
    private BigDecimal WGNUMBER;

    //管屏数量 gpnumber
    private BigDecimal GPNUMBER;


    /**
     * 统计数量
     */
    private BigDecimal QTY;
    /**
     * 滚动计划时间
     * 搜索开始
     */
    private String SCROLLPLANDATESTAR;
    /**
     * 滚动计划时间
     * 搜索结束
     */
    private String SCROLLPLANDATESEND;

    /**
     * 工作中心(名字)
     */
    private String MOMWORKCENTERNAME;




    private String SCROLLPLANDATESTR;

    /**
     * 本次录入的
     */
    private String STRSCROLLPLANDATE;

    /**
     * 主键
     */
    private String ID;


    /**
     * 切法id
     */
    private String QFIDS;

    /**
     * 参数类型
     * 1:查看请求参数
     * 2:查看返回结果
     */
    private Integer PARAMTYPE;


    /**
     * 是否已删除
     */
    private String HASDELETED;

    /**
     * 是否排产
     */
    private String HASTYPESETTING;

    /**
     * 生产状态(1:未开工,2:已开工,3:已完工)-1: 未开工,2: 已开工,3: 已完工,
     */
    private String MOMBY1;

    /**
     * 备用字段10
     */
    private String MOMBY10;

    /**
     * 备用字段11
     */
    private String MOMBY11;

    /**
     * 备用字段12
     */
    private String MOMBY12;

    /**
     * 备用字段13
     */
    private String MOMBY13;

    /**
     * 备用字段14
     */
    private String MOMBY14;

    /**
     * 备用字段15
     */
    private String MOMBY15;

    /**
     * 备用字段16
     */
    private String MOMBY16;

    /**
     * 备用字段17
     */
    private String MOMBY17;

    /**
     * 备用字段18
     */
    private String MOMBY18;

    /**
     * 备用字段19
     */
    private String MOMBY19;

    /**
     * 备用字段2
     */
    private String MOMBY2;

    /**
     * 备用字段20
     */
    private String MOMBY20;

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


    private String MOMCREATEEDIT_CREATEDONSTR;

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
    private String MOMDATASTATE;

    /**
     * 
     */
    private String MOMFOUNDER;

    /**
     * 原材料是否齐套(0:未齐套,1:已齐套)-0: 未齐套,1: 已齐套,
     */
    private String MOMFULLSET;

    /**
     * 外购件是否齐套(0:未齐套,1:已齐套)-0: 未齐套,1: 已齐套,
     */
    private String MOMISCOMPLETEBUY;

    /**
     * 是否暂缓(0:否,1:是)-0: 否,1: 是,
     */
    private String MOMISSUSPEND;

    /**
     * 工号
     */
    private String MOMJOBNUMBER;

    /**
     * 
     */
    private String MOMLSABANDON;

    /**
     * 资料是否齐套(0:未齐套,1:已齐套)-0: 未齐套,1: 已齐套,
     */
    private String MOMMATERIAL;

    /**
     * 商品月度
     */
    private String MOMMONTHLY;

    /**
     * 下发状态(1:未下发,2:生产订单下发,3:派工单下发)-1: 未下发,2: 生产订单下发,3: 派工单下发,
     */
    private String MOMORDERSTATUS;

    /**
     * 外委厂家
     */
    private String MOMOUTSIDEFACTORY;

    /**
     * 外委收货进度
     */
    private String MOMOUTSIDEPER;

    /**
     * 外协厂家
     */
    private String MOMOUTSOURCINGFACTORY;

    /**
     * 外协进货进度
     */
    private String MOMOUTSOURCINGPER;

    /**
     * 部件名称
     */
    private String MOMPARTSDRAWINGNAME;

    /**
     * 部件图号
     */
    private String MOMPARTSDRAWINGNUMBER;

    /**
     * 项目计划月度
     */
    private String MOMPLANMONTHLY;

    /**
     * 计划数量
     */
    private String MOMPLANQTY;

    /**
     * 项目计划季度
     */
    private String MOMPLANQUARTER;

    /**
     * 项目计划年度
     */
    private String MOMPLANYEAR;

    /**
     * 执行进度
     */
    private String MOMPRODUCTIONPER;

    /**
     * 项目名称
     */
    private String MOMPROJECTNAME;

    /**
     * 项目计划
     */
    private String MOMPROJECTPLAN;

    /**
     * 备注
     */
    private String MOMREMARK;

    /**
     * 已报工时
     */
    private String MOMREPORTHOURS;

    /**
     * 报交重量
     */
    private String MOMREPORTWEIGHT;

    /**
     * 发包量
     */
    private String MOMSENDPACKAGE;

    /**
     * 结算重量
     */
    private String MOMSETTLEMENTWEIGHT;

    /**
     * 总包数
     */
    private String MOMTOTALPACKAGE;

    /**
     * 总重量
     */
    private String MOMTOTALWEIGHT;

    /**
     * 总工时
     */
    private String MOMTOTALWORKHOURS;

    /**
     * 成台日期
     */
    private Date MOMTOWERDATE;

    /**
     * 车间工时
     */
    private String MOMWORKSHOPHOURS;

    /**
     * 数据所属车间
     */
    private String MOMWORKSHOPLD;

    /**
     * 作业组(关联GCJMHQYGZZXGL : 工作中心管理 的ID)
     */
    private String OPERATIONGROUP;

    /**
     * 作业计划类型-1: 商品,2: 争商,
     */
    private String OPERATIONTYPE;

    /**
     * 生产车间
     */
    private String PRODUCTIONWORKSHOP;

    /**
     * 滚动计划日期
     */
    private Date SCROLLPLANDATE;

    /**
     * 版本
     */
    private Date VERSION;

    /**
     * 排料计划
     */
    private Date LAYOUTPLANDATE;

    /**
     * 是否完成滚动计划-0: 未完成,1: 已完成,
     */
    private String HASSCROLLPLAN;

    /**
     * 
     */
    private String MOMSCROLLPLAN;

    /**
     * 排料状态-0: 未排料,1: 部分排料,2: 已完成排料,
     */
    private String LAYOUTSTATUS;

    /**
     * 落料单导入-0: 否,1: 是,
     */
    private String BLANKINGIMPORT;

    /**
     * 原料批次
     */
    private String MOMRAWBATCH;

    /**
     * 工段计划状态-0: 未计划,1: 已计划,
     */
    private String WORKSHOPSECTION;

    /**
     * 所属部件guid
     */
    private String SSBJID;

    /**
     * 油包完成量
     */
    private BigDecimal OILDRUMFINISHSUM;

    /**
     * 油包计划量
     */
    private BigDecimal OILDRUMPLANSUM;

    /**
     * 油包总数量
     */
    private BigDecimal OILDRUMTOTAL;

    /**
     * 水压完成量
     */
    private BigDecimal PRESSUREFINISHSUM;

    /**
     * 水压计划量
     */
    private BigDecimal PRESSUREPLANSUM;

    /**
     * 水压总数量
     */
    private BigDecimal PRESSURETOTAL;

    /**
     * 热处理完成量
     */
    private BigDecimal TREATMENTFINISHSUM;

    /**
     * 热处理计划量
     */
    private BigDecimal TREATMENTPLANSUM;

    /**
     * 热处理总数量
     */
    private BigDecimal TREATMENTTOTAL;

    /**
     * 原料导入状态-0: 未导入,1: 部分导入,2: 已导入,
     */
    private String MATERIALIMPORTSTATUS;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getHASDELETED() {
        return HASDELETED;
    }

    public void setHASDELETED(String HASDELETED) {
        this.HASDELETED = HASDELETED;
    }

    public String getHASTYPESETTING() {
        return HASTYPESETTING;
    }

    public void setHASTYPESETTING(String HASTYPESETTING) {
        this.HASTYPESETTING = HASTYPESETTING;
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

    public String getMOMBY11() {
        return MOMBY11;
    }

    public void setMOMBY11(String MOMBY11) {
        this.MOMBY11 = MOMBY11;
    }

    public String getMOMBY12() {
        return MOMBY12;
    }

    public void setMOMBY12(String MOMBY12) {
        this.MOMBY12 = MOMBY12;
    }

    public String getMOMBY13() {
        return MOMBY13;
    }

    public void setMOMBY13(String MOMBY13) {
        this.MOMBY13 = MOMBY13;
    }

    public String getMOMBY14() {
        return MOMBY14;
    }

    public void setMOMBY14(String MOMBY14) {
        this.MOMBY14 = MOMBY14;
    }

    public String getMOMBY15() {
        return MOMBY15;
    }

    public void setMOMBY15(String MOMBY15) {
        this.MOMBY15 = MOMBY15;
    }

    public String getMOMBY16() {
        return MOMBY16;
    }

    public void setMOMBY16(String MOMBY16) {
        this.MOMBY16 = MOMBY16;
    }

    public String getMOMBY17() {
        return MOMBY17;
    }

    public void setMOMBY17(String MOMBY17) {
        this.MOMBY17 = MOMBY17;
    }

    public String getMOMBY18() {
        return MOMBY18;
    }

    public void setMOMBY18(String MOMBY18) {
        this.MOMBY18 = MOMBY18;
    }

    public String getMOMBY19() {
        return MOMBY19;
    }

    public void setMOMBY19(String MOMBY19) {
        this.MOMBY19 = MOMBY19;
    }

    public String getMOMBY2() {
        return MOMBY2;
    }

    public void setMOMBY2(String MOMBY2) {
        this.MOMBY2 = MOMBY2;
    }

    public String getMOMBY20() {
        return MOMBY20;
    }

    public void setMOMBY20(String MOMBY20) {
        this.MOMBY20 = MOMBY20;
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

    public String getMOMDATASTATE() {
        return MOMDATASTATE;
    }

    public void setMOMDATASTATE(String MOMDATASTATE) {
        this.MOMDATASTATE = MOMDATASTATE;
    }

    public String getMOMFOUNDER() {
        return MOMFOUNDER;
    }

    public void setMOMFOUNDER(String MOMFOUNDER) {
        this.MOMFOUNDER = MOMFOUNDER;
    }

    public String getMOMFULLSET() {
        return MOMFULLSET;
    }

    public void setMOMFULLSET(String MOMFULLSET) {
        this.MOMFULLSET = MOMFULLSET;
    }

    public String getMOMISCOMPLETEBUY() {
        return MOMISCOMPLETEBUY;
    }

    public void setMOMISCOMPLETEBUY(String MOMISCOMPLETEBUY) {
        this.MOMISCOMPLETEBUY = MOMISCOMPLETEBUY;
    }

    public String getMOMISSUSPEND() {
        return MOMISSUSPEND;
    }

    public void setMOMISSUSPEND(String MOMISSUSPEND) {
        this.MOMISSUSPEND = MOMISSUSPEND;
    }

    public String getMOMJOBNUMBER() {
        return MOMJOBNUMBER;
    }

    public void setMOMJOBNUMBER(String MOMJOBNUMBER) {
        this.MOMJOBNUMBER = MOMJOBNUMBER;
    }

    public String getMOMLSABANDON() {
        return MOMLSABANDON;
    }

    public void setMOMLSABANDON(String MOMLSABANDON) {
        this.MOMLSABANDON = MOMLSABANDON;
    }

    public String getMOMMATERIAL() {
        return MOMMATERIAL;
    }

    public void setMOMMATERIAL(String MOMMATERIAL) {
        this.MOMMATERIAL = MOMMATERIAL;
    }

    public String getMOMMONTHLY() {
        return MOMMONTHLY;
    }

    public void setMOMMONTHLY(String MOMMONTHLY) {
        this.MOMMONTHLY = MOMMONTHLY;
    }

    public String getMOMORDERSTATUS() {
        return MOMORDERSTATUS;
    }

    public void setMOMORDERSTATUS(String MOMORDERSTATUS) {
        this.MOMORDERSTATUS = MOMORDERSTATUS;
    }

    public String getMOMOUTSIDEFACTORY() {
        return MOMOUTSIDEFACTORY;
    }

    public void setMOMOUTSIDEFACTORY(String MOMOUTSIDEFACTORY) {
        this.MOMOUTSIDEFACTORY = MOMOUTSIDEFACTORY;
    }

    public String getMOMOUTSIDEPER() {
        return MOMOUTSIDEPER;
    }

    public void setMOMOUTSIDEPER(String MOMOUTSIDEPER) {
        this.MOMOUTSIDEPER = MOMOUTSIDEPER;
    }

    public String getMOMOUTSOURCINGFACTORY() {
        return MOMOUTSOURCINGFACTORY;
    }

    public void setMOMOUTSOURCINGFACTORY(String MOMOUTSOURCINGFACTORY) {
        this.MOMOUTSOURCINGFACTORY = MOMOUTSOURCINGFACTORY;
    }

    public String getMOMOUTSOURCINGPER() {
        return MOMOUTSOURCINGPER;
    }

    public void setMOMOUTSOURCINGPER(String MOMOUTSOURCINGPER) {
        this.MOMOUTSOURCINGPER = MOMOUTSOURCINGPER;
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

    public String getMOMPLANMONTHLY() {
        return MOMPLANMONTHLY;
    }

    public void setMOMPLANMONTHLY(String MOMPLANMONTHLY) {
        this.MOMPLANMONTHLY = MOMPLANMONTHLY;
    }

    public String getMOMPLANQTY() {
        return MOMPLANQTY;
    }

    public void setMOMPLANQTY(String MOMPLANQTY) {
        this.MOMPLANQTY = MOMPLANQTY;
    }

    public String getMOMPLANQUARTER() {
        return MOMPLANQUARTER;
    }

    public void setMOMPLANQUARTER(String MOMPLANQUARTER) {
        this.MOMPLANQUARTER = MOMPLANQUARTER;
    }

    public String getMOMPLANYEAR() {
        return MOMPLANYEAR;
    }

    public void setMOMPLANYEAR(String MOMPLANYEAR) {
        this.MOMPLANYEAR = MOMPLANYEAR;
    }

    public String getMOMPRODUCTIONPER() {
        return MOMPRODUCTIONPER;
    }

    public void setMOMPRODUCTIONPER(String MOMPRODUCTIONPER) {
        this.MOMPRODUCTIONPER = MOMPRODUCTIONPER;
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

    public String getMOMREMARK() {
        return MOMREMARK;
    }

    public void setMOMREMARK(String MOMREMARK) {
        this.MOMREMARK = MOMREMARK;
    }

    public String getMOMREPORTHOURS() {
        return MOMREPORTHOURS;
    }

    public void setMOMREPORTHOURS(String MOMREPORTHOURS) {
        this.MOMREPORTHOURS = MOMREPORTHOURS;
    }

    public String getMOMREPORTWEIGHT() {
        return MOMREPORTWEIGHT;
    }

    public void setMOMREPORTWEIGHT(String MOMREPORTWEIGHT) {
        this.MOMREPORTWEIGHT = MOMREPORTWEIGHT;
    }

    public String getMOMSENDPACKAGE() {
        return MOMSENDPACKAGE;
    }

    public void setMOMSENDPACKAGE(String MOMSENDPACKAGE) {
        this.MOMSENDPACKAGE = MOMSENDPACKAGE;
    }

    public String getMOMSETTLEMENTWEIGHT() {
        return MOMSETTLEMENTWEIGHT;
    }

    public void setMOMSETTLEMENTWEIGHT(String MOMSETTLEMENTWEIGHT) {
        this.MOMSETTLEMENTWEIGHT = MOMSETTLEMENTWEIGHT;
    }

    public String getMOMTOTALPACKAGE() {
        return MOMTOTALPACKAGE;
    }

    public void setMOMTOTALPACKAGE(String MOMTOTALPACKAGE) {
        this.MOMTOTALPACKAGE = MOMTOTALPACKAGE;
    }

    public String getMOMTOTALWEIGHT() {
        return MOMTOTALWEIGHT;
    }

    public void setMOMTOTALWEIGHT(String MOMTOTALWEIGHT) {
        this.MOMTOTALWEIGHT = MOMTOTALWEIGHT;
    }

    public String getMOMTOTALWORKHOURS() {
        return MOMTOTALWORKHOURS;
    }

    public void setMOMTOTALWORKHOURS(String MOMTOTALWORKHOURS) {
        this.MOMTOTALWORKHOURS = MOMTOTALWORKHOURS;
    }

    public Date getMOMTOWERDATE() {
        return MOMTOWERDATE;
    }

    public void setMOMTOWERDATE(Date MOMTOWERDATE) {
        this.MOMTOWERDATE = MOMTOWERDATE;
    }

    public String getMOMWORKSHOPHOURS() {
        return MOMWORKSHOPHOURS;
    }

    public void setMOMWORKSHOPHOURS(String MOMWORKSHOPHOURS) {
        this.MOMWORKSHOPHOURS = MOMWORKSHOPHOURS;
    }

    public String getMOMWORKSHOPLD() {
        return MOMWORKSHOPLD;
    }

    public void setMOMWORKSHOPLD(String MOMWORKSHOPLD) {
        this.MOMWORKSHOPLD = MOMWORKSHOPLD;
    }

    public String getOPERATIONGROUP() {
        return OPERATIONGROUP;
    }

    public void setOPERATIONGROUP(String OPERATIONGROUP) {
        this.OPERATIONGROUP = OPERATIONGROUP;
    }

    public String getOPERATIONTYPE() {
        return OPERATIONTYPE;
    }

    public void setOPERATIONTYPE(String OPERATIONTYPE) {
        this.OPERATIONTYPE = OPERATIONTYPE;
    }

    public String getPRODUCTIONWORKSHOP() {
        return PRODUCTIONWORKSHOP;
    }

    public void setPRODUCTIONWORKSHOP(String PRODUCTIONWORKSHOP) {
        this.PRODUCTIONWORKSHOP = PRODUCTIONWORKSHOP;
    }

    public Date getSCROLLPLANDATE() {
        return SCROLLPLANDATE;
    }

    public void setSCROLLPLANDATE(Date SCROLLPLANDATE) {
        this.SCROLLPLANDATE = SCROLLPLANDATE;
    }

    public Date getVERSION() {
        return VERSION;
    }

    public void setVERSION(Date VERSION) {
        this.VERSION = VERSION;
    }

    public Date getLAYOUTPLANDATE() {
        return LAYOUTPLANDATE;
    }

    public void setLAYOUTPLANDATE(Date LAYOUTPLANDATE) {
        this.LAYOUTPLANDATE = LAYOUTPLANDATE;
    }

    public String getHASSCROLLPLAN() {
        return HASSCROLLPLAN;
    }

    public void setHASSCROLLPLAN(String HASSCROLLPLAN) {
        this.HASSCROLLPLAN = HASSCROLLPLAN;
    }

    public String getMOMSCROLLPLAN() {
        return MOMSCROLLPLAN;
    }

    public void setMOMSCROLLPLAN(String MOMSCROLLPLAN) {
        this.MOMSCROLLPLAN = MOMSCROLLPLAN;
    }

    public String getLAYOUTSTATUS() {
        return LAYOUTSTATUS;
    }

    public void setLAYOUTSTATUS(String LAYOUTSTATUS) {
        this.LAYOUTSTATUS = LAYOUTSTATUS;
    }

    public String getBLANKINGIMPORT() {
        return BLANKINGIMPORT;
    }

    public void setBLANKINGIMPORT(String BLANKINGIMPORT) {
        this.BLANKINGIMPORT = BLANKINGIMPORT;
    }

    public String getMOMRAWBATCH() {
        return MOMRAWBATCH;
    }

    public void setMOMRAWBATCH(String MOMRAWBATCH) {
        this.MOMRAWBATCH = MOMRAWBATCH;
    }

    public String getWORKSHOPSECTION() {
        return WORKSHOPSECTION;
    }

    public void setWORKSHOPSECTION(String WORKSHOPSECTION) {
        this.WORKSHOPSECTION = WORKSHOPSECTION;
    }

    public String getSSBJID() {
        return SSBJID;
    }

    public void setSSBJID(String SSBJID) {
        this.SSBJID = SSBJID;
    }

    public BigDecimal getOILDRUMFINISHSUM() {
        return OILDRUMFINISHSUM;
    }

    public void setOILDRUMFINISHSUM(BigDecimal OILDRUMFINISHSUM) {
        this.OILDRUMFINISHSUM = OILDRUMFINISHSUM;
    }

    public BigDecimal getOILDRUMPLANSUM() {
        return OILDRUMPLANSUM;
    }

    public void setOILDRUMPLANSUM(BigDecimal OILDRUMPLANSUM) {
        this.OILDRUMPLANSUM = OILDRUMPLANSUM;
    }

    public BigDecimal getOILDRUMTOTAL() {
        return OILDRUMTOTAL;
    }

    public void setOILDRUMTOTAL(BigDecimal OILDRUMTOTAL) {
        this.OILDRUMTOTAL = OILDRUMTOTAL;
    }

    public BigDecimal getPRESSUREFINISHSUM() {
        return PRESSUREFINISHSUM;
    }

    public void setPRESSUREFINISHSUM(BigDecimal PRESSUREFINISHSUM) {
        this.PRESSUREFINISHSUM = PRESSUREFINISHSUM;
    }

    public BigDecimal getPRESSUREPLANSUM() {
        return PRESSUREPLANSUM;
    }

    public void setPRESSUREPLANSUM(BigDecimal PRESSUREPLANSUM) {
        this.PRESSUREPLANSUM = PRESSUREPLANSUM;
    }

    public BigDecimal getPRESSURETOTAL() {
        return PRESSURETOTAL;
    }

    public void setPRESSURETOTAL(BigDecimal PRESSURETOTAL) {
        this.PRESSURETOTAL = PRESSURETOTAL;
    }

    public BigDecimal getTREATMENTFINISHSUM() {
        return TREATMENTFINISHSUM;
    }

    public void setTREATMENTFINISHSUM(BigDecimal TREATMENTFINISHSUM) {
        this.TREATMENTFINISHSUM = TREATMENTFINISHSUM;
    }

    public BigDecimal getTREATMENTPLANSUM() {
        return TREATMENTPLANSUM;
    }

    public void setTREATMENTPLANSUM(BigDecimal TREATMENTPLANSUM) {
        this.TREATMENTPLANSUM = TREATMENTPLANSUM;
    }

    public BigDecimal getTREATMENTTOTAL() {
        return TREATMENTTOTAL;
    }

    public void setTREATMENTTOTAL(BigDecimal TREATMENTTOTAL) {
        this.TREATMENTTOTAL = TREATMENTTOTAL;
    }

    public String getMATERIALIMPORTSTATUS() {
        return MATERIALIMPORTSTATUS;
    }

    public void setMATERIALIMPORTSTATUS(String MATERIALIMPORTSTATUS) {
        this.MATERIALIMPORTSTATUS = MATERIALIMPORTSTATUS;
    }

    public String getSCROLLPLANDATESTR() {
        return SCROLLPLANDATESTR;
    }

    public void setSCROLLPLANDATESTR(String SCROLLPLANDATESTR) {
        this.SCROLLPLANDATESTR = SCROLLPLANDATESTR;
    }

    public String getSTRSCROLLPLANDATE() {
        return STRSCROLLPLANDATE;
    }

    public void setSTRSCROLLPLANDATE(String STRSCROLLPLANDATE) {
        this.STRSCROLLPLANDATE = STRSCROLLPLANDATE;
    }

    public String getSCROLLPLANDATESTAR() {
        return SCROLLPLANDATESTAR;
    }

    public void setSCROLLPLANDATESTAR(String SCROLLPLANDATESTAR) {
        this.SCROLLPLANDATESTAR = SCROLLPLANDATESTAR;
    }

    public String getSCROLLPLANDATESEND() {
        return SCROLLPLANDATESEND;
    }

    public void setSCROLLPLANDATESEND(String SCROLLPLANDATESEND) {
        this.SCROLLPLANDATESEND = SCROLLPLANDATESEND;
    }

    public String getMOMCREATEEDIT_CREATEDONSTR() {
        return MOMCREATEEDIT_CREATEDONSTR;
    }

    public void setMOMCREATEEDIT_CREATEDONSTR(String MOMCREATEEDIT_CREATEDONSTR) {
        this.MOMCREATEEDIT_CREATEDONSTR = MOMCREATEEDIT_CREATEDONSTR;
    }

    public String getMOMWORKCENTERNAME() {
        return MOMWORKCENTERNAME;
    }

    public void setMOMWORKCENTERNAME(String MOMWORKCENTERNAME) {
        this.MOMWORKCENTERNAME = MOMWORKCENTERNAME;
    }

    public Integer getPARAMTYPE() {
        return PARAMTYPE;
    }

    public void setPARAMTYPE(Integer PARAMTYPE) {
        this.PARAMTYPE = PARAMTYPE;
    }

    public BigDecimal getQTY() {
        return QTY;
    }

    public void setQTY(BigDecimal QTY) {
        this.QTY = QTY;
    }

    public BigDecimal getQGNUMBER() {
        return QGNUMBER;
    }

    public void setQGNUMBER(BigDecimal QGNUMBER) {
        this.QGNUMBER = QGNUMBER;
    }

    public BigDecimal getDJNUMBER() {
        return DJNUMBER;
    }

    public void setDJNUMBER(BigDecimal DJNUMBER) {
        this.DJNUMBER = DJNUMBER;
    }

    public BigDecimal getMGNUMBER() {
        return MGNUMBER;
    }

    public void setMGNUMBER(BigDecimal MGNUMBER) {
        this.MGNUMBER = MGNUMBER;
    }

    public BigDecimal getJHNUMBER() {
        return JHNUMBER;
    }

    public void setJHNUMBER(BigDecimal JHNUMBER) {
        this.JHNUMBER = JHNUMBER;
    }

    public BigDecimal getWGNUMBER() {
        return WGNUMBER;
    }

    public void setWGNUMBER(BigDecimal WGNUMBER) {
        this.WGNUMBER = WGNUMBER;
    }

    public BigDecimal getGPNUMBER() {
        return GPNUMBER;
    }

    public void setGPNUMBER(BigDecimal GPNUMBER) {
        this.GPNUMBER = GPNUMBER;
    }

    public String getMOMPROCESSCODE() {
        return MOMPROCESSCODE;
    }

    public void setMOMPROCESSCODE(String MOMPROCESSCODE) {
        this.MOMPROCESSCODE = MOMPROCESSCODE;
    }

    public String getMOMPROCESSNAME() {
        return MOMPROCESSNAME;
    }

    public void setMOMPROCESSNAME(String MOMPROCESSNAME) {
        this.MOMPROCESSNAME = MOMPROCESSNAME;
    }

    public String getUID() {
        return UID;
    }

    public void setUID(String UID) {
        this.UID = UID;
    }

    public String getQFIDS() {
        return QFIDS;
    }

    public void setQFIDS(String QFIDS) {
        this.QFIDS = QFIDS;
    }

    public String getPGDID() {
        return PGDID;
    }

    public void setPGDID(String PGDID) {
        this.PGDID = PGDID;
    }

    public String getXQS() {
        return XQS;
    }

    public void setXQS(String XQS) {
        this.XQS = XQS;
    }

    public String getQFID() {
        return QFID;
    }

    public void setQFID(String QFID) {
        this.QFID = QFID;
    }


    public String getUSERNAME() {
        return USERNAME;
    }

    public void setUSERNAME(String USERNAME) {
        this.USERNAME = USERNAME;
    }

    public Timestamp getGDJHTIME() {
        return GDJHTIME;
    }

    public void setGDJHTIME(Timestamp GDJHTIME) {
        this.GDJHTIME = GDJHTIME;
    }

    public String getORGCODE() {
        return ORGCODE;
    }

    public void setORGCODE(String ORGCODE) {
        this.ORGCODE = ORGCODE;
    }

    public String getLINENAME() {
        return LINENAME;
    }

    public void setLINENAME(String LINENAME) {
        this.LINENAME = LINENAME;
    }
}
