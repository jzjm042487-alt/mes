package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.enums;

/**
 * @author guozy
 * @date 2024年04月24日 11:47
 */
public enum PartsLoadWgProcess {
    DR("0","机弯单R"),
    SR("1","机弯双R"),
    SW("2","手弯"),
    JY("3","挤压");
    public final String status;
    public final String desc;
    PartsLoadWgProcess(String status, String desc) {
        this.status = status;
        this.desc = desc;
    }
}
