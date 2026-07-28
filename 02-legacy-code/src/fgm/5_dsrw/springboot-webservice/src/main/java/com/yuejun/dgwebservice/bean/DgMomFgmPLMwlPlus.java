package com.yuejun.dgwebservice.bean;

import java.util.List;

public class DgMomFgmPLMwlPlus {

    private static final long serialVersionUID = 1L;

    private String ssbjguid;
    private String ssbjbb;
    private String bjth;
    private List<DgMomFgmPLMwl> data;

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

    public List<DgMomFgmPLMwl> getData() {
        return data;
    }

    public void setData(List<DgMomFgmPLMwl> data) {
        this.data = data;
    }


}
