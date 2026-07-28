package com.yuejun.springboot.wjjk.tool.dao;

public class QueryWarehouseDao {
    private String ID;
    private String MOMWAREHOUSENAME;

    public QueryWarehouseDao() {
    }

    public String getID() {
        return this.ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getMOMWAREHOUSENAME() {
        return this.MOMWAREHOUSENAME;
    }

    public void setMOMWAREHOUSENAME(String MOMWAREHOUSENAME) {
        this.MOMWAREHOUSENAME = MOMWAREHOUSENAME;
    }
}
