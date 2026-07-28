package com.yuejun.dgwebservice.bean;

import java.util.List;

/**
 * 三维一体化
 */
public class SwYthPlus {

    private String ssbjguid;

    private String ssbjbb;

    private String bjth;

    private List<SwYth> data;

    public String getSsbjguid() {
        return ssbjguid;
    }

    public void setSsbjguid(String ssbjguid) {
        this.ssbjguid = ssbjguid;
    }

    public String getSsbjbb() {
        return ssbjbb;
    }

    public void setSsbjbb(String ssbjbb) {
        this.ssbjbb = ssbjbb;
    }

    public String getBjth() {
        return bjth;
    }

    public void setBjth(String bjth) {
        this.bjth = bjth;
    }

    public List<SwYth> getData() {
        return data;
    }

    public void setData(List<SwYth> data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "SwYthPlus{" +
                "ssbjguid='" + ssbjguid + '\'' +
                ", ssbjbb='" + ssbjbb + '\'' +
                ", bjth='" + bjth + '\'' +
                ", data=" + data +
                '}';
    }
}
