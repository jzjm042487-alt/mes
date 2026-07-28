package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto;

import java.math.BigDecimal;

/**
 * @Author sym
 * @Date 2023:12:11 14:12:15
 **/
public class KZJDto {
    private String ID;
    //零件图号
    private String MOMCOMPONENTDRAWINGNO;
    //长度
    private BigDecimal LENGHT;
    //数量
    private BigDecimal MOMREQUIREDNUMBER;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getMOMCOMPONENTDRAWINGNO() {
        return MOMCOMPONENTDRAWINGNO;
    }

    public void setMOMCOMPONENTDRAWINGNO(String MOMCOMPONENTDRAWINGNO) {
        this.MOMCOMPONENTDRAWINGNO = MOMCOMPONENTDRAWINGNO;
    }

    public BigDecimal getLENGHT() {
        return LENGHT;
    }

    public void setLENGHT(BigDecimal LENGHT) {
        this.LENGHT = LENGHT;
    }

    public BigDecimal getMOMREQUIREDNUMBER() {
        return MOMREQUIREDNUMBER;
    }

    public void setMOMREQUIREDNUMBER(BigDecimal MOMREQUIREDNUMBER) {
        this.MOMREQUIREDNUMBER = MOMREQUIREDNUMBER;
    }
}
