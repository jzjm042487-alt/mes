package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity.enums;

/**
 * @author guozy
 * @date 2023年10月28日 11:27
 */
public enum QcCheckInStatus {
    NOT_INSPECTED("0","未检"),
    CHECKED("1","已检");
    public final String status;
    public final String desc;
    QcCheckInStatus(String status, String desc) {
        this.status = status;
        this.desc = desc;
    }
}
