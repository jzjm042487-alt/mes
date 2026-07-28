package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.compliance;


import lombok.Data;
/**
 * @Author: pengwei
 * @Date: 2025/7/21
 * @Description: 获取合规授权URL请求对象
 */
@Data
public class ComplianceAuthApiReq{
    /**
     * 实名认证流水号
     */
    private String authId;

    /**
     * 授权类型
     */
    private Integer type;

    /**
     * 企业id
     * 当type=2时必填
     */
    private String enterpriseId;

    /**
     * 用户id
     */
    private String userId;

    /**
     * 第三方系统名称
     */
    private String sysName;

    /**
     * 第三方系统唯一标识
     */
    private String sysId;

    /**
     * 成功跳转地址
     */
    private String successLocation;

    /**
     * 失败跳转地址
     */
    private String failLocation;

    /**
     * 异步回调地址
     */
    private String asyncUrl;
}
