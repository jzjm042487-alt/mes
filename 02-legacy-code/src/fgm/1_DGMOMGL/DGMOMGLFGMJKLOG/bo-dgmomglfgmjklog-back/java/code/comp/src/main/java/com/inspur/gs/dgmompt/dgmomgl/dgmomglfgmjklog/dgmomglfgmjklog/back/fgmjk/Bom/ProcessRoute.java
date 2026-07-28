package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.Bom;

import java.math.BigDecimal;

public class ProcessRoute {


    /**
     * 零件类别
     */
    private String LJLB;


    private String ROUTELINE;


    /**
     * 零件名称
     */
    private String MOMCOMPONENTNAME;
    private String ID;
    private String VERSION;

    /**
     * 零件ID（物料表）
     */
    private String MOMCOMPONENTID;

    /**
     * 工艺路线名称
     */
    private String MOMPROCESSROUTENAME;

    /**
     * 工艺路线版本
     */
    private String MOMVERSIONNUMBER;

    /**
     * 车间
     */
    private String MOMWORKSHOP;

    /**
     * 备用1-10
     */
    private String MOMBY1;
    private String MOMBY2;
    private String MOMBY3;
    private String MOMBY4;
    private String MOMBY5;
    private String MOMBY6;
    private String MOMBY7;
    private String MOMBY8;
    private String MOMBY9;
    private String MOMBY10;


    /*
     *  BOMID
     */
    private String BOMID;

    /**
     * 创建人
     */
    private String MOMCREATEEDITCREATEDBY;

    /**
     * 创建时间
     */
    private String MOMCREATEEDITCREATEDON;

    /**
     * 修改人
     */
    private String MOMCREATEEDITLASTCHANGEDBY;

    /**
     * 修改时间
     */
    private String MOMCREATEEDITLASTCHANGEDON;

    /**
     * 数据状态
     * 0有效
     * 1无效
     */
    private String MOMDATASTATE;

    /**
     * 文件号
     */
    private String MOMFILENUMBERS;


    /**
     * 新文件号
     */
    private String MOMNEWFILENUMBERS;


    /**
     * 文件号汇总
     */
    private String MOMFILENUMBERSHZ;


    /**
     * 零件清单ID
     */
    private String MOMCOMPONENTGID;

    /**
     * 层级序号
     */
    private String SEQNO;

    /**
     * 图号
     */
    private String DRAWING;

    /**
     * 所属部件ID
     */
    private String SSBJGUID;

    /**
     * 数据行号  数字
     */
    private BigDecimal ZJLXH;

    /**
     * 所属部件代号
     */
    private String SSBJDH;

    /**
     * 数据行号  字符串
     */
    private String JLXH;

    /**
     * 零件名称
     */
    private String COMPNAME;


    /**
     * 质检点
     */
    private String MOMQUALITYPOINT;

    public String getMOMQUALITYPOINT() {
        return MOMQUALITYPOINT;
    }

