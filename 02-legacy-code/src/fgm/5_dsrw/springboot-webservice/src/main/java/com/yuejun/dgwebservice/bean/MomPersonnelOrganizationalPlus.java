package com.yuejun.dgwebservice.bean;

import java.util.List;

/**
 * @author fgm
 * @create 2023-02-10 14:42
 */
public class MomPersonnelOrganizationalPlus {

    private Integer total;

    private List<MomPersonnelOrganizational> LIST;


    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    public List<MomPersonnelOrganizational> getLIST() {
        return LIST;
    }

    public void setLIST(List<MomPersonnelOrganizational> LIST) {
        this.LIST = LIST;
    }
}
