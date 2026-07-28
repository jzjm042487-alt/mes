package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingPao.entity;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/3/21$
 * @see
 */
public class SmallScreenType {
    private String ID;//分批订单id
    private BigDecimal TUBENUM;//管子根数
    private BigDecimal COMPQTY;//完成数量
    private BigDecimal QTY;
    public BigDecimal getQTY() {
        return QTY;
    }

    public void setQTY(BigDecimal QTY) {
        this.QTY = QTY;
    }

    public BigDecimal getCOMPQTY() {
        return COMPQTY;
    }

    public void setCOMPQTY(BigDecimal COMPQTY) {
        this.COMPQTY = COMPQTY;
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
}
