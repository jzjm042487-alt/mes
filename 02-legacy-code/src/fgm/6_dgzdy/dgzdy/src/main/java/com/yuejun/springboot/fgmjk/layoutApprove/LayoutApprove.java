package com.yuejun.springboot.fgmjk.layoutApprove;

import com.yuejun.springboot.fgmjk.util.StringUtils;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 排料主表
 */
public class LayoutApprove {


    private static final long serialVersionUID = 1L;



    private String LINENAME;

    private String JKSTATUS;


    //材质：qfbmommaterialquality
    //外径：qfbmomoutsidediameter
    //壁厚：qfbmomwallthickness
    //长度：qfbmomlength
    //切法预览：qfbmompipesection

    private String QFBMOMMATERIALQUALITY;

    private String QFBMOMOUTSIDEDIAMETER;

    private String QFBMOMWALLTHICKNESS;

    private String QFBMOMLENGTH;

    private String QFBMOMPIPESECTION;
    private String part_no;
    private String part_drawing_no;
    private String scrollplandatesend;
    private String scrollplandatestar;
    private String momlineid;

    /**
     * 产品ID
     */
    private String MOMCOMPONENTID;

    /**
     * 本次下料数量
     */
    private BigDecimal CURRENTNUMBER;


    /**
     * 原材料长度
     */
    private String MOMLENGTH;

    /**
     * 分页使用
     */
    private BigDecimal RN;

    /**
     * 审批状态 0未审批 ，1已审批
     */
    private String MOMAPPROVESTATUS;

    /**
     * 下发状态 0未下发 ，1已下发
     */
    private String MOMXFSTATUS;


    private String MOMPARTSDRAWINGNUMBER;

    /**
     *
     */
    private String MOMDISCHARGERID;

    /**
     *
     */
    private String ID;

    /**
     *
     */
    private String MOMBY1;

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
    private String MOMCREATEEDIT_CREATETIME;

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
    private String MOMDISCHARGER;

    /**
     *
     */
    private String MOMJOBNUMBER;

    /**
     *
     */
    private String MOMLSABANDON;

    /**
     *
     */
    private String MOMMATERIALRATE;

    /**
     *
     */
    private String MOMPLJGQFBID;

    /**
     *
     */
    private String MOMPLMXBID;

    /**
     *
     */
    private String MOMPLYCLBID;

    /**
     *
     */
    private String MOMPRODUCTIONORDERID;

    /**
     *
     */
    private Date VERSION;


    /**
     * 部件名称
     */
    private String MOMPARTSDRAWINGNAME;

    /**
     *
     */
    private String WORKSHOPLD;

    public String getMOMPARTSDRAWINGNAME() {
        return MOMPARTSDRAWINGNAME;
    }

    public void setMOMPARTSDRAWINGNAME(String MOMPARTSDRAWINGNAME) {
        this.MOMPARTSDRAWINGNAME = MOMPARTSDRAWINGNAME;
    }

    public String getMOMDISCHARGERID() {
        return MOMDISCHARGERID;
    }

    public void setMOMDISCHARGERID(String MOMDISCHARGERID) {
        this.MOMDISCHARGERID = MOMDISCHARGERID;
    }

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

    public String getMOMCREATEEDIT_CREATETIME() {
        return MOMCREATEEDIT_CREATETIME;
    }

