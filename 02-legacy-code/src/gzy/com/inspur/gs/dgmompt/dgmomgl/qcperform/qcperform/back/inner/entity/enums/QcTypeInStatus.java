package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity.enums;

/**
 * @author guozy
 * @date 2023年10月28日 11:27
 */
public enum QcTypeInStatus {
    NOT_ENTERED("0","未录入"),
    HAVE_BEEN_ENTERED("1","已录入");
    public final String status;
    public final String desc;
    QcTypeInStatus(String status, String desc) {
        this.status = status;
        this.desc = desc;
    }
}
