package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.enums;

/**
 * @author guozy
 * @date 2024年06月19日 16:20
 */
public enum QcTaskType {
    WELD("1", "探伤质检"),
    NORMAL("2", "普通质检"),
    SELF("3", "自检"),
    FIRST("4", "首检"),
    SAMPLING("5", "抽检"),
    MUTUAL("6", "互检");
    public final String status;
    public final String desc;
    QcTaskType(String status, String desc) {
        this.status = status;
        this.desc = desc;
    }
}
