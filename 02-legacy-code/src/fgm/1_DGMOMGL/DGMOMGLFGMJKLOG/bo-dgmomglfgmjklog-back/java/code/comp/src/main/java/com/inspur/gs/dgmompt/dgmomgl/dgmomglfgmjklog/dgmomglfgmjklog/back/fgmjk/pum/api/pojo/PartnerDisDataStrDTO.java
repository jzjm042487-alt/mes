package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo;
import com.fasterxml.jackson.annotation.JsonProperty;

import javax.persistence.Column;


/**
 * @author: luodonglong
 * @date: 2021/11/24 20:13 下午
 * @description: 往来单位类
 */
public class PartnerDisDataStrDTO {

    /**
     * 默认字段-分发记录唯一标识
     */
    @JsonProperty(value = "_ID")
    private String defaultFieldId;

    /**
     * 默认字段-状态
     */
    @JsonProperty(value = "_STATUS")
    private String defaultFieldSTATUS;

    /**
     * 合作伙伴信息-主数据合作伙伴编码
     */
    @JsonProperty(value = "C_PAR_ID")
    private String C_PAR_ID;

    /**
     * 合作伙伴信息-合作伙伴全称
     */
    @JsonProperty(value = "C_PAR_FULLCNAME")
    private String C_PAR_FULLCNAME;

    /**
     * 合作伙伴信息-统一社会信用代码
     */
    @JsonProperty(value = "C_PAR_ENPXCODE")
    private String C_PAR_ENPXCODE;

    /**
     * 合作伙伴信息-电话号码
     */
    @JsonProperty(value = "C_PAR_CONTACTNUMBER")
    private String C_PAR_CONTACTNUMBER;

    /**
     * 合作伙伴信息-是否内部关联
     */
    @JsonProperty(value = "C_SFGL")
    private String C_SFGL;

    /**
     * 合作伙伴信息-组织机构类型
     */
    @JsonProperty(value = "C_PAR_TYPE")
    private String C_PAR_TYPE;

    /**
     * 合作伙伴信息-中文简称
     */
    @JsonProperty(value = "C_PAR_SIMPLECNAME")
    private String C_PAR_SIMPLECNAME;

    /**
     * 合作伙伴信息-注册地国家
     */
    @JsonProperty(value = "C_PAR_ENPREGCOUNTRY")
    private String C_PAR_ENPREGCOUNTRY;

    /**
     * 合作伙伴信息-注册地省份
     */
    @JsonProperty(value = "C_PAR_ENPREGPROVINCE")
    private String C_PAR_ENPREGPROVINCE;

    /**
     * 合作伙伴信息-注册地城市
     */
    @JsonProperty(value = "C_PAR_ENPREGCITY")
    private String C_PAR_ENPREGCITY;

    /**
     * 合作伙伴信息-注册地区县
     */
    @JsonProperty(value = "C_PAR_ENPDISTRICT")
    private String C_PAR_ENPDISTRICT;

    /**
     * 合作伙伴信息-注册地址
     */
    @JsonProperty(value = "C_PAR_ENPREGADDRESS")
    private String C_PAR_ENPREGADDRESS;

    /**
     * 合作伙伴信息-ERP供应商代码
     */
    @JsonProperty(value = "C_PAR_ERPSUPCODE")
    private String C_PAR_ERPSUPCODE;

    /**
     * 合作伙伴信息-ERP客户代码
     */
    @JsonProperty(value = "C_PAR_ERPCUSCODE")
    private String C_PAR_ERPCUSCODE;


    /**
     * 合作伙伴信息-ERP供应商代码（辅）
     */
    @JsonProperty(value = "C_PAR_ERPSUPCODE_FZ")
    private String C_PAR_ERPSUPCODE_FZ;

    /**
     * 合作伙伴信息-ERP客户代码（辅）
     */
    @JsonProperty(value = "C_PAR_ERPCUSCODE_FZ")
    private String C_PAR_ERPCUSCODE_FZ;

    /**
     * 合作伙伴信息-是否供应商
     */
    @JsonProperty(value = "C_PAR_CN")
    private String C_PAR_CN;

    /**
     * 合作伙伴信息-是否客户
     */
    @JsonProperty(value = "C_PAR_SN")
    private String C_PAR_SN;

    /**
     * 合作伙伴信息-法定代表人或负责人姓名
     */
    @JsonProperty(value = "C_PAR_ENPLAWPERSON")
    private String C_PAR_ENPLAWPERSON;

    /**
     * 合作伙伴信息-注册资金（万元）
     */
    @JsonProperty(value = "C_PAR_ENPREGCAPITAL")
    private String C_PAR_ENPREGCAPITAL;

