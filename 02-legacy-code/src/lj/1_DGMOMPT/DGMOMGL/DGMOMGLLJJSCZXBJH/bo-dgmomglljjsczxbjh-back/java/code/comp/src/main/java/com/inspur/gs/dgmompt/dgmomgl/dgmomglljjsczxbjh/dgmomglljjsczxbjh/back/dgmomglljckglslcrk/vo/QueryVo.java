package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljckglslcrk.vo;

import java.util.List;

/**
 * @author LJ
 * @date 2023/8/16$
 * @see
 */
public class QueryVo {
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量
    private String momMaterialName;//物料名称
    private String momMaterialCode;//物料编号
    private String momWeldingMaterialGrade;//焊材牌号
    private String MomSpecifications;
    private String momInspectionCode;//检验编码
    private String momWarehouse;//出入库仓库
    private String momHandledBy;//经手人
    private String momApplicant;//申请人
    private String momAssignmentGroup;//所属班组
    private String momJobNumber;//工号
    private String momComponentDrawing;//部件图号
    private String momDocumentStatus;//单据状态
    private String[] momDocumentTime;//单据时间
    private String momnumber;//单据编号
    private String momDocumentType;//单据类型
    private String momdistributiontimes;
    private List<String> ids;
    private String storagelocation;//货位
    private String query;
    private String houseId;
    private String type;
    private String momsteelsealnumber;
    private String isTeamLeader;

    public String getIsTeamLeader() {
        return isTeamLeader;
    }

    public void setIsTeamLeader(String isTeamLeader) {
        this.isTeamLeader = isTeamLeader;
    }

    public String getMomsteelsealnumber() {
        return momsteelsealnumber;
    }

    public void setMomsteelsealnumber(String momsteelsealnumber) {
        this.momsteelsealnumber = momsteelsealnumber;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getHouseId() {
        return houseId;
    }

    public void setHouseId(String houseId) {
        this.houseId = houseId;
    }

    public String getQuery() {
        return query;
    }

    public void setQuery(String query) {
        this.query = query;
    }

    public String getStoragelocation() {
        return storagelocation;
    }

    public void setStoragelocation(String storagelocation) {
        this.storagelocation = storagelocation;
    }

    public List<String> getIds() {
        return ids;
    }

    public void setIds(List<String> ids) {
        this.ids = ids;
    }

    public String getMomdistributiontimes() {
        return momdistributiontimes;
    }

    public void setMomdistributiontimes(String momdistributiontimes) {
        this.momdistributiontimes = momdistributiontimes;
    }

    public String getMomDocumentType() {
        return momDocumentType;
    }

    public void setMomDocumentType(String momDocumentType) {
        this.momDocumentType = momDocumentType;
    }

    public String getMomSpecifications() {
        return MomSpecifications;
    }

    public void setMomSpecifications(String momSpecifications) {
        MomSpecifications = momSpecifications;
    }

    public String getMomnumber() {
        return momnumber;
    }

    public void setMomnumber(String momnumber) {
        this.momnumber = momnumber;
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

    public String getMomMaterialName() {
        return momMaterialName;
    }

    public void setMomMaterialName(String momMaterialName) {
        this.momMaterialName = momMaterialName;
    }

    public String getMomMaterialCode() {
        return momMaterialCode;
    }

    public void setMomMaterialCode(String momMaterialCode) {
        this.momMaterialCode = momMaterialCode;
    }

    public String getMomWeldingMaterialGrade() {
        return momWeldingMaterialGrade;
    }

    public void setMomWeldingMaterialGrade(String momWeldingMaterialGrade) {
        this.momWeldingMaterialGrade = momWeldingMaterialGrade;
    }

    public String getMomInspectionCode() {
        return momInspectionCode;
    }

    public void setMomInspectionCode(String momInspectionCode) {
        this.momInspectionCode = momInspectionCode;
    }

    public String getMomWarehouse() {
        return momWarehouse;
    }

    public void setMomWarehouse(String momWarehouse) {
        this.momWarehouse = momWarehouse;
    }

    public String getMomHandledBy() {
        return momHandledBy;
    }

    public void setMomHandledBy(String momHandledBy) {
        this.momHandledBy = momHandledBy;
    }

    public String getMomApplicant() {
        return momApplicant;
    }

    public void setMomApplicant(String momApplicant) {
        this.momApplicant = momApplicant;
    }

    public String getMomAssignmentGroup() {
        return momAssignmentGroup;
    }

    public void setMomAssignmentGroup(String momAssignmentGroup) {
        this.momAssignmentGroup = momAssignmentGroup;
    }

    public String getMomJobNumber() {
        return momJobNumber;
    }

    public void setMomJobNumber(String momJobNumber) {
        this.momJobNumber = momJobNumber;
    }

    public String getMomComponentDrawing() {
        return momComponentDrawing;
    }

    public void setMomComponentDrawing(String momComponentDrawing) {
        this.momComponentDrawing = momComponentDrawing;
    }

    public String getMomDocumentStatus() {
        return momDocumentStatus;
    }

    public void setMomDocumentStatus(String momDocumentStatus) {
        this.momDocumentStatus = momDocumentStatus;
    }

    public String[] getMomDocumentTime() {
        return momDocumentTime;
    }

    public void setMomDocumentTime(String[] momDocumentTime) {
        this.momDocumentTime = momDocumentTime;
    }
}
