package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo;
import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * @author: luodonglong
 * @date: 2021/11/24 21:25
 * @description: 往来单位RPC接口参数封装为类
 */
@Data
public class PartnerDTO {
    /**
     * ID
     */
    @JSONField(name = "ID")
    private String id;

    /**
     * 编码
     */
    @JSONField(name = "CODE")
    private String code;

    /**
     *名称
     */
    @JSONField(name = "NAME")
    private String name;

    /**
     *"TYPE": "往来单位类别ID，引用往来单位类别，新增必填",
     */
    @JSONField(name = "TYPE")
    private String type;

    /**
     *"DOMAINTYPE": "使用范围，新增默认公有，0公有1组织私有2组织范围，若为1则所属行政组织必填，若为2则所属组织范围必填",
     */
    @JSONField(name = "DOMAINTYPE")
    private String domaintype;

    /**
     *""OWNERORG": "所属行政组织ID，引用行政组织",
     */
    @JSONField(name = "OWNERORG")
    private String ownerorg;

    /**
     *"OWNERDOMAIN": "所属组织范围id，引用组织范围",
     */
    @JSONField(name = "OWNERDOMAIN")
    private String ownerdomain;

    /**
     *"COUNTRYORREGION": "国家或地区，引用国家地区字典",
     */
    @JSONField(name = "COUNTRYORREGION")
    private String countryorregion;

    /**
     *"DEFAULTCURRENCYID": "默认交易币种，引用币种",
     */
    @JSONField(name = "DEFAULTCURRENCYID")
    private String defaultcurrencyid;

    /**
     *"SUPERIORPARTNER": "上级往来单位，引用往来单位",
     */
    @JSONField(name = "SUPERIORPARTNER")
    private String superiorpartner;

    /**
     *"INDUSTRY": "行业，引用标准代码",
     */
    @JSONField(name = "INDUSTRY")
    private String industry;

    /**
     *"SHORTNAME": "简称",
     */
    @JSONField(name = "SHORTNAME")
    private String shortname;

    /**
     *"COMPANYORPERSON": "公私性质，0单位1个人",
     */
    @JSONField(name = "COMPANYORPERSON")
    private String companyorperson;

    /**
     *"ISCUSTOMER": "是否客户，0否1是",
     */
    @JSONField(name = "ISCUSTOMER")
    private String iscustomer;

    /**
     *"TYPEOFCLIENT": "客户类别，引用往来单位类别",
     */
    @JSONField(name = "TYPEOFCLIENT")
    private String typeofclient;

    /**
     *"REGIONOFCLIENT": "客户地区，引用往来单位地区",
     */
    @JSONField(name = "REGIONOFCLIENT")
    private String regionofclient;

    /**
    *"ISVENDER": "是否供应商，0否1是",
    * */
    @JSONField(name = "ISVENDER")
    private String  isvender;

    /**
     *"TYPEOFSUPPIER": "供应商类别，引用往来单位类别",
    * */
    @JSONField(name = "TYPEOFSUPPIER")
    private String  typeofsuppier;

    /**
    * "REGIONOFSUPPIER": "供应商地区id，引用往来单位地区",
    * */
    @JSONField(name = "REGIONOFSUPPIER")
    private String  regionofsuppier;

    /**
    * "ISOTHER": "是否其他，0否1是",
    * */
    @JSONField(name = "ISOTHER")
    private String  isother;

    /**
    *"AREA": "往来单位地区，引用往来单位地区",
    * */
    @JSONField(name = "AREA")
    private String  area;

    /**
    *"INTERIORCOMPANY": "是否内部单位，0否1是",
    * */
    @JSONField(name = "INTERIORCOMPANY")
    private String  interiorcompany;

    /**
    *"INTERIORADMINORG": "内部单位行政组织，引用行政组织",
    * */
    @JSONField(name = "INTERIORADMINORG")
    private String  interioradminorg;

