package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto;

/**
 * @Author sym 龙门焊
 * @name GantryWeldingDto
 * @title null.java
 * @Date 2024:03:18 18:45:29
 **/
public class GantryWeldingDto {

    //年
    private String MOMPLANYEAR;
    //月
    private String MOMPLANMONTHLY;
    //零件订单id
    private String ID;
    //工号
    private String JobNumber;
    //部件号
    private String partsDrawingNumber;
    //零件图号
    private String componentDrawingNumber;
    //0：未完成 1：已完成 （0：龙门焊 1：加固）
    private String flag;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getJobNumber() {
        return JobNumber;
    }

    public void setJobNumber(String jobNumber) {
        JobNumber = jobNumber;
    }

    public String getPartsDrawingNumber() {
        return partsDrawingNumber;
    }

    public void setPartsDrawingNumber(String partsDrawingNumber) {
        this.partsDrawingNumber = partsDrawingNumber;
    }

    public String getComponentDrawingNumber() {
        return componentDrawingNumber;
    }

    public void setComponentDrawingNumber(String componentDrawingNumber) {
        this.componentDrawingNumber = componentDrawingNumber;
    }

    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }

    public String getMOMPLANYEAR() {
        return MOMPLANYEAR;
    }

    public void setMOMPLANYEAR(String MOMPLANYEAR) {
        this.MOMPLANYEAR = MOMPLANYEAR;
    }

    public String getMOMPLANMONTHLY() {
        return MOMPLANMONTHLY;
    }

    public void setMOMPLANMONTHLY(String MOMPLANMONTHLY) {
        this.MOMPLANMONTHLY = MOMPLANMONTHLY;
    }
}
