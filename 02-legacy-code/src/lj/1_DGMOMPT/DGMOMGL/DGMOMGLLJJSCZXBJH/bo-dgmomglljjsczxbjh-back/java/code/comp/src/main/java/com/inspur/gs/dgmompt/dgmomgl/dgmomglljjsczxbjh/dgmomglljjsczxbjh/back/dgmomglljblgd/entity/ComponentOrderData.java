package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.entity;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2023/11/2$
 * @see
 */
public class ComponentOrderData {
    private String id;
    private BigDecimal qty;
    private BigDecimal tubenum;
    private BigDecimal dischargedqty;
    private BigDecimal tubelength;

    public BigDecimal getTubelength() {
        return tubelength;
    }

    public void setTubelength(BigDecimal tubelength) {
        this.tubelength = tubelength;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public BigDecimal getQty() {
        return qty;
    }

    public void setQty(BigDecimal qty) {
        this.qty = qty;
    }

    public BigDecimal getTubenum() {
        return tubenum;
    }

    public void setTubenum(BigDecimal tubenum) {
        this.tubenum = tubenum;
    }

    public BigDecimal getDischargedqty() {
        return dischargedqty;
    }

    public void setDischargedqty(BigDecimal dischargedqty) {
        this.dischargedqty = dischargedqty;
    }
}
