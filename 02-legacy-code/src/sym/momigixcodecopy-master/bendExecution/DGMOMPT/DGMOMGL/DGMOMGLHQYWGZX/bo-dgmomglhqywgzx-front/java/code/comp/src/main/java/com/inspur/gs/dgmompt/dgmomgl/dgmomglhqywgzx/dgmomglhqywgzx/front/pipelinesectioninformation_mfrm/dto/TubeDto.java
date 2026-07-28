package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto;

import java.math.BigDecimal;

/**
 * 弯管
 * @Author sym
 * @Date 2023:11:04 11:47:10
 **/
public class TubeDto {
    //id
    private String ID;
    //工号
    private String MOMJOBNUMBER;
    //部件号
    private String MOMCOMPONENTDRAWINGNO;
    //零件图号
    private String MOMPARTDRAWINGNUMBER;
    //长度
    private BigDecimal MOMLENGTH;
    //数量
    private BigDecimal MOMNUMBER;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getMOMJOBNUMBER() {
        return MOMJOBNUMBER;
    }

    public void setMOMJOBNUMBER(String MOMJOBNUMBER) {
        this.MOMJOBNUMBER = MOMJOBNUMBER;
    }

    public String getMOMCOMPONENTDRAWINGNO() {
        return MOMCOMPONENTDRAWINGNO;
    }

    public void setMOMCOMPONENTDRAWINGNO(String MOMCOMPONENTDRAWINGNO) {
        this.MOMCOMPONENTDRAWINGNO = MOMCOMPONENTDRAWINGNO;
    }

    public String getMOMPARTDRAWINGNUMBER() {
        return MOMPARTDRAWINGNUMBER;
    }

    public void setMOMPARTDRAWINGNUMBER(String MOMPARTDRAWINGNUMBER) {
        this.MOMPARTDRAWINGNUMBER = MOMPARTDRAWINGNUMBER;
    }

    public BigDecimal getMOMLENGTH() {
        return MOMLENGTH;
    }

    public void setMOMLENGTH(BigDecimal MOMLENGTH) {
        this.MOMLENGTH = MOMLENGTH;
    }

    public BigDecimal getMOMNUMBER() {
        return MOMNUMBER;
    }

    public void setMOMNUMBER(BigDecimal MOMNUMBER) {
        this.MOMNUMBER = MOMNUMBER;
    }
}
