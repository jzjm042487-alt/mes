package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.enums;

/**
 * @author guozy
 * @date 2024年04月24日 11:47
 */
public enum PartsLoadJcProcess {
    JH("0","机焊"),
    SY("1","手氩");
    public final String status;
    public final String desc;
    PartsLoadJcProcess(String status, String desc) {
        this.status = status;
        this.desc = desc;
    }
}
