package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * @author: liuzhengjian
 * @date: 2020/9/20 7:00 下午
 * @description: 组织信息类
 */
public class OrgDisDataStrDTO {
    /**
     * 默认字段-分发记录唯一标识
     */
    @JsonProperty(value = "_ID")
    private String defaultFieldId;
    /**
     * 默认字段-主表主键ID
     */
    @JsonProperty(value = "_MAINID")
    private String defaultFieldMainid;
    /**
     * 默认字段-数据状态
     * 1-标识活动 0-标识冻结
     */
    @JsonProperty(value = "_STATUS")
    private String defaultFieldStatus;
    /**
     * 默认字段-数据版本
     */
    @JsonProperty(value = "_VERSION")
    private Integer defaultFieldVersion;
    /**
     * 默认字段-创建人创建账号
     */
    @JsonProperty(value = "_CREATOR_ACCOUNT")
    private String defaultFieldCreatorAccount;
    /**
     * 默认字段-创建人所在组织机构CODE
     */
    @JsonProperty(value = "_CREATOR_ORG_CODE")
    private String defaultFieldCreatorOrgCode;
    /**
     * 默认字段-创建人所在组织机构名称
     */
    @JsonProperty(value = "_CREATOR_ORG_NAME")
    private String defaultFieldCreatorOrgName;
    /**
     * 默认字段-创建人名称
     */
    @JsonProperty(value = "_CREATOR_NAME")
    private String defaultFieldCreatorName;
    /**
     * 默认字段-创建时间
     * 毫秒级时间戳
     */
    @JsonProperty(value = "_CREATE_TIME")
    private Long defaultFieldCreatorTime;
    /**
     * 默认字段-对应主表ID
     */
    @JsonProperty(value = "_ORIGIN_ID")
    private String defaultFieldOriginId;
    /**
     * 默认字段-操作类型
     * 0-标识手动分发 1-标识新增 2-标识修改
     * 3-启用 4-停用(该字段仅供参考，具体看自己
     * 业务系统判断)
     */
    @JsonProperty(value = "_OPER_TYPE")
    private String defaultFieldOperType;
    /**
     * 默认字段-写入分发时间
     * 毫秒级时间戳
     */
    @JsonProperty(value = "_INS_TIME")
    private Long defaultFieldInsTime;


    /**
     * 组织信息-组织机构代码-必填 - code-必填
     * MDM下发数据时，增加前缀G
     */
    @JsonProperty(value = "Org_ID")
    private String orgId;

    /**
     * 组织信息-组织机构中文全称-必填 - fullName-必填
     */
    @JsonProperty(value = "Org_FullCName")
    private String orgFullCname;

    /**
     * 组织信息-组织机构中文简称-必填 - name
     */
    @JsonProperty(value = "Org_SimpleCName")
    private String orgSimpleCname;

    /**
     * 组织信息-组织机构英文全称 - fullName_en
     */
    @JsonProperty(value = "Org_FullEName")
    private String orgFullEname;

    /**
     * 组织信息-组织机构英文简称 - name_en
     */
    @JsonProperty(value = "Org_SimpleEName")
    private String orgSimpleEname;

    /**
     * 组织信息-上级组织机构代码-必填 - parentID-必填
     */
    @JsonProperty(value = "Org_ParentID")
    private String orgParentId;

    /**
     * 组织信息-组织机构性质-必填 - islegalperson-必填
     * 如果组织机构性质为01 说明此单位有法人
     *  01 企业法人； 02 部门/直属单位； 03 事业部； 04 分公司； 05 分厂/车间； 06 工段； 07 处室； 08 班组； 99 其他组织
     */
    @JsonProperty(value = "Org_Cate")
    private String orgCate;

    /**
     * 组织信息-ERP公司代码-必填 - orgType-必填
     * 如果当前有ERP公司代码 则说明为Company单位 否则为Department部门
     */
    @JsonProperty(value = "ORG_ERPCODE")
    private String orgErpCode;

