package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglwgjh.dgmomglljjjhglwgjh.back.dgmomglljwgjh.entity;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2023/10/16$
 * @see
 */
public class ElbowPlanDetail {
    private String ID;//零件订单id
    private String JOBNUMBER;//工号
    private String PARTSDRAWINGNUMBER;//部件图号
    private BigDecimal ELBOWQTY;//弯管数量
    private BigDecimal  ANGLEHEADQTY;//弯头数量
    private String COMPONENTDRAWINGNUMBER;//零件图号
    private String ELBOWDRAWINGNUMBER;//弯管图号
    private BigDecimal TUBENUM;//管子数量
    private BigDecimal TUBELENGTH;//管子长度
    private String BENDINGRADIUS;//弯曲半径
    private String DISPATCHINGGROUP;//派发班组
    private String DISPATCHINGGROUPNAME;
    private BigDecimal ISSUEDQTY;//下发数量
    private BigDecimal DISTRIBUTABLEQTY;//可下发数量
    private BigDecimal COMPLETEQTY;//完成数量
    private BigDecimal UNSUEDQTY;//可下发数量
    private String PLANSTARTTIME;//计划开始时间
    private String REALITYCOMPLETIONTIME;//实际完成时间
    private String STATUS;
    private String ELBOWDIAGRAM;//弯管简图
    private String DISPATCHINGORDERID;//派工单id
    private String LEADTIME;//出产日期
    private String PARTID;//部件订单id
    private String MOMCOMPLETETIME;
    private BigDecimal MOMLEFTSTRAIGHTLENGTH;
    private BigDecimal MOMRIGHTSTRAIGHTLENGTH;
    private BigDecimal MOMUPPERSTRAIGHTLENGTH;
    private BigDecimal MOMLOWERSTRAIGHTLENGTH;
    private String SPECIFICATIONS;//规格材质
    private String WID;//弯管id
    private String ZID;//在制品id
    private String IID;//派工单明细id
    private String MOMHOLEASSEMBLYNO;//孔组件编号
    private BigDecimal HOLEQTY;
    private String MOMBY1;
    private BigDecimal DISPATCHINGQTY;//派发数量
    private String MOMFORM;


    public String getMOMFORM() {
        return MOMFORM;
    }

    public void setMOMFORM(String MOMFORM) {
        this.MOMFORM = MOMFORM;
    }

    public BigDecimal getDISPATCHINGQTY() {
        return DISPATCHINGQTY;
    }

    public void setDISPATCHINGQTY(BigDecimal DISPATCHINGQTY) {
        this.DISPATCHINGQTY = DISPATCHINGQTY;
    }

    public String getMOMBY1() {
        return MOMBY1;
    }

    public void setMOMBY1(String MOMBY1) {
        this.MOMBY1 = MOMBY1;
    }

    public BigDecimal getHOLEQTY() {
        return HOLEQTY;
    }

    public void setHOLEQTY(BigDecimal HOLEQTY) {
        this.HOLEQTY = HOLEQTY;
    }

    public String getMOMHOLEASSEMBLYNO() {
        return MOMHOLEASSEMBLYNO;
    }

    public void setMOMHOLEASSEMBLYNO(String MOMHOLEASSEMBLYNO) {
        this.MOMHOLEASSEMBLYNO = MOMHOLEASSEMBLYNO;
    }

    public String getIID() {
        return IID;
    }

    public void setIID(String IID) {
        this.IID = IID;
    }

    public BigDecimal getUNSUEDQTY() {
        return UNSUEDQTY;
    }

    public void setUNSUEDQTY(BigDecimal UNSUEDQTY) {
        this.UNSUEDQTY = UNSUEDQTY;
    }

    public String getZID() {
        return ZID;
    }

    public void setZID(String ZID) {
        this.ZID = ZID;
    }

    public String getWID() {
        return WID;
    }

    public void setWID(String WID) {
        this.WID = WID;
    }

    public String getSPECIFICATIONS() {
        return SPECIFICATIONS;
    }

    public void setSPECIFICATIONS(String SPECIFICATIONS) {
        this.SPECIFICATIONS = SPECIFICATIONS;
    }

    public BigDecimal getMOMLEFTSTRAIGHTLENGTH() {
        return MOMLEFTSTRAIGHTLENGTH;
    }

    public void setMOMLEFTSTRAIGHTLENGTH(BigDecimal MOMLEFTSTRAIGHTLENGTH) {
        this.MOMLEFTSTRAIGHTLENGTH = MOMLEFTSTRAIGHTLENGTH;
    }

    public BigDecimal getMOMRIGHTSTRAIGHTLENGTH() {
        return MOMRIGHTSTRAIGHTLENGTH;
    }

    public void setMOMRIGHTSTRAIGHTLENGTH(BigDecimal MOMRIGHTSTRAIGHTLENGTH) {
        this.MOMRIGHTSTRAIGHTLENGTH = MOMRIGHTSTRAIGHTLENGTH;
    }

    public BigDecimal getMOMUPPERSTRAIGHTLENGTH() {
        return MOMUPPERSTRAIGHTLENGTH;
    }

    public void setMOMUPPERSTRAIGHTLENGTH(BigDecimal MOMUPPERSTRAIGHTLENGTH) {
        this.MOMUPPERSTRAIGHTLENGTH = MOMUPPERSTRAIGHTLENGTH;
    }

    public BigDecimal getMOMLOWERSTRAIGHTLENGTH() {
        return MOMLOWERSTRAIGHTLENGTH;
    }

