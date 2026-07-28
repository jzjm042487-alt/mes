package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity.enums;

/**
 * @author guozy
 * @date 2023年10月28日 11:27
 */
public enum QcReportType {
    TypeIn("1", "录入"),
    CheckIn("2", "评片"),
    InspectTypeIn("3", "巡检录入");
    public final String status;
    public final String desc;

    QcReportType(String status, String desc) {
        this.status = status;
        this.desc = desc;
    }
}
