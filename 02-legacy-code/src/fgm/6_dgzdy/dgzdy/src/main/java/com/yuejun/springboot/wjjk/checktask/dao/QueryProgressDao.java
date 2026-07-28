package com.yuejun.springboot.wjjk.checktask.dao;

import java.math.BigDecimal;

public class QueryProgressDao {

    private String Sfpd;
    private BigDecimal Count;

    public String getSfpd() {
        return Sfpd;
    }

    public void setSfpd(String sfpd) {
        Sfpd = sfpd;
    }

    public BigDecimal getCount() {
        return Count;
    }

    public void setCount(BigDecimal count) {
        Count = count;
    }
}
