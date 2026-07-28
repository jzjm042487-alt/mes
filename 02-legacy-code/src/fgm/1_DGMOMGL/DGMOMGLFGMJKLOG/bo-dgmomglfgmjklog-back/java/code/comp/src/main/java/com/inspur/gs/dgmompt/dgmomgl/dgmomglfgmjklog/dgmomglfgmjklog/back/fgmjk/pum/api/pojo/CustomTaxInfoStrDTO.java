package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.pojo;
import com.fasterxml.jackson.annotation.JsonProperty;


/**
 * @author: Park
 * @date: 2021/11/24 20:13 下午
 * @description: 往来单位客户
 */
public class CustomTaxInfoStrDTO {

    public String getDefaultFieldId() {
        return defaultFieldId;
    }

    public void setDefaultFieldId(String defaultFieldId) {
        this.defaultFieldId = defaultFieldId;
    }

    public String getDefaultFieldVERSION() {
        return defaultFieldVERSION;
    }

    public void setDefaultFieldVERSION(String defaultFieldVERSION) {
        this.defaultFieldVERSION = defaultFieldVERSION;
    }

    public String getDefaultFieldSTATUS() {
        return defaultFieldSTATUS;
    }

    public void setDefaultFieldSTATUS(String defaultFieldSTATUS) {
        this.defaultFieldSTATUS = defaultFieldSTATUS;
    }

    public String getDefaultFieldMAINID() {
        return defaultFieldMAINID;
    }

    public void setDefaultFieldMAINID(String defaultFieldMAINID) {
        this.defaultFieldMAINID = defaultFieldMAINID;
    }

    public String getC_COMPANY_NAME() {
        return C_COMPANY_NAME;
    }

    public void setC_COMPANY_NAME(String c_COMPANY_NAME) {
        C_COMPANY_NAME = c_COMPANY_NAME;
    }

    public String getC_COMPANY_CODE() {
        return C_COMPANY_CODE;
    }

    public void setC_COMPANY_CODE(String c_COMPANY_CODE) {
        C_COMPANY_CODE = c_COMPANY_CODE;
    }

    public String getC_NSR_TYPE() {
        return C_NSR_TYPE;
    }

    public void setC_NSR_TYPE(String c_NSR_TYPE) {
        C_NSR_TYPE = c_NSR_TYPE;
    }

    public String getC_TEL_NUM() {
        return C_TEL_NUM;
    }

    public void setC_TEL_NUM(String c_TEL_NUM) {
        C_TEL_NUM = c_TEL_NUM;
    }

    public String getC_BANK_ACCOUNT() {
        return C_BANK_ACCOUNT;
    }

    public void setC_BANK_ACCOUNT(String c_BANK_ACCOUNT) {
        C_BANK_ACCOUNT = c_BANK_ACCOUNT;
    }

    public String getC_PAR_TYPE() {
        return C_PAR_TYPE;
    }

    public void setC_PAR_TYPE(String c_PAR_TYPE) {
        C_PAR_TYPE = c_PAR_TYPE;
    }

    public String getC_BANK_NAME() {
        return C_BANK_NAME;
    }

    public void setC_BANK_NAME(String c_BANK_NAME) {
        C_BANK_NAME = c_BANK_NAME;
    }

    public String getC_KP_ADDRESS() {
        return C_KP_ADDRESS;
    }

    public void setC_KP_ADDRESS(String c_KP_ADDRESS) {
        C_KP_ADDRESS = c_KP_ADDRESS;
    }

    public String getC_PAR_ID() {
        return C_PAR_ID;
    }

    public void setC_PAR_ID(String c_PAR_ID) {
        C_PAR_ID = c_PAR_ID;
    }

    /**
     * 默认字段-分发记录唯一标识
     */
    @JsonProperty(value = "_ID")
    private String defaultFieldId;

    /**
     * 默认字段-版本
     */
    @JsonProperty(value = "_VERSION")
    private String defaultFieldVERSION;

    /**
     * 默认字段-状态
     */
    @JsonProperty(value = "_STATUS")
    private String defaultFieldSTATUS;

    /**
     * 默认字段-主表ID
     */
    @JsonProperty(value = "_MAINID")
    private String defaultFieldMAINID;

    /**
     * 企业名称
     */
    @JsonProperty(value = "C_COMPANY_NAME")
    private String C_COMPANY_NAME;

    /**
     * 企业税人识别号
     */
    @JsonProperty(value = "C_COMPANY_CODE")
    private String C_COMPANY_CODE;

    /**
     * 纳税人类型
     */
    @JsonProperty(value = "C_NSR_TYPE")
    private String C_NSR_TYPE;

    /**
     * 电话号码
     */
    @JsonProperty(value = "C_TEL_NUM")
    private String C_TEL_NUM;

    /**
     * 银行账户
     */
    @JsonProperty(value = "C_BANK_ACCOUNT")
    private String C_BANK_ACCOUNT;

    /**
     * 合作伙伴信息-组织机构类型
     */
    @JsonProperty(value = "C_PAR_TYPE")
    private String C_PAR_TYPE;

    /**
     * 开户银行名称
     */
    @JsonProperty(value = "C_BANK_NAME")
    private String C_BANK_NAME;

    /**
     * 开票地址
     */
    @JsonProperty(value = "C_KP_ADDRESS")
    private String C_KP_ADDRESS;

    /**
     * 合作伙伴编码
     */
    @JsonProperty(value = "C_PAR_ID")
    private String C_PAR_ID;

    @Override
    public String toString() {
        return "CustomTaxInfoStrDTO{" +
                "defaultFieldId='" + defaultFieldId + '\'' +
                ", defaultFieldVERSION='" + defaultFieldVERSION + '\'' +
                ", defaultFieldSTATUS='" + defaultFieldSTATUS + '\'' +
                ", defaultFieldMAINID='" + defaultFieldMAINID + '\'' +
                ", C_COMPANY_NAME='" + C_COMPANY_NAME + '\'' +
                ", C_COMPANY_CODE='" + C_COMPANY_CODE + '\'' +
                ", C_NSR_TYPE='" + C_NSR_TYPE + '\'' +
                ", C_TEL_NUM='" + C_TEL_NUM + '\'' +
                ", C_BANK_ACCOUNT='" + C_BANK_ACCOUNT + '\'' +
                ", C_PAR_TYPE='" + C_PAR_TYPE + '\'' +
                ", C_BANK_NAME='" + C_BANK_NAME + '\'' +
                ", C_KP_ADDRESS='" + C_KP_ADDRESS + '\'' +
                ", C_PAR_ID='" + C_PAR_ID + '\'' +
                '}';
    }
}
