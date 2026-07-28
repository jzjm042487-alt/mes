package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * @author: liuzhengjian
 * @date: 2020/9/28 3:25 下午
 * @description: 行政组织成本中心同步传输数据对象
 */
public class OrgCostCenterDisDataStrDTO {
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
     * 行政组织信息-组织机构代码-必填 - code-必填 用于查询组织信息
     * MDM下发数据时，增加前缀G
     */
    @JsonProperty(value = "Org_ID")
    private String orgId;

    /**
     * 行政组织信息-组织机构中文全称-必填 - fullName-必填
     */
    @JsonProperty(value = "Org_FullCName")
    private String orgFullCname;

    /**
     * 行政组织信息-成本中心-必填 - SAPCC-必填
     */
    @JsonProperty(value = "Org_ERPCC")
    private String orgErpCc;

    /**
     * 行政组织信息-成本中心名称-必填 - SAPCCMC-必填
     */
    @JsonProperty(value = "Org_ERPCCName")
    private String orgErpCcName;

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

    public Long getDefaultFieldInsTime() {
        return defaultFieldInsTime;
    }

    public void setDefaultFieldInsTime(Long defaultFieldInsTime) {
        this.defaultFieldInsTime = defaultFieldInsTime;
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

    public String getOrgErpCc() {
        return orgErpCc;
    }

    public void setOrgErpCc(String orgErpCc) {
        this.orgErpCc = orgErpCc;
    }

    public String getOrgErpCcName() {
        return orgErpCcName;
    }

    public void setOrgErpCcName(String orgErpCcName) {
        this.orgErpCcName = orgErpCcName;
    }

    @Override
    public String toString() {
        return "OrgCostCenterDisDataStrDTO{" +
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
                ", orgErpCc='" + orgErpCc + '\'' +
                ", orgErpCcName='" + orgErpCcName + '\'' +
                '}';
    }
}