    public void setMOMCREATEEDIT_CREATETIME(String MOMCREATEEDIT_CREATETIME) {
        this.MOMCREATEEDIT_CREATETIME = MOMCREATEEDIT_CREATETIME;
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

    public String getMOMDISCHARGER() {
        return MOMDISCHARGER;
    }

    public void setMOMDISCHARGER(String MOMDISCHARGER) {
        this.MOMDISCHARGER = MOMDISCHARGER;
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

    public String getMOMMATERIALRATE() {
        return MOMMATERIALRATE;
    }

    public void setMOMMATERIALRATE(String MOMMATERIALRATE) {
        this.MOMMATERIALRATE = MOMMATERIALRATE;
    }

    public String getMOMPLJGQFBID() {
        return MOMPLJGQFBID;
    }

    public void setMOMPLJGQFBID(String MOMPLJGQFBID) {
        this.MOMPLJGQFBID = MOMPLJGQFBID;
    }

    public String getMOMPLMXBID() {
        return MOMPLMXBID;
    }

    public void setMOMPLMXBID(String MOMPLMXBID) {
        this.MOMPLMXBID = MOMPLMXBID;
    }

    public String getMOMPLYCLBID() {
        return MOMPLYCLBID;
    }

    public void setMOMPLYCLBID(String MOMPLYCLBID) {
        this.MOMPLYCLBID = MOMPLYCLBID;
    }

    public String getMOMPRODUCTIONORDERID() {
        return MOMPRODUCTIONORDERID;
    }

    public void setMOMPRODUCTIONORDERID(String MOMPRODUCTIONORDERID) {
        this.MOMPRODUCTIONORDERID = MOMPRODUCTIONORDERID;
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

    public String getMOMPARTSDRAWINGNUMBER() {
        return MOMPARTSDRAWINGNUMBER;
    }

    public void setMOMPARTSDRAWINGNUMBER(String MOMPARTSDRAWINGNUMBER) {
        this.MOMPARTSDRAWINGNUMBER = MOMPARTSDRAWINGNUMBER;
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

    public BigDecimal getRN() {
        return RN;
    }

    public void setRN(BigDecimal RN) {
        this.RN = RN;
    }

    public String getMOMLENGTH() {
        return MOMLENGTH;
    }

    public void setMOMLENGTH(String MOMLENGTH) {
        this.MOMLENGTH = MOMLENGTH;
    }

    public BigDecimal getCURRENTNUMBER() {
        return CURRENTNUMBER;
    }

    public void setCURRENTNUMBER(BigDecimal CURRENTNUMBER) {
        this.CURRENTNUMBER = CURRENTNUMBER;
    }

    public String getMOMCOMPONENTID() {
        return MOMCOMPONENTID;
    }

    public void setMOMCOMPONENTID(String MOMCOMPONENTID) {
        this.MOMCOMPONENTID = MOMCOMPONENTID;
    }

    public String getPart_no() {
        return part_no;
    }

    public void setPart_no(String part_no) {
        this.part_no = part_no;
    }

    public String getPart_drawing_no() {
        return part_drawing_no;
    }

    public void setPart_drawing_no(String part_drawing_no) {
        this.part_drawing_no = part_drawing_no;
    }

    public String getScrollplandatesend() {
        return scrollplandatesend;
    }

    public void setScrollplandatesend(String scrollplandatesend) {
        this.scrollplandatesend = scrollplandatesend;
    }

    public String getScrollplandatestar() {
        return scrollplandatestar;
    }

    public void setScrollplandatestar(String scrollplandatestar) {
        this.scrollplandatestar = scrollplandatestar;
    }

    public String getMomlineid() {
        return momlineid;
    }

    public void setMomlineid(String momlineid) {
        this.momlineid = momlineid;
    }

    public String getQFBMOMMATERIALQUALITY() {
        return QFBMOMMATERIALQUALITY;
    }

    public void setQFBMOMMATERIALQUALITY(String QFBMOMMATERIALQUALITY) {
        this.QFBMOMMATERIALQUALITY = QFBMOMMATERIALQUALITY;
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

    public String getQFBMOMLENGTH() {
        return QFBMOMLENGTH;
    }

    public void setQFBMOMLENGTH(String QFBMOMLENGTH) {
        this.QFBMOMLENGTH = QFBMOMLENGTH;
    }

    public String getQFBMOMPIPESECTION() {
        return QFBMOMPIPESECTION;
    }

    public void setQFBMOMPIPESECTION(String QFBMOMPIPESECTION) {
        this.QFBMOMPIPESECTION = QFBMOMPIPESECTION;
    }

    public String getJKSTATUS() {
        return JKSTATUS;
    }

    public void setJKSTATUS(String JKSTATUS) {
        this.JKSTATUS = JKSTATUS;
    }

    public String getLINENAME() {
        return LINENAME;
    }

    public void setLINENAME(String LINENAME) {
        this.LINENAME = LINENAME;
    }
}
