package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzdhzyxq.dgmomglljjzdhzyxq.back.dgmomglljzdhzy.automaticWeldingSpelling.entity;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/3/21$
 * @see
 */
public class SmallScreenType {
    private String ID;//零件订单id
    private BigDecimal TUBENUM;//管子根数
    private BigDecimal TUBELENGTH;//管子长度
    private String SEQUENCE;//顺序号
    private String ISGROUPSCREEN;//是否组屏
    private BigDecimal QTY;
    private BigDecimal R;
    private String ISGROUPSCREEN1;
    private String JID;
    private String COMPIDS;
    private String status;
    private String MOMSCREENSPLICINGFORM;
    private Diagrams DIAGRAMS;

    public Diagrams getDIAGRAMS() {
        return DIAGRAMS;
    }

    public void setDIAGRAMS(Diagrams DIAGRAMS) {
        this.DIAGRAMS = DIAGRAMS;
    }

    public String getMOMSCREENSPLICINGFORM() {
        return MOMSCREENSPLICINGFORM;
    }

    public void setMOMSCREENSPLICINGFORM(String MOMSCREENSPLICINGFORM) {
        this.MOMSCREENSPLICINGFORM = MOMSCREENSPLICINGFORM;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCOMPIDS() {
        return COMPIDS;
    }

    public void setCOMPIDS(String COMPIDS) {
        this.COMPIDS = COMPIDS;
    }

    public String getJID() {
        return JID;
    }

    public void setJID(String JID) {
        this.JID = JID;
    }

    public String getISGROUPSCREEN1() {
        return ISGROUPSCREEN1;
    }

    public void setISGROUPSCREEN1(String ISGROUPSCREEN1) {
        this.ISGROUPSCREEN1 = ISGROUPSCREEN1;
    }

    public BigDecimal getR() {
        return R;
    }

    public void setR(BigDecimal r) {
        R = r;
    }

    public BigDecimal getQTY() {
        return QTY;
    }

    public void setQTY(BigDecimal QTY) {
        this.QTY = QTY;
    }

    public String getISGROUPSCREEN() {
        return ISGROUPSCREEN;
    }

    public void setISGROUPSCREEN(String ISGROUPSCREEN) {
        this.ISGROUPSCREEN = ISGROUPSCREEN;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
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

    public String getSEQUENCE() {
        return SEQUENCE;
    }

    public void setSEQUENCE(String SEQUENCE) {
        this.SEQUENCE = SEQUENCE;
    }
}
