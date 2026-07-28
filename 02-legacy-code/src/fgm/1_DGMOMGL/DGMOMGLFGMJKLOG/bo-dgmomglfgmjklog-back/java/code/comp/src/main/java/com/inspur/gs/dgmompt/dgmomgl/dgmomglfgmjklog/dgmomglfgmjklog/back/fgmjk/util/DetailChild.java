package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util;

import java.io.Serializable;

public class DetailChild implements Serializable {
    /**
     * 段号
     */
    private String title;
    /**
     * 方向
     */
    private String local;
    /**
     * 材质/规格
     */
    private String CzAndGg;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public String getCzAndGg() {
        return CzAndGg;
    }

    public void setCzAndGg(String czAndGg) {
        CzAndGg = czAndGg;
    }

    public DetailChild() {
    }

    public DetailChild(String title, String local, String czAndGg) {
        this.title = title;
        this.local = local;
        CzAndGg = czAndGg;
    }

    @Override
    public String toString() {
        return "DetailChild{" +
                "title=" + title +
                ", local='" + local + '\'' +
                ", CzAndGg='" + CzAndGg + '\'' +
                '}';
    }
}
