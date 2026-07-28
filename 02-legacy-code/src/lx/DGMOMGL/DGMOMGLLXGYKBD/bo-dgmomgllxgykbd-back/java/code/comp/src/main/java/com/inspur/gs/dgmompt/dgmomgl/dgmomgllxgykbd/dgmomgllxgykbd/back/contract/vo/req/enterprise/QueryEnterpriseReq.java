package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.enterprise;

import lombok.Getter;
import lombok.Setter;

/**
 * 查询企业请求
 */
@Setter
@Getter
public class QueryEnterpriseReq {

    /**
     * 每页条数
     */
    private Integer limitlength;

    /**
     * 当前页数
     */
    private Integer startpage;

    /**
     * 企业ID
     */
    private String enterpriseId;

    /**
     * 统一社会信用代码
     */
    private String socialCode;

    /**
     * 认证结果:0未认证,1已认证
     */
    private String authResult;
}