    /**
    *"INTERIORACCOUNTINGORG": "内部单位核算组织，引用核算组织",
    * */
    @JSONField(name = "INTERIORACCOUNTINGORG")
    private String  interioraccountingorg;

    /**
    *"ORGANIZATIONCODE": "社会信用代码",
    * */
    @JSONField(name = "ORGANIZATIONCODE")
    private String  organizationcode;

    /**
    *"REPRESENTATIVE": "法人代表",
    * */
    @JSONField(name = "REPRESENTATIVE")
    private String  representative;

    /**
    *"REGISTEREDCAPITAL": "注册资金",
    * */
    @JSONField(name = "REGISTEREDCAPITAL")
    private String  registeredcapital;

    /**
    * "EMAIL": "电子邮箱",
    * */
    @JSONField(name = "EMAIL")
    private String  email;

    /**
    *"COMPANYWEBSITE": "主页",
    * */
    @JSONField(name = "COMPANYWEBSITE")
    private String  companywebsite;

    /**
    * "TAXPAYER": "纳税人名称",
    * */
    @JSONField(name = "TAXPAYER")
    private String  taxpayer;

    /**
    *"TYPEOFTAXPAYER": "纳税人类型，0一般纳税人1小规模纳税人2其他",
    * */
    @JSONField(name = "TYPEOFTAXPAYER")
    private String  typeoftaxpayer;

    /**
    * "TELFORINVOICE": "收票手机号",
    * */
    @JSONField(name = "TELFORINVOICE")
    private String  telforinvoice;

    /**
    *"REMARK": "备注",
    * */
    @JSONField(name = "REMARK")
    private String  remark;

    /**
    *"SECLEVELID": "密级，引用密级"
    * */
    @JSONField(name = "SECLEVELID")
    private String  seclevelid;


    /**
     *"PLAINTEXT1": "文本自定义项1，ERP供应商代码"
     * */
    @JSONField(name = "TAXIDNUMBER")
    private String  taxIdNumber;


    /**
     *"PLAINTEXT1": "文本自定义项1，ERP供应商代码"
     * */
    @JSONField(name = "PLAINTEXT1")
    private String  plaintext1;

    /**
     *"PLAINTEXT2": "文本自定义项2，ERP客户代码"
     * */
    @JSONField(name = "PLAINTEXT2")
    private String  plaintext2;

    /**
     *"PLAINTEXT3": "文本自定义项3"
     * */
    @JSONField(name = "PLAINTEXT3")
    private String  plaintext3;

    /**
     *"PLAINTEXT4": "文本自定义项4"
     * */
    @JSONField(name = "PLAINTEXT4")
    private String  plaintext4;

    /**
     *"PLAINTEXT5": "文本自定义项5"
     * */
    @JSONField(name = "PLAINTEXT5")
    private String  plaintext5;

    /**
     *"PLAINTEXT5": "合作伙伴编码"
     * */
    @JSONField(name = "REFERID1")
    private String  referid1;

    /**
     *"REFERID2": "合作伙伴省份"
     * */
    @JSONField(name = "REFERID2")
    private String  referid2;

    /**
     *"REFERID3": "合作伙伴城市"
     * */
    @JSONField(name = "REFERID3")
    private String  referid3;

    @JSONField(name = "STATE_ISENABLED")
    private String stateIsenable;

    @JSONField(name = "NAME$LANGUAGE$")
    private String nameLanguages;

    @JSONField(name = "NAME_CHS")
    private String nameChs;

    @JSONField(name = "REGISTEREDTIME")
    private String REGISTEREDTIME;

    @JSONField(name = "ENABLEESIGN")
    private String ENABLEESIGN;

    /**
     * 企业规模内码
     */
    @JSONField(name = "REFERID5")
    private String REFERID5;

    /**
     * 企业规模
     */
    @JSONField(name = "UNITNATURE")
    private String UNITNATURE;

    /**
     * 所属集团
     */
    @JSONField(name = "EXTC_ZDECTXT1")
    private String EXTC_ZDECTXT1;

