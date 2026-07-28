package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.ExtensionPlan;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;


public class ExtensionPlanInfo {


    /**
     * 接长计划ID
     */
    private String JCJHID;

    /**
     * 是否补焊(0:否 1:是)
     */

    private String MOMREPAIRWELD;

    /**
     * 管段的序列号
     */
    private String MOMNO;
    /**
     * 焊材牌号
     */
    private String MOMWELDINGWIREGRADE;
    /**
     * 焊材规格
     */
    private String MOMWELDINGWIRESPECS;

    /**
     * 操作类型
     */
    private String CZLX;

    /**
     * 物料形式-0: 机焊后管圈,1: 弯管后管圈,2: 装配管屏,3: 热处理管屏,4: 水压管屏,5: 油包管屏,6: 备料管段,7: 共用段管圈,8: 共用弯管,9: 包装后管屏,
     */
    private String MOMMATERIALFORM;

    /**
     * 共用段的管段组
     */
    private String MOMSERIALNUMBERS;

    /**
     * 拼法明细序列号（单条，与 SQL 列 MOMSERIALNUMBER 对应）
     */
    private String MOMSERIALNUMBER;

    /**
     * 拼法主表根数（MOMROOTNUMBER）
     */
    private BigDecimal MOMROOTNUMBER;

    /**
     * 拼法主表已占用根数（MOMROOTNUMBERZY）
     */
    private BigDecimal MOMROOTNUMBERZY;

    /**
     * 翻转  0正 1反
     */
    private String MOMOVERTURN;

    /**
     * 头码
     */
    private String MOMTUBECOILTOPCODE;



    /**
     * 尾码
     */
    private String MOMTUBECOILTAILCODE;

    private String UID;
    private List<ExtensionPlanInfo> extensionPlanInfoList;
    /**
     * 机焊类型-0: 机焊,1: 手氩,
     */
    private String MOMMACHINEWELDTYPE;

    /**
     * 接长形式
     */
    private String MOMEXTENSIONFORM;

    /**
     * 计划数量
     */
    private BigDecimal MOMNUMBER;
    /**
     * 接长拼法形式；
     */
    private String JCPFXS;
    /**
     * 正焊  0
     * 反焊  1
     */
    private String MOMWELDTYPE;


    /**
     * NO号(机焊NO号102aps)
     */
    private String JHNO;
    /**
     * 管段组
     */
    private String NOWPPGD;

    private String NOWYJPPGD;

    private String NOWYJPPGDID;

    /**
     * 派工单ID
     */
    private String MOMDISCHARGEID;

    /**
     * 管段号
     */
    private String MOMNOS;


    private String PRIVILEGE;

    /**
     * 上料波次
     */
    private String MOMWAVENUMBER;

    /**
     * 排料长度
     */
    private BigDecimal MOMDISCHARGELENGTH;

    /**
     * NO号
     */
    private String MOMNONUMBER;

    /**
     * 零件长度
     */
    private BigDecimal MOMBLANKINGLENGTH;

    /**
     * 焊接方式
     */
    private String HJFS;

    /**
     * 结束时间
     */
    private String MOMPLANENDTIMESTR;

    /**
     * 开始时间
     */
    private String MOMPLANSTARTTIMESTR;

    /**
     * 产线ID
     */
    private String MOMLINEID;

    /**
     * 分组号(aps)
     */
    private String GROUPNO;

    /**
     * 长度
     */
    private BigDecimal MOMLENGTH;


    /**
     * 搜索的结束时间（范围开始）
     */
    private String MOMPLANENDTIMESTR1;
    /**
     * 搜索的结束时间（范围结束）
     */
    private String MOMPLANENDTIMESTR2;

    /**
     * 搜索的开始时间（范围开始）
     */
    private String MOMPLANSTARTTIMESTR1;
    /**
     * 搜索的结束时间（范围开始）
     */
    private String MOMPLANSTARTTIMESTR2;


    /**
     * 报工探伤校验-0: 是,1: 否,
     */
    private String MOMFLAWDETECTIONVERIFICATION;

    /**
     * 派工单明细id
     */
    private String MOMDISPATCHINGDETAILORDERID;

    /**
     * 关联工序
     */
    private String MOMRELATEDPROCESSES;

    private String SEQUENCENO;

    private String BEGINDATESTR;

