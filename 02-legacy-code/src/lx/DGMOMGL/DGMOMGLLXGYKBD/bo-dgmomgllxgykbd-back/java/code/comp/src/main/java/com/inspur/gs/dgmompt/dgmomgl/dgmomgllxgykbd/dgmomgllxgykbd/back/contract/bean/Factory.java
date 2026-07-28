package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.bean;

import lombok.Data;

/**
 * 工厂表实体类
 */
@Data
public class Factory {
    /**
     * 主键ID
     */
    private String id;
    /**
     * 工厂ID
     */
    private String factoryId;
    /**
     * MOM工厂编码
     */
    private String momFactoryCode;
    /**
     * MOM工厂名称
     */
    private String momFactoryNameChs;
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
     * 企业标识
     */
    private String enterpriseId;
    /**
     * 统一社会信用代码
     */
    private String socialCode;
    /**
     * 电子印章
     */
    private String electronicSeal;
    /**
     * 认证类型:1法定代表人手机号验证,2企业打款认证
     */
    private String authType;
    /**
     * 认证结果:0未认证,1已认证
     */
    private String authResult;
}
