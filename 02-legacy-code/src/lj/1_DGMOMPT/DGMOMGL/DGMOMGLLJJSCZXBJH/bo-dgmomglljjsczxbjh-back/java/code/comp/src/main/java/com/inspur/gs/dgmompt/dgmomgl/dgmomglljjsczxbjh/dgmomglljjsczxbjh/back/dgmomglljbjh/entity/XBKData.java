package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.entity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author LJ
 * @date 2023/10/18$
 * @see
 */
public class XBKData {
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String ID;
    private String EID;
    /**
     * 弯曲半径
     */
    private BigDecimal MOMBENDINGRADIUS;

    /**
     * 弯管头数
     */
    private BigDecimal MOMBENDSHEADNUMBER;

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
     * 部件图号
     */
    private String MOMCOMPONENTDRAWINGNO;

    /**
     * null
     */
    private String MOMCREATEEDIT_CREATEDBY;

    /**
     * null
     */
    private Date MOMCREATEEDIT_CREATEDON;

    /**
     * null
     */
    private String MOMCREATEEDIT_LASTCHANGEDBY;

    /**
     * null
     */
    private Date MOMCREATEEDIT_LASTCHANGEDON;

    /**
     * 数据状态(0:有效，1:无效)-0: 有效,1: 无效,
     */
    private String MOMDATASTATE;

    /**
     * 接长形式
     */
    private String MOMEXTENSIONFORM;

    /**
     * 检验编码
     */
    private String MOMINSPECTIONCODE;

    /**
     * 工号
     */
    private String MOMJOBNUMBER;

    /**
     * 左倒角
     */
    private String MOMLEFTCHAMFER;

    /**
     * 长度/mm
     */
    private BigDecimal MOMLENGTH;

    /**
     * 是否弃用(0:否，1: 是)-0: 否,1: 是,
     */
    private String MOMLSABANDON;

    /**
     * 材质
     */
    private String MOMMATERIALQUALITY;

    /**
     * 物料类型-0: 原材料,1: 在制品,
     */
    private String MOMMATERIALTYPE;

    /**
     * 数量
     */
    private BigDecimal MOMNUMBER;

    /**
     * 零件图号
     */
    private String MOMPARTDRAWINGNUMBER;

    /**
     * 管子数量
     */
    private Double MOMPIPESNUMBERS;

    /**
     * 关联工序
     */
    private String MOMRELATEDPROCESSES;

    /**
     * 右倒角
     */
    private String MOMRIGHTCHAMFER;

    /**
     * 跑屏形式
     */
    private String MOMRUNNINGSCREENFFORMAT;

    /**
     * 拼屏形式
     */
    private String MOMSCREENSPLICINGFORM;

    /**
     * 规格
     */
    private String MOMSPECIFICATIONS;

    /**
     * 所属仓库
     */
    private String MOMWAREHOUSE;

    /**
     * 版本
     */
    private Date VERSION;

    /**
     * 数据所属车间
     */
    private String WORKSHOPLD;

    /**
     * 零件名称
     */
    private String MOMPARTNAME;

    /**
     * 报工人(关联GspUser : 用户 的ID)
     */
    private String MOMREPORTINGWORKERS;

    /**
     * 落料单弯管id(关联DGMOMGLLXLLDWG : 落料单弯管表 的ID)
     */
    private String MOMBENDID;

    /**
     * 序列号
     */
    private Double MOMSERIALNUMBER;

    /**
     * 协作人员
     */
    private String MOMCOLLABORATINGPERSONNEL;

    /**
     * null
     */
    private String MOMMATERIALSORT;
    /**
     * 部件名称
     */
    private String PARTSDRAWINGNAME;
    /**
     * 项目名称
     */
    private String PROJECTNAME;
    /**
     * 零件名称
     */
    private String COMPONENTDRAWINGNAME;
    private String NOS;
    private String JID;
    private String MOMBATCHPRODUCTIONORDERID;
    private BigDecimal MOMPLANQUANTITY;
    private BigDecimal MOMCOMPLETEDQUANTITY;
    private String momCompBatchOrderId;

    public String getMomCompBatchOrderId() {
        return momCompBatchOrderId;
    }

    public void setMomCompBatchOrderId(String momCompBatchOrderId) {
        this.momCompBatchOrderId = momCompBatchOrderId;
    }
    public String getEID() {
        return EID;
    }

    public void setEID(String EID) {
        this.EID = EID;
    }

