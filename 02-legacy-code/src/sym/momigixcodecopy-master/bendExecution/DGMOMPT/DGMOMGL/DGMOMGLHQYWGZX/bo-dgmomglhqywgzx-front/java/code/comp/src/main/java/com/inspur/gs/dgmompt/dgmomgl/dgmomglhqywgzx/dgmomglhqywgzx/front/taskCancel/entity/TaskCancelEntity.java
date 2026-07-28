package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.taskCancel.entity;

/**
 * @Author sym
 * @Date 2024:01:05 10:47:38
 **/
public class TaskCancelEntity {
    //工号
    private String jobnumber;
    //部件号
    private String partdrawnumber;
    //产线id
    private String lineid;

    public String getJobnumber() {
        return jobnumber;
    }

    public void setJobnumber(String jobnumber) {
        this.jobnumber = jobnumber;
    }

    public String getPartdrawnumber() {
        return partdrawnumber;
    }

    public void setPartdrawnumber(String partdrawnumber) {
        this.partdrawnumber = partdrawnumber;
    }

    public String getLineid() {
        return lineid;
    }

    public void setLineid(String lineid) {
        this.lineid = lineid;
    }
}