    private String ENDDATESTR;

    private String MOMCLASSESNAME;

    /**
     * 排料主表ID
     */
    private String MOMPLJLBID;

    /**
     * 生产订单ID
     */
    private String MOMPRODUCTIONORDERID;
    /**
     * 头码
     */
    private String MOMHEADERCODE;
    /**
     * 未码
     */
    private String MOMTAILCODE;
    /**
     * 焊接方向
     */
    private String MOMWELDINGDIRECTION;

    /**
     * 接长计划ID
     */
    private String MOMEXTENSIONPLANID;

    /**
     *
     */
    private String ID;

    /**
     * 生产订单分批id
     */
    private String MOMBATCHPRODUCTIONORDERID;


    /**
     * 生产订单id
     */
    private String MOMRODUCTIONORDERID;

    /**
     * 落料单id
     */
    private String MOMBLANKINGLISTID;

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
     * 班次id
     */
    private String MOMCLASSESID;

    /**
     * 完成数量
     */
    private BigDecimal MOMCOMPLETEQUANTITY;

    /**
     * 是否强制校验拼法(0:否 1:是)
     */
    private String MOMCOMPULSORYCHECKSPELLING;

    /**
     * 创建人
     */
    private String MOMCREATEEDIT_CREATEDBY;

    /**
     * 创建时间
     */
    private Date MOMCREATEEDIT_CREATEDON;

    /**
     * 更新人
     */
    private String MOMCREATEEDIT_LASTCHANGEDBY;

    /**
     * 更新时间
     */
    private Date MOMCREATEEDIT_LASTCHANGEDON;

    /**
     * 数据状态(0:有效 1:无效)
     */
    private String MOMDATASTATE;

    /**
     *
     */
    private String MOMDISPATCHLISTDETAILID;

    /**
     *
     */
    private String MOMDISPATCHLISTID;

    /**
     * 是否整圈(0:否 1:是)
     */
    private String MOMISFULLTURN;

    /**
     * 单根焊口数
     */
    private String MOMLSABANDON;

    /**
     *
     */
    private BigDecimal MOMONEWELDJUNCTION;

    /**
     * 部件id
     */
    private String MOMPARTID;

    /**
     * 计划结束时间
     */
    private Date MOMPLANENDTIME;

    /**
     * 计划数量
     */
    private BigDecimal MOMPLANQUANTITY;

    /**
     * 计划开始时间
     */
    private Date MOMPLANSTARTTIME;


    private String MOMTEAMNAME;

    private String MOMLINENAME;

    private String MOMBLANKINGID;

    private String MOMJOBNUMBER;

    private String MOMPROJECTNAME;

    private String MOMPARTSDRAWINGNAME;

    private String MOMPARTSDRAWINGNUMBER;

    private String MOMCOMPONENTDRAWINGNO;

    /**
     * 产线id
     */
    private String MOMPRODUCTIONLINESID;

    /**
     * 项目id
     */
    private String MOMPROJECTID;

    /**
     * 返修数量
     */
    private BigDecimal MOMREPAIRQUANTITY;

    /**
     * 报废数量
     */
    private BigDecimal MOMSCRAPQUANTITY;

    /**
     * 班计划状态
     */
    private String MOMSHIFTPLANSTATUS;

    /**
     * 拼法明细
     */
    private String MOMSPELLINGDETAIL;

    /**
     * 拼法id
     */
    private String MOMSPELLINGID;

    /**
     * 状态
     */
    private String MOMSTATUS;

    /**
     * 焊口总数
     */
    private BigDecimal MOMTOTALWELDJUNCTION;

    /**
     * 班组id
     */
    private String MOMUNITID;

    /**
     * 版本
     */
    private Date VERSION;

    /**
     *
     */
    private String WORKSHOPLD;




    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getMOMBATCHPRODUCTIONORDERID() {
        return MOMBATCHPRODUCTIONORDERID;
    }

    public void setMOMBATCHPRODUCTIONORDERID(String MOMBATCHPRODUCTIONORDERID) {
        this.MOMBATCHPRODUCTIONORDERID = MOMBATCHPRODUCTIONORDERID;
    }

    public String getMOMBLANKINGLISTID() {
        return MOMBLANKINGLISTID;
    }

