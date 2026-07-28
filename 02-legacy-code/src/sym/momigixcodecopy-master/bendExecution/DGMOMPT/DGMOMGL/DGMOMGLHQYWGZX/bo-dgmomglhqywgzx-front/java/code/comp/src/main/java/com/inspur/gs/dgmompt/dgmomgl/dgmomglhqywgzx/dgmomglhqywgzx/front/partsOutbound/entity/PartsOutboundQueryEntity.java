package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.entity;

/**
 * @Author sym 零件出库查询实体
 * @Date 2024:01:03 15:52:40
 **/
public class PartsOutboundQueryEntity {
    //出库单据编号
    private String momOutCode;
    //工号
    private String jobNumber;
    //部件号
    private String partNo;
    //单据开始时间
    private String startTime;
    //单据结束时间
    private String endTime;
    //列表标识 （0：待出库 1：已完成）
    private String flag;
    //每页条数
    private Integer pageSize;
    //当前页
    private Integer pageIndex;

    public String getMomOutCode() {
        return momOutCode;
    }

    public void setMomOutCode(String momOutCode) {
        this.momOutCode = momOutCode;
    }

    public String getJobNumber() {
        return jobNumber;
    }

    public void setJobNumber(String jobNumber) {
        this.jobNumber = jobNumber;
    }

    public String getPartNo() {
        return partNo;
    }

    public void setPartNo(String partNo) {
        this.partNo = partNo;
    }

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

    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public Integer getPageIndex() {
        return pageIndex;
    }

    public void setPageIndex(Integer pageIndex) {
        this.pageIndex = pageIndex;
    }
}