    /**
     * 合作伙伴信息-电子邮箱
     */
    @JsonProperty(value = "C_PAR_EMAIL")
    private String C_PAR_EMAIL;

    /**
     * 合作伙伴信息-英文全称
     */
    @JsonProperty(value = "C_PAR_FULLENAME")
    private String C_PAR_FULLENAME;

    /**
     * 合作伙伴信息-是否集团级供应商
     */
    @JsonProperty(value = "C_PAR_JT_SN")
    private String C_PAR_JT_SN;

    /**
     * 合作伙伴信息-银行账号
     */
    @JsonProperty(value = "C_PAR_BANKACCOUNT")
    private String C_PAR_BANKACCOUNT;

    /**
     * 合作伙伴信息-开户名称  删除
     */
    //@JsonProperty(value = "C_PAR_ACCOUNTNAME")
    //private String C_PAR_ACCOUNTNAME;

    /**
     * 合作伙伴信息-开户行名称  删除
     */
    //@JsonProperty(value = "C_PAR_BANKNAME")
    //private String C_PAR_BANKNAME;

    /**
     * 合作伙伴信息-联行号  删除
     */
    //@JsonProperty(value = "C_PAR_BANKCODE")
    //private String C_PAR_BANKCODE;

    /**
     * 合作伙伴信息-银行国家
     */
    @JsonProperty(value = "C_B_COUNTRY")
    private String C_B_COUNTRY;

    /**
     * 合作伙伴信息-选择银行
     */
    @JsonProperty(value = "C_CHOOSEBANK")
    private String C_CHOOSEBANK;

    /**
     * 合作伙伴信息-证件类型
     */
    @JsonProperty(value = "C_PAR_CARDTYPE")
    private String C_PAR_CARDTYPE;

    /**
     * 合作伙伴信息-证件号码
     */
    @JsonProperty(value = "C_PAR_CARDENO")
    private String C_PAR_CARDENO;

    /**
     * 首次申请供应商公司代码
     */
    @JsonProperty(value = "C_SUP_ERPCOMPCODE")
    private String C_SUP_ERPCOMPCODE;

    /**
     * 首次申请供应商公司代码
     */
    @JsonProperty(value = "C_CUS_ERPCOMPCODE")
    private String C_CUS_ERPCOMPCODE;


    /**
     * 合作伙伴信息-组织机构类型
     */
    @JsonProperty(value = "C_PAR_DATE")
    private String C_PAR_DATE;

    /**
     * 合作伙伴信息-企业规模内码
     */
    @JsonProperty(value = "C_PAR_QYGMNM")
    private String C_PAR_QYGMNM;

    /**
     * 合作伙伴信息-企业规模
     */
    @JsonProperty(value = "C_PAR_QYGM")
    private String C_PAR_QYGM;

    /**
     * 合作伙伴信息-所属集团
     */
    @JsonProperty(value = "C_ZSSJTCD")
    private String C_ZSSJTCD;

    /**
     * 合作伙伴信息-行业大类编码
     */
    @JsonProperty(value = "C_HYDL")
    private String C_HYDL;

    /**
     * 合作伙伴信息-行业大类名称
     */
    @JsonProperty(value = "C_HYDLCD")
    private String C_HYDLCD;

    /**
     * 合作伙伴信息-行业中类编码
     */
    @JsonProperty(value = "C_HYZL")
    private String C_HYZL;

    /**
     * 合作伙伴信息-行业中类名称
     */
    @JsonProperty(value = "C_HYZLCD")
    private String C_HYZLCD;

    /**
     * 合作伙伴信息-单位性质
     */
    @JsonProperty(value = "C_PAR_DWXZNM")
    private String C_PAR_DWXZNM;


