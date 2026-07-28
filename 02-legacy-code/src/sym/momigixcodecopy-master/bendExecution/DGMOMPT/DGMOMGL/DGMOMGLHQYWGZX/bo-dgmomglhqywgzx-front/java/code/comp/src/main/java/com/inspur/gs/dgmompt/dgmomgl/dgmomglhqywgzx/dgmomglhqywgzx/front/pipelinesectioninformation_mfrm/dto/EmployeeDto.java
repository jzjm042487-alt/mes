package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto;

/**
 * @Author sym
 * @Date 2023:09:21 19:50:09
 **/
public class EmployeeDto {
    //人员id
    private String employeeId;
    //工作占比
    private String jobProportion;
    //班组id
    private String teamId;
    //分配工时
    private String workHours;
    //工时金额
    private String momWorkHoursAmount;

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getJobProportion() {
        return jobProportion;
    }

    public void setJobProportion(String jobProportion) {
        this.jobProportion = jobProportion;
    }

    public String getTeamId() {
        return teamId;
    }

    public void setTeamId(String teamId) {
        this.teamId = teamId;
    }

    public String getWorkHours() {
        return workHours;
    }

    public void setWorkHours(String workHours) {
        this.workHours = workHours;
    }

    public String getMomWorkHoursAmount() {
        return momWorkHoursAmount;
    }

    public void setMomWorkHoursAmount(String momWorkHoursAmount) {
        this.momWorkHoursAmount = momWorkHoursAmount;
    }
}
