package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.person;

import lombok.Data;

/**
 * 用户查询请求 VO
 */
@Data
public class QueryPersonReq {
    /**
     * 每页条数
     */
    private Integer limitlength;
    /**
     * 当前页数
     */
    private Integer startpage;
    /**
     * 用户名称
     */
    private String displayName;
    /**
     * 证件号码
     */
    private String idCardNum;
    /**
     * 手机号
     */
    private String phone;
    /**
     * 账号
     */
    private String account;
}
