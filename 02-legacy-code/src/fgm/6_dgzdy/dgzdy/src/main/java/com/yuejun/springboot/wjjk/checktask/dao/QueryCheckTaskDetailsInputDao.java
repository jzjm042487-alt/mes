package com.yuejun.springboot.wjjk.checktask.dao;

public class QueryCheckTaskDetailsInputDao {
    private String PDID;
    private String LJMC;
    private String LJBH;
    private String LJTH;
    private String GH;
    private String BJTH;
    private Integer pageSize;
    private Integer pageNumber;

    public String getPDID() {
        return PDID;
    }

    public void setPDID(String PDID) {
        this.PDID = PDID;
    }

    public String getLJMC() {
        return LJMC;
    }

    public void setLJMC(String LJMC) {
        this.LJMC = LJMC;
    }

    public String getLJBH() {
        return LJBH;
    }

    public void setLJBH(String LJBH) {
        this.LJBH = LJBH;
    }

    public String getLJTH() {
        return LJTH;
    }

    public void setLJTH(String LJTH) {
        this.LJTH = LJTH;
    }

    public String getGH() {
        return GH;
    }

    public void setGH(String GH) {
        this.GH = GH;
    }

    public String getBJTH() {
        return BJTH;
    }

    public void setBJTH(String BJTH) {
        this.BJTH = BJTH;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public Integer getPageNumber() {
        return pageNumber;
    }

    public void setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
    }
}
