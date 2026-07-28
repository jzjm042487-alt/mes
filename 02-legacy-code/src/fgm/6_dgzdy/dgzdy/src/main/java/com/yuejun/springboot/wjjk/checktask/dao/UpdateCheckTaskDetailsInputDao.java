package com.yuejun.springboot.wjjk.checktask.dao;

import java.math.BigDecimal;

public class UpdateCheckTaskDetailsInputDao {
    private String PDID;
    private String PDMXID;
    private BigDecimal PDSL;
    private BigDecimal YKSL;
    private String CZRYID;

    public String getPDID() {
        return PDID;
    }

    public void setPDID(String PDID) {
        this.PDID = PDID;
    }

    public String getPDMXID() {
        return PDMXID;
    }

    public void setPDMXID(String PDMXID) {
        this.PDMXID = PDMXID;
    }

    public BigDecimal getPDSL() {
        return PDSL;
    }

    public void setPDSL(BigDecimal PDSL) {
        this.PDSL = PDSL;
    }

    public BigDecimal getYKSL() {
        return YKSL;
    }

    public void setYKSL(BigDecimal YKSL) {
        this.YKSL = YKSL;
    }

    public String getCZRYID() {
        return CZRYID;
    }

    public void setCZRYID(String CZRYID) {
        this.CZRYID = CZRYID;
    }
}
