package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.PLGl106;

import java.util.List;

public class PLGlJlInfoPlus {


    private List<PLGlJlInfo> plGlJlInfoList;


    /**
     * 零件订单分批ID
     */
    private String COMPONENTORDERBATCHID;

    /**
     * 零件ID(关联DgFgmComponent : 零件清单实体 的ID)
     */
    private String COMPONENTGID;


    /**
     * 排版方式（0：分体排版  1：整体排版）
     */
    private String PBSTYLE;

    /**
     * 排版比例
     */
    private String PBBL;


    /**
     * 是否是第一次排版
     * 0:第一次
     * 1:多次
     * @return
     */
    private Integer PBCS;

    public Integer getPBCS() {
        return PBCS;
    }

    public void setPBCS(Integer PBCS) {
        this.PBCS = PBCS;
    }

    public List<PLGlJlInfo> getPlGlJlInfoList() {
        return plGlJlInfoList;
    }

    public void setPlGlJlInfoList(List<PLGlJlInfo> plGlJlInfoList) {
        this.plGlJlInfoList = plGlJlInfoList;
    }

    public String getCOMPONENTORDERBATCHID() {
        return COMPONENTORDERBATCHID;
    }

    public void setCOMPONENTORDERBATCHID(String COMPONENTORDERBATCHID) {
        this.COMPONENTORDERBATCHID = COMPONENTORDERBATCHID;
    }

    public String getCOMPONENTGID() {
        return COMPONENTGID;
    }

    public void setCOMPONENTGID(String COMPONENTGID) {
        this.COMPONENTGID = COMPONENTGID;
    }

    public String getPBSTYLE() {
        return PBSTYLE;
    }

    public void setPBSTYLE(String PBSTYLE) {
        this.PBSTYLE = PBSTYLE;
    }

    public String getPBBL() {
        return PBBL;
    }

    public void setPBBL(String PBBL) {
        this.PBBL = PBBL;
    }
}
