package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo;

/**
 * @Author sym
 * @name GantryWeldingChildDetailVo
 * @title null.java
 * @Date 2024:03:19 11:11:19
 **/
public class GantryWeldingChildDetailVo {
    //零件订单id
    private String ID;
    //工号
    private String JOBNUMBER;
    //部件号
    private String PARTSDRAWINGNUMBER;
    //零件图号
    private String COMPONENTDRAWINGNUMBER;
    //孔编号
    private String HOLEASSEMBLY;
    //总米数
    private String TOTALMETERS;
    //完成米数
    private String COMPLETEMETERS;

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

    public String getHOLEASSEMBLY() {
        return HOLEASSEMBLY;
    }

    public void setHOLEASSEMBLY(String HOLEASSEMBLY) {
        this.HOLEASSEMBLY = HOLEASSEMBLY;
    }

    public String getTOTALMETERS() {
        return TOTALMETERS;
    }

    public void setTOTALMETERS(String TOTALMETERS) {
        this.TOTALMETERS = TOTALMETERS;
    }

    public String getCOMPLETEMETERS() {
        return COMPLETEMETERS;
    }

    public void setCOMPLETEMETERS(String COMPLETEMETERS) {
        this.COMPLETEMETERS = COMPLETEMETERS;
    }
}
