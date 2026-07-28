package com.yuejun.springboot.lj.momToScada.entity;

/**
 * @author LJ
 * @date 2024/2/23$
 * @see
 */
public class ReportWorks {
    private String TaskID;
    private Integer NUM;
    private String CompletedType;
    private String TeamPlanID;
    private String Workers;
    private String EndDT;

    public String getTaskID() {
        return TaskID;
    }

    public void setTaskID(String taskID) {
        TaskID = taskID;
    }

    public Integer getNUM() {
        return NUM;
    }

    public void setNUM(Integer NUM) {
        this.NUM = NUM;
    }

    public String getCompletedType() {
        return CompletedType;
    }

    public void setCompletedType(String completedType) {
        CompletedType = completedType;
    }

    public String getTeamPlanID() {
        return TeamPlanID;
    }

    public void setTeamPlanID(String teamPlanID) {
        TeamPlanID = teamPlanID;
    }

    public String getWorkers() {
        return Workers;
    }

    public void setWorkers(String workers) {
        Workers = workers;
    }

    public String getEndDT() {
        return EndDT;
    }

    public void setEndDT(String endDT) {
        EndDT = endDT;
    }
}
