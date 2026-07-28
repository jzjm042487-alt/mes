package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.vo;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2023/10/6$
 * @see
 */
public class ComponentDataVo {
    private String ID;//计划id
    private String JOBNUMBER;//工号
    private String PARTNUMBER;//部件图号
    private String TUBECOILNUMBER;//管圈图号
    private String TUBECOILNO;//元件图号
    private BigDecimal QUANTITY;//数量
    private String SPELLINGPREVIEW;//拼法预览
    private String MOMUNITNAME;//班组名称
    private String STARTTIME;//开始时间
    private String ENDTIME;//结束时间
    private String LINEID;//产线id
    private String MOMLINENAME;//产线名
    private String TEAMID;//班组id
    private String TEAMNAME;
    private String SPELLINGID;
    private BigDecimal MOMLENGTH;//长度
    private String MOMATYPEOFSTEEL;//是否异种钢

    public BigDecimal getMOMLENGTH() {
        return MOMLENGTH;
    }

    public void setMOMLENGTH(BigDecimal MOMLENGTH) {
        this.MOMLENGTH = MOMLENGTH;
    }

    public String getMOMATYPEOFSTEEL() {
        return MOMATYPEOFSTEEL;
    }

    public void setMOMATYPEOFSTEEL(String MOMATYPEOFSTEEL) {
        this.MOMATYPEOFSTEEL = MOMATYPEOFSTEEL;
    }

    public String getSPELLINGID() {
        return SPELLINGID;
    }

    public void setSPELLINGID(String SPELLINGID) {
        this.SPELLINGID = SPELLINGID;
    }

    public String getTEAMID() {
        return TEAMID;
    }

    public void setTEAMID(String TEAMID) {
        this.TEAMID = TEAMID;
    }

    public String getTEAMNAME() {
        return TEAMNAME;
    }

    public void setTEAMNAME(String TEAMNAME) {
        this.TEAMNAME = TEAMNAME;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getJOBNUMBER() {
        return JOBNUMBER;
    }

    public void setJOBNUMBER(String JOBNUMBER) {
        this.JOBNUMBER = JOBNUMBER;
    }

    public String getPARTNUMBER() {
        return PARTNUMBER;
    }

    public void setPARTNUMBER(String PARTNUMBER) {
        this.PARTNUMBER = PARTNUMBER;
    }

    public String getTUBECOILNUMBER() {
        return TUBECOILNUMBER;
    }

    public void setTUBECOILNUMBER(String TUBECOILNUMBER) {
        this.TUBECOILNUMBER = TUBECOILNUMBER;
    }

    public String getTUBECOILNO() {
        return TUBECOILNO;
    }

    public void setTUBECOILNO(String TUBECOILNO) {
        this.TUBECOILNO = TUBECOILNO;
    }

    public BigDecimal getQUANTITY() {
        return QUANTITY;
    }

    public void setQUANTITY(BigDecimal QUANTITY) {
        this.QUANTITY = QUANTITY;
    }

    public String getSPELLINGPREVIEW() {
        return SPELLINGPREVIEW;
    }

    public void setSPELLINGPREVIEW(String SPELLINGPREVIEW) {
        this.SPELLINGPREVIEW = SPELLINGPREVIEW;
    }

    public String getMOMUNITNAME() {
        return MOMUNITNAME;
    }

    public void setMOMUNITNAME(String MOMUNITNAME) {
        this.MOMUNITNAME = MOMUNITNAME;
    }

    public String getSTARTTIME() {
        return STARTTIME;
    }

    public void setSTARTTIME(String STARTTIME) {
        this.STARTTIME = STARTTIME;
    }

    public String getENDTIME() {
        return ENDTIME;
    }

    public void setENDTIME(String ENDTIME) {
        this.ENDTIME = ENDTIME;
    }

    public String getLINEID() {
        return LINEID;
    }

    public void setLINEID(String LINEID) {
        this.LINEID = LINEID;
    }

    public String getMOMLINENAME() {
        return MOMLINENAME;
    }

    public void setMOMLINENAME(String MOMLINENAME) {
        this.MOMLINENAME = MOMLINENAME;
    }
}
