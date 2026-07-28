package com.yuejun.springboot.wjjk.tool.dao;

public class UserInfo {
    private String USERID;
    private String USERNAME;
    private String BZGLID;
    private String TEAMNAME;

    public UserInfo() {
    }

    public String getUSERID() {
        return this.USERID;
    }

    public void setUSERID(String USERID) {
        this.USERID = USERID;
    }

    public String getUSERNAME() {
        return this.USERNAME;
    }

    public void setUSERNAME(String USERNAME) {
        this.USERNAME = USERNAME;
    }

    public String getBZGLID() {
        return this.BZGLID;
    }

    public void setBZGLID(String BZGLID) {
        this.BZGLID = BZGLID;
    }

    public String getTEAMNAME() {
        return this.TEAMNAME;
    }

    public void setTEAMNAME(String TEAMNAME) {
        this.TEAMNAME = TEAMNAME;
    }
}
