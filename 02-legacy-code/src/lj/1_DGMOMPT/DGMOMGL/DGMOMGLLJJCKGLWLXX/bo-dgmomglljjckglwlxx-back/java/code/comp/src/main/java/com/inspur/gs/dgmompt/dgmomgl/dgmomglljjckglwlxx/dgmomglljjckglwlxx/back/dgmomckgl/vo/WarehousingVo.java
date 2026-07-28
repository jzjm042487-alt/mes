package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjckglwlxx.dgmomglljjckglwlxx.back.dgmomckgl.vo;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjckglwlxx.dgmomglljjckglwlxx.back.dgmomckgl.entity.WarehousingDetail;

import java.util.List;

/**
 * @author LJ
 * @date 2023/7/27$
 * @see
 */
public class WarehousingVo {
    private String momnumber;//单据编号
    private String momwarehousingwarehouse;//入库仓库
    private String mombranch;//部门
    private String momassignmentgroup;//班组
    private String momhandledby;//经手人
    private String momdocumenttimestart;//入库开始时间
    private String momdocumenttimeend;//入库结束时间
    private String momdocumentstatus;//单据状态
    private String momdocumenttype;//单据类型
    private String momproductname;//物料名称
    private String mominspectioncode;//物料编码
    private String momdiameter;//外径
    private String momwallthickness;//壁厚
    private Integer pageNumber;//分页数
    private Integer pageSize;//分页大小

    public String getMomdocumenttype() {
        return momdocumenttype;
    }

    public void setMomdocumenttype(String momdocumenttype) {
        this.momdocumenttype = momdocumenttype;
    }

    public String getMomnumber() {
        return momnumber;
    }

    public void setMomnumber(String momnumber) {
        this.momnumber = momnumber;
    }

    public String getMomwarehousingwarehouse() {
        return momwarehousingwarehouse;
    }

    public void setMomwarehousingwarehouse(String momwarehousingwarehouse) {
        this.momwarehousingwarehouse = momwarehousingwarehouse;
    }

    public String getMombranch() {
        return mombranch;
    }

    public void setMombranch(String mombranch) {
        this.mombranch = mombranch;
    }

    public String getMomassignmentgroup() {
        return momassignmentgroup;
    }

    public void setMomassignmentgroup(String momassignmentgroup) {
        this.momassignmentgroup = momassignmentgroup;
    }

    public String getMomhandledby() {
        return momhandledby;
    }

    public void setMomhandledby(String momhandledby) {
        this.momhandledby = momhandledby;
    }

    public String getMomdocumenttimestart() {
        return momdocumenttimestart;
    }

    public void setMomdocumenttimestart(String momdocumenttimestart) {
        this.momdocumenttimestart = momdocumenttimestart;
    }

    public String getMomdocumenttimeend() {
        return momdocumenttimeend;
    }

    public void setMomdocumenttimeend(String momdocumenttimeend) {
        this.momdocumenttimeend = momdocumenttimeend;
    }

    public String getMomdocumentstatus() {
        return momdocumentstatus;
    }

    public void setMomdocumentstatus(String momdocumentstatus) {
        this.momdocumentstatus = momdocumentstatus;
    }

    public String getMomproductname() {
        return momproductname;
    }

    public void setMomproductname(String momproductname) {
        this.momproductname = momproductname;
    }

    public String getMominspectioncode() {
        return mominspectioncode;
    }

    public void setMominspectioncode(String mominspectioncode) {
        this.mominspectioncode = mominspectioncode;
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
}