    @Override
    public String toString() {
        return "PartnerDisDataStrDTO{" +
                "defaultFieldId='" + defaultFieldId + '\'' +
                "defaultFieldSTATUS='" + defaultFieldSTATUS + '\'' +
                "C_PAR_ID='" + C_PAR_ID + '\'' +
                "C_PAR_FULLCNAME='" + C_PAR_FULLCNAME + '\'' +
                "C_PAR_ENPXCODE='" + C_PAR_ENPXCODE + '\'' +
                "C_PAR_CONTACTNUMBER='" + C_PAR_CONTACTNUMBER + '\'' +
                "C_SFGL='" + C_SFGL + '\'' +
                "C_PAR_TYPE='" + C_PAR_TYPE + '\'' +
                "C_PAR_SIMPLECNAME='" + C_PAR_SIMPLECNAME + '\'' +
                "C_PAR_ENPREGCOUNTRY='" + C_PAR_ENPREGCOUNTRY + '\'' +
                "C_PAR_ENPREGPROVINCE='" + C_PAR_ENPREGPROVINCE + '\'' +
                "C_PAR_ENPREGCITY='" + C_PAR_ENPREGCITY + '\'' +
                "C_PAR_ENPDISTRICT='" + C_PAR_ENPDISTRICT + '\'' +
                "C_PAR_ENPREGADDRESS='" + C_PAR_ENPREGADDRESS + '\'' +
                "C_PAR_ERPSUPCODE='" + C_PAR_ERPSUPCODE + '\'' +
                "C_PAR_ERPCUSCODE='" + C_PAR_ERPCUSCODE + '\'' +
                "C_PAR_ERPSUPCODE_FZ='" + C_PAR_ERPSUPCODE_FZ + '\'' +
                "C_PAR_ERPCUSCODE_FZ='" + C_PAR_ERPCUSCODE_FZ + '\'' +
                "C_PAR_CN='" + C_PAR_CN + '\'' +
                "C_PAR_SN='" + C_PAR_SN + '\'' +
                "C_PAR_ENPLAWPERSON='" + C_PAR_ENPLAWPERSON + '\'' +
                "C_PAR_ENPREGCAPITAL='" + C_PAR_ENPREGCAPITAL + '\'' +
                "C_PAR_EMAIL='" + C_PAR_EMAIL + '\'' +
                "C_PAR_FULLENAME='" + C_PAR_FULLENAME + '\'' +
                "C_PAR_JT_SN='" + C_PAR_JT_SN + '\'' +
                "C_PAR_BANKACCOUNT='" + C_PAR_BANKACCOUNT + '\'' +
                "C_B_COUNTRY='" + C_B_COUNTRY + '\'' +
                "C_CHOOSEBANK='" + C_CHOOSEBANK + '\'' +
                "C_PAR_CARDTYPE='" + C_PAR_CARDTYPE + '\'' +
                "C_PAR_CARDENO='" + C_PAR_CARDENO + '\'' +
                "C_SUP_ERPCOMPCODE='" + C_SUP_ERPCOMPCODE + '\'' +
                "C_CUS_ERPCOMPCODE='" + C_CUS_ERPCOMPCODE + '\'' +
                "C_PAR_DATE='" + C_PAR_DATE + '\'' +
                "C_PAR_QYGMNM='" + C_PAR_QYGMNM + '\'' +
                "C_PAR_QYGM='" + C_PAR_QYGM + '\'' +
                "C_PAR_DWXZNM='" + C_PAR_DWXZNM + '\'' +
                "C_ZSSJTCD='" + C_ZSSJTCD + '\'' +
                "C_HYDL='" + C_HYDL + '\'' +
                "C_HYDLCD='" + C_HYDLCD + '\'' +
                "C_HYZL='" + C_HYZL + '\'' +
                "C_HYZLCD='" + C_HYZLCD + '\'' +
                '}';
    }


    public String getDefaultFieldId() {
        return defaultFieldId;
    }

    public void setDefaultFieldId(String defaultFieldId) {
        this.defaultFieldId = defaultFieldId;
    }

    public String getDefaultFieldSTATUS() {
        return defaultFieldSTATUS;
    }

    public void setDefaultFieldSTATUS(String defaultFieldSTATUS) {
        this.defaultFieldSTATUS = defaultFieldSTATUS;
    }

    public String getC_PAR_ID() {return C_PAR_ID;}

    public void setC_PAR_ID(String c_PAR_ID) {
        C_PAR_ID = c_PAR_ID;
    }

    public String getC_PAR_FULLCNAME() {
        return C_PAR_FULLCNAME;
    }

    public void setC_PAR_FULLCNAME(String c_PAR_FULLCNAME) {
        C_PAR_FULLCNAME = c_PAR_FULLCNAME;
    }

    public String getC_PAR_ENPXCODE() {
        return C_PAR_ENPXCODE;
    }

    public void setC_PAR_ENPXCODE(String c_PAR_ENPXCODE) {
        C_PAR_ENPXCODE = c_PAR_ENPXCODE;
    }

    public String getC_PAR_CONTACTNUMBER() {
        return C_PAR_CONTACTNUMBER;
    }

    public void setC_PAR_CONTACTNUMBER(String c_PAR_CONTACTNUMBER) {
        C_PAR_CONTACTNUMBER = c_PAR_CONTACTNUMBER;
    }

    public String getC_SFGL() {
        return C_SFGL;
    }

