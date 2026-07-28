package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo;

import com.alibaba.fastjson.annotation.JSONField;

/**
 * @author: liuzhengjian
 * @date: 2020/9/28 3:40 下午
 * @description: 行政组织同步
 */
public class AdminOrganizationDTO {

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
     * 组织全名称
     */
    @JSONField(name = "NAME")
    private String name;

    /**
     * 中文全名称
     */
    @JSONField(name = "NAME_CHS")
    private String nameChs;

    /**
     * 中文全名称
     */
    @JSONField(name = "OWNERID")
    private String ownerid;

    /**
     * 中文全名称
     */
    @JSONField(name = "REFERID1")
    private String referid1;

    /**
     * 中文全名称
     */
    @JSONField(name = "PNTHRINFO_PARENTELEMENT")
    private String pnthrinfoParentelement;
    /**
     * SAP成本中心
     */
    @JSONField(name = "SAPCC")
    private String sapCc;

    /**
     * SAP成本中心名称
     */
    @JSONField(name = "SAPCCMC")
    private String sapCcMc;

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

    public String getNameChs() {
        return nameChs;
    }

    public void setNameChs(String nameChs) {
        this.nameChs = nameChs;
    }

    public String getOwnerid() {
        return ownerid;
    }

    public void setOwnerid(String ownerid) {
        this.ownerid = ownerid;
    }

    public String getPnthrinfoParentelement() {
        return pnthrinfoParentelement;
    }

    public void setPnthrinfoParentelement(String pnthrinfoParentelement) {
        this.pnthrinfoParentelement = pnthrinfoParentelement;
    }

    public String getReferid1() {
        return referid1;
    }

    public void setReferid1(String referid1) {
        this.referid1 = referid1;
    }

    public String getSapCc() {
        return sapCc;
    }

    public void setSapCc(String sapCc) {
        this.sapCc = sapCc;
    }

    public String getSapCcMc() {
        return sapCcMc;
    }

    public void setSapCcMc(String sapCcMc) {
        this.sapCcMc = sapCcMc;
    }

    @Override
    public String toString() {
        return "AdminOrganizationDTO{" +
                "id='" + id + '\'' +
                ", code='" + code + '\'' +
                ", name='" + name + '\'' +
                ", nameChs='" + nameChs + '\'' +
                ", ownerid='" + ownerid + '\'' +
                ", referid1='" + referid1 + '\'' +
                ", pnthrinfoParentelement='"+ pnthrinfoParentelement + '\'' +
                ", sapCc='" + sapCc + '\'' +
                ", sapCcMc='" + sapCcMc + '\'' +
                '}';
    }
}
