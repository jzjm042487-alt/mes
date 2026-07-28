package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.PartScheduling;

import java.math.BigDecimal;
import java.util.List;

/**
 * 派工单明细
 */
public class DgMomptdispatchorderdetailPlus {

    private static final long serialVersionUID = 1L;

    private String id;

    private BigDecimal dispatchnumber;

    private List<DgMomptdispatchorderdetail> dgmomptdispatchorderdetaillist;


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public BigDecimal getDispatchnumber() {
        return dispatchnumber;
    }

    public void setDispatchnumber(BigDecimal dispatchnumber) {
        this.dispatchnumber = dispatchnumber;
    }

    public List<DgMomptdispatchorderdetail> getDgmomptdispatchorderdetaillist() {
        return dgmomptdispatchorderdetaillist;
    }

    public void setDgmomptdispatchorderdetaillist(List<DgMomptdispatchorderdetail> dgmomptdispatchorderdetaillist) {
        this.dgmomptdispatchorderdetaillist = dgmomptdispatchorderdetaillist;
    }
}
