package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.bean;

import lombok.Data;

@Data
public class Person {
    /**
     * 主键ID
     */
    private String id;
    /**
     * 版本号
     */
    private String version;
    /**
     * 用户ID
     */
    private String userId;
    /**
     * 用户名称
     */
    private String displayName;
    /**
     * 证件类型
     */
    private String idCardType;
    /**
     * 证件号码
     */
    private String idCardNum;
    /**
     * 账号类型:1手机号(默认),2账号
     */
    private String type;
    /**
     * 手机号
     */
    private String phone;
    /**
     * 账号
     */
    private String account;
    /**
     * 电子签名
     */
    private String esignature;
    /**
     * 车间ID
     */
    private String workshopId;
    /**
     * 认证类型:1法定代表人手机号验证,2企业打款认证
     */
    private String authType;
    /**
     * 认证结果:0未认证,1已认证
     */
    private String authResult;
    /**
     * 邀请人用户ID
     */
    private String inviteUserId;
    /**
     * 企业ID
     */
    private String enterpriseId;
    /**
     * 数据状态
     */
    private String momdataState;
    /**
     * 作废标记
     */
    private String momlsabandon;
    /**
     * 创建人
     */
    private String momcreateeditCreatedby;
    /**
     * 创建时间
     */
    private String momcreateeditCreatedon;
}
