package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglkzjjh.dgmomglljjjhglkzjjh.back.dgmomljkzjjh.entity;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2023/10/20$
 * @see
 */
public class HoleAssemblyDetail {
    private String ID;//零件订单id
    private String LID;//落料单id
    private String JOBNUMBER;//工号
    private String PARTSDRAWINGNUMBER;//部件号
    private String COMPONENTDRAWINGNUMBER;//零件图号
    private String MOMHOLEASSEMBLYNO;//孔组件编号
    private String STATUS;
    private String MOMDISPATCHINGGROUP;//派发班组id
    private String MOMDISPATCHINGGROUPNAME;//派发班组名称
    private String MOMPLANSTARTTIME;//下发时间
    private String MOMCOMPLETETIME;//计划完成时间
    private String REPORTINGWORKERS;//报工人
    private String REPORTINGTIME;//报工时间
    private String LEADTIME;//出产日期
    private BigDecimal QTY;//需求数量
    private BigDecimal COMPLETEQTY;//完成量
    private BigDecimal DISPATCHINGQTY;//派发数量
    private String PLANSTARTTIME;//计划开始时间
    private String MOMBENDDRAWINGNO;//弯管图号
    private BigDecimal MOMREQUIREDLENGTH;//管子长度
    private String BENDINGRADIUS;//弯曲半径
    private BigDecimal  ANGLEHEADQTY;//弯头数量
    private BigDecimal INVENTORYQTY;//库存数量
    private BigDecimal MOMREQUIREDNUMBER;//需求数量
    private String DISPATCHINGORDERID;//派工单id
    private String PARTID;//部件订单id
    private BigDecimal weldSeamMeter;//焊缝米数
    private BigDecimal reinforceMeter;//加固米数
    private BigDecimal MOMSTRAIGHTLENGTH1;
    private BigDecimal MOMSTRAIGHTLENGTH2;
    private BigDecimal MOMSTRAIGHTLENGTH3;
    private BigDecimal MOMSTRAIGHTLENGTH4;
    private Integer serNo;

    public Integer getSerNo() {
        return serNo;
    }

    public void setSerNo(Integer serNo) {
        this.serNo = serNo;
    }

    public BigDecimal getMOMSTRAIGHTLENGTH1() {
        return MOMSTRAIGHTLENGTH1;
    }

    public void setMOMSTRAIGHTLENGTH1(BigDecimal MOMSTRAIGHTLENGTH1) {
        this.MOMSTRAIGHTLENGTH1 = MOMSTRAIGHTLENGTH1;
    }

    public BigDecimal getMOMSTRAIGHTLENGTH2() {
        return MOMSTRAIGHTLENGTH2;
    }

    public void setMOMSTRAIGHTLENGTH2(BigDecimal MOMSTRAIGHTLENGTH2) {
        this.MOMSTRAIGHTLENGTH2 = MOMSTRAIGHTLENGTH2;
    }

    public BigDecimal getMOMSTRAIGHTLENGTH3() {
        return MOMSTRAIGHTLENGTH3;
    }

    public void setMOMSTRAIGHTLENGTH3(BigDecimal MOMSTRAIGHTLENGTH3) {
        this.MOMSTRAIGHTLENGTH3 = MOMSTRAIGHTLENGTH3;
    }

    public BigDecimal getMOMSTRAIGHTLENGTH4() {
        return MOMSTRAIGHTLENGTH4;
    }

    public void setMOMSTRAIGHTLENGTH4(BigDecimal MOMSTRAIGHTLENGTH4) {
        this.MOMSTRAIGHTLENGTH4 = MOMSTRAIGHTLENGTH4;
    }

    public BigDecimal getReinforceMeter() {
        return reinforceMeter;
    }

    public void setReinforceMeter(BigDecimal reinforceMeter) {
        this.reinforceMeter = reinforceMeter;
    }

    public BigDecimal getWeldSeamMeter() {
        return weldSeamMeter;
    }

    public void setWeldSeamMeter(BigDecimal weldSeamMeter) {
        this.weldSeamMeter = weldSeamMeter;
    }

    public String getPARTID() {
        return PARTID;
    }

    public void setPARTID(String PARTID) {
        this.PARTID = PARTID;
    }

    public String getDISPATCHINGORDERID() {
        return DISPATCHINGORDERID;
    }

    public void setDISPATCHINGORDERID(String DISPATCHINGORDERID) {
        this.DISPATCHINGORDERID = DISPATCHINGORDERID;
    }

    public BigDecimal getMOMREQUIREDNUMBER() {
        return MOMREQUIREDNUMBER;
    }

    public void setMOMREQUIREDNUMBER(BigDecimal MOMREQUIREDNUMBER) {
        this.MOMREQUIREDNUMBER = MOMREQUIREDNUMBER;
    }

    public String getMOMBENDDRAWINGNO() {
        return MOMBENDDRAWINGNO;
    }

