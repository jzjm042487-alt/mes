package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo;

import com.alibaba.fastjson.annotation.JSONField;

/**
 * @author: luodonglong
 * @date: 2021/11/24 21:25
 * @description: 往来单位银行账号RPC接口参数封装为类
 */
public class PartnerBankAccountsDTO {

    /**
     *往来单位ID
     */
    @JSONField(name = "PARTNERID")
    private String partnerid;

    /**
     * ID
     */
    @JSONField(name = "ID")
    private String id;

    /**
     * 账号
     */
    @JSONField(name = "ACCOUNTCODE")
    private String accountcode;

    /**
     * 账号名称
     */
    @JSONField(name = "ACCOUNTNAME")
    private String accountname;

    /**
     * 所属银行ID
     */
    @JSONField(name = "INBANK")
    private String inbank;

    /**
     * 账号状态
     */
    @JSONField(name = "ACCOUNTSTATE")
    private String accountstate="0";

    /**
     * 是否默认
     */
    @JSONField(name = "ISMAIN")
    private String ismain="0";

    /**
     * 国家或地区
     */
    @JSONField(name = "COUNTRY")
    private String country;

    /**
     * 省份
     */
    @JSONField(name = "PROVINCE")
    private String province;

    /**
     * 城市
     */
    @JSONField(name = "CITY")
    private String city;

    /**
     * 备注
     */
    @JSONField(name = "REMARK")
    private String remark;

    /**
     * 账号币种
     */
    @JSONField(name = "CURRENCYLIST")
    private String currencylist;

    /**
     * 账号币种名称
     */
    @JSONField(name = "CURRENCYLIST_NAME")
    private String currencylist_name;

    @Override
    public String toString() {
        return "PartnerAddressDTO{" +
                "partnerid='" + partnerid + '\'' +
                ", id='" + id + '\'' +
                ", accountcode='" + accountcode + '\'' +
                ", accountname='" + accountname + '\'' +
                ", inbank='" + inbank + '\'' +
                ", accountstate='" + accountstate + '\'' +
                ", ismain='" + ismain + '\'' +
                ", country='" + country + '\'' +
                ", province='" + province + '\'' +
                ", city='" + city + '\'' +
                ", remark='" + remark + '\'' +
                ", currencylist='" + currencylist + '\'' +
                ", currencylist_name='" + currencylist_name + '\'' +
                '}';
    }

    public String getPartnerid() {
        return partnerid;
    }

    public void setPartnerid(String partnerid) {
        this.partnerid = partnerid;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAccountcode() {
        return accountcode;
    }

    public void setAccountcode(String accountcode) {
        this.accountcode = accountcode;
    }

    public String getAccountname() {
        return accountname;
    }

    public void setAccountname(String accountname) {
        this.accountname = accountname;
    }

    public String getInbank() {
        return inbank;
    }

    public void setInbank(String inbank) {
        this.inbank = inbank;
    }

    public String getAccountstate() {
        return accountstate;
    }

    public void setAccountstate(String accountstate) {
        this.accountstate = accountstate;
    }

    public String getIsmain() {
        return ismain;
    }

    public void setIsmain(String ismain) {
        this.ismain = ismain;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getCurrencylist() {
        return currencylist;
    }

    public void setCurrencylist(String currencylist) {
        this.currencylist = currencylist;
    }

    public String getCurrencylist_name() {
        return currencylist_name;
    }

    public void setCurrencylist_name(String currencylist_name) {
        this.currencylist_name = currencylist_name;
    }
}
