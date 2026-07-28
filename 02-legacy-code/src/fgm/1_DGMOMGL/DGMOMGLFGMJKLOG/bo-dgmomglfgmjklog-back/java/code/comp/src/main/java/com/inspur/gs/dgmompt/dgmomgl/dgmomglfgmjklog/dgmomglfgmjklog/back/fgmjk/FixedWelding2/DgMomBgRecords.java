package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.FixedWelding2;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.DispatchOrderSettleAccounts.DispatchOrderSettleAccount;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

public class DgMomBgRecords {
    private static final long serialVersionUID = 1L;


    /**
     * 材质
     */
    private String MOMGDHMRL;
    /**
     * 外径
     */
    private String MOMGDHDIAMETER;
    /**
     * 壁厚
     */
    private String MOMGDHWALLTHICK;

    /**
     * 报工类型
     */
    private String BGTYPE;

    /**
     * 零件图号
     */
    private String COMPONENTDRAWINGNUMBER;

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
     * 管屏等级ID
     */
    private String TUBEPANELLV;

    /**
     * 生产订单ID
     */
    private String MOMCOMPONENTORDERID;

    private String COMPONENTORDERID;


    /**
     * 生产订单分批ID
     */
    private String BATCHCOMPONENTORDERID;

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

    private BigDecimal QTY;

    private List<DgMomBgRecordsMx> dgMomBgRecordsMxList;

    private List<DispatchOrderSettleAccount> dispatchOrderInfoList;

    private BigDecimal FINISHEDNUM;

    /**
     * 关键工序名称
     */
    private String PROCESSNAME;

    /**
     *
     */
    private String MOMPROCESSNAME;
    /**
     * 焊口编号
     */
    private String MOMWELDINGNUMBER;

    /**
     * 焊口编号(单一)
     */
    private String MOMSINGLEWELDINGNUMBER;

    /**
     * 返修数
     */
    private BigDecimal MOMREPAIRSNUMBER;

    /**
     * 随机数（数据标识）
     */
    private String UUID;

    /**
     * 派工单详情表id（临时用于接收数据）
     */
    private String MOMDETAILID;

    /**
     * 总工时
     */
    private BigDecimal MOMTOTALHOURS;

    /**
     * 设备id
     */
    private String MOMDEVICEID;

    /**
     * 派工单报工表主键
     */
    private String ID;

    /**
     * 关联班次表id
     */
    private String MOMCLASSESID;

    /**
     * 完工数量（弯管报工数量）
     */
    private String MOMCOMPLETEDQUANTNO;

    /**
     * 派工单主表id
     */
    private String MOMDISPATCHORDER;

    /**
     * 派工单明细表id
     */
    private String MOMDISPATCHORDERDETAIL;

    /**
     * 完工时间
     */
    private Date MOMENDTIME;

    /**
     * 完工时间
     */
    private String MOMENDTIMEWG;

    /**
     * 部件id
     */
    private String MOMPARTID;

    /**
     * 零件订单分批id
     */
    private String MOMPARTORDER;

    /**
     *
     */
    private Date VERSION;

    /**
     * 报工人（设备）
     */
    private String MOMPEPORTINGWORKER;

    /**
     *
     */
    private String MOMBY10;

    /**
     *
     */
    private String MOMBY2;

    /**
     *
     */
    private String MOMBY3;

    /**
     *
     */
    private String MOMBY4;

    /**
     *
     */
    private String MOMBY5;

    /**
     *
     */
    private String MOMBY6;

    /**
     *
     */
    private String MOMBY7;

    /**
     *
     */
    private String MOMBY8;

    /**
     *
     */
    private String MOMBY9;

    /**
     *
     */
    private String MOMCREATEEDIT;

    /**
     * 数据状态(0:有效，1:无效)
     */
    private BigDecimal MOMDATASTATE;

    /**
     * 是否弃用(0:否，1: 是)
     */
    private String MOMLSABANDON;

    /**
     * 料箱条码
     */
    private String MOMBINBARCODE;

    /**
     * 失败原因
     */
    private String MOMFAILUREREASON;

