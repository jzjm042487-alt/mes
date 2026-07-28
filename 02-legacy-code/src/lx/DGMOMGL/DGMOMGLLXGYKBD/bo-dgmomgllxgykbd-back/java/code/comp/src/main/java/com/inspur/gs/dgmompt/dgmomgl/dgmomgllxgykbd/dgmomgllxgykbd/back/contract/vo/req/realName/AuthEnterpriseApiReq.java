package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.realName;

import lombok.Getter;
import lombok.Setter;

/**
 * 企业实名认证请求
 */
@Setter
@Getter
public class AuthEnterpriseApiReq {

    /**
     * 企业ID
     */
    private String enterpriseId;

    /**
     * 意愿认证编号
     */
    private String intentionId;

    /**
     * 法定代表人姓名
     */
    private String legalPersonName;

    /**
     * 法定代表人证件类型
     */
    private String legalIdCardType;

    /**
     * 法定代表人证件号
     */
    private String legalIdCardNum;

    /**
     * 法定代表人手机号
     */
    private String legalPhone;

    /**
     * 银行卡号
     */
    private String bankCard;

    /**
     * 开户行名称
     */
    private String bankName;

    /**
     * 开户行所在省
     */
    private String bankProvince;

    /**
     * 开户行所在市
     */
    private String bankCity;

    /**
     * 开户行支行名称
     */
    private String branchBankName;
}