    public void setMOMBENDDRAWINGNO(String MOMBENDDRAWINGNO) {
        this.MOMBENDDRAWINGNO = MOMBENDDRAWINGNO;
    }

    public BigDecimal getMOMREQUIREDLENGTH() {
        return MOMREQUIREDLENGTH;
    }

    public void setMOMREQUIREDLENGTH(BigDecimal MOMREQUIREDLENGTH) {
        this.MOMREQUIREDLENGTH = MOMREQUIREDLENGTH;
    }

    public String getBENDINGRADIUS() {
        return BENDINGRADIUS;
    }

    public void setBENDINGRADIUS(String BENDINGRADIUS) {
        this.BENDINGRADIUS = BENDINGRADIUS;
    }

    public BigDecimal getANGLEHEADQTY() {
        return ANGLEHEADQTY;
    }

    public void setANGLEHEADQTY(BigDecimal ANGLEHEADQTY) {
        this.ANGLEHEADQTY = ANGLEHEADQTY;
    }

    public BigDecimal getINVENTORYQTY() {
        return INVENTORYQTY;
    }

    public void setINVENTORYQTY(BigDecimal INVENTORYQTY) {
        this.INVENTORYQTY = INVENTORYQTY;
    }

    public String getLID() {
        return LID;
    }

    public void setLID(String LID) {
        this.LID = LID;
    }

    public String getLEADTIME() {
        return LEADTIME;
    }

    public void setLEADTIME(String LEADTIME) {
        this.LEADTIME = LEADTIME;
    }

    public BigDecimal getQTY() {
        return QTY;
    }

    public void setQTY(BigDecimal QTY) {
        this.QTY = QTY;
    }

    public BigDecimal getCOMPLETEQTY() {
        return COMPLETEQTY;
    }

    public void setCOMPLETEQTY(BigDecimal COMPLETEQTY) {
        this.COMPLETEQTY = COMPLETEQTY;
    }

    public BigDecimal getDISPATCHINGQTY() {
        return DISPATCHINGQTY;
    }

    public void setDISPATCHINGQTY(BigDecimal DISPATCHINGQTY) {
        this.DISPATCHINGQTY = DISPATCHINGQTY;
    }



    public String getPLANSTARTTIME() {
        return PLANSTARTTIME;
    }

    public void setPLANSTARTTIME(String PLANSTARTTIME) {
        this.PLANSTARTTIME = PLANSTARTTIME;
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

    public String getCOMPONENTDRAWINGNUMBER() {
        return COMPONENTDRAWINGNUMBER;
    }

    public void setCOMPONENTDRAWINGNUMBER(String COMPONENTDRAWINGNUMBER) {
        this.COMPONENTDRAWINGNUMBER = COMPONENTDRAWINGNUMBER;
    }

    public String getMOMHOLEASSEMBLYNO() {
        return MOMHOLEASSEMBLYNO;
    }

    public void setMOMHOLEASSEMBLYNO(String MOMHOLEASSEMBLYNO) {
        this.MOMHOLEASSEMBLYNO = MOMHOLEASSEMBLYNO;
    }

    public String getSTATUS() {
        return STATUS;
    }

    public void setSTATUS(String STATUS) {
        this.STATUS = STATUS;
    }

    public String getMOMDISPATCHINGGROUP() {
        return MOMDISPATCHINGGROUP;
    }

    public void setMOMDISPATCHINGGROUP(String MOMDISPATCHINGGROUP) {
        this.MOMDISPATCHINGGROUP = MOMDISPATCHINGGROUP;
    }

    public String getMOMDISPATCHINGGROUPNAME() {
        return MOMDISPATCHINGGROUPNAME;
    }

    public void setMOMDISPATCHINGGROUPNAME(String MOMDISPATCHINGGROUPNAME) {
        this.MOMDISPATCHINGGROUPNAME = MOMDISPATCHINGGROUPNAME;
    }

    public String getMOMPLANSTARTTIME() {
        return MOMPLANSTARTTIME;
    }

    public void setMOMPLANSTARTTIME(String MOMPLANSTARTTIME) {
        this.MOMPLANSTARTTIME = MOMPLANSTARTTIME;
    }

    public String getMOMCOMPLETETIME() {
        return MOMCOMPLETETIME;
    }

    public void setMOMCOMPLETETIME(String MOMCOMPLETETIME) {
        this.MOMCOMPLETETIME = MOMCOMPLETETIME;
    }

    public String getREPORTINGWORKERS() {
        return REPORTINGWORKERS;
    }

    public void setREPORTINGWORKERS(String REPORTINGWORKERS) {
        this.REPORTINGWORKERS = REPORTINGWORKERS;
    }

    public String getREPORTINGTIME() {
        return REPORTINGTIME;
    }

    public void setREPORTINGTIME(String REPORTINGTIME) {
        this.REPORTINGTIME = REPORTINGTIME;
    }
}
