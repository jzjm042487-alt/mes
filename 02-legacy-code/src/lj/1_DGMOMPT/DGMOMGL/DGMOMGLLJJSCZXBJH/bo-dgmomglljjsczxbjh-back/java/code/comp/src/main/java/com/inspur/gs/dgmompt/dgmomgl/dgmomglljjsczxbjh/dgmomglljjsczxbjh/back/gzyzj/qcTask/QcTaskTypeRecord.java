package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.gzyzj.qcTask;

/**
 * @author guozy
 * @date 2023年10月28日 11:27
 */
public enum QcTaskTypeRecord {
    WELD("1","探伤质检"),
    NORMAL("2","普通质检");
    public final String status;
    public final String desc;
    QcTaskTypeRecord(String status, String desc) {
        this.status = status;
        this.desc = desc;
    }
}
