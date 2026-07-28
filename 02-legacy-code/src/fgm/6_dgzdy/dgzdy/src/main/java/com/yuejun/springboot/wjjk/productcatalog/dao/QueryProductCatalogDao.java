package com.yuejun.springboot.wjjk.productcatalog.dao;

public class QueryProductCatalogDao {
    private String ITEMNO;
    private String ITEMTYPE;
    private String JOBNUM;
    private String PARTDRAWNUM;
    private Integer pageNumber;
    private Integer pageSize;

    public String getITEMNO() {
        return ITEMNO;
    }

    public void setITEMNO(String ITEMNO) {
        this.ITEMNO = ITEMNO;
    }

    public String getITEMTYPE() {
        return ITEMTYPE;
    }

    public void setITEMTYPE(String ITEMTYPE) {
        this.ITEMTYPE = ITEMTYPE;
    }

    public String getJOBNUM() {
        return JOBNUM;
    }

    public void setJOBNUM(String JOBNUM) {
        this.JOBNUM = JOBNUM;
    }

    public String getPARTDRAWNUM() {
        return PARTDRAWNUM;
    }

    public void setPARTDRAWNUM(String PARTDRAWNUM) {
        this.PARTDRAWNUM = PARTDRAWNUM;
    }

    public Integer getPageNumber() {
        return pageNumber;
    }

    public void setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }
}