    public void setMOMBLANKINGLISTID(String MOMBLANKINGLISTID) {
        this.MOMBLANKINGLISTID = MOMBLANKINGLISTID;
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

    public String getMOMCLASSESID() {
        return MOMCLASSESID;
    }

    public void setMOMCLASSESID(String MOMCLASSESID) {
        this.MOMCLASSESID = MOMCLASSESID;
    }

    public BigDecimal getMOMCOMPLETEQUANTITY() {
        return MOMCOMPLETEQUANTITY;
    }

    public void setMOMCOMPLETEQUANTITY(BigDecimal MOMCOMPLETEQUANTITY) {
        this.MOMCOMPLETEQUANTITY = MOMCOMPLETEQUANTITY;
    }

    public String getMOMCOMPULSORYCHECKSPELLING() {
        return MOMCOMPULSORYCHECKSPELLING;
    }

    public void setMOMCOMPULSORYCHECKSPELLING(String MOMCOMPULSORYCHECKSPELLING) {
        this.MOMCOMPULSORYCHECKSPELLING = MOMCOMPULSORYCHECKSPELLING;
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

    public String getMOMDISPATCHLISTDETAILID() {
        return MOMDISPATCHLISTDETAILID;
    }

    public void setMOMDISPATCHLISTDETAILID(String MOMDISPATCHLISTDETAILID) {
        this.MOMDISPATCHLISTDETAILID = MOMDISPATCHLISTDETAILID;
    }

    public String getMOMDISPATCHLISTID() {
        return MOMDISPATCHLISTID;
    }

    public void setMOMDISPATCHLISTID(String MOMDISPATCHLISTID) {
        this.MOMDISPATCHLISTID = MOMDISPATCHLISTID;
    }

    public String getMOMISFULLTURN() {
        return MOMISFULLTURN;
    }

    public void setMOMISFULLTURN(String MOMISFULLTURN) {
        this.MOMISFULLTURN = MOMISFULLTURN;
    }

    public String getMOMLSABANDON() {
        return MOMLSABANDON;
    }

    public void setMOMLSABANDON(String MOMLSABANDON) {
        this.MOMLSABANDON = MOMLSABANDON;
    }

    public BigDecimal getMOMONEWELDJUNCTION() {
        return MOMONEWELDJUNCTION;
    }

    public void setMOMONEWELDJUNCTION(BigDecimal MOMONEWELDJUNCTION) {
        this.MOMONEWELDJUNCTION = MOMONEWELDJUNCTION;
    }

    public String getMOMPARTID() {
        return MOMPARTID;
    }

    public void setMOMPARTID(String MOMPARTID) {
        this.MOMPARTID = MOMPARTID;
    }

    public Date getMOMPLANENDTIME() {
        return MOMPLANENDTIME;
    }

    public void setMOMPLANENDTIME(Date MOMPLANENDTIME) {
        this.MOMPLANENDTIME = MOMPLANENDTIME;
    }

    public BigDecimal getMOMPLANQUANTITY() {
        return MOMPLANQUANTITY;
    }

    public void setMOMPLANQUANTITY(BigDecimal MOMPLANQUANTITY) {
        this.MOMPLANQUANTITY = MOMPLANQUANTITY;
    }

    public Date getMOMPLANSTARTTIME() {
        return MOMPLANSTARTTIME;
    }

    public void setMOMPLANSTARTTIME(Date MOMPLANSTARTTIME) {
        this.MOMPLANSTARTTIME = MOMPLANSTARTTIME;
    }

    public String getMOMPRODUCTIONLINESID() {
        return MOMPRODUCTIONLINESID;
    }

    public void setMOMPRODUCTIONLINESID(String MOMPRODUCTIONLINESID) {
        this.MOMPRODUCTIONLINESID = MOMPRODUCTIONLINESID;
    }

    public String getMOMPROJECTID() {
        return MOMPROJECTID;
    }

    public void setMOMPROJECTID(String MOMPROJECTID) {
        this.MOMPROJECTID = MOMPROJECTID;
    }

    public BigDecimal getMOMREPAIRQUANTITY() {
        return MOMREPAIRQUANTITY;
    }

    public void setMOMREPAIRQUANTITY(BigDecimal MOMREPAIRQUANTITY) {
        this.MOMREPAIRQUANTITY = MOMREPAIRQUANTITY;
    }

    public BigDecimal getMOMSCRAPQUANTITY() {
        return MOMSCRAPQUANTITY;
    }

    public void setMOMSCRAPQUANTITY(BigDecimal MOMSCRAPQUANTITY) {
        this.MOMSCRAPQUANTITY = MOMSCRAPQUANTITY;
    }

    public String getMOMSHIFTPLANSTATUS() {
        return MOMSHIFTPLANSTATUS;
    }

    public void setMOMSHIFTPLANSTATUS(String MOMSHIFTPLANSTATUS) {
        this.MOMSHIFTPLANSTATUS = MOMSHIFTPLANSTATUS;
    }

    public String getMOMSPELLINGDETAIL() {
        return MOMSPELLINGDETAIL;
    }

    public void setMOMSPELLINGDETAIL(String MOMSPELLINGDETAIL) {
        this.MOMSPELLINGDETAIL = MOMSPELLINGDETAIL;
    }

    public String getMOMSPELLINGID() {
        return MOMSPELLINGID;
    }

    public void setMOMSPELLINGID(String MOMSPELLINGID) {
        this.MOMSPELLINGID = MOMSPELLINGID;
    }

    public String getMOMSTATUS() {
        return MOMSTATUS;
    }

    public void setMOMSTATUS(String MOMSTATUS) {
        this.MOMSTATUS = MOMSTATUS;
    }

    public BigDecimal getMOMTOTALWELDJUNCTION() {
        return MOMTOTALWELDJUNCTION;
    }

    public void setMOMTOTALWELDJUNCTION(BigDecimal MOMTOTALWELDJUNCTION) {
        this.MOMTOTALWELDJUNCTION = MOMTOTALWELDJUNCTION;
    }

    public String getMOMUNITID() {
        return MOMUNITID;
    }

    public void setMOMUNITID(String MOMUNITID) {
        this.MOMUNITID = MOMUNITID;
    }

    public Date getVERSION() {
        return VERSION;
    }

    public void setVERSION(Date VERSION) {
        this.VERSION = VERSION;
    }

    public String getWORKSHOPLD() {
        return WORKSHOPLD;
    }

    public void setWORKSHOPLD(String WORKSHOPLD) {
        this.WORKSHOPLD = WORKSHOPLD;
    }

    public String getMOMPLANSTARTTIMESTR() {
        return MOMPLANSTARTTIMESTR;
    }

    public void setMOMPLANSTARTTIMESTR(String MOMPLANSTARTTIMESTR) {
        this.MOMPLANSTARTTIMESTR = MOMPLANSTARTTIMESTR;
    }

    public String getMOMTEAMNAME() {
        return MOMTEAMNAME;
    }

    public void setMOMTEAMNAME(String MOMTEAMNAME) {
        this.MOMTEAMNAME = MOMTEAMNAME;
    }

    public String getMOMLINENAME() {
        return MOMLINENAME;
    }

    public void setMOMLINENAME(String MOMLINENAME) {
        this.MOMLINENAME = MOMLINENAME;
    }

    public String getMOMBLANKINGID() {
        return MOMBLANKINGID;
    }

    public void setMOMBLANKINGID(String MOMBLANKINGID) {
        this.MOMBLANKINGID = MOMBLANKINGID;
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

    public String getMOMCOMPONENTDRAWINGNO() {
        return MOMCOMPONENTDRAWINGNO;
    }

    public void setMOMCOMPONENTDRAWINGNO(String MOMCOMPONENTDRAWINGNO) {
        this.MOMCOMPONENTDRAWINGNO = MOMCOMPONENTDRAWINGNO;
    }

    public String getMOMHEADERCODE() {
        return MOMHEADERCODE;
    }

    public void setMOMHEADERCODE(String MOMHEADERCODE) {
        this.MOMHEADERCODE = MOMHEADERCODE;
    }

    public String getMOMTAILCODE() {
        return MOMTAILCODE;
    }

    public void setMOMTAILCODE(String MOMTAILCODE) {
        this.MOMTAILCODE = MOMTAILCODE;
    }

    public String getMOMWELDINGDIRECTION() {
        return MOMWELDINGDIRECTION;
    }

    public void setMOMWELDINGDIRECTION(String MOMWELDINGDIRECTION) {
        this.MOMWELDINGDIRECTION = MOMWELDINGDIRECTION;
    }

    public String getMOMEXTENSIONPLANID() {
        return MOMEXTENSIONPLANID;
    }

    public void setMOMEXTENSIONPLANID(String MOMEXTENSIONPLANID) {
        this.MOMEXTENSIONPLANID = MOMEXTENSIONPLANID;
    }

    public String getMOMPRODUCTIONORDERID() {
        return MOMPRODUCTIONORDERID;
    }

    public void setMOMPRODUCTIONORDERID(String MOMPRODUCTIONORDERID) {
        this.MOMPRODUCTIONORDERID = MOMPRODUCTIONORDERID;
    }

    public String getMOMRODUCTIONORDERID() {
        return MOMRODUCTIONORDERID;
    }

    public void setMOMRODUCTIONORDERID(String MOMRODUCTIONORDERID) {
        this.MOMRODUCTIONORDERID = MOMRODUCTIONORDERID;
    }

    public String getMOMPLJLBID() {
        return MOMPLJLBID;
    }

    public void setMOMPLJLBID(String MOMPLJLBID) {
        this.MOMPLJLBID = MOMPLJLBID;
    }

    public String getBEGINDATESTR() {
        return BEGINDATESTR;
    }

    public void setBEGINDATESTR(String BEGINDATESTR) {
        this.BEGINDATESTR = BEGINDATESTR;
    }

    public String getENDDATESTR() {
        return ENDDATESTR;
    }

    public void setENDDATESTR(String ENDDATESTR) {
        this.ENDDATESTR = ENDDATESTR;
    }

    public String getMOMCLASSESNAME() {
        return MOMCLASSESNAME;
    }

    public void setMOMCLASSESNAME(String MOMCLASSESNAME) {
        this.MOMCLASSESNAME = MOMCLASSESNAME;
    }

    public String getSEQUENCENO() {
        return SEQUENCENO;
    }

    public void setSEQUENCENO(String SEQUENCENO) {
        this.SEQUENCENO = SEQUENCENO;
    }

    public String getMOMRELATEDPROCESSES() {
        return MOMRELATEDPROCESSES;
    }

    public void setMOMRELATEDPROCESSES(String MOMRELATEDPROCESSES) {
        this.MOMRELATEDPROCESSES = MOMRELATEDPROCESSES;
    }

    public String getMOMDISPATCHINGDETAILORDERID() {
        return MOMDISPATCHINGDETAILORDERID;
    }

    public void setMOMDISPATCHINGDETAILORDERID(String MOMDISPATCHINGDETAILORDERID) {
        this.MOMDISPATCHINGDETAILORDERID = MOMDISPATCHINGDETAILORDERID;
    }

    public String getMOMFLAWDETECTIONVERIFICATION() {
        return MOMFLAWDETECTIONVERIFICATION;
    }

    public void setMOMFLAWDETECTIONVERIFICATION(String MOMFLAWDETECTIONVERIFICATION) {
        this.MOMFLAWDETECTIONVERIFICATION = MOMFLAWDETECTIONVERIFICATION;
    }

    public String getMOMPLANENDTIMESTR() {
        return MOMPLANENDTIMESTR;
    }

    public void setMOMPLANENDTIMESTR(String MOMPLANENDTIMESTR) {
        this.MOMPLANENDTIMESTR = MOMPLANENDTIMESTR;
    }

    public String getMOMPLANENDTIMESTR1() {
        return MOMPLANENDTIMESTR1;
    }

    public void setMOMPLANENDTIMESTR1(String MOMPLANENDTIMESTR1) {
        this.MOMPLANENDTIMESTR1 = MOMPLANENDTIMESTR1;
    }

    public String getMOMPLANENDTIMESTR2() {
        return MOMPLANENDTIMESTR2;
    }

    public void setMOMPLANENDTIMESTR2(String MOMPLANENDTIMESTR2) {
        this.MOMPLANENDTIMESTR2 = MOMPLANENDTIMESTR2;
    }

    public BigDecimal getMOMLENGTH() {
        return MOMLENGTH;
    }

    public void setMOMLENGTH(BigDecimal MOMLENGTH) {
        this.MOMLENGTH = MOMLENGTH;
    }

    public String getGROUPNO() {
        return GROUPNO;
    }

    public void setGROUPNO(String GROUPNO) {
        this.GROUPNO = GROUPNO;
    }

    public String getMOMLINEID() {
        return MOMLINEID;
    }

    public void setMOMLINEID(String MOMLINEID) {
        this.MOMLINEID = MOMLINEID;
    }

    public String getMOMPLANSTARTTIMESTR1() {
        return MOMPLANSTARTTIMESTR1;
    }

    public void setMOMPLANSTARTTIMESTR1(String MOMPLANSTARTTIMESTR1) {
        this.MOMPLANSTARTTIMESTR1 = MOMPLANSTARTTIMESTR1;
    }

    public String getMOMPLANSTARTTIMESTR2() {
        return MOMPLANSTARTTIMESTR2;
    }

    public void setMOMPLANSTARTTIMESTR2(String MOMPLANSTARTTIMESTR2) {
        this.MOMPLANSTARTTIMESTR2 = MOMPLANSTARTTIMESTR2;
    }

    public String getHJFS() {
        return HJFS;
    }

    public void setHJFS(String HJFS) {
        this.HJFS = HJFS;
    }

    public BigDecimal getMOMBLANKINGLENGTH() {
        return MOMBLANKINGLENGTH;
    }

    public void setMOMBLANKINGLENGTH(BigDecimal MOMBLANKINGLENGTH) {
        this.MOMBLANKINGLENGTH = MOMBLANKINGLENGTH;
    }

    public String getMOMNONUMBER() {
        return MOMNONUMBER;
    }

    public void setMOMNONUMBER(String MOMNONUMBER) {
        this.MOMNONUMBER = MOMNONUMBER;
    }

    public BigDecimal getMOMDISCHARGELENGTH() {
        return MOMDISCHARGELENGTH;
    }

    public void setMOMDISCHARGELENGTH(BigDecimal MOMDISCHARGELENGTH) {
        this.MOMDISCHARGELENGTH = MOMDISCHARGELENGTH;
    }

    public String getMOMWAVENUMBER() {
        return MOMWAVENUMBER;
    }

    public void setMOMWAVENUMBER(String MOMWAVENUMBER) {
        this.MOMWAVENUMBER = MOMWAVENUMBER;
    }

    public String getPRIVILEGE() {
        return PRIVILEGE;
    }

    public void setPRIVILEGE(String PRIVILEGE) {
        this.PRIVILEGE = PRIVILEGE;
    }

    public String getMOMNOS() {
        return MOMNOS;
    }

    public void setMOMNOS(String MOMNOS) {
        this.MOMNOS = MOMNOS;
    }

    public String getMOMDISCHARGEID() {
        return MOMDISCHARGEID;
    }

    public void setMOMDISCHARGEID(String MOMDISCHARGEID) {
        this.MOMDISCHARGEID = MOMDISCHARGEID;
    }

    public String getNOWPPGD() {
        return NOWPPGD;
    }

    public void setNOWPPGD(String NOWPPGD) {
        this.NOWPPGD = NOWPPGD;
    }

    public String getNOWYJPPGD() {
        return NOWYJPPGD;
    }

    public void setNOWYJPPGD(String NOWYJPPGD) {
        this.NOWYJPPGD = NOWYJPPGD;
    }

    public String getNOWYJPPGDID() {
        return NOWYJPPGDID;
    }

    public void setNOWYJPPGDID(String NOWYJPPGDID) {
        this.NOWYJPPGDID = NOWYJPPGDID;
    }

    public String getJHNO() {
        return JHNO;
    }

    public void setJHNO(String JHNO) {
        this.JHNO = JHNO;
    }

    public List<ExtensionPlanInfo> getExtensionPlanInfoList() {
        return extensionPlanInfoList;
    }

    public void setExtensionPlanInfoList(List<ExtensionPlanInfo> extensionPlanInfoList) {
        this.extensionPlanInfoList = extensionPlanInfoList;
    }

    public String getMOMWELDTYPE() {
        return MOMWELDTYPE;
    }

    public void setMOMWELDTYPE(String MOMWELDTYPE) {
        this.MOMWELDTYPE = MOMWELDTYPE;
    }

    public String getJCPFXS() {
        return JCPFXS;
    }

    public void setJCPFXS(String JCPFXS) {
        this.JCPFXS = JCPFXS;
    }

    public BigDecimal getMOMNUMBER() {
        return MOMNUMBER;
    }

    public void setMOMNUMBER(BigDecimal MOMNUMBER) {
        this.MOMNUMBER = MOMNUMBER;
    }

    public String getMOMEXTENSIONFORM() {
        return MOMEXTENSIONFORM;
    }

    public void setMOMEXTENSIONFORM(String MOMEXTENSIONFORM) {
        this.MOMEXTENSIONFORM = MOMEXTENSIONFORM;
    }

    public String getMOMMACHINEWELDTYPE() {
        return MOMMACHINEWELDTYPE;
    }

    public void setMOMMACHINEWELDTYPE(String MOMMACHINEWELDTYPE) {
        this.MOMMACHINEWELDTYPE = MOMMACHINEWELDTYPE;
    }

    public String getUID() {
        return UID;
    }

    public void setUID(String UID) {
        this.UID = UID;
    }

    public String getMOMTUBECOILTOPCODE() {
        return MOMTUBECOILTOPCODE;
    }

    public void setMOMTUBECOILTOPCODE(String MOMTUBECOILTOPCODE) {
        this.MOMTUBECOILTOPCODE = MOMTUBECOILTOPCODE;
    }

    public String getMOMOVERTURN() {
        return MOMOVERTURN;
    }

    public void setMOMOVERTURN(String MOMOVERTURN) {
        this.MOMOVERTURN = MOMOVERTURN;
    }

    public String getMOMSERIALNUMBERS() {
        return MOMSERIALNUMBERS;
    }

    public void setMOMSERIALNUMBERS(String MOMSERIALNUMBERS) {
        this.MOMSERIALNUMBERS = MOMSERIALNUMBERS;
    }

    public String getMOMSERIALNUMBER() {
        return MOMSERIALNUMBER;
    }

    public void setMOMSERIALNUMBER(String MOMSERIALNUMBER) {
        this.MOMSERIALNUMBER = MOMSERIALNUMBER;
    }

    public BigDecimal getMOMROOTNUMBER() {
        return MOMROOTNUMBER;
    }

    public void setMOMROOTNUMBER(BigDecimal MOMROOTNUMBER) {
        this.MOMROOTNUMBER = MOMROOTNUMBER;
    }

    public BigDecimal getMOMROOTNUMBERZY() {
        return MOMROOTNUMBERZY;
    }

    public void setMOMROOTNUMBERZY(BigDecimal MOMROOTNUMBERZY) {
        this.MOMROOTNUMBERZY = MOMROOTNUMBERZY;
    }

    public String getMOMMATERIALFORM() {
        return MOMMATERIALFORM;
    }

    public void setMOMMATERIALFORM(String MOMMATERIALFORM) {
        this.MOMMATERIALFORM = MOMMATERIALFORM;
    }

    public String getCZLX() {
        return CZLX;
    }

    public void setCZLX(String CZLX) {
        this.CZLX = CZLX;
    }

    public String getMOMNO() {
        return MOMNO;
    }

    public void setMOMNO(String MOMNO) {
        this.MOMNO = MOMNO;
    }

    public String getMOMWELDINGWIREGRADE() {
        return MOMWELDINGWIREGRADE;
    }

    public void setMOMWELDINGWIREGRADE(String MOMWELDINGWIREGRADE) {
        this.MOMWELDINGWIREGRADE = MOMWELDINGWIREGRADE;
    }

    public String getMOMWELDINGWIRESPECS() {
        return MOMWELDINGWIRESPECS;
    }

    public void setMOMWELDINGWIRESPECS(String MOMWELDINGWIRESPECS) {
        this.MOMWELDINGWIRESPECS = MOMWELDINGWIRESPECS;
    }

    public String getMOMREPAIRWELD() {
        return MOMREPAIRWELD;
    }

    public void setMOMREPAIRWELD(String MOMREPAIRWELD) {
        this.MOMREPAIRWELD = MOMREPAIRWELD;
    }

    public String getJCJHID() {
        return JCJHID;
    }

    public void setJCJHID(String JCJHID) {
        this.JCJHID = JCJHID;
    }

    public String getMOMTUBECOILTAILCODE() {
        return MOMTUBECOILTAILCODE;
    }

    public void setMOMTUBECOILTAILCODE(String MOMTUBECOILTAILCODE) {
        this.MOMTUBECOILTAILCODE = MOMTUBECOILTAILCODE;
    }
}
