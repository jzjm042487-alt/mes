package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.PLGl106;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 106备料计划
 */
public class Dgmomptdgmomglljjsczxblb106 {


    private static final long serialVersionUID = 1L;


    /**
     * 文件名称1
     */
    private String WJMC1;
    /**
     * 文件ID1
     */
    private String WJID1;
    /**
     * 文件名称2
     */
    private String WJMC2;
    /**
     * 文件ID2
     */
    private String WJID2;
    /**
     * 原材料信息长宽高
     */
    private String YCLXX;
    /**
     * 原材料编号
     */
    private String YCLBH;
    /**
     * 原材料数量
     */
    private String YCLSL;

    /**
     * 排版记录主表ID
     */
    private String PBJLBID;



    /**
     * 排版记录明细表ID
     */
    private String PBJLBMXID;



    /**
     * 本次排料数量
     */
    private BigDecimal MOMBCPLQTY;


    /**
     * 排料方式
     * 0:整体
     * 1:分体
     */
    private String PLFS;

    /**
     * 排料序号
     */
    private String PLXH;


    /**
     * 排料比例
     */
    private Integer PLBL;

    /**
     * 零件图号
     */
    private String MOMCOMPDRAWNO;

    /**
     * 完成数量
     */
    private BigDecimal MOMCOMPLETEDQTY;

    /**
     *
     */
    private String MOMCREATEEDIT_CREATEDBY;

    /**
     *
     */
    private String MOMCREATEEDIT_CREATEDBYID;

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
    private String MOMCREATEEDIT_LASTCHANGEDBYID;

    /**
     *
     */
    private Date MOMCREATEEDIT_LASTCHANGEDON;

    /**
     *
     */
    private String MOMDATASTATE;

    /**
     * 工号
     */
    private String MOMJOBNUMBER;

    /**
     *
     */
    private String MOMLSABANDON;

    /**
     * 材质
     */
    private String MOMMATERIAL;

    /**
     * 物料id
     */
    private String MOMMATERIALID;

    /**
     * 排料数量
     */
    private BigDecimal MOMPLQTY;

    /**
     * 项目名称
     */
    private String MOMPROJECTNAME;

    /**
     * 规格
     */
    private String MOMSPECIFICATION;

    /**
     * 计划类型(0:备料 1:机加)
     */
    private String MOMTYPE;

    /**
     * 单重
     */
    private BigDecimal MOMWEIGHT;

    /**
     *
     */
    private Date VERSION;

    /**
     * 车间
     */
    private String WORKSHOPLD;

    /**
     *
     */
    private String ID;

    /**
     * 备料计划数量
     */
    private BigDecimal MOMBLQTY;

    /**
     * 备料类型(0:数控，1:剪板)
     */
    private String MOMBLTYPE;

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
     * 零件名称
     */
    private String MOMCOMPDRAWNAME;

    public String getMOMCOMPDRAWNO() {
        return MOMCOMPDRAWNO;
    }

    public void setMOMCOMPDRAWNO(String MOMCOMPDRAWNO) {
        this.MOMCOMPDRAWNO = MOMCOMPDRAWNO;
    }

    public BigDecimal getMOMCOMPLETEDQTY() {
        return MOMCOMPLETEDQTY;
    }

    public void setMOMCOMPLETEDQTY(BigDecimal MOMCOMPLETEDQTY) {
        this.MOMCOMPLETEDQTY = MOMCOMPLETEDQTY;
    }

    public String getMOMCREATEEDIT_CREATEDBY() {
        return MOMCREATEEDIT_CREATEDBY;
    }

    public void setMOMCREATEEDIT_CREATEDBY(String MOMCREATEEDIT_CREATEDBY) {
        this.MOMCREATEEDIT_CREATEDBY = MOMCREATEEDIT_CREATEDBY;
    }

    public String getMOMCREATEEDIT_CREATEDBYID() {
        return MOMCREATEEDIT_CREATEDBYID;
    }

