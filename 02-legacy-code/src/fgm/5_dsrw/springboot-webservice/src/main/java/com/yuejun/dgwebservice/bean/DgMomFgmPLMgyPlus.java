package com.yuejun.dgwebservice.bean;


import java.util.List;

public class DgMomFgmPLMgyPlus {

    private static final long serialVersionUID = 1L;

    private String ssbjguiid;

    private String ssbjbb;

    private String bjth;

    /**
     * 工艺升版时间
     */
    private String ssgysbsj;


    private List<DgMomFgmPLMgy> data;


    public String getSsgysbsj() {
        return ssgysbsj;
    }

    public void setSsgysbsj(String ssgysbsj) {
        this.ssgysbsj = ssgysbsj;
    }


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

    public List<DgMomFgmPLMgy> getData() {
        return data;
    }

    public void setData(List<DgMomFgmPLMgy> data) {
        this.data = data;
    }
}






