    public void setMOMLOWERSTRAIGHTLENGTH(BigDecimal MOMLOWERSTRAIGHTLENGTH) {
        this.MOMLOWERSTRAIGHTLENGTH = MOMLOWERSTRAIGHTLENGTH;
    }

    public String getMOMCOMPLETETIME() {
        return MOMCOMPLETETIME;
    }

    public void setMOMCOMPLETETIME(String MOMCOMPLETETIME) {
        this.MOMCOMPLETETIME = MOMCOMPLETETIME;
    }

    public String getPARTID() {
        return PARTID;
    }

    public void setPARTID(String PARTID) {
        this.PARTID = PARTID;
    }

    public String getDISPATCHINGGROUPNAME() {
        return DISPATCHINGGROUPNAME;
    }

    public void setDISPATCHINGGROUPNAME(String DISPATCHINGGROUPNAME) {
        this.DISPATCHINGGROUPNAME = DISPATCHINGGROUPNAME;
    }

    public String getLEADTIME() {
        return LEADTIME;
    }

    public void setLEADTIME(String LEADTIME) {
        this.LEADTIME = LEADTIME;
    }

    public String getDISPATCHINGORDERID() {
        return DISPATCHINGORDERID;
    }

    public void setDISPATCHINGORDERID(String DISPATCHINGORDERID) {
        this.DISPATCHINGORDERID = DISPATCHINGORDERID;
    }

    public BigDecimal getDISTRIBUTABLEQTY() {
        return DISTRIBUTABLEQTY;
    }

    public void setDISTRIBUTABLEQTY(BigDecimal DISTRIBUTABLEQTY) {
        this.DISTRIBUTABLEQTY = DISTRIBUTABLEQTY;
    }

    public String getCOMPONENTDRAWINGNUMBER() {
        return COMPONENTDRAWINGNUMBER;
    }

    public void setCOMPONENTDRAWINGNUMBER(String COMPONENTDRAWINGNUMBER) {
        this.COMPONENTDRAWINGNUMBER = COMPONENTDRAWINGNUMBER;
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

    public String getPARTSDRAWINGNUMBER() {
        return PARTSDRAWINGNUMBER;
    }

    public void setPARTSDRAWINGNUMBER(String PARTSDRAWINGNUMBER) {
        this.PARTSDRAWINGNUMBER = PARTSDRAWINGNUMBER;
    }

    public BigDecimal getELBOWQTY() {
        return ELBOWQTY;
    }

    public void setELBOWQTY(BigDecimal ELBOWQTY) {
        this.ELBOWQTY = ELBOWQTY;
    }

    public BigDecimal getANGLEHEADQTY() {
        return ANGLEHEADQTY;
    }

    public void setANGLEHEADQTY(BigDecimal ANGLEHEADQTY) {
        this.ANGLEHEADQTY = ANGLEHEADQTY;
    }

    public String getELBOWDRAWINGNUMBER() {
        return ELBOWDRAWINGNUMBER;
    }

    public void setELBOWDRAWINGNUMBER(String ELBOWDRAWINGNUMBER) {
        this.ELBOWDRAWINGNUMBER = ELBOWDRAWINGNUMBER;
    }

    public BigDecimal getTUBENUM() {
        return TUBENUM;
    }

    public void setTUBENUM(BigDecimal TUBENUM) {
        this.TUBENUM = TUBENUM;
    }

    public BigDecimal getTUBELENGTH() {
        return TUBELENGTH;
    }

    public void setTUBELENGTH(BigDecimal TUBELENGTH) {
        this.TUBELENGTH = TUBELENGTH;
    }

    public String getBENDINGRADIUS() {
        return BENDINGRADIUS;
    }

    public void setBENDINGRADIUS(String BENDINGRADIUS) {
        this.BENDINGRADIUS = BENDINGRADIUS;
    }

    public String getDISPATCHINGGROUP() {
        return DISPATCHINGGROUP;
    }

    public void setDISPATCHINGGROUP(String DISPATCHINGGROUP) {
        this.DISPATCHINGGROUP = DISPATCHINGGROUP;
    }

    public BigDecimal getISSUEDQTY() {
        return ISSUEDQTY;
    }

    public void setISSUEDQTY(BigDecimal ISSUEDQTY) {
        this.ISSUEDQTY = ISSUEDQTY;
    }

    public BigDecimal getCOMPLETEQTY() {
        return COMPLETEQTY;
    }

    public void setCOMPLETEQTY(BigDecimal COMPLETEQTY) {
        this.COMPLETEQTY = COMPLETEQTY;
    }

    public String getPLANSTARTTIME() {
        return PLANSTARTTIME;
    }

    public void setPLANSTARTTIME(String PLANSTARTTIME) {
        this.PLANSTARTTIME = PLANSTARTTIME;
    }

    public String getREALITYCOMPLETIONTIME() {
        return REALITYCOMPLETIONTIME;
    }

    public void setREALITYCOMPLETIONTIME(String REALITYCOMPLETIONTIME) {
        this.REALITYCOMPLETIONTIME = REALITYCOMPLETIONTIME;
    }

    public String getSTATUS() {
        return STATUS;
    }

    public void setSTATUS(String STATUS) {
        this.STATUS = STATUS;
    }

    public String getELBOWDIAGRAM() {
        return ELBOWDIAGRAM;
    }

    public void setELBOWDIAGRAM(String ELBOWDIAGRAM) {
        this.ELBOWDIAGRAM = ELBOWDIAGRAM;
    }
}
