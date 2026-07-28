package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.vo;

/**
 * @Author sym
 * @Date 2024:01:04 15:23:07
 **/
public class DefaultInfoVo {
    //用户id
    private String userId;
    //用户名
    private String userName;
    //班组id
    private String teamId;
    //班组名称
    private String teamName;
    //零件出库单据编码
    private String momOutCode;


    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getTeamId() {
        return teamId;
    }

    public void setTeamId(String teamId) {
        this.teamId = teamId;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public String getMomOutCode() {
        return momOutCode;
    }

    public void setMomOutCode(String momOutCode) {
        this.momOutCode = momOutCode;
    }
}