    /**
     * 行业大类编码
     */
    @JSONField(name = "EXTC_ZDECTXT2")
    private String EXTC_ZDECTXT2;

    /**
     * 行业大类名称
     */
    @JSONField(name = "EXTC_ZDECTXT3")
    private String EXTC_ZDECTXT3;

    /**
     * 行业中类编码
     */
    @JSONField(name = "EXTC_ZDECTXT4")
    private String EXTC_ZDECTXT4;

    /**
     * 行业中类名称
     */
    @JSONField(name = "EXTC_ZDECTXT5")
    private String EXTC_ZDECTXT5;

//    /**
//     * 银行账号币种
//     */
//    @JSONField(name = "UNITNATURE")
//    private String UNITNATURE;


    @Override
    public String toString() {
        return "PartnerDTO{" +
                "id='" + id + '\'' +
                ", code='" + code + '\'' +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", domaintype='" + domaintype + '\'' +
                ", ownerorg='" + ownerorg + '\'' +
                ", ownerdomain='" + ownerdomain + '\'' +
                ", countryorregion='" + countryorregion + '\'' +
                ", defaultcurrencyid='" + defaultcurrencyid + '\'' +
                ", superiorpartner='" + superiorpartner + '\'' +
                ", industry='" + industry + '\'' +
                ", shortname='" + shortname + '\'' +
                ", companyorperson='" + companyorperson + '\'' +
                ", iscustomer='" + iscustomer + '\'' +
                ", typeofclient='" + typeofclient + '\'' +
                ", regionofclient='" + regionofclient + '\'' +
                ", isvender='" + isvender + '\'' +
                ", typeofsuppier='" + typeofsuppier + '\'' +
                ", regionofsuppier='" + regionofsuppier + '\'' +
                ", isother='" + isother + '\'' +
                ", area='" + area + '\'' +
                ", interiorcompany='" + interiorcompany + '\'' +
                ", interioradminorg='" + interioradminorg + '\'' +
                ", interioraccountingorg='" + interioraccountingorg + '\'' +
                ", organizationcode='" + organizationcode + '\'' +
                ", representative='" + representative + '\'' +
                ", registeredcapital='" + registeredcapital + '\'' +
                ", email='" + email + '\'' +
                ", companywebsite='" + companywebsite + '\'' +
                ", taxpayer='" + taxpayer + '\'' +
                ", typeoftaxpayer='" + typeoftaxpayer + '\'' +
                ", telforinvoice='" + telforinvoice + '\'' +
                ", remark='" + remark + '\'' +
                ", seclevelid='" + seclevelid + '\'' +
                ", plaintext1='" + plaintext1 + '\'' +
                ", plaintext2='" + plaintext2 + '\'' +
                ", plaintext3='" + plaintext3 + '\'' +
                ", plaintext4='" + plaintext4 + '\'' +
                ", plaintext5='" + plaintext5 + '\'' +
                ", referid1='" + referid1 + '\'' +
                ", referid2='" + referid2 + '\'' +
                ", referid3='" + referid3 + '\'' +
                ", REGISTEREDTIME='" + REGISTEREDTIME + '\'' +
                ", stateIsenable='" + stateIsenable + '\'' +
                ", REFERID5='" + REFERID5 + '\'' +
                ", UNITNATURE='" + UNITNATURE + '\'' +
                ", EXTC_ZDECTXT1='" + EXTC_ZDECTXT1 + '\'' +
                ", EXTC_ZDECTXT2='" + EXTC_ZDECTXT2 + '\'' +
                ", EXTC_ZDECTXT3='" + EXTC_ZDECTXT3 + '\'' +
                ", EXTC_ZDECTXT4='" + EXTC_ZDECTXT4 + '\'' +
                ", EXTC_ZDECTXT5='" + EXTC_ZDECTXT5 + '\'' +
                '}';
    }

}