    public void setMOMCREATEEDIT_CREATEDBYID(String MOMCREATEEDIT_CREATEDBYID) {
        this.MOMCREATEEDIT_CREATEDBYID = MOMCREATEEDIT_CREATEDBYID;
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

    public String getMOMCREATEEDIT_LASTCHANGEDBYID() {
        return MOMCREATEEDIT_LASTCHANGEDBYID;
    }

    public void setMOMCREATEEDIT_LASTCHANGEDBYID(String MOMCREATEEDIT_LASTCHANGEDBYID) {
        this.MOMCREATEEDIT_LASTCHANGEDBYID = MOMCREATEEDIT_LASTCHANGEDBYID;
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

    public String getMOMMATERIALID() {
        return MOMMATERIALID;
    }

    public void setMOMMATERIALID(String MOMMATERIALID) {
        this.MOMMATERIALID = MOMMATERIALID;
    }

    public BigDecimal getMOMPLQTY() {
        return MOMPLQTY;
    }

    public void setMOMPLQTY(BigDecimal MOMPLQTY) {
        this.MOMPLQTY = MOMPLQTY;
    }

    public String getMOMPROJECTNAME() {
        return MOMPROJECTNAME;
    }

    public void setMOMPROJECTNAME(String MOMPROJECTNAME) {
        this.MOMPROJECTNAME = MOMPROJECTNAME;
    }

    public String getMOMSPECIFICATION() {
        return MOMSPECIFICATION;
    }

    public void setMOMSPECIFICATION(String MOMSPECIFICATION) {
        this.MOMSPECIFICATION = MOMSPECIFICATION;
    }

    public String getMOMTYPE() {
        return MOMTYPE;
    }

    public void setMOMTYPE(String MOMTYPE) {
        this.MOMTYPE = MOMTYPE;
    }

    public BigDecimal getMOMWEIGHT() {
        return MOMWEIGHT;
    }

    public void setMOMWEIGHT(BigDecimal MOMWEIGHT) {
        this.MOMWEIGHT = MOMWEIGHT;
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

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public BigDecimal getMOMBLQTY() {
        return MOMBLQTY;
    }

    public void setMOMBLQTY(BigDecimal MOMBLQTY) {
        this.MOMBLQTY = MOMBLQTY;
    }

    public String getMOMBLTYPE() {
        return MOMBLTYPE;
    }

    public void setMOMBLTYPE(String MOMBLTYPE) {
        this.MOMBLTYPE = MOMBLTYPE;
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

    public String getMOMCOMPDRAWNAME() {
        return MOMCOMPDRAWNAME;
    }

    public void setMOMCOMPDRAWNAME(String MOMCOMPDRAWNAME) {
        this.MOMCOMPDRAWNAME = MOMCOMPDRAWNAME;
    }

    public String getPLFS() {
        return PLFS;
    }

    public void setPLFS(String PLFS) {
        this.PLFS = PLFS;
    }

    public Integer getPLBL() {
        return PLBL;
    }

    public void setPLBL(Integer PLBL) {
        this.PLBL = PLBL;
    }

    public String getPLXH() {
        return PLXH;
    }

    public void setPLXH(String PLXH) {
        this.PLXH = PLXH;
    }

    public BigDecimal getMOMBCPLQTY() {
        return MOMBCPLQTY;
    }

    public void setMOMBCPLQTY(BigDecimal MOMBCPLQTY) {
        this.MOMBCPLQTY = MOMBCPLQTY;
    }

    public String getPBJLBID() {
        return PBJLBID;
    }

    public void setPBJLBID(String PBJLBID) {
        this.PBJLBID = PBJLBID;
    }

    public String getPBJLBMXID() {
        return PBJLBMXID;
    }

    public void setPBJLBMXID(String PBJLBMXID) {
        this.PBJLBMXID = PBJLBMXID;
    }

    public String getWJMC1() {
        return WJMC1;
    }

    public void setWJMC1(String WJMC1) {
        this.WJMC1 = WJMC1;
    }

    public String getWJID1() {
        return WJID1;
    }

    public void setWJID1(String WJID1) {
        this.WJID1 = WJID1;
    }

    public String getWJMC2() {
        return WJMC2;
    }

    public void setWJMC2(String WJMC2) {
        this.WJMC2 = WJMC2;
    }

    public String getWJID2() {
        return WJID2;
    }

    public void setWJID2(String WJID2) {
        this.WJID2 = WJID2;
    }

    public String getYCLXX() {
        return YCLXX;
    }

    public void setYCLXX(String YCLXX) {
        this.YCLXX = YCLXX;
    }

    public String getYCLBH() {
        return YCLBH;
    }

    public void setYCLBH(String YCLBH) {
        this.YCLBH = YCLBH;
    }

    public String getYCLSL() {
        return YCLSL;
    }

    public void setYCLSL(String YCLSL) {
        this.YCLSL = YCLSL;
    }
}
