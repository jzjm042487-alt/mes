package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyblcn.dgmomglhqyblcn.back;

import java.util.Date;

/**
 * @Author sym
 * @Date 2023:11:15 14:46:02
 **/
public class FiveSpanProcessDataVo {

    //创建时间
    private Date createTime;
    //创建人
    private String ocreateBy;
    //材质
    private String texture;
    //最低壁厚范围
    private Double minWallThick;
    //最高壁厚范围
    private Double maxWallThick;
    //备料线能力
    private Integer lineAbility;
    //单根加工时间（s）
    private Integer processOneTime;
    //壁厚最小值比较符 0大于，1大于等于
    private Integer minWallThickComparator;
    //壁厚最大值比较符 0小于，1小于等于
    private Integer maxWallThickComparator;


    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getOcreateBy() {
        return ocreateBy;
    }

    public void setOcreateBy(String ocreateBy) {
        this.ocreateBy = ocreateBy;
    }

    public String getTexture() {
        return texture;
    }

    public void setTexture(String texture) {
        this.texture = texture;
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

    public Integer getLineAbility() {
        return lineAbility;
    }

    public void setLineAbility(Integer lineAbility) {
        this.lineAbility = lineAbility;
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
