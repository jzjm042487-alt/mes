package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.entity;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/1/25$
 * @see
 */

public class ShotBlastingDetail {
    private String YID;//原材料id
    private String MOMJOBNUMBER;//工号
    private String MOMPARTNO;//部件图号
    private String MOMMATERIALQUALITY;//材质
    private String MOMSPECIFICATIONS;//规格
    private BigDecimal MOMLENGTH;//长度
    private BigDecimal MOMNUMBER;//需求数量
    private BigDecimal MOMCOMPNUMBER;//完成数量
    private BigDecimal MOMUNCOMPNUMBER;//待完成数量
    private BigDecimal qty;//报工数

    public String getYID() {
        return YID;
    }

    public void setYID(String YID) {
        this.YID = YID;
    }

    public String getMOMJOBNUMBER() {
        return MOMJOBNUMBER;
    }

    public void setMOMJOBNUMBER(String MOMJOBNUMBER) {
        this.MOMJOBNUMBER = MOMJOBNUMBER;
    }

    public String getMOMPARTNO() {
        return MOMPARTNO;
    }

    public void setMOMPARTNO(String MOMPARTNO) {
        this.MOMPARTNO = MOMPARTNO;
    }

    public String getMOMMATERIALQUALITY() {
        return MOMMATERIALQUALITY;
    }

    public void setMOMMATERIALQUALITY(String MOMMATERIALQUALITY) {
        this.MOMMATERIALQUALITY = MOMMATERIALQUALITY;
    }

    public String getMOMSPECIFICATIONS() {
        return MOMSPECIFICATIONS;
    }

    public void setMOMSPECIFICATIONS(String MOMSPECIFICATIONS) {
        this.MOMSPECIFICATIONS = MOMSPECIFICATIONS;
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

    public BigDecimal getMOMCOMPNUMBER() {
        return MOMCOMPNUMBER;
    }

    public void setMOMCOMPNUMBER(BigDecimal MOMCOMPNUMBER) {
        this.MOMCOMPNUMBER = MOMCOMPNUMBER;
    }

    public BigDecimal getMOMUNCOMPNUMBER() {
        return MOMUNCOMPNUMBER;
    }

    public void setMOMUNCOMPNUMBER(BigDecimal MOMUNCOMPNUMBER) {
        this.MOMUNCOMPNUMBER = MOMUNCOMPNUMBER;
    }

    public BigDecimal getQty() {
        return qty;
    }

    public void setQty(BigDecimal qty) {
        this.qty = qty;
    }
}
