package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzdhzyxq.dgmomglljjzdhzyxq.back.dgmomglljzdhzy.automaticWeldingPao.entity;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/3/20$
 * @see
 */
public class AutomaticWeldPaoDetail {
    private String ID;//计划id
    private String MOMJOBNUMBER;//工号
    private String MOMPARTSDRAWINGNUMBER;//部件图号
    private String MOMCOMPONENTDRAWINGNO;//零件图号
    private BigDecimal TUBELENGTH;//管子长度
    private BigDecimal TUBENUM;//小屏形式
    private BigDecimal QTY;//屏数
    private String ISLONGTUBES;//是否接长管
    private String PLANTIME;//排料时间
    private String SPECIFICATIONS;//规格材质
    private String STATUS;//状态
    private BigDecimal R;
    private BigDecimal MOMBLANKINGLENGTH;//落料长
    private String PFID;//拼法id
    private BigDecimal MOMLENGTH;
    private String MOMISSTANDARDEND;//是否基准端
    private String MOMORIENTATION;//方向
    private BigDecimal MOMNUMBER;
    private String COMPQTY;//完成数量
    private BigDecimal MOMSERIALNUMBER;//序列号

    public BigDecimal getMOMSERIALNUMBER() {
        return MOMSERIALNUMBER;
    }

    public void setMOMSERIALNUMBER(BigDecimal MOMSERIALNUMBER) {
        this.MOMSERIALNUMBER = MOMSERIALNUMBER;
    }

    public String getCOMPQTY() {
        return COMPQTY;
    }

    public void setCOMPQTY(String COMPQTY) {
        this.COMPQTY = COMPQTY;
    }

    public BigDecimal getMOMNUMBER() {
        return MOMNUMBER;
    }

    public void setMOMNUMBER(BigDecimal MOMNUMBER) {
        this.MOMNUMBER = MOMNUMBER;
    }

    public BigDecimal getMOMLENGTH() {
        return MOMLENGTH;
    }

    public void setMOMLENGTH(BigDecimal MOMLENGTH) {
        this.MOMLENGTH = MOMLENGTH;
    }

    public String getMOMISSTANDARDEND() {
        return MOMISSTANDARDEND;
    }

    public void setMOMISSTANDARDEND(String MOMISSTANDARDEND) {
        this.MOMISSTANDARDEND = MOMISSTANDARDEND;
    }

    public String getMOMORIENTATION() {
        return MOMORIENTATION;
    }

    public void setMOMORIENTATION(String MOMORIENTATION) {
        this.MOMORIENTATION = MOMORIENTATION;
    }

    public String getPFID() {
        return PFID;
    }

    public void setPFID(String PFID) {
        this.PFID = PFID;
    }

    public BigDecimal getMOMBLANKINGLENGTH() {
        return MOMBLANKINGLENGTH;
    }

    public void setMOMBLANKINGLENGTH(BigDecimal MOMBLANKINGLENGTH) {
        this.MOMBLANKINGLENGTH = MOMBLANKINGLENGTH;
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

    public BigDecimal getQTY() {
        return QTY;
    }

    public void setQTY(BigDecimal QTY) {
        this.QTY = QTY;
    }

    public String getISLONGTUBES() {
        return ISLONGTUBES;
    }

    public void setISLONGTUBES(String ISLONGTUBES) {
        this.ISLONGTUBES = ISLONGTUBES;
    }

    public String getPLANTIME() {
        return PLANTIME;
    }

    public void setPLANTIME(String PLANTIME) {
        this.PLANTIME = PLANTIME;
    }

    public String getSPECIFICATIONS() {
        return SPECIFICATIONS;
    }

    public void setSPECIFICATIONS(String SPECIFICATIONS) {
        this.SPECIFICATIONS = SPECIFICATIONS;
    }

    public BigDecimal getR() {
        return R;
    }

    public void setR(BigDecimal r) {
        R = r;
    }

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

    public String getMOMPARTSDRAWINGNUMBER() {
        return MOMPARTSDRAWINGNUMBER;
    }

    public void setMOMPARTSDRAWINGNUMBER(String MOMPARTSDRAWINGNUMBER) {
        this.MOMPARTSDRAWINGNUMBER = MOMPARTSDRAWINGNUMBER;
    }

    public String getMOMCOMPONENTDRAWINGNO() {
        return MOMCOMPONENTDRAWINGNO;
    }

    public void setMOMCOMPONENTDRAWINGNO(String MOMCOMPONENTDRAWINGNO) {
        this.MOMCOMPONENTDRAWINGNO = MOMCOMPONENTDRAWINGNO;
    }


    public String getSTATUS() {
        return STATUS;
    }

    public void setSTATUS(String STATUS) {
        this.STATUS = STATUS;
    }

}
