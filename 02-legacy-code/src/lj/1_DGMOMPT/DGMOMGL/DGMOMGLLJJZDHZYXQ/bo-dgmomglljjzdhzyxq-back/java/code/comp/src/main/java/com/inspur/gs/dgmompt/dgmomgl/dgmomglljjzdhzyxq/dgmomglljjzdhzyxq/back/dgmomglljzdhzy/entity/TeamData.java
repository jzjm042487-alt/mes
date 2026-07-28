package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzdhzyxq.dgmomglljjzdhzyxq.back.dgmomglljzdhzy.entity;

/**
 * @author LJ
 * @date 2023/10/6$
 * @see
 */
public class TeamData {
    private String ID;//人员id
    private String TEAMID;
    private String MOMTEAMNAME;
    private String MOMUSERNAME;
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量

    public String getTEAMID() {
        return TEAMID;
    }

    public void setTEAMID(String TEAMID) {
        this.TEAMID = TEAMID;
    }

    public Integer getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public String getMOMUSERNAME() {
        return MOMUSERNAME;
    }

    public void setMOMUSERNAME(String MOMUSERNAME) {
        this.MOMUSERNAME = MOMUSERNAME;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getMOMTEAMNAME() {
        return MOMTEAMNAME;
    }

    public void setMOMTEAMNAME(String MOMTEAMNAME) {
        this.MOMTEAMNAME = MOMTEAMNAME;
    }
}
