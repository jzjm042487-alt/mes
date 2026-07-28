package com.yuejun.springboot.fgmjk.StockPlan;

import java.util.Date;

/**
 * 排料结果切法表
 */
public class DgMomLjwlglpljgqfb {


    private static final long serialVersionUID = 1L;


    /**
     * 每一段的用途
     */
    private String MOMPURPOSE;



    /**
     * 真实长度;
     */
    private String REALLENGTH;


    /**
     * 实际管段信息
     */
    private String MOMPRACTICALPIPESECTION;

    /**
     * 工号
     */
    private String MOMJOBNUMBER;

    /**
     * 管段长度
     */
    private String GDLENGTH;
    /**
     * 生产数量
     */
    private Integer SCSL;

    /**
     * 主键
     */
    private String ID;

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
     * 数据状态(0:有效，1:无效)
     */
    private String MOMDATASTATE;

    /**
     * 长度
     */
    private String MOMLENGTH;

    /**
     * 是否弃用(0:否，1: 是)
     */
    private String MOMLSABANDON;

    /**
     * 材质
     */
    private String MOMMATERIALQUALITY;

    /**
     * 数量 
     */
    private String MOMNUMBER;

    /**
     * 管段
     */
    private String MOMPIPESECTION;

    /**
     * 排料记录表id
     */
    private String MOMPLJLBID;

    /**
     * 生产订单拼法表id
     */
    private String MOMPRODUCTIONORDERID;

    /**
     * 规格
     */
    private String MOMSPECIFICATIONS;

    /**
     * 版本
     */
    private Date VERSION;

    /**
     * 数据所属车间
     */
    private String WORKSHOPLD;

    /**
     * 是否余料-0: 否,1: 是,
     */
    private String MOMSTOCKDEMAND;

    /**
     * 余料
     */
    private String MOMSTOCKLENGTH;

    /**
     * 刀口余量
     */
    private String MOMBLADEMARGIN;

    /**
     * 切法数量
     */
    private String MOMCUTTINGNUMBER;

    /**
     * 原材料利用率
     */
    private String MOMRESULTRATE;

    /**
     * 零件图号
     */
    private String MOMCOMPONENTDRAWINGNO;

    /**
     * 套下1零件图号
     */
    private String MOMCOMPONENTDRAWINGNO1;

    /**
     * 套下2零件图号
     */
    private String MOMCOMPONENTDRAWINGNO2;

    /**
     * 套下3零件图号
     */
    private String MOMCOMPONENTDRAWINGNO3;

    /**
     * 套下4零件图号
     */
    private String MOMCOMPONENTDRAWINGNO4;

    /**
     * 切法数量及长度
     */
    private String MOMCUTCOMMENT;

    /**
     * 套下1切法数量及长度
     */
    private String MOMCUTCOMMENT1;

    /**
     * 套下2数量及长度
     */
    private String MOMCUTCOMMENT2;

    /**
     * 套下3数量及长度
     */
    private String MOMCUTCOMMENT3;

    /**
     * 套下5切法数量及长度
     */
    private String MOMCUTCOMMENT5;

    /**
     * 部件计划id（多个）
     */
    private String MOMPARTORDERPLANIDS;

    /**
     * 原料数量及长度
     */
    private String MOMRAWMATERIALCOMMENT;

    /**
     * 套下4切法数量及长度
     */
    private String MOMCUTCOMMENT4;

    /**
     * 原料余料id
     */
    private String MOMMATERIALID;

    /**
     *    
     */
    private String MOMAPPROVESTATUS;

    /**
     * 下发状态(FGM)
     */
    private String MOMXFSTATUS;

    /**
     * 使用原料id
     */
    private String MOMRAWMATERIALID;

    /**
     * 外径
     */
    private String MOMOUTSIDEDIAMETER;

    /**
     * 壁厚
     */
    private String MOMWALLTHICKNESS;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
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

    public String getMOMDATASTATE() {
        return MOMDATASTATE;
    }

    public void setMOMDATASTATE(String MOMDATASTATE) {
        this.MOMDATASTATE = MOMDATASTATE;
    }

    public String getMOMLENGTH() {
        return MOMLENGTH;
    }

