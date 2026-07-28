package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.entity;

/**
 * @Author sym  查询条件接收实体
 * @Date 2023:12:06 10:44:07
 **/
public class QueryEntity {

    //工作中心
    private String workCenter;
    //工号
    private String jobNumber;
    //流程号
    private String processNumber;
    //工序名称
    private String processName;
    //部件号
    private String partNumber;
    //零件号
    private String componentNumber;
    //零件名称
    private String componentName;
    //大工序名称
    private String majorProcessName;
    //计划状态(0:未派发 1:已派发 2:已完工 3:未完成)  (0：未开工，1：已开工，2：完工)
    private String planState;
    //派发状态
    private String distributionState;
    //计划开始日期
    private String planStartTime;
    //计划结束日期
    private String planEndTime;
    //班组id
    private String teamId;
    //当前页
    private Integer currentPage;
    //每页条数
    private Integer pageSize;

    public String getWorkCenter() {
        return workCenter;
    }

    public void setWorkCenter(String workCenter) {
        this.workCenter = workCenter;
    }

    public String getJobNumber() {
        return jobNumber;
    }

    public void setJobNumber(String jobNumber) {
        this.jobNumber = jobNumber;
    }

    public String getProcessNumber() {
        return processNumber;
    }

    public void setProcessNumber(String processNumber) {
        this.processNumber = processNumber;
    }

    public String getProcessName() {
        return processName;
    }

    public void setProcessName(String processName) {
        this.processName = processName;
    }

    public String getPartNumber() {
        return partNumber;
    }

    public void setPartNumber(String partNumber) {
        this.partNumber = partNumber;
    }

    public String getComponentNumber() {
        return componentNumber;
    }

    public void setComponentNumber(String componentNumber) {
        this.componentNumber = componentNumber;
    }

    public String getMajorProcessName() {
        return majorProcessName;
    }

    public void setMajorProcessName(String majorProcessName) {
        this.majorProcessName = majorProcessName;
    }

    public String getPlanState() {
        return planState;
    }

    public void setPlanState(String planState) {
        this.planState = planState;
    }

    public String getDistributionState() {
        return distributionState;
    }

    public void setDistributionState(String distributionState) {
        this.distributionState = distributionState;
    }

    public String getPlanStartTime() {
        return planStartTime;
    }

    public void setPlanStartTime(String planStartTime) {
        this.planStartTime = planStartTime;
    }

    public String getPlanEndTime() {
        return planEndTime;
    }

    public void setPlanEndTime(String planEndTime) {
        this.planEndTime = planEndTime;
    }

    public String getTeamId() {
        return teamId;
    }

    public void setTeamId(String teamId) {
        this.teamId = teamId;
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

    public String getComponentName() {
        return componentName;
    }

    public void setComponentName(String componentName) {
        this.componentName = componentName;
    }
}