    public void setC_SFGL(String c_SFGL) {
        C_SFGL = c_SFGL;
    }

    public String getC_PAR_TYPE() {
        return C_PAR_TYPE;
    }

    public void setC_PAR_TYPE(String c_PAR_TYPE) {
        C_PAR_TYPE = c_PAR_TYPE;
    }

    public String getC_PAR_SIMPLECNAME() {
        return C_PAR_SIMPLECNAME;
    }

    public void setC_PAR_SIMPLECNAME(String c_PAR_SIMPLECNAME) {
        C_PAR_SIMPLECNAME = c_PAR_SIMPLECNAME;
    }

    public String getC_PAR_ENPREGCOUNTRY() {
        return C_PAR_ENPREGCOUNTRY;
    }

    public void setC_PAR_ENPREGCOUNTRY(String c_PAR_ENPREGCOUNTRY) {
        C_PAR_ENPREGCOUNTRY = c_PAR_ENPREGCOUNTRY;
    }

    public String getC_PAR_ENPREGPROVINCE() {
        return C_PAR_ENPREGPROVINCE;
    }

    public void setC_PAR_ENPREGPROVINCE(String c_PAR_ENPREGPROVINCE) {
        C_PAR_ENPREGPROVINCE = c_PAR_ENPREGPROVINCE;
    }

    public String getC_PAR_ENPREGCITY() {
        return C_PAR_ENPREGCITY;
    }

    public void setC_PAR_ENPREGCITY(String c_PAR_ENPREGCITY) {
        C_PAR_ENPREGCITY = c_PAR_ENPREGCITY;
    }

    public String getC_PAR_ENPDISTRICT() {
        return C_PAR_ENPDISTRICT;
    }

    public void setC_PAR_ENPDISTRICT(String c_PAR_ENPDISTRICT) {
        C_PAR_ENPDISTRICT = c_PAR_ENPDISTRICT;
    }

    public String getC_PAR_ENPREGADDRESS() {
        return C_PAR_ENPREGADDRESS;
    }

    public void setC_PAR_ENPREGADDRESS(String c_PAR_ENPREGADDRESS) {
        C_PAR_ENPREGADDRESS = c_PAR_ENPREGADDRESS;
    }

    public String getC_PAR_ERPSUPCODE() {
        return C_PAR_ERPSUPCODE;
    }

    public void setC_PAR_ERPSUPCODE(String c_PAR_ERPSUPCODE) {
        C_PAR_ERPSUPCODE = c_PAR_ERPSUPCODE;
    }

    public String getC_PAR_ERPCUSCODE() {
        return C_PAR_ERPCUSCODE;
    }

    public void setC_PAR_ERPCUSCODE(String c_PAR_ERPCUSCODE) {
        C_PAR_ERPCUSCODE = c_PAR_ERPCUSCODE;
    }

    public String getC_PAR_ERPSUPCODE_FZ() {
        return C_PAR_ERPSUPCODE_FZ;
    }

    public void setC_PAR_ERPSUPCODE_FZ(String c_PAR_ERPSUPCODE_FZ) {
        C_PAR_ERPSUPCODE_FZ = c_PAR_ERPSUPCODE_FZ;
    }

    public String getC_PAR_ERPCUSCODE_FZ() {
        return C_PAR_ERPCUSCODE_FZ;
    }

    public void setC_PAR_ERPCUSCODE_FZ(String c_PAR_ERPCUSCODE_FZ) {
        C_PAR_ERPCUSCODE_FZ = c_PAR_ERPCUSCODE_FZ;
    }

    public String getC_PAR_CN() {
        return C_PAR_CN;
    }

    public void setC_PAR_CN(String c_PAR_CN) {
        C_PAR_CN = c_PAR_CN;
    }

    public String getC_PAR_SN() {
        return C_PAR_SN;
    }

    public void setC_PAR_SN(String c_PAR_SN) {
        C_PAR_SN = c_PAR_SN;
    }

    public String getC_PAR_ENPLAWPERSON() {
        return C_PAR_ENPLAWPERSON;
    }

    public void setC_PAR_ENPLAWPERSON(String c_PAR_ENPLAWPERSON) {
        C_PAR_ENPLAWPERSON = c_PAR_ENPLAWPERSON;
    }

    public String getC_PAR_ENPREGCAPITAL() {
        return C_PAR_ENPREGCAPITAL;
    }

    public void setC_PAR_ENPREGCAPITAL(String c_PAR_ENPREGCAPITAL) {
        C_PAR_ENPREGCAPITAL = c_PAR_ENPREGCAPITAL;
    }

