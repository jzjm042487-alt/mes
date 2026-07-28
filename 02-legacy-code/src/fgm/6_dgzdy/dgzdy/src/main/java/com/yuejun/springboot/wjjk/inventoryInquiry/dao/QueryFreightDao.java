package com.yuejun.springboot.wjjk.inventoryInquiry.dao;

public class QueryFreightDao {

    private String CKID;
    private String CKMC;
    private String KQID;
    private String KQMC;
    private String HWID;
    private String HWMC;

    public String getCKID() {
        return CKID;
    }

    public void setCKID(String CKID) {
        this.CKID = CKID;
    }

    public String getCKMC() {
        return CKMC;
    }

    public void setCKMC(String CKMC) {
        this.CKMC = CKMC;
    }

    public String getKQID() {
        return KQID;
    }

    public void setKQID(String KQID) {
        this.KQID = KQID;
    }

    public String getKQMC() {
        return KQMC;
    }

    public void setKQMC(String KQMC) {
        this.KQMC = KQMC;
    }

    public String getHWID() {
        return HWID;
    }

    public void setHWID(String HWID) {
        this.HWID = HWID;
    }

    public String getHWMC() {
        return HWMC;
    }

    public void setHWMC(String HWMC) {
        this.HWMC = HWMC;
    }
}
