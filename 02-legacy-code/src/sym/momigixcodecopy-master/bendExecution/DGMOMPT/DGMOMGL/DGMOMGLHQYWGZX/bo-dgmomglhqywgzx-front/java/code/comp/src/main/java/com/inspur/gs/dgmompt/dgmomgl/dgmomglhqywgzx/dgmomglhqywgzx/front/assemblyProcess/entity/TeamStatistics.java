package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.entity;

/**
 * @Author sym 班组统计查询
 * @name TeamStatistics
 * @title null.java
 * @Date 2024:03:13 15:10:26
 **/
public class TeamStatistics {

    //开始时间
    private String startTime;
    //结束时间
    private String endTime;
    //用户
    private String name;
    //0:班组统计 1：个人工时统计
    private String flag;

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }
}