    /**
     * 组织信息-行政组织同级排序号-必填 - orgXzseQuence-必填
     * 当前组织层级排序号
     */
    @JsonProperty(value = "C_ORG_XZSEQUENCE")
    private String orgXzseQuence;

    /**
     * 组织信息-行政组织行政视图全路径-必填 - orgXzfullPath-必填
     */
    @JsonProperty(value = "C_ORG_XZFULLPATH")
    private String orgXzfullPath;

    /**
     * 组织信息-行政组织组织全路径-必填 - orgUnitpath-必填
     */
    @JsonProperty(value = "C_ORG_UNITPATH")
    private String orgUnitpath;

    /**
     * 组织信息-行政组织部门全路径-必填 - orgDeptpath-必填
     */
    @JsonProperty(value = "C_ORG_DEPTPATH")
    private String orgDeptpath;

    public String getDefaultFieldId() {
        return defaultFieldId;
    }

    public void setDefaultFieldId(String defaultFieldId) {
        this.defaultFieldId = defaultFieldId;
    }

    public String getDefaultFieldMainid() {
        return defaultFieldMainid;
    }

    public void setDefaultFieldMainid(String defaultFieldMainid) {
        this.defaultFieldMainid = defaultFieldMainid;
    }

    public String getDefaultFieldStatus() {
        return defaultFieldStatus;
    }

    public void setDefaultFieldStatus(String defaultFieldStatus) {
        this.defaultFieldStatus = defaultFieldStatus;
    }

    public Integer getDefaultFieldVersion() {
        return defaultFieldVersion;
    }

    public void setDefaultFieldVersion(Integer defaultFieldVersion) {
        this.defaultFieldVersion = defaultFieldVersion;
    }

    public String getDefaultFieldCreatorAccount() {
        return defaultFieldCreatorAccount;
    }

    public void setDefaultFieldCreatorAccount(String defaultFieldCreatorAccount) {
        this.defaultFieldCreatorAccount = defaultFieldCreatorAccount;
    }

    public String getDefaultFieldCreatorOrgCode() {
        return defaultFieldCreatorOrgCode;
    }

    public void setDefaultFieldCreatorOrgCode(String defaultFieldCreatorOrgCode) {
        this.defaultFieldCreatorOrgCode = defaultFieldCreatorOrgCode;
    }

    public String getDefaultFieldCreatorOrgName() {
        return defaultFieldCreatorOrgName;
    }

    public void setDefaultFieldCreatorOrgName(String defaultFieldCreatorOrgName) {
        this.defaultFieldCreatorOrgName = defaultFieldCreatorOrgName;
    }

    public String getDefaultFieldCreatorName() {
        return defaultFieldCreatorName;
    }

    public void setDefaultFieldCreatorName(String defaultFieldCreatorName) {
        this.defaultFieldCreatorName = defaultFieldCreatorName;
    }

    public Long getDefaultFieldCreatorTime() {
        return defaultFieldCreatorTime;
    }

    public void setDefaultFieldCreatorTime(Long defaultFieldCreatorTime) {
        this.defaultFieldCreatorTime = defaultFieldCreatorTime;
    }

    public Long getDefaultFieldInsTime() {
        return defaultFieldInsTime;
    }

    public void setDefaultFieldInsTime(Long defaultFieldInsTime) {
        this.defaultFieldInsTime = defaultFieldInsTime;
    }

    public String getDefaultFieldOriginId() {
        return defaultFieldOriginId;
    }

    public void setDefaultFieldOriginId(String defaultFieldOriginId) {
        this.defaultFieldOriginId = defaultFieldOriginId;
    }

    public String getDefaultFieldOperType() {
        return defaultFieldOperType;
    }

    public void setDefaultFieldOperType(String defaultFieldOperType) {
        this.defaultFieldOperType = defaultFieldOperType;
    }

    public String getOrgId() {
        return orgId;
    }

    public void setOrgId(String orgId) {
        this.orgId = orgId;
    }

