package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo;

import com.alibaba.fastjson.annotation.JSONField;

/**
 * @author: liuzhengjian
 * @date: 2020/9/22 10:57 上午
 * @description: 组织机构RPC接口参数封装为类
 */
public class OrganizationDTO {

    /**
     * ID
     * 根据主数据规则加前缀G
     * 或其他前缀后传过来
     */
    @JSONField(name = "ID")
    private String id;

    /**
     * 组织编码
     * 根据主数据规则加前缀G
     * 或其他前缀后传过来
     */
    @JSONField(name = "CODE")
    private String code;

    /**
     * 组织全名称（部门全路径）
     */
    @JSONField(name = "NAME")
    private String name;

    /**
     * 简称
     */
    @JSONField(name = "ABBREVIATION")
    private String abbreviation;

    /**
     * 中文全名称
     */
    @JSONField(name = "NAME_CHS")
    private String nameChs;

    /**
     * 英文全名称
     */
    @JSONField(name = "NAME_EN")
    private String nameEn;

    /**
     * 中文简称
     */
    @JSONField(name = "ABBREVIATION_CHS")
    private String abbreviationChs;

    /**
     * 英文简称
     */
    @JSONField(name = "ABBREVIATION_EN")
    private String abbreviationEn;

    /**
     * 父节点ID
     */
    @JSONField(name = "PARENTID")
    private String parentId;

    /**
     * 组织层级
     * Company: 单位;
     * Department: 部门
     */
    @JSONField(name = "ORGTYPE")
    private String orgType;

    /**
     * 是否法人
     * 0: 是; 1: 否
     * 含义为当前组织节点是否存在法人
     */
    @JSONField(name = "ISLEGALPERSON")
    private String isLegalPerson;

    /**
     * 扩展字段 - 组织机构性质
     * 01 企业法人； 02 部门/直属单位； 03 事业部； 04 分公司； 05 分厂/车间； 06 工段； 07 处室； 08 班组； 99 其他组织
     */
    @JSONField(name = "REFERID1")
    private String referId1;

    /**
     * 扩展字段 - 组织全路径
     */
    @JSONField(name = "REFERID2")
    private String referId2;

    /**
     * 扩展字段 - 组织同级排序号
     * 1 2 3
     * 不连续 可重复
     */
    @JSONField(name = "REFERID3")
    private String referId3;

    /**
     * 备注(带末级单位的组织全路径)
     */
    @JSONField(name = "REMARK")
    private String remark;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAbbreviation() {
        return abbreviation;
    }

    public void setAbbreviation(String abbreviation) {
        this.abbreviation = abbreviation;
    }

    public String getNameEn() {
        return nameEn;
    }

    public void setNameEn(String nameEn) {
        this.nameEn = nameEn;
    }

    public String getAbbreviationEn() {
        return abbreviationEn;
    }

    public void setAbbreviationEn(String abbreviationEn) {
        this.abbreviationEn = abbreviationEn;
    }

    public String getParentId() {
        return parentId;
    }

    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    public String getOrgType() {
        return orgType;
    }

    public void setOrgType(String orgType) {
        this.orgType = orgType;
    }

    public String getIsLegalPerson() {
        return isLegalPerson;
    }

    public void setIsLegalPerson(String isLegalPerson) {
        this.isLegalPerson = isLegalPerson;
    }

    public String getNameChs() {
        return nameChs;
    }

    public void setNameChs(String nameChs) {
        this.nameChs = nameChs;
    }

    public String getAbbreviationChs() {
        return abbreviationChs;
    }

    public void setAbbreviationChs(String abbreviationChs) {
        this.abbreviationChs = abbreviationChs;
    }

    public String getReferId1() {
        return referId1;
    }

    public void setReferId1(String referId1) {
        this.referId1 = referId1;
    }

    public String getReferId2() {
        return referId2;
    }

    public void setReferId2(String referId2) {
        this.referId2 = referId2;
    }

    public String getReferId3() {
        return referId3;
    }

    public void setReferId3(String referId3) {
        this.referId3 = referId3;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    @Override
    public String toString() {
        return "OrganizationDTO{" +
                "id='" + id + '\'' +
                ", code='" + code + '\'' +
                ", name='" + name + '\'' +
                ", abbreviation='" + abbreviation + '\'' +
                ", nameChs='" + nameChs + '\'' +
                ", nameEn='" + nameEn + '\'' +
                ", abbreviationChs='" + abbreviationChs + '\'' +
                ", abbreviationEn='" + abbreviationEn + '\'' +
                ", parentId='" + parentId + '\'' +
                ", orgType='" + orgType + '\'' +
                ", isLegalPerson='" + isLegalPerson + '\'' +
                ", referId1='" + referId1 + '\'' +
                ", referId2='" + referId2 + '\'' +
                ", referId3='" + referId3 + '\'' +
                ", remark'" + remark + '\'' +
                '}';
    }
}
