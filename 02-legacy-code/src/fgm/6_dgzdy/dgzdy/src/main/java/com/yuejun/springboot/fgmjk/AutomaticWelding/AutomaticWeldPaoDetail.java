package com.yuejun.springboot.fgmjk.AutomaticWelding;

import java.math.BigDecimal;

/**
 *
 */
public class AutomaticWeldPaoDetail {

    /**
     * 计划id
     */
    private String ID;

    /**
     * 工号
     */
    private String MOMJOBNUMBER;

    /**
     * 部件图号
     */
    private String MOMPARTSDRAWINGNUMBER;

    /**
     * 零件图号
     */
    private String MOMCOMPONENTDRAWINGNO;

    /**
     * 管子长度
     */
    private BigDecimal TUBELENGTH;

    /**
     * 管子根数(103)
     */
    private BigDecimal TUBENUM;

    /**
     * 屏数
     */
    private BigDecimal QTY;

    /**
     * 是否接长管
     */
    private String ISLONGTUBES;
    /**
     * 排料时间
     */
    private String PLANTIME;
    /**
     * 规格材质
     */
    private String SPECIFICATIONS;
    /**
     * 数据状态
     */
    private String STATUS;
    private BigDecimal R;
    /**
     * 落料长
     */
    private BigDecimal MOMBLANKINGLENGTH;

    /**
     * 拼法id
     */
    private String PFID;

    /**
     * 长度
     */
    private BigDecimal MOMLENGTH;
    /**
     * 是否基准端
     */
    private String MOMISSTANDARDEND;

    /**
     * 方向
     */
    private String MOMORIENTATION;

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
