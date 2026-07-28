package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * @author: liuzhengjian
 * @date: 2020/10/8 10:55 上午
 * @description:
 */
public class EmpOutsideInfoDisDataStrDTO {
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
     * 人员基本信息-人员代码-必填 - code-必填
     *
     * MDM下发数据时，增加前缀U
     */
    @JsonProperty(value = "Ep_ID")
    private String epId;

    /**
     * 人员基本信息-姓名-必填 - name-必填
     *                    - displayName-必填
     *
     * [人员编码]+姓名作为显示名称
     */
    @JsonProperty(value = "Ep_UserName")
    private String epUserName;

    /**
     * 人员基本信息-证件类型代码-必填 - identityTypeID-必填
     *
     * IGIX字典定义为：IdentityCard：身份证、OrdinaryPassport：因私护照、ServicePassport：因公护照、HongKongAndMacaoPass：港澳通行证
     * TaiwanPass：台湾通行证、OtherPrivateDocuments：其他因私出国境证件、TemporaryResidencePermit：暂住证
     * 映射规则为：
     * （1）111 映射 IdentityCard：身份证
     * （2）414 映射 OrdinaryPassport：因私护照
     * （3）412、413 映射 ServicePassport：因公护照
     * （4）513 映射 HongKongAndMacaoPass：港澳通行证
     * （5）517 映射 TaiwanPass：台湾通行证
     * （6）其它 映射 OtherPrivateDocuments：其他因私出国境证件
     * （7）116 映射 TemporaryResidencePermit：暂住证
     */
    @JsonProperty(value = "Ep_CardType")
    private String epCardType;

    /**
     * 人员基本信息-证件号码-必填 - idNumber-必填
     */
    @JsonProperty(value = "Ep_CardENo")
    private String epCardEno;

    /**
     * 人员基本信息-性别代码-必填 - gender-必填
     *
     * IGIX字典定义为：Male、Undefined、Female、Unknown，映射关系为：
     * （1）1对应为Male
     * （2）9对应Undefined
     * （3）2对应Female
     * （4）0对应为Unknown
     *  如MDM为空值，映射为Unkown
     */
    @JsonProperty(value = "Ep_Sex")
    private String epSex;

    /**
     * 人员基本信息-电子邮箱 - email
     */
    @JsonProperty(value = "Ep_Email")
    private String epEmail;

    /**
     * 人员基本信息-移动电话-必填 - contactinfo-必填
     */
    @JsonProperty(value = "Ep_MobileNumber")
    private String epMobileNumber;

    /**
     * 人员基本信息-所属组织机构代码-必填 - orgID-必填
     */
    @JsonProperty(value = "Ep_Partner")
    private String epPartner;

    /**
     * 人员基本信息-人员类别
     * 01_长期外包人员
     * 02_短期外包人员
     * 03_指导监管人员
     * 04_客户
     * 05_供应商
     * 99_其他
     */
    @JsonProperty(value = "C_EP_TYPE")
    private String cepUserType;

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

    public String getEpId() {
        return epId;
    }

    public void setEpId(String epId) {
        this.epId = epId;
    }

    public String getEpUserName() {
        return epUserName;
    }

    public void setEpUserName(String epUserName) {
        this.epUserName = epUserName;
    }

    public String getEpCardType() {
        return epCardType;
    }

    public void setEpCardType(String epCardType) {
        this.epCardType = epCardType;
    }

    public String getEpCardEno() {
        return epCardEno;
    }

    public void setEpCardEno(String epCardEno) {
        this.epCardEno = epCardEno;
    }

    public String getEpSex() {
        return epSex;
    }

    public void setEpSex(String epSex) {
        this.epSex = epSex;
    }

    public String getEpEmail() {
        return epEmail;
    }

    public void setEpEmail(String epEmail) {
        this.epEmail = epEmail;
    }

    public String getEpMobileNumber() {
        return epMobileNumber;
    }

    public void setEpMobileNumber(String epMobileNumber) {
        this.epMobileNumber = epMobileNumber;
    }

    public String getEpPartner() {
        return epPartner;
    }

    public void setEpPartner(String epPartner) {
        this.epPartner = epPartner;
    }

    public String getCepUserType() {
        return cepUserType;
    }

    public void setCepUserType(String cepUserType) {
        this.cepUserType = cepUserType;
    }

    @Override
    public String toString() {
        return "EmpOutsideInfoDisDataStrDTO{" +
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
                ", epId='" + epId + '\'' +
                ", epUserName='" + epUserName + '\'' +
                ", epCardType='" + epCardType + '\'' +
                ", epCardEno='" + epCardEno + '\'' +
                ", epSex='" + epSex + '\'' +
                ", epEmail='" + epEmail + '\'' +
                ", epMobileNumber='" + epMobileNumber + '\'' +
                ", epPartner='" + epPartner + '\'' +
                ", cepUserType='" + cepUserType + '\'' +
                '}';
    }
}
