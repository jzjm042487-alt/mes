package com.yuejun.springboot.wjjk.checktask.dao;

import java.util.List;

public class EndCheckTaskInputDao {
    private String PDID;
    private List<String> PDMXIDLIST;
    private List<QueryCheckTaskDetailsDao> QueryCheckTaskDetailsDaoList;

    public String getPDID() {
        return PDID;
    }

    public void setPDID(String PDID) {
        this.PDID = PDID;
    }

    public List<String> getPDMXIDLIST() {
        return PDMXIDLIST;
    }

    public void setPDMXIDLIST(List<String> PDMXIDLIST) {
        this.PDMXIDLIST = PDMXIDLIST;
    }

    public List<QueryCheckTaskDetailsDao> getQueryCheckTaskDetailsDaoList() {
        return QueryCheckTaskDetailsDaoList;
    }

    public void setQueryCheckTaskDetailsDaoList(List<QueryCheckTaskDetailsDao> queryCheckTaskDetailsDaoList) {
        QueryCheckTaskDetailsDaoList = queryCheckTaskDetailsDaoList;
    }
}