    /**
     *
     */
    private String MOMTOTALWORKHOURS;

    /**
     * 同步状态
     */
    private String MOMSYNCHRONIZATIONSTATUS;

    /**
     * 产线id
     */
    private String MOMPRODUCTIONLINE;

    /**
     * 设备报工
     */
    private BigDecimal MOMREPORTINGEQUIPMENT;

    /**
     * 零件拼法表id
     */
    private String MOMSPELLINGID;

    /**
     * 划线数量
     */
    private  BigDecimal MOMLINENUMBER;

    /**
     *
     */
    private BigDecimal MOMLINEATIONNUM;

    /**
     * 落料单弯管表id
     */
    private String MOMBENDID;

    /**
     *
     */
    private String MOMBY1;

    /**
     * 结算状态
     */
    private String MOMSETTLEMENTSTATE;


    public String getMOMGDHMRL() {
        return MOMGDHMRL;
    }

    public void setMOMGDHMRL(String MOMGDHMRL) {
        this.MOMGDHMRL = MOMGDHMRL;
    }

    public String getMOMGDHDIAMETER() {
        return MOMGDHDIAMETER;
    }

    public void setMOMGDHDIAMETER(String MOMGDHDIAMETER) {
        this.MOMGDHDIAMETER = MOMGDHDIAMETER;
    }

    public String getMOMGDHWALLTHICK() {
        return MOMGDHWALLTHICK;
    }

    public void setMOMGDHWALLTHICK(String MOMGDHWALLTHICK) {
        this.MOMGDHWALLTHICK = MOMGDHWALLTHICK;
    }

    public String getUUID() {
        return UUID;
    }

    public void setUUID(String UUID) {
        this.UUID = UUID;
    }

    public String getMOMDETAILID() {
        return MOMDETAILID;
    }

    public void setMOMDETAILID(String MOMDETAILID) {
        this.MOMDETAILID = MOMDETAILID;
    }

    public BigDecimal getMOMTOTALHOURS() {
        return MOMTOTALHOURS;
    }

    public void setMOMTOTALHOURS(BigDecimal MOMTOTALHOURS) {
        this.MOMTOTALHOURS = MOMTOTALHOURS;
    }

    public String getMOMDEVICEID() {
        return MOMDEVICEID;
    }

