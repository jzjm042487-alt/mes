package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.enterprise;


import lombok.Getter;
import lombok.Setter;

/**
 * 企业信息VO
 * @author pjw
 * @date 2022/4/29/0029
 */
@Setter
@Getter
public class UpdateOrgApiReq  {

    /**
     * 企业id
     */
    private String enterpriseId;

    /**
     * 企业名称
     */
    private String orgName;

    /**
     * 企业标签
     */
    private String enterpriseLabel;

    /**
     * 工厂ID
     */
    private String factoryId;

    /**
     * 组织机构代码
     */
    private String unitCode;

    /**
     * 工商注册号
     */
    private String registeredNo;

    /**
     * 法定代表人姓名
     */
    private String legalPersonName;

    /**
     * 法定代表人身份证号
     */
    private String legalIdCardNum;

    /**
     * 法定代表人手机号
     */
    private String legalPhone;

    /**
     * 统一社会信用代码
     */
    private String socialCode;

    /**
     * 电子印章
     */
    private String electronicSeal;
    /**
     * 操作用户id
     */
    private String mainUserId;

}
