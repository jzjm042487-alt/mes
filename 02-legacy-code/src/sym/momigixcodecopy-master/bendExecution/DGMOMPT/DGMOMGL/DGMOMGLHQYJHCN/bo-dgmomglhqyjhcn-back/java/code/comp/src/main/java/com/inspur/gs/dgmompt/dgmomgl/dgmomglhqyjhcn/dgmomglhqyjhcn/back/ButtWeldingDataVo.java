package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyjhcn.dgmomglhqyjhcn.back;

import java.util.Date;

/**
 * @Author sym
 * @Date 2023:11:15 15:28:47
 **/
public class ButtWeldingDataVo {

    //创建人
    private String createBy;
    //创建日期
    private Date createTime;
    //最低壁厚范围
    private Double minWallThick;
    //最高壁厚范围
    private Double maxWallThick;
    //7跨组对焊（单机）头数
    private Integer buttWeldingLineAbility;
    //单头焊接时间
    private Integer processOneTime;
    //壁厚最小值比较符
    private Integer minWallThickComparator;
    //壁厚最大值比较符
    private Integer maxWallThickComparator;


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

    public Double getMinWallThick() {
        return minWallThick;
    }

    public void setMinWallThick(Double minWallThick) {
        this.minWallThick = minWallThick;
    }

    public Double getMaxWallThick() {
        return maxWallThick;
    }

    public void setMaxWallThick(Double maxWallThick) {
        this.maxWallThick = maxWallThick;
    }

    public Integer getButtWeldingLineAbility() {
        return buttWeldingLineAbility;
    }

    public void setButtWeldingLineAbility(Integer buttWeldingLineAbility) {
        this.buttWeldingLineAbility = buttWeldingLineAbility;
    }

    public Integer getProcessOneTime() {
        return processOneTime;
    }

    public void setProcessOneTime(Integer processOneTime) {
        this.processOneTime = processOneTime;
    }

    public Integer getMinWallThickComparator() {
        return minWallThickComparator;
    }

    public void setMinWallThickComparator(Integer minWallThickComparator) {
        this.minWallThickComparator = minWallThickComparator;
    }

    public Integer getMaxWallThickComparator() {
        return maxWallThickComparator;
    }

    public void setMaxWallThickComparator(Integer maxWallThickComparator) {
        this.maxWallThickComparator = maxWallThickComparator;
    }
}