    public void setMOMDEVICEID(String MOMDEVICEID) {
        this.MOMDEVICEID = MOMDEVICEID;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getMOMCLASSESID() {
        return MOMCLASSESID;
    }

    public void setMOMCLASSESID(String MOMCLASSESID) {
        this.MOMCLASSESID = MOMCLASSESID;
    }

    public String getMOMCOMPLETEDQUANTNO() {
        return MOMCOMPLETEDQUANTNO;
    }

    public void setMOMCOMPLETEDQUANTNO(String MOMCOMPLETEDQUANTNO) {
        this.MOMCOMPLETEDQUANTNO = MOMCOMPLETEDQUANTNO;
    }

    public String getMOMDISPATCHORDER() {
        return MOMDISPATCHORDER;
    }

    public void setMOMDISPATCHORDER(String MOMDISPATCHORDER) {
        this.MOMDISPATCHORDER = MOMDISPATCHORDER;
    }

    public String getMOMDISPATCHORDERDETAIL() {
        return MOMDISPATCHORDERDETAIL;
    }

    public void setMOMDISPATCHORDERDETAIL(String MOMDISPATCHORDERDETAIL) {
        this.MOMDISPATCHORDERDETAIL = MOMDISPATCHORDERDETAIL;
    }

    public Date getMOMENDTIME() {
        return MOMENDTIME;
    }

    public void setMOMENDTIME(Date MOMENDTIME) {
        this.MOMENDTIME = MOMENDTIME;
    }

    public String getMOMPARTID() {
        return MOMPARTID;
    }

    public void setMOMPARTID(String MOMPARTID) {
        this.MOMPARTID = MOMPARTID;
    }

    public String getMOMPARTORDER() {
        return MOMPARTORDER;
    }

    public void setMOMPARTORDER(String MOMPARTORDER) {
        this.MOMPARTORDER = MOMPARTORDER;
    }

    public Date getVERSION() {
        return VERSION;
    }

    public void setVERSION(Date VERSION) {
        this.VERSION = VERSION;
    }

    public String getMOMPEPORTINGWORKER() {
        return MOMPEPORTINGWORKER;
    }

    public void setMOMPEPORTINGWORKER(String MOMPEPORTINGWORKER) {
        this.MOMPEPORTINGWORKER = MOMPEPORTINGWORKER;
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

    public String getMOMCREATEEDIT() {
        return MOMCREATEEDIT;
    }

    public void setMOMCREATEEDIT(String MOMCREATEEDIT) {
        this.MOMCREATEEDIT = MOMCREATEEDIT;
    }

    public BigDecimal getMOMDATASTATE() {
        return MOMDATASTATE;
    }

    public void setMOMDATASTATE(BigDecimal MOMDATASTATE) {
        this.MOMDATASTATE = MOMDATASTATE;
    }

    public String getMOMLSABANDON() {
        return MOMLSABANDON;
    }

    public void setMOMLSABANDON(String MOMLSABANDON) {
        this.MOMLSABANDON = MOMLSABANDON;
    }

    public String getMOMBINBARCODE() {
        return MOMBINBARCODE;
    }

    public void setMOMBINBARCODE(String MOMBINBARCODE) {
        this.MOMBINBARCODE = MOMBINBARCODE;
    }

    public String getMOMFAILUREREASON() {
        return MOMFAILUREREASON;
    }

    public void setMOMFAILUREREASON(String MOMFAILUREREASON) {
        this.MOMFAILUREREASON = MOMFAILUREREASON;
    }

    public String getMOMTOTALWORKHOURS() {
        return MOMTOTALWORKHOURS;
    }

    public void setMOMTOTALWORKHOURS(String MOMTOTALWORKHOURS) {
        this.MOMTOTALWORKHOURS = MOMTOTALWORKHOURS;
    }

    public String getMOMSYNCHRONIZATIONSTATUS() {
        return MOMSYNCHRONIZATIONSTATUS;
    }

    public void setMOMSYNCHRONIZATIONSTATUS(String MOMSYNCHRONIZATIONSTATUS) {
        this.MOMSYNCHRONIZATIONSTATUS = MOMSYNCHRONIZATIONSTATUS;
    }

    public String getMOMPRODUCTIONLINE() {
        return MOMPRODUCTIONLINE;
    }

    public void setMOMPRODUCTIONLINE(String MOMPRODUCTIONLINE) {
        this.MOMPRODUCTIONLINE = MOMPRODUCTIONLINE;
    }

    public BigDecimal getMOMREPORTINGEQUIPMENT() {
        return MOMREPORTINGEQUIPMENT;
    }

    public void setMOMREPORTINGEQUIPMENT(BigDecimal MOMREPORTINGEQUIPMENT) {
        this.MOMREPORTINGEQUIPMENT = MOMREPORTINGEQUIPMENT;
    }

    public String getMOMSPELLINGID() {
        return MOMSPELLINGID;
    }

    public void setMOMSPELLINGID(String MOMSPELLINGID) {
        this.MOMSPELLINGID = MOMSPELLINGID;
    }

    public BigDecimal getMOMLINENUMBER() {
        return MOMLINENUMBER;
    }

    public void setMOMLINENUMBER(BigDecimal MOMLINENUMBER) {
        this.MOMLINENUMBER = MOMLINENUMBER;
    }

    public BigDecimal getMOMLINEATIONNUM() {
        return MOMLINEATIONNUM;
    }

    public void setMOMLINEATIONNUM(BigDecimal MOMLINEATIONNUM) {
        this.MOMLINEATIONNUM = MOMLINEATIONNUM;
    }

    public String getMOMBENDID() {
        return MOMBENDID;
    }

    public void setMOMBENDID(String MOMBENDID) {
        this.MOMBENDID = MOMBENDID;
    }

    public String getMOMBY1() {
        return MOMBY1;
    }

    public void setMOMBY1(String MOMBY1) {
        this.MOMBY1 = MOMBY1;
    }

    public String getMOMSETTLEMENTSTATE() {
        return MOMSETTLEMENTSTATE;
    }

    public void setMOMSETTLEMENTSTATE(String MOMSETTLEMENTSTATE) {
        this.MOMSETTLEMENTSTATE = MOMSETTLEMENTSTATE;
    }

    public String getMOMWELDINGNUMBER() {
        return MOMWELDINGNUMBER;
    }

    public void setMOMWELDINGNUMBER(String MOMWELDINGNUMBER) {
        this.MOMWELDINGNUMBER = MOMWELDINGNUMBER;
    }

    public String getMOMENDTIMEWG() {
        return MOMENDTIMEWG;
    }

    public void setMOMENDTIMEWG(String MOMENDTIMEWG) {
        this.MOMENDTIMEWG = MOMENDTIMEWG;
    }

    public String getMOMPROCESSNAME() {
        return MOMPROCESSNAME;
    }

    public void setMOMPROCESSNAME(String MOMPROCESSNAME) {
        this.MOMPROCESSNAME = MOMPROCESSNAME;
    }

    public String getMOMSINGLEWELDINGNUMBER() {
        return MOMSINGLEWELDINGNUMBER;
    }

    public void setMOMSINGLEWELDINGNUMBER(String MOMSINGLEWELDINGNUMBER) {
        this.MOMSINGLEWELDINGNUMBER = MOMSINGLEWELDINGNUMBER;
    }

    public BigDecimal getMOMREPAIRSNUMBER() {
        return MOMREPAIRSNUMBER;
    }



    public void setMOMREPAIRSNUMBER(BigDecimal MOMREPAIRSNUMBER) {
        this.MOMREPAIRSNUMBER = MOMREPAIRSNUMBER;
    }

    public String getPROCESSNAME() {
        return PROCESSNAME;
    }

    public void setPROCESSNAME(String PROCESSNAME) {
        this.PROCESSNAME = PROCESSNAME;
    }

    public BigDecimal getFINISHEDNUM() {
        return FINISHEDNUM;
    }

    public void setFINISHEDNUM(BigDecimal FINISHEDNUM) {
        this.FINISHEDNUM = FINISHEDNUM;
    }

    public List<DgMomBgRecordsMx> getDgMomBgRecordsMxList() {
        return dgMomBgRecordsMxList;
    }

    public void setDgMomBgRecordsMxList(List<DgMomBgRecordsMx> dgMomBgRecordsMxList) {
        this.dgMomBgRecordsMxList = dgMomBgRecordsMxList;
    }

    public List<DispatchOrderSettleAccount> getDispatchOrderInfoList() {
        return dispatchOrderInfoList;
    }

    public void setDispatchOrderInfoList(List<DispatchOrderSettleAccount> dispatchOrderInfoList) {
        this.dispatchOrderInfoList = dispatchOrderInfoList;
    }

    public BigDecimal getQTY() {
        return QTY;
    }

    public void setQTY(BigDecimal QTY) {
        this.QTY = QTY;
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

    public String getMOMCOMPONENTORDERID() {
        return MOMCOMPONENTORDERID;
    }

    public void setMOMCOMPONENTORDERID(String MOMCOMPONENTORDERID) {
        this.MOMCOMPONENTORDERID = MOMCOMPONENTORDERID;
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

    public String getTUBEPANELLV() {
        return TUBEPANELLV;
    }

    public void setTUBEPANELLV(String TUBEPANELLV) {
        this.TUBEPANELLV = TUBEPANELLV;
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

    public String getCOMPONENTDRAWINGNUMBER() {
        return COMPONENTDRAWINGNUMBER;
    }
    public void setCOMPONENTDRAWINGNUMBER(String COMPONENTDRAWINGNUMBER) {
        this.COMPONENTDRAWINGNUMBER = COMPONENTDRAWINGNUMBER;
    }

    public String getBGTYPE() {
        return BGTYPE;
    }

    public void setBGTYPE(String BGTYPE) {
        this.BGTYPE = BGTYPE;
    }
}