    public String getC_PAR_EMAIL() {
        return C_PAR_EMAIL;
    }

    public void setC_PAR_EMAIL(String c_PAR_EMAIL) {
        C_PAR_EMAIL = c_PAR_EMAIL;
    }

    public String getC_PAR_FULLENAME() {
        return C_PAR_FULLENAME;
    }

    public void setC_PAR_FULLENAME(String c_PAR_FULLENAME) {
        C_PAR_FULLENAME = c_PAR_FULLENAME;
    }

    public String getC_PAR_JT_SN() {
        return C_PAR_JT_SN;
    }

    public void setC_PAR_JT_SN(String c_PAR_JT_SN) {
        C_PAR_JT_SN = c_PAR_JT_SN;
    }

    public String getC_PAR_BANKACCOUNT() {
        return C_PAR_BANKACCOUNT;
    }

    public void setC_PAR_BANKACCOUNT(String c_PAR_BANKACCOUNT) {
        C_PAR_BANKACCOUNT = c_PAR_BANKACCOUNT;
    }

    public String getC_B_COUNTRY() {
        return C_B_COUNTRY;
    }

    public void setC_B_COUNTRY(String c_B_COUNTRY) {
        C_B_COUNTRY = c_B_COUNTRY;
    }

    public String getC_CHOOSEBANK() {
        return C_CHOOSEBANK;
    }

    public void setC_CHOOSEBANK(String c_CHOOSEBANK) {
        C_CHOOSEBANK = c_CHOOSEBANK;
    }

    public String getC_PAR_CARDTYPE() {
        return C_PAR_CARDTYPE;
    }

    public void setC_PAR_CARDTYPE(String c_PAR_CARDTYPE) {
        C_PAR_CARDTYPE = c_PAR_CARDTYPE;
    }

    public String getC_PAR_CARDENO() {
        return C_PAR_CARDENO;
    }

    public void setC_PAR_CARDENO(String c_PAR_CARDENO) {
        C_PAR_CARDENO = c_PAR_CARDENO;
    }


    public String getC_SUP_ERPCOMPCODE() {
        return C_SUP_ERPCOMPCODE;
    }

    public void setC_SUP_ERPCOMPCODE(String c_SUP_ERPCOMPCODE) {
        C_SUP_ERPCOMPCODE = c_SUP_ERPCOMPCODE;
    }

    public String getC_CUS_ERPCOMPCODE() {
        return C_CUS_ERPCOMPCODE;
    }

    public void setC_CUS_ERPCOMPCODE(String c_CUS_ERPCOMPCODE) {
        C_CUS_ERPCOMPCODE = c_CUS_ERPCOMPCODE;
    }

    public String getC_PAR_DATE() {
        return C_PAR_DATE;
    }

    public void setC_PAR_DATE(String c_PAR_DATE) {
        C_PAR_DATE = c_PAR_DATE;
    }

    public String getC_PAR_QYGMNM() {
        return C_PAR_QYGMNM;
    }

    public void setC_PAR_QYGMNM(String c_PAR_QYGMNM) {
        C_PAR_QYGMNM = c_PAR_QYGMNM;
    }

    public String getC_PAR_QYGM() {
        return C_PAR_QYGM;
    }

    public void setC_PAR_QYGM(String c_PAR_QYGM) {
        C_PAR_QYGM = c_PAR_QYGM;
    }

    public String getC_PAR_DWXZNM() {
        return C_PAR_DWXZNM;
    }

    public void setC_PAR_DWXZNM(String c_PAR_DWXZNM) {
        C_PAR_DWXZNM = c_PAR_DWXZNM;
    }

    public String getC_ZSSJTCD() {
        return C_ZSSJTCD;
    }

    public void setC_ZSSJTCD(String c_ZSSJTCD) {
        C_ZSSJTCD = c_ZSSJTCD;
    }

    public String getC_HYDL() {
        return C_HYDL;
    }

    public void setC_HYDL(String c_HYDL) {
        C_HYDL = c_HYDL;
    }

    public String getC_HYDLCD() {
        return C_HYDLCD;
    }

    public void setC_HYDLCD(String c_HYDLCD) {
        C_HYDLCD = c_HYDLCD;
    }

    public String getC_HYZL() {
        return C_HYZL;
    }

    public void setC_HYZL(String c_HYZL) {
        C_HYZL = c_HYZL;
    }

    public String getC_HYZLCD() {
        return C_HYZLCD;
    }

    public void setC_HYZLCD(String c_HYZLCD) {
        C_HYZLCD = c_HYZLCD;
    }
}
