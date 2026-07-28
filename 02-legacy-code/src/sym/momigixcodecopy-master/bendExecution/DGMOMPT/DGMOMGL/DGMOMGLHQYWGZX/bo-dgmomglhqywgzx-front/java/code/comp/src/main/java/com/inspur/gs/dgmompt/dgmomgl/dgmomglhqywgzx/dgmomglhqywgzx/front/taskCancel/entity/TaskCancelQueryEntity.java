package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.taskCancel.entity;

/**
 * @Author sym
 * @Date 2024:01:05 09:47:58
 **/
public class TaskCancelQueryEntity {

    //工号
    private String jobNumber;
    //部件号
    private String partsDrawingNumber;
    //部件名称
    private String partsDrawingName;
    //产线
    private String momLineName;
    //当前页
    private Integer currentPage;
    //每页条数
    private Integer pageSize;

    public String getJobNumber() {
        return jobNumber;
    }

    public void setJobNumber(String jobNumber) {
        this.jobNumber = jobNumber;
    }

    public String getPartsDrawingNumber() {
        return partsDrawingNumber;
    }

    public void setPartsDrawingNumber(String partsDrawingNumber) {
        this.partsDrawingNumber = partsDrawingNumber;
    }

    public String getPartsDrawingName() {
        return partsDrawingName;
    }

    public void setPartsDrawingName(String partsDrawingName) {
        this.partsDrawingName = partsDrawingName;
    }

    public String getMomLineName() {
        return momLineName;
    }

    public void setMomLineName(String momLineName) {
        this.momLineName = momLineName;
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
}
