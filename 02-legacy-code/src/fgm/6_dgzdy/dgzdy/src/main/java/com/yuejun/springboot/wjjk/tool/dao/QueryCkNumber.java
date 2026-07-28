package com.yuejun.springboot.wjjk.tool.dao;


public class QueryCkNumber {
    private String WLID;
    private String CKID;
    private String KQID;
    private String HWID;

    public QueryCkNumber() {
    }

    public String getWLID() {
        return this.WLID;
    }

    public void setWLID(String WLID) {
        this.WLID = WLID;
    }

    public String getCKID() {
        return this.CKID;
    }

    public void setCKID(String CKID) {
        this.CKID = CKID;
    }

    public String getKQID() {
        return this.KQID;
    }

    public void setKQID(String KQID) {
        this.KQID = KQID;
    }

    public String getHWID() {
        return this.HWID;
    }

    public void setHWID(String HWID) {
        this.HWID = HWID;
    }
}