    public void setMOMQUALITYPOINT(String MOMQUALITYPOINT) {
        this.MOMQUALITYPOINT = MOMQUALITYPOINT;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getVERSION() {
        return VERSION;
    }

    public void setVERSION(String VERSION) {
        this.VERSION = VERSION;
    }

    public String getMOMCOMPONENTID() {
        return MOMCOMPONENTID;
    }

    public void setMOMCOMPONENTID(String MOMCOMPONENTID) {
        this.MOMCOMPONENTID = MOMCOMPONENTID;
    }

    public String getMOMPROCESSROUTENAME() {
        return MOMPROCESSROUTENAME;
    }

    public void setMOMPROCESSROUTENAME(String MOMPROCESSROUTENAME) {
        this.MOMPROCESSROUTENAME = MOMPROCESSROUTENAME;
    }

    public String getMOMVERSIONNUMBER() {
        return MOMVERSIONNUMBER;
    }

    public void setMOMVERSIONNUMBER(String MOMVERSIONNUMBER) {
        this.MOMVERSIONNUMBER = MOMVERSIONNUMBER;
    }

    public String getMOMWORKSHOP() {
        return MOMWORKSHOP;
    }

    public void setMOMWORKSHOP(String MOMWORKSHOP) {
        this.MOMWORKSHOP = MOMWORKSHOP;
    }

    public String getMOMBY1() {
        return MOMBY1;
    }

    public void setMOMBY1(String MOMBY1) {
        this.MOMBY1 = MOMBY1;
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

    public String getMOMBY10() {
        return MOMBY10;
    }

    public void setMOMBY10(String MOMBY10) {
        this.MOMBY10 = MOMBY10;
    }

    public String getMOMCREATEEDITCREATEDBY() {
        return MOMCREATEEDITCREATEDBY;
    }

    public void setMOMCREATEEDITCREATEDBY(String MOMCREATEEDITCREATEDBY) {
        this.MOMCREATEEDITCREATEDBY = MOMCREATEEDITCREATEDBY;
    }

    public String getMOMCREATEEDITCREATEDON() {
        return MOMCREATEEDITCREATEDON;
    }

    public void setMOMCREATEEDITCREATEDON(String MOMCREATEEDITCREATEDON) {
        this.MOMCREATEEDITCREATEDON = MOMCREATEEDITCREATEDON;
    }

    public String getMOMCREATEEDITLASTCHANGEDBY() {
        return MOMCREATEEDITLASTCHANGEDBY;
    }

    public void setMOMCREATEEDITLASTCHANGEDBY(String MOMCREATEEDITLASTCHANGEDBY) {
        this.MOMCREATEEDITLASTCHANGEDBY = MOMCREATEEDITLASTCHANGEDBY;
    }

    public String getMOMCREATEEDITLASTCHANGEDON() {
        return MOMCREATEEDITLASTCHANGEDON;
    }

    public void setMOMCREATEEDITLASTCHANGEDON(String MOMCREATEEDITLASTCHANGEDON) {
        this.MOMCREATEEDITLASTCHANGEDON = MOMCREATEEDITLASTCHANGEDON;
    }

    public String getMOMDATASTATE() {
        return MOMDATASTATE;
    }

    public void setMOMDATASTATE(String MOMDATASTATE) {
        this.MOMDATASTATE = MOMDATASTATE;
    }

    public String getMOMFILENUMBERS() {
        return MOMFILENUMBERS;
    }

    public void setMOMFILENUMBERS(String MOMFILENUMBERS) {
        this.MOMFILENUMBERS = MOMFILENUMBERS;
    }

    public String getMOMCOMPONENTGID() {
        return MOMCOMPONENTGID;
    }

    public void setMOMCOMPONENTGID(String MOMCOMPONENTGID) {
        this.MOMCOMPONENTGID = MOMCOMPONENTGID;
    }

    public String getSEQNO() {
        return SEQNO;
    }

    public void setSEQNO(String SEQNO) {
        this.SEQNO = SEQNO;
    }

    public String getDRAWING() {
        return DRAWING;
    }

    public void setDRAWING(String DRAWING) {
        this.DRAWING = DRAWING;
    }

    public String getSSBJGUID() {
        return SSBJGUID;
    }

    public void setSSBJGUID(String SSBJGUID) {
        this.SSBJGUID = SSBJGUID;
    }

    public BigDecimal getZJLXH() {
        return ZJLXH;
    }

    public void setZJLXH(BigDecimal ZJLXH) {
        this.ZJLXH = ZJLXH;
    }

    public String getSSBJDH() {
        return SSBJDH;
    }

    public void setSSBJDH(String SSBJDH) {
        this.SSBJDH = SSBJDH;
    }

    public String getJLXH() {
        return JLXH;
    }

    public void setJLXH(String JLXH) {
        this.JLXH = JLXH;
    }

    public String getCOMPNAME() {
        return COMPNAME;
    }

    public void setCOMPNAME(String COMPNAME) {
        this.COMPNAME = COMPNAME;
    }

    public String getMOMCOMPONENTNAME() {
        return MOMCOMPONENTNAME;
    }

    public void setMOMCOMPONENTNAME(String MOMCOMPONENTNAME) {
        this.MOMCOMPONENTNAME = MOMCOMPONENTNAME;
    }

    public String getMOMNEWFILENUMBERS() {
        return MOMNEWFILENUMBERS;
    }

    public void setMOMNEWFILENUMBERS(String MOMNEWFILENUMBERS) {
        this.MOMNEWFILENUMBERS = MOMNEWFILENUMBERS;
    }

    public String getLJLB() {
        return LJLB;
    }

    public void setLJLB(String LJLB) {
        this.LJLB = LJLB;
    }

    public String getROUTELINE() {
        return ROUTELINE;
    }

    public void setROUTELINE(String ROUTELINE) {
        this.ROUTELINE = ROUTELINE;
    }

    public String getBOMID() {
        return BOMID;
    }

    public void setBOMID(String BOMID) {
        this.BOMID = BOMID;
    }

    public String getMOMFILENUMBERSHZ() {
        return MOMFILENUMBERSHZ;
    }

    public void setMOMFILENUMBERSHZ(String MOMFILENUMBERSHZ) {
        this.MOMFILENUMBERSHZ = MOMFILENUMBERSHZ;
    }
}
