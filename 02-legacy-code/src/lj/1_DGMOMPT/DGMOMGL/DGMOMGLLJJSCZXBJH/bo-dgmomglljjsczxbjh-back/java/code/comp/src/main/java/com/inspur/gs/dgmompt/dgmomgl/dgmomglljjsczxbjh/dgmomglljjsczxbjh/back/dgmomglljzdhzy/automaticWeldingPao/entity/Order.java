package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingPao.entity;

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
    private Integer status;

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