    public BigDecimal getMOMPLANQUANTITY() {
        return MOMPLANQUANTITY;
    }

    public void setMOMPLANQUANTITY(BigDecimal MOMPLANQUANTITY) {
        this.MOMPLANQUANTITY = MOMPLANQUANTITY;
    }

    public BigDecimal getMOMCOMPLETEDQUANTITY() {
        return MOMCOMPLETEDQUANTITY;
    }

    public void setMOMCOMPLETEDQUANTITY(BigDecimal MOMCOMPLETEDQUANTITY) {
        this.MOMCOMPLETEDQUANTITY = MOMCOMPLETEDQUANTITY;
    }
    public String getMOMBATCHPRODUCTIONORDERID() {
        return MOMBATCHPRODUCTIONORDERID;
    }

    public void setMOMBATCHPRODUCTIONORDERID(String MOMBATCHPRODUCTIONORDERID) {
        this.MOMBATCHPRODUCTIONORDERID = MOMBATCHPRODUCTIONORDERID;
    }

    public String getJID() {
        return JID;
    }

    public void setJID(String JID) {
        this.JID = JID;
    }

    public String getNOS() {
        return NOS;
    }

    public void setNOS(String NOS) {
        this.NOS = NOS;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public BigDecimal getMOMBENDINGRADIUS() {
        return MOMBENDINGRADIUS;
    }

    public void setMOMBENDINGRADIUS(BigDecimal MOMBENDINGRADIUS) {
        this.MOMBENDINGRADIUS = MOMBENDINGRADIUS;
    }

    public BigDecimal getMOMBENDSHEADNUMBER() {
        return MOMBENDSHEADNUMBER;
    }

    public void setMOMBENDSHEADNUMBER(BigDecimal MOMBENDSHEADNUMBER) {
        this.MOMBENDSHEADNUMBER = MOMBENDSHEADNUMBER;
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

    public String getMOMCOMPONENTDRAWINGNO() {
        return MOMCOMPONENTDRAWINGNO;
    }

    public void setMOMCOMPONENTDRAWINGNO(String MOMCOMPONENTDRAWINGNO) {
        this.MOMCOMPONENTDRAWINGNO = MOMCOMPONENTDRAWINGNO;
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

    public String getMOMEXTENSIONFORM() {
        return MOMEXTENSIONFORM;
    }

    public void setMOMEXTENSIONFORM(String MOMEXTENSIONFORM) {
        this.MOMEXTENSIONFORM = MOMEXTENSIONFORM;
    }

    public String getMOMINSPECTIONCODE() {
        return MOMINSPECTIONCODE;
    }

    public void setMOMINSPECTIONCODE(String MOMINSPECTIONCODE) {
        this.MOMINSPECTIONCODE = MOMINSPECTIONCODE;
    }

    public String getMOMJOBNUMBER() {
        return MOMJOBNUMBER;
    }

    public void setMOMJOBNUMBER(String MOMJOBNUMBER) {
        this.MOMJOBNUMBER = MOMJOBNUMBER;
    }

    public String getMOMLEFTCHAMFER() {
        return MOMLEFTCHAMFER;
    }

    public void setMOMLEFTCHAMFER(String MOMLEFTCHAMFER) {
        this.MOMLEFTCHAMFER = MOMLEFTCHAMFER;
    }

    public BigDecimal getMOMLENGTH() {
        return MOMLENGTH;
    }

    public void setMOMLENGTH(BigDecimal MOMLENGTH) {
        this.MOMLENGTH = MOMLENGTH;
    }

    public String getMOMLSABANDON() {
        return MOMLSABANDON;
    }

    public void setMOMLSABANDON(String MOMLSABANDON) {
        this.MOMLSABANDON = MOMLSABANDON;
    }

    public String getMOMMATERIALQUALITY() {
        return MOMMATERIALQUALITY;
    }

    public void setMOMMATERIALQUALITY(String MOMMATERIALQUALITY) {
        this.MOMMATERIALQUALITY = MOMMATERIALQUALITY;
    }

    public String getMOMMATERIALTYPE() {
        return MOMMATERIALTYPE;
    }

    public void setMOMMATERIALTYPE(String MOMMATERIALTYPE) {
        this.MOMMATERIALTYPE = MOMMATERIALTYPE;
    }

    public BigDecimal getMOMNUMBER() {
        return MOMNUMBER;
    }

    public void setMOMNUMBER(BigDecimal MOMNUMBER) {
        this.MOMNUMBER = MOMNUMBER;
    }

    public String getMOMPARTDRAWINGNUMBER() {
        return MOMPARTDRAWINGNUMBER;
    }

    public void setMOMPARTDRAWINGNUMBER(String MOMPARTDRAWINGNUMBER) {
        this.MOMPARTDRAWINGNUMBER = MOMPARTDRAWINGNUMBER;
    }

    public Double getMOMPIPESNUMBERS() {
        return MOMPIPESNUMBERS;
    }

    public void setMOMPIPESNUMBERS(Double MOMPIPESNUMBERS) {
        this.MOMPIPESNUMBERS = MOMPIPESNUMBERS;
    }

    public String getMOMRELATEDPROCESSES() {
        return MOMRELATEDPROCESSES;
    }

    public void setMOMRELATEDPROCESSES(String MOMRELATEDPROCESSES) {
        this.MOMRELATEDPROCESSES = MOMRELATEDPROCESSES;
    }

    public String getMOMRIGHTCHAMFER() {
        return MOMRIGHTCHAMFER;
    }

    public void setMOMRIGHTCHAMFER(String MOMRIGHTCHAMFER) {
        this.MOMRIGHTCHAMFER = MOMRIGHTCHAMFER;
    }

    public String getMOMRUNNINGSCREENFFORMAT() {
        return MOMRUNNINGSCREENFFORMAT;
    }

    public void setMOMRUNNINGSCREENFFORMAT(String MOMRUNNINGSCREENFFORMAT) {
        this.MOMRUNNINGSCREENFFORMAT = MOMRUNNINGSCREENFFORMAT;
    }

    public String getMOMSCREENSPLICINGFORM() {
        return MOMSCREENSPLICINGFORM;
    }

    public void setMOMSCREENSPLICINGFORM(String MOMSCREENSPLICINGFORM) {
        this.MOMSCREENSPLICINGFORM = MOMSCREENSPLICINGFORM;
    }

    public String getMOMSPECIFICATIONS() {
        return MOMSPECIFICATIONS;
    }

    public void setMOMSPECIFICATIONS(String MOMSPECIFICATIONS) {
        this.MOMSPECIFICATIONS = MOMSPECIFICATIONS;
    }

    public String getMOMWAREHOUSE() {
        return MOMWAREHOUSE;
    }

    public void setMOMWAREHOUSE(String MOMWAREHOUSE) {
        this.MOMWAREHOUSE = MOMWAREHOUSE;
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

    public String getMOMPARTNAME() {
        return MOMPARTNAME;
    }

    public void setMOMPARTNAME(String MOMPARTNAME) {
        this.MOMPARTNAME = MOMPARTNAME;
    }

    public String getMOMREPORTINGWORKERS() {
        return MOMREPORTINGWORKERS;
    }

    public void setMOMREPORTINGWORKERS(String MOMREPORTINGWORKERS) {
        this.MOMREPORTINGWORKERS = MOMREPORTINGWORKERS;
    }

    public String getMOMBENDID() {
        return MOMBENDID;
    }

    public void setMOMBENDID(String MOMBENDID) {
        this.MOMBENDID = MOMBENDID;
    }

    public Double getMOMSERIALNUMBER() {
        return MOMSERIALNUMBER;
    }

    public void setMOMSERIALNUMBER(Double MOMSERIALNUMBER) {
        this.MOMSERIALNUMBER = MOMSERIALNUMBER;
    }

    public String getMOMCOLLABORATINGPERSONNEL() {
        return MOMCOLLABORATINGPERSONNEL;
    }

    public void setMOMCOLLABORATINGPERSONNEL(String MOMCOLLABORATINGPERSONNEL) {
        this.MOMCOLLABORATINGPERSONNEL = MOMCOLLABORATINGPERSONNEL;
    }

    public String getMOMMATERIALSORT() {
        return MOMMATERIALSORT;
    }

    public void setMOMMATERIALSORT(String MOMMATERIALSORT) {
        this.MOMMATERIALSORT = MOMMATERIALSORT;
    }

    public String getPARTSDRAWINGNAME() {
        return PARTSDRAWINGNAME;
    }

    public void setPARTSDRAWINGNAME(String PARTSDRAWINGNAME) {
        this.PARTSDRAWINGNAME = PARTSDRAWINGNAME;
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
}
