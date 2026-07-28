package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import java.math.BigDecimal;

public class PartPlan {

    /**
     * 部件计划id
     */
    private String id;
    /**
     * 工号
     */
    private String momjobnumber;
    /**
     * 部件图号
     */
    private String mompartsdrawingnumber;
    /**
     * 部件名称
     */
    private String mompartsdrawingname;
    /**
     * 落料单是否导入 0：否   1：是
     */
    private String blankingimport;
    /**
     * 所属部件id
     */
    private String ssbjid;
    /**
     * 原料导入状态
     */
    private String materialimportstatus;
    /**
     * 排料状态-0: 未排料,1: 部分排料,2: 已完成排料,
     */
    private String layoutstatus;
    /**
     * 车间id
     */
    private String momworkshopld;
    /**
     * 总根数
     */
    private BigDecimal totalRootsNumber;
    /**
     * 导入根数
     */
    private BigDecimal importRootsNumber;
    /**
     * 编制状态  0或null：未编制  1：编制中  2：已编制
     */
    private String compilationStatus;
    /**
     * 编制人
     */
    private String compiler;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMomjobnumber() {
        return momjobnumber;
    }

    public void setMomjobnumber(String momjobnumber) {
        this.momjobnumber = momjobnumber;
    }

    public String getMompartsdrawingnumber() {
        return mompartsdrawingnumber;
    }

    public void setMompartsdrawingnumber(String mompartsdrawingnumber) {
        this.mompartsdrawingnumber = mompartsdrawingnumber;
    }

    public String getMompartsdrawingname() {
        return mompartsdrawingname;
    }

    public void setMompartsdrawingname(String mompartsdrawingname) {
        this.mompartsdrawingname = mompartsdrawingname;
    }

    public String getBlankingimport() {
        return blankingimport;
    }

    public void setBlankingimport(String blankingimport) {
        this.blankingimport = blankingimport;
    }

    public String getSsbjid() {
        return ssbjid;
    }

    public void setSsbjid(String ssbjid) {
        this.ssbjid = ssbjid;
    }

    public String getMaterialimportstatus() {
        return materialimportstatus;
    }

    public void setMaterialimportstatus(String materialimportstatus) {
        this.materialimportstatus = materialimportstatus;
    }

    public String getLayoutstatus() {
        return layoutstatus;
    }

    public void setLayoutstatus(String layoutstatus) {
        this.layoutstatus = layoutstatus;
    }

    public String getMomworkshopld() {
        return momworkshopld;
    }

    public void setMomworkshopld(String momworkshopld) {
        this.momworkshopld = momworkshopld;
    }

    public BigDecimal getTotalRootsNumber() {
        return totalRootsNumber;
    }

    public void setTotalRootsNumber(BigDecimal totalRootsNumber) {
        this.totalRootsNumber = totalRootsNumber;
    }

    public BigDecimal getImportRootsNumber() {
        return importRootsNumber;
    }

    public void setImportRootsNumber(BigDecimal importRootsNumber) {
        this.importRootsNumber = importRootsNumber;
    }

    public String getCompilationStatus() {
        return compilationStatus;
    }

    public void setCompilationStatus(String compilationStatus) {
        this.compilationStatus = compilationStatus;
    }

    public String getCompiler() {
        return compiler;
    }

    public void setCompiler(String compiler) {
        this.compiler = compiler;
    }
}
