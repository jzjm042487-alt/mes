package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.PLGl106;

import java.util.Date;



/**
 * 排料记录明细表
 */

public class Dgmomptdgmomglfgmpljlmxb {

    private static final long serialVersionUID = 1L;


    /**
     * 排料序号
     */
    private String PLXH;
    /**
     *
     */
    private Date MOMCREATEEDIT_LASTCHANGEDON;

    /**
     * 数据状态(0:有效，1:无效)
     */
    private String MOMDATASTATE;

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
     * 排料记录主表ID
     */
    private String PLJLZBID;

    /**
     * 本次实际排料数量
     */
    private String BCSJPLQTY;

    /**
     * 排料记录主表ID
     */
    private String ID;

    /**
     * 备料计划ID
     */
    private String BLJHID;

    /**
     * 工号
     */
    private String MOMJOBNUMBER;

    /**
     * 项目名称
     */
    private String MOMPROJECTNAME;

    /**
     * 零件名称
     */
    private String MOMCOMPDRAWNAME;

    /**
     * 零件图号
     */
    private String MOMCOMPDRAWNO;

    /**
     * 材质
     */
    private String MOMMATERIAL;

    /**
     * 规格
     */
    private String MOMSPECIFICATION;

    /**
     * 单重
     */
    private String MOMWEIGHT;

    /**
     * 备料计划总数量
     */
    private String MOMBLQTY;

    /**
     * 本次排料计划数量
     */
    private String MOMPLQTY;

    /**
     * 排料方式 0整体  1分体
     */
    private String PLFS;

    /**
     * 排料比例
     */
    private String PLBL;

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

    public String getPLJLZBID() {
        return PLJLZBID;
    }

    public void setPLJLZBID(String PLJLZBID) {
        this.PLJLZBID = PLJLZBID;
    }

    public String getBCSJPLQTY() {
        return BCSJPLQTY;
    }

    public void setBCSJPLQTY(String BCSJPLQTY) {
        this.BCSJPLQTY = BCSJPLQTY;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getBLJHID() {
        return BLJHID;
    }

    public void setBLJHID(String BLJHID) {
        this.BLJHID = BLJHID;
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

    public String getMOMCOMPDRAWNAME() {
        return MOMCOMPDRAWNAME;
    }

    public void setMOMCOMPDRAWNAME(String MOMCOMPDRAWNAME) {
        this.MOMCOMPDRAWNAME = MOMCOMPDRAWNAME;
    }

    public String getMOMCOMPDRAWNO() {
        return MOMCOMPDRAWNO;
    }

    public void setMOMCOMPDRAWNO(String MOMCOMPDRAWNO) {
        this.MOMCOMPDRAWNO = MOMCOMPDRAWNO;
    }

    public String getMOMMATERIAL() {
        return MOMMATERIAL;
    }

    public void setMOMMATERIAL(String MOMMATERIAL) {
        this.MOMMATERIAL = MOMMATERIAL;
    }

    public String getMOMSPECIFICATION() {
        return MOMSPECIFICATION;
    }

    public void setMOMSPECIFICATION(String MOMSPECIFICATION) {
        this.MOMSPECIFICATION = MOMSPECIFICATION;
    }

    public String getMOMWEIGHT() {
        return MOMWEIGHT;
    }

    public void setMOMWEIGHT(String MOMWEIGHT) {
        this.MOMWEIGHT = MOMWEIGHT;
    }

    public String getMOMBLQTY() {
        return MOMBLQTY;
    }

    public void setMOMBLQTY(String MOMBLQTY) {
        this.MOMBLQTY = MOMBLQTY;
    }

    public String getMOMPLQTY() {
        return MOMPLQTY;
    }

    public void setMOMPLQTY(String MOMPLQTY) {
        this.MOMPLQTY = MOMPLQTY;
    }

    public String getPLFS() {
        return PLFS;
    }

    public void setPLFS(String PLFS) {
        this.PLFS = PLFS;
    }

    public String getPLBL() {
        return PLBL;
    }

    public void setPLBL(String PLBL) {
        this.PLBL = PLBL;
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

    public String getPLXH() {
        return PLXH;
    }

    public void setPLXH(String PLXH) {
        this.PLXH = PLXH;
    }
}
