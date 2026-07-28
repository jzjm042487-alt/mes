package com.yuejun.dgwebservice.bean;

import java.util.List;

/**
 * @author fgm
 * @create 2023-01-11 11:43
 */
public class MomOrganizationPlus {

    private Integer total;

    private List<MomOrganization> LIST;

    public List<MomOrganization> getLIST() {
        return LIST;
    }

    public void setLIST(List<MomOrganization> LIST) {
        this.LIST = LIST;
    }

    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }
}
