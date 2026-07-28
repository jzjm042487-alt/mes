package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity;

/**
 * @author guozy
 * @date 2023年10月28日 11:27
 */
public enum QcTaskTypeRecord {
    WELD("1", "探伤质检"),
    NORMAL("2", "普通质检"),
    SELF("3", "自检"),
    FIRST("4", "首检"),
    SAMPLING("5", "抽检"),
    MUTUAL("6", "互检"),
    FLAW_DETECT("7", "非常规探伤");
    public final String status;
    public final String desc;

    QcTaskTypeRecord(String status, String desc) {
        this.status = status;
        this.desc = desc;
    }

    public static QcTaskTypeRecord valueOfStatus(String status) {
        QcTaskTypeRecord[] values = QcTaskTypeRecord.values();
        for (QcTaskTypeRecord value : values) {
            if (value.status.equals(status)) {
                return value;
            }
        }
        throw new RuntimeException("QcTaskTypeRecord enum status:" + status + " error.");
    }

}
