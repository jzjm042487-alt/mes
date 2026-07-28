package com.yuejun.dgwebservice.bean;

import java.util.List;


public class DgMomFgmPLMljqdPlus {
    private static final long serialVersionUID = 1L;

    private String ssbjguiid;

    private String ssbjbb;

    private String bjth;

    private List<DgMomFgmPLMljqd> data;

    public String getSsbjguiid() {
        return ssbjguiid;
    }

    public void setSsbjguiid(String ssbjguiid) {
        this.ssbjguiid = ssbjguiid;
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

    public List<DgMomFgmPLMljqd> getData() {
        return data;
    }

    public void setData(List<DgMomFgmPLMljqd> data) {
        this.data = data;
    }
}
