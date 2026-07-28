package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util;

import java.io.Serializable;

/**
 * 拼法表字段对象
 */
public class PFFiled implements Serializable {
    /**
     * 标头名称
     */
    private String lm;
    /**
     * 字段名称
     */
    private String zd;

    public PFFiled(String lm, String zd) {
        this.lm = lm;
        this.zd = zd;
    }

    public PFFiled() {
    }

    public String getLm() {
        return lm;
    }

    public void setLm(String lm) {
        this.lm = lm;
    }

    public String getZd() {
        return zd;
    }

    public void setZd(String zd) {
        this.zd = zd;
    }

    @Override
    public String toString() {
        return "PFFiled{" +
                "lm='" + lm + '\'' +
                ", zd='" + zd + '\'' +
                '}';
    }
}
