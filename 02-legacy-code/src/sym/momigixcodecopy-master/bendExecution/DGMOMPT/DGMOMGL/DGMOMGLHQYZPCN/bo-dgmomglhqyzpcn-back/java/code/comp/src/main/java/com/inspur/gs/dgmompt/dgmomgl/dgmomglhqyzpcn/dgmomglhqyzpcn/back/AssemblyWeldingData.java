package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyzpcn.dgmomglhqyzpcn.back;

import java.util.Date;

/**
 * @Author sym
 * @Date 2023:11:15 15:28:47
 **/
public class AssemblyWeldingData {

    //创建人
    private String createBy;
    //创建日期
    private Date createTime;
    //最低管圈范围
    private Double minCoilNum;
    //最高管圈范围
    private Double maxCoilNum;
    //7跨装焊屏数
    private Integer sevenSpanAssemblyWeldingScreenNum;
    //单头焊接时间
    private Integer processOneTime;
    //壁厚最小值比较符
    private Integer minCoilNumComparator;
    //壁厚最大值比较符
    private Integer maxCoilNumComparator;


    public String getCreateBy() {
        return createBy;
    }

    public void setCreateBy(String createBy) {
        this.createBy = createBy;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Double getMinCoilNum() {
        return minCoilNum;
    }

    public void setMinCoilNum(Double minCoilNum) {
        this.minCoilNum = minCoilNum;
    }

    public Double getMaxCoilNum() {
        return maxCoilNum;
    }

    public void setMaxCoilNum(Double maxCoilNum) {
        this.maxCoilNum = maxCoilNum;
    }

    public Integer getSevenSpanAssemblyWeldingScreenNum() {
        return sevenSpanAssemblyWeldingScreenNum;
    }

    public void setSevenSpanAssemblyWeldingScreenNum(Integer sevenSpanAssemblyWeldingScreenNum) {
        this.sevenSpanAssemblyWeldingScreenNum = sevenSpanAssemblyWeldingScreenNum;
    }

    public Integer getProcessOneTime() {
        return processOneTime;
    }

    public void setProcessOneTime(Integer processOneTime) {
        this.processOneTime = processOneTime;
    }

    public Integer getMinCoilNumComparator() {
        return minCoilNumComparator;
    }

    public void setMinCoilNumComparator(Integer minCoilNumComparator) {
        this.minCoilNumComparator = minCoilNumComparator;
    }

    public Integer getMaxCoilNumComparator() {
        return maxCoilNumComparator;
    }

    public void setMaxCoilNumComparator(Integer maxCoilNumComparator) {
        this.maxCoilNumComparator = maxCoilNumComparator;
    }
}
