package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.resp.enterprise;

import lombok.Getter;
import lombok.Setter;

/**
 * 查询企业响应
 */
@Setter
@Getter
public class QueryEnterpriseResp {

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
     * 认证结果:0未认证,1已认证
     */
    private String authResult;

    /**
     * 统一社会信用代码
     */
    private String socialCode;

    /**
     * 电子印章
     */
    private String electronicSeal;
}