    public String getOrgFullCname() {
        return orgFullCname;
    }

    public void setOrgFullCname(String orgFullCname) {
        this.orgFullCname = orgFullCname;
    }

    public String getOrgSimpleCname() {
        return orgSimpleCname;
    }

    public void setOrgSimpleCname(String orgSimpleCname) {
        this.orgSimpleCname = orgSimpleCname;
    }

    public String getOrgFullEname() {
        return orgFullEname;
    }

    public void setOrgFullEname(String orgFullEname) {
        this.orgFullEname = orgFullEname;
    }

    public String getOrgSimpleEname() {
        return orgSimpleEname;
    }

    public void setOrgSimpleEname(String orgSimpleEname) {
        this.orgSimpleEname = orgSimpleEname;
    }

    public String getOrgParentId() {
        return orgParentId;
    }

    public void setOrgParentId(String orgParentId) {
        this.orgParentId = orgParentId;
    }

    public String getOrgCate() {
        return orgCate;
    }

    public void setOrgCate(String orgCate) {
        this.orgCate = orgCate;
    }

    public String getOrgErpCode() {
        return orgErpCode;
    }

    public void setOrgErpCode(String orgErpCode) {
        this.orgErpCode = orgErpCode;
    }

    public String getOrgXzseQuence() {
        return orgXzseQuence;
    }

    public void setOrgXzseQuence(String orgXzseQuence) {
        this.orgXzseQuence = orgXzseQuence;
    }

    public String getOrgXzfullPath() {
        return orgXzfullPath;
    }

    public void setOrgXzfullPath(String orgXzfullPath) {
        this.orgXzfullPath = orgXzfullPath;
    }

    public String getOrgUnitpath() {
        return orgUnitpath;
    }

    public void setOrgUnitpath(String orgUnitpath) {
        this.orgUnitpath = orgUnitpath;
    }

    public String getOrgDeptpath() {
        return orgDeptpath;
    }

    public void setOrgDeptpath(String orgDeptpath) {
        this.orgDeptpath = orgDeptpath;
    }

    @Override
    public String toString() {
        return "OrgDisDataStrDTO{" +
                "defaultFieldId='" + defaultFieldId + '\'' +
                ", defaultFieldMainid='" + defaultFieldMainid + '\'' +
                ", defaultFieldStatus='" + defaultFieldStatus + '\'' +
                ", defaultFieldVersion=" + defaultFieldVersion +
                ", defaultFieldCreatorAccount='" + defaultFieldCreatorAccount + '\'' +
                ", defaultFieldCreatorOrgCode='" + defaultFieldCreatorOrgCode + '\'' +
                ", defaultFieldCreatorOrgName='" + defaultFieldCreatorOrgName + '\'' +
                ", defaultFieldCreatorName='" + defaultFieldCreatorName + '\'' +
                ", defaultFieldCreatorTime=" + defaultFieldCreatorTime +
                ", defaultFieldOriginId='" + defaultFieldOriginId + '\'' +
                ", defaultFieldOperType='" + defaultFieldOperType + '\'' +
                ", defaultFieldInsTime=" + defaultFieldInsTime +
                ", orgId='" + orgId + '\'' +
                ", orgFullCname='" + orgFullCname + '\'' +
                ", orgSimpleCname='" + orgSimpleCname + '\'' +
                ", orgFullEname='" + orgFullEname + '\'' +
                ", orgSimpleEname='" + orgSimpleEname + '\'' +
                ", orgParentId='" + orgParentId + '\'' +
                ", orgCate='" + orgCate + '\'' +
                ", orgErpCode='" + orgErpCode + '\'' +
                ", orgXzseQuence='" + orgXzseQuence + '\'' +
                ", orgXzfullPath='" + orgXzfullPath + '\'' +
                ", orgUnitpath='" + orgUnitpath + '\'' +
                ", orgDeptpath='" + orgDeptpath + '\'' +
                '}';
    }
}
