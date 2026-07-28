package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingSpelling.entity;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @date 2024/3/22$
 * @see
 */
public class Order {
    private String ID;
    private BigDecimal QTY;
    private BigDecimal FINISHQTY;
    private List<String> DID;
    private List<String> MID;
    private String BID;
    private Integer status;
    private String ISGROUPSCREEN;
    private String ISGROUPSCREEN1;
    private String MOMSCREENSPLICINGFORM;

    public String getMOMSCREENSPLICINGFORM() {
        return MOMSCREENSPLICINGFORM;
    }

    public void setMOMSCREENSPLICINGFORM(String MOMSCREENSPLICINGFORM) {
        this.MOMSCREENSPLICINGFORM = MOMSCREENSPLICINGFORM;
    }

    public String getBID() {
        return BID;
    }

    public void setBID(String BID) {
        this.BID = BID;
    }

    public String getISGROUPSCREEN1() {
        return ISGROUPSCREEN1;
    }

    public void setISGROUPSCREEN1(String ISGROUPSCREEN1) {
        this.ISGROUPSCREEN1 = ISGROUPSCREEN1;
    }

    public String getISGROUPSCREEN() {
        return ISGROUPSCREEN;
    }

    public void setISGROUPSCREEN(String ISGROUPSCREEN) {
        this.ISGROUPSCREEN = ISGROUPSCREEN;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public List<String> getDID() {
        return DID;
    }

    public void setDID(List<String> DID) {
        this.DID = DID;
    }

    public List<String> getMID() {
        return MID;
    }

    public void setMID(List<String> MID) {
        this.MID = MID;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public BigDecimal getQTY() {
        return QTY;
    }

    public void setQTY(BigDecimal QTY) {
        this.QTY = QTY;
    }

    public BigDecimal getFINISHQTY() {
        return FINISHQTY;
    }

    public void setFINISHQTY(BigDecimal FINISHQTY) {
        this.FINISHQTY = FINISHQTY;
    }
}
