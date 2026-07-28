package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.enums;

/**
 * @author guozy
 * @date 2023年10月28日 11:27
 */
public enum DataStatus {
    DELETED("1","删除"),
    UN_DELETE("0","未删除");
    public final String status;
    public final String desc;
    DataStatus(String status, String desc) {
        this.status = status;
        this.desc = desc;
    }
}