    public void setMOMLENGTH(String MOMLENGTH) {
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

    public String getMOMNUMBER() {
        return MOMNUMBER;
    }

    public void setMOMNUMBER(String MOMNUMBER) {
        this.MOMNUMBER = MOMNUMBER;
    }

    public String getMOMPIPESECTION() {
        return MOMPIPESECTION;
    }

    public void setMOMPIPESECTION(String MOMPIPESECTION) {
        this.MOMPIPESECTION = MOMPIPESECTION;
    }

    public String getMOMPLJLBID() {
        return MOMPLJLBID;
    }

    public void setMOMPLJLBID(String MOMPLJLBID) {
        this.MOMPLJLBID = MOMPLJLBID;
    }

    public String getMOMPRODUCTIONORDERID() {
        return MOMPRODUCTIONORDERID;
    }

    public void setMOMPRODUCTIONORDERID(String MOMPRODUCTIONORDERID) {
        this.MOMPRODUCTIONORDERID = MOMPRODUCTIONORDERID;
    }

    public String getMOMSPECIFICATIONS() {
        return MOMSPECIFICATIONS;
    }

    public void setMOMSPECIFICATIONS(String MOMSPECIFICATIONS) {
        this.MOMSPECIFICATIONS = MOMSPECIFICATIONS;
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

    public String getMOMSTOCKDEMAND() {
        return MOMSTOCKDEMAND;
    }

    public void setMOMSTOCKDEMAND(String MOMSTOCKDEMAND) {
        this.MOMSTOCKDEMAND = MOMSTOCKDEMAND;
    }

    public String getMOMSTOCKLENGTH() {
        return MOMSTOCKLENGTH;
    }

    public void setMOMSTOCKLENGTH(String MOMSTOCKLENGTH) {
        this.MOMSTOCKLENGTH = MOMSTOCKLENGTH;
    }

    public String getMOMBLADEMARGIN() {
        return MOMBLADEMARGIN;
    }

    public void setMOMBLADEMARGIN(String MOMBLADEMARGIN) {
        this.MOMBLADEMARGIN = MOMBLADEMARGIN;
    }

    public String getMOMCUTTINGNUMBER() {
        return MOMCUTTINGNUMBER;
    }

    public void setMOMCUTTINGNUMBER(String MOMCUTTINGNUMBER) {
        this.MOMCUTTINGNUMBER = MOMCUTTINGNUMBER;
    }

    public String getMOMRESULTRATE() {
        return MOMRESULTRATE;
    }

    public void setMOMRESULTRATE(String MOMRESULTRATE) {
        this.MOMRESULTRATE = MOMRESULTRATE;
    }

    public String getMOMCOMPONENTDRAWINGNO() {
        return MOMCOMPONENTDRAWINGNO;
    }

    public void setMOMCOMPONENTDRAWINGNO(String MOMCOMPONENTDRAWINGNO) {
        this.MOMCOMPONENTDRAWINGNO = MOMCOMPONENTDRAWINGNO;
    }

    public String getMOMCOMPONENTDRAWINGNO1() {
        return MOMCOMPONENTDRAWINGNO1;
    }

    public void setMOMCOMPONENTDRAWINGNO1(String MOMCOMPONENTDRAWINGNO1) {
        this.MOMCOMPONENTDRAWINGNO1 = MOMCOMPONENTDRAWINGNO1;
    }

    public String getMOMCOMPONENTDRAWINGNO2() {
        return MOMCOMPONENTDRAWINGNO2;
    }

    public void setMOMCOMPONENTDRAWINGNO2(String MOMCOMPONENTDRAWINGNO2) {
        this.MOMCOMPONENTDRAWINGNO2 = MOMCOMPONENTDRAWINGNO2;
    }

    public String getMOMCOMPONENTDRAWINGNO3() {
        return MOMCOMPONENTDRAWINGNO3;
    }

    public void setMOMCOMPONENTDRAWINGNO3(String MOMCOMPONENTDRAWINGNO3) {
        this.MOMCOMPONENTDRAWINGNO3 = MOMCOMPONENTDRAWINGNO3;
    }

    public String getMOMCOMPONENTDRAWINGNO4() {
        return MOMCOMPONENTDRAWINGNO4;
    }

    public void setMOMCOMPONENTDRAWINGNO4(String MOMCOMPONENTDRAWINGNO4) {
        this.MOMCOMPONENTDRAWINGNO4 = MOMCOMPONENTDRAWINGNO4;
    }

    public String getMOMCUTCOMMENT() {
        return MOMCUTCOMMENT;
    }

    public void setMOMCUTCOMMENT(String MOMCUTCOMMENT) {
        this.MOMCUTCOMMENT = MOMCUTCOMMENT;
    }

    public String getMOMCUTCOMMENT1() {
        return MOMCUTCOMMENT1;
    }

    public void setMOMCUTCOMMENT1(String MOMCUTCOMMENT1) {
        this.MOMCUTCOMMENT1 = MOMCUTCOMMENT1;
    }

    public String getMOMCUTCOMMENT2() {
        return MOMCUTCOMMENT2;
    }

    public void setMOMCUTCOMMENT2(String MOMCUTCOMMENT2) {
        this.MOMCUTCOMMENT2 = MOMCUTCOMMENT2;
    }

    public String getMOMCUTCOMMENT3() {
        return MOMCUTCOMMENT3;
    }

    public void setMOMCUTCOMMENT3(String MOMCUTCOMMENT3) {
        this.MOMCUTCOMMENT3 = MOMCUTCOMMENT3;
    }

    public String getMOMCUTCOMMENT5() {
        return MOMCUTCOMMENT5;
    }

    public void setMOMCUTCOMMENT5(String MOMCUTCOMMENT5) {
        this.MOMCUTCOMMENT5 = MOMCUTCOMMENT5;
    }

    public String getMOMPARTORDERPLANIDS() {
        return MOMPARTORDERPLANIDS;
    }

    public void setMOMPARTORDERPLANIDS(String MOMPARTORDERPLANIDS) {
        this.MOMPARTORDERPLANIDS = MOMPARTORDERPLANIDS;
    }

    public String getMOMRAWMATERIALCOMMENT() {
        return MOMRAWMATERIALCOMMENT;
    }

    public void setMOMRAWMATERIALCOMMENT(String MOMRAWMATERIALCOMMENT) {
        this.MOMRAWMATERIALCOMMENT = MOMRAWMATERIALCOMMENT;
    }

    public String getMOMCUTCOMMENT4() {
        return MOMCUTCOMMENT4;
    }

    public void setMOMCUTCOMMENT4(String MOMCUTCOMMENT4) {
        this.MOMCUTCOMMENT4 = MOMCUTCOMMENT4;
    }

    public String getMOMMATERIALID() {
        return MOMMATERIALID;
    }

    public void setMOMMATERIALID(String MOMMATERIALID) {
        this.MOMMATERIALID = MOMMATERIALID;
    }

    public String getMOMAPPROVESTATUS() {
        return MOMAPPROVESTATUS;
    }

    public void setMOMAPPROVESTATUS(String MOMAPPROVESTATUS) {
        this.MOMAPPROVESTATUS = MOMAPPROVESTATUS;
    }

    public String getMOMXFSTATUS() {
        return MOMXFSTATUS;
    }

    public void setMOMXFSTATUS(String MOMXFSTATUS) {
        this.MOMXFSTATUS = MOMXFSTATUS;
    }

    public String getMOMRAWMATERIALID() {
        return MOMRAWMATERIALID;
    }

    public void setMOMRAWMATERIALID(String MOMRAWMATERIALID) {
        this.MOMRAWMATERIALID = MOMRAWMATERIALID;
    }

    public String getMOMOUTSIDEDIAMETER() {
        return MOMOUTSIDEDIAMETER;
    }

    public void setMOMOUTSIDEDIAMETER(String MOMOUTSIDEDIAMETER) {
        this.MOMOUTSIDEDIAMETER = MOMOUTSIDEDIAMETER;
    }

    public String getMOMWALLTHICKNESS() {
        return MOMWALLTHICKNESS;
    }

    public void setMOMWALLTHICKNESS(String MOMWALLTHICKNESS) {
        this.MOMWALLTHICKNESS = MOMWALLTHICKNESS;
    }

    public String getGDLENGTH() {
        return GDLENGTH;
    }

    public void setGDLENGTH(String GDLENGTH) {
        this.GDLENGTH = GDLENGTH;
    }

    public Integer getSCSL() {
        return SCSL;
    }

    public void setSCSL(Integer SCSL) {
        this.SCSL = SCSL;
    }

    public String getMOMJOBNUMBER() {
        return MOMJOBNUMBER;
    }

    public void setMOMJOBNUMBER(String MOMJOBNUMBER) {
        this.MOMJOBNUMBER = MOMJOBNUMBER;
    }

    public String getMOMPRACTICALPIPESECTION() {
        return MOMPRACTICALPIPESECTION;
    }

    public void setMOMPRACTICALPIPESECTION(String MOMPRACTICALPIPESECTION) {
        this.MOMPRACTICALPIPESECTION = MOMPRACTICALPIPESECTION;
    }

    public String getREALLENGTH() {
        return REALLENGTH;
    }

    public void setREALLENGTH(String REALLENGTH) {
        this.REALLENGTH = REALLENGTH;
    }

    @Override
    public String toString() {
        return "DgMomLjwlglpljgqfb{" +
                "REALLENGTH='" + REALLENGTH + '\'' +
                ", MOMPRACTICALPIPESECTION='" + MOMPRACTICALPIPESECTION + '\'' +
                ", MOMJOBNUMBER='" + MOMJOBNUMBER + '\'' +
                ", GDLENGTH='" + GDLENGTH + '\'' +
                ", SCSL=" + SCSL +
                ", ID='" + ID + '\'' +
                ", MOMBY1='" + MOMBY1 + '\'' +
                ", MOMBY10='" + MOMBY10 + '\'' +
                ", MOMBY2='" + MOMBY2 + '\'' +
                ", MOMBY3='" + MOMBY3 + '\'' +
                ", MOMBY4='" + MOMBY4 + '\'' +
                ", MOMBY5='" + MOMBY5 + '\'' +
                ", MOMBY6='" + MOMBY6 + '\'' +
                ", MOMBY7='" + MOMBY7 + '\'' +
                ", MOMBY8='" + MOMBY8 + '\'' +
                ", MOMBY9='" + MOMBY9 + '\'' +
                ", MOMCREATEEDIT_CREATEDBY='" + MOMCREATEEDIT_CREATEDBY + '\'' +
                ", MOMCREATEEDIT_CREATEDON=" + MOMCREATEEDIT_CREATEDON +
                ", MOMCREATEEDIT_LASTCHANGEDBY='" + MOMCREATEEDIT_LASTCHANGEDBY + '\'' +
                ", MOMCREATEEDIT_LASTCHANGEDON=" + MOMCREATEEDIT_LASTCHANGEDON +
                ", MOMDATASTATE='" + MOMDATASTATE + '\'' +
                ", MOMLENGTH='" + MOMLENGTH + '\'' +
                ", MOMLSABANDON='" + MOMLSABANDON + '\'' +
                ", MOMMATERIALQUALITY='" + MOMMATERIALQUALITY + '\'' +
                ", MOMNUMBER='" + MOMNUMBER + '\'' +
                ", MOMPIPESECTION='" + MOMPIPESECTION + '\'' +
                ", MOMPLJLBID='" + MOMPLJLBID + '\'' +
                ", MOMPRODUCTIONORDERID='" + MOMPRODUCTIONORDERID + '\'' +
                ", MOMSPECIFICATIONS='" + MOMSPECIFICATIONS + '\'' +
                ", VERSION=" + VERSION +
                ", WORKSHOPLD='" + WORKSHOPLD + '\'' +
                ", MOMSTOCKDEMAND='" + MOMSTOCKDEMAND + '\'' +
                ", MOMSTOCKLENGTH='" + MOMSTOCKLENGTH + '\'' +
                ", MOMBLADEMARGIN='" + MOMBLADEMARGIN + '\'' +
                ", MOMCUTTINGNUMBER='" + MOMCUTTINGNUMBER + '\'' +
                ", MOMRESULTRATE='" + MOMRESULTRATE + '\'' +
                ", MOMCOMPONENTDRAWINGNO='" + MOMCOMPONENTDRAWINGNO + '\'' +
                ", MOMCOMPONENTDRAWINGNO1='" + MOMCOMPONENTDRAWINGNO1 + '\'' +
                ", MOMCOMPONENTDRAWINGNO2='" + MOMCOMPONENTDRAWINGNO2 + '\'' +
                ", MOMCOMPONENTDRAWINGNO3='" + MOMCOMPONENTDRAWINGNO3 + '\'' +
                ", MOMCOMPONENTDRAWINGNO4='" + MOMCOMPONENTDRAWINGNO4 + '\'' +
                ", MOMCUTCOMMENT='" + MOMCUTCOMMENT + '\'' +
                ", MOMCUTCOMMENT1='" + MOMCUTCOMMENT1 + '\'' +
                ", MOMCUTCOMMENT2='" + MOMCUTCOMMENT2 + '\'' +
                ", MOMCUTCOMMENT3='" + MOMCUTCOMMENT3 + '\'' +
                ", MOMCUTCOMMENT5='" + MOMCUTCOMMENT5 + '\'' +
                ", MOMPARTORDERPLANIDS='" + MOMPARTORDERPLANIDS + '\'' +
                ", MOMRAWMATERIALCOMMENT='" + MOMRAWMATERIALCOMMENT + '\'' +
                ", MOMCUTCOMMENT4='" + MOMCUTCOMMENT4 + '\'' +
                ", MOMMATERIALID='" + MOMMATERIALID + '\'' +
                ", MOMAPPROVESTATUS='" + MOMAPPROVESTATUS + '\'' +
                ", MOMXFSTATUS='" + MOMXFSTATUS + '\'' +
                ", MOMRAWMATERIALID='" + MOMRAWMATERIALID + '\'' +
                ", MOMOUTSIDEDIAMETER='" + MOMOUTSIDEDIAMETER + '\'' +
                ", MOMWALLTHICKNESS='" + MOMWALLTHICKNESS + '\'' +
                '}';
    }

    public String getMOMPURPOSE() {
        return MOMPURPOSE;
    }

    public void setMOMPURPOSE(String MOMPURPOSE) {
        this.MOMPURPOSE = MOMPURPOSE;
    }
}
