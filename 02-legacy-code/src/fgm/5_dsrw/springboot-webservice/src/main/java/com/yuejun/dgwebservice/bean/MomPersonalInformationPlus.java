package com.yuejun.dgwebservice.bean;

import java.util.List;

/**
 * @author fgm
 * @create 2023-02-09 15:20
 */
public class MomPersonalInformationPlus {

    private Integer total;

    private List<MomPersonalInformation> LIST;

    public List<MomPersonalInformation> getLIST() {
        return LIST;
    }

    public void setLIST(List<MomPersonalInformation> LIST) {
        this.LIST = LIST;
    }

    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }
}
