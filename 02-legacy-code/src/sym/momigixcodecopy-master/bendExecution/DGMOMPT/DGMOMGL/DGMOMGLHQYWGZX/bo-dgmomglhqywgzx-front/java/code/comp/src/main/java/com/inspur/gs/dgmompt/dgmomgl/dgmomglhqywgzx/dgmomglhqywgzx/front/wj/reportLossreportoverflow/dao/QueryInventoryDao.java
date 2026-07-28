package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wj.reportLossreportoverflow.dao;

import java.math.BigDecimal;

public class QueryInventoryDao {
    private String BBID;
    private String status;
    private String CKID;
    private String SCJHID;
    private BigDecimal DQKC;

    public String getBBID() {
        return BBID;
    }

    public void setBBID(String BBID) {
        this.BBID = BBID;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCKID() {
        return CKID;
    }

    public void setCKID(String CKID) {
        this.CKID = CKID;
    }

    public String getSCJHID() {
        return SCJHID;
    }

    public void setSCJHID(String SCJHID) {
        this.SCJHID = SCJHID;
    }

    public BigDecimal getDQKC() {
        return DQKC;
    }

    public void setDQKC(BigDecimal DQKC) {
        this.DQKC = DQKC;
    }
}
