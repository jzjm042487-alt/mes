package com.yuejun.springboot.wjjk.tool.dao;


import java.math.BigDecimal;

public class WarehouseInfo {
    private String BBID;
    private String CKID;
    private String CKMC;
    private String KQID;
    private String KQMC;
    private String HWID;
    private String HWMC;
    private BigDecimal MOMACTUALINVENTORY;

    public WarehouseInfo() {
    }

    public BigDecimal getMOMACTUALINVENTORY() {
        return this.MOMACTUALINVENTORY;
    }

    public void setMOMACTUALINVENTORY(BigDecimal MOMACTUALINVENTORY) {
        this.MOMACTUALINVENTORY = MOMACTUALINVENTORY;
    }

    public String getBBID() {
        return this.BBID;
    }

    public void setBBID(String BBID) {
        this.BBID = BBID;
    }

    public String getCKID() {
        return this.CKID;
    }

    public void setCKID(String CKID) {
        this.CKID = CKID;
    }

    public String getCKMC() {
        return this.CKMC;
    }

    public void setCKMC(String CKMC) {
        this.CKMC = CKMC;
    }

    public String getKQID() {
        return this.KQID;
    }

    public void setKQID(String KQID) {
        this.KQID = KQID;
    }

    public String getKQMC() {
        return this.KQMC;
    }

    public void setKQMC(String KQMC) {
        this.KQMC = KQMC;
    }

    public String getHWID() {
        return this.HWID;
    }

    public void setHWID(String HWID) {
        this.HWID = HWID;
    }

    public String getHWMC() {
        return this.HWMC;
    }

    public void setHWMC(String HWMC) {
        this.HWMC = HWMC;
    }
}

