package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjckglwlxx.dgmomglljjckglwlxx.back.dgmomckgl.vo;

import io.swagger.models.auth.In;

/**
 * @author LJ
 * @date 2023/7/25$
 * @see
 */
public class MatterMangementVo {
    private String  mommaterialname;//物料名称
    private String  mommaterialcode;//物料编码
    private String  momdiameter;//外径
    private String  momwallthickness;//壁厚
    private String  mommaterialstatus;//物料状态
    private String  mommaterialquality;//材质
    private Integer pageNumber;//分页数
    private Integer pageSize;//分页大小

    public Integer getPageNumber() {
        return pageNumber;
    }

    public void setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public String getMommaterialquality() {
        return mommaterialquality;
    }

    public void setMommaterialquality(String mommaterialquality) {
        this.mommaterialquality = mommaterialquality;
    }

    public String getMommaterialname() {
        return mommaterialname;
    }

    public void setMommaterialname(String mommaterialname) {
        this.mommaterialname = mommaterialname;
    }

    public String getMommaterialcode() {
        return mommaterialcode;
    }

    public void setMommaterialcode(String mommaterialcode) {
        this.mommaterialcode = mommaterialcode;
    }

    public String getMomdiameter() {
        return momdiameter;
    }

    public void setMomdiameter(String momdiameter) {
        this.momdiameter = momdiameter;
    }

    public String getMomwallthickness() {
        return momwallthickness;
    }

    public void setMomwallthickness(String momwallthickness) {
        this.momwallthickness = momwallthickness;
    }

    public String getMommaterialstatus() {
        return mommaterialstatus;
    }

    public void setMommaterialstatus(String mommaterialstatus) {
        this.mommaterialstatus = mommaterialstatus;
    }
}
