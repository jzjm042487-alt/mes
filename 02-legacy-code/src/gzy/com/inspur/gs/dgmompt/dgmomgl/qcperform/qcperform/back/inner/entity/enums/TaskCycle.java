package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity.enums;

/**
 * @author guozy
 * @date 2023年10月28日 11:27
 */
public enum TaskCycle {
    HOUR("1"),
    DAY("2"),
    WEEK("3"),
    MONTH("4"),
    QUARTER("5"),
    YEAR("6"),
    CUSTOMIZE("7");
    public final String status;

    TaskCycle(String status) {
        this.status = status;
    }
}
