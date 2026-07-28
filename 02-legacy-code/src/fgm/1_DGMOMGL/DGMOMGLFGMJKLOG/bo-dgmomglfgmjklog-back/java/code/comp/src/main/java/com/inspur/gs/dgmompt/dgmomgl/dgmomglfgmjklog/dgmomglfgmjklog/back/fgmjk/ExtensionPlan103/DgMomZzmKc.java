package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.ExtensionPlan103;

import java.math.BigDecimal;
import java.util.Date;

public class DgMomZzmKc {

    private static final long serialVersionUID = 1L;

    private String MOMLINEID;
    private String BATCHNO;
    private String MOMMATERIALID;

    /**
     * 生产订单分批ID
     */
    private String MOMBATCHPRODUCTIONORDERID;

    /**
     * 主键
     */
    private String ID;

    /**
     * 零件名称
     */
    private String COMPONENTDRAWINGNAME;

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
    private BigDecimal MOMPIPESNUMBERS;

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
    private BigDecimal MOMSERIALNUMBER;

    /**
     * 协作人员
     */
    private String MOMCOLLABORATINGPERSONNEL;

    /**
     * 物料类别
     */
    private String MOMMATERIALSORT;

    /**
     *   
     */
    private String MOMMATERIALFORM;

    /**
     *   
     */
    private String MOMMATERIALSTATE;

    /**
     *   
     */
    private String MOMTUBECOILTAILCODE;

    /**
     *   
     */
    private String MOMTUBECOILTOPCODE;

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

    public BigDecimal getMOMPIPESNUMBERS() {
        return MOMPIPESNUMBERS;
    }

    public void setMOMPIPESNUMBERS(BigDecimal MOMPIPESNUMBERS) {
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

    public BigDecimal getMOMSERIALNUMBER() {
        return MOMSERIALNUMBER;
    }

    public void setMOMSERIALNUMBER(BigDecimal MOMSERIALNUMBER) {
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

    public String getMOMMATERIALFORM() {
        return MOMMATERIALFORM;
    }

    public void setMOMMATERIALFORM(String MOMMATERIALFORM) {
        this.MOMMATERIALFORM = MOMMATERIALFORM;
    }

    public String getMOMMATERIALSTATE() {
        return MOMMATERIALSTATE;
    }

    public void setMOMMATERIALSTATE(String MOMMATERIALSTATE) {
        this.MOMMATERIALSTATE = MOMMATERIALSTATE;
    }

    public String getMOMTUBECOILTAILCODE() {
        return MOMTUBECOILTAILCODE;
    }

    public void setMOMTUBECOILTAILCODE(String MOMTUBECOILTAILCODE) {
        this.MOMTUBECOILTAILCODE = MOMTUBECOILTAILCODE;
    }

    public String getMOMTUBECOILTOPCODE() {
        return MOMTUBECOILTOPCODE;
    }

    public void setMOMTUBECOILTOPCODE(String MOMTUBECOILTOPCODE) {
        this.MOMTUBECOILTOPCODE = MOMTUBECOILTOPCODE;
    }

    public String getCOMPONENTDRAWINGNAME() {
        return COMPONENTDRAWINGNAME;
    }

    public void setCOMPONENTDRAWINGNAME(String COMPONENTDRAWINGNAME) {
        this.COMPONENTDRAWINGNAME = COMPONENTDRAWINGNAME;
    }

    public String getMOMBATCHPRODUCTIONORDERID() {
        return MOMBATCHPRODUCTIONORDERID;
    }

    public void setMOMBATCHPRODUCTIONORDERID(String MOMBATCHPRODUCTIONORDERID) {
        this.MOMBATCHPRODUCTIONORDERID = MOMBATCHPRODUCTIONORDERID;
    }

    public String getMOMMATERIALID() {
        return MOMMATERIALID;
    }

    public void setMOMMATERIALID(String MOMMATERIALID) {
        this.MOMMATERIALID = MOMMATERIALID;
    }

    public String getBATCHNO() {
        return BATCHNO;
    }

    public void setBATCHNO(String BATCHNO) {
        this.BATCHNO = BATCHNO;
    }

    public String getMOMLINEID() {
        return MOMLINEID;
    }

    public void setMOMLINEID(String MOMLINEID) {
        this.MOMLINEID = MOMLINEID;
    }
}
