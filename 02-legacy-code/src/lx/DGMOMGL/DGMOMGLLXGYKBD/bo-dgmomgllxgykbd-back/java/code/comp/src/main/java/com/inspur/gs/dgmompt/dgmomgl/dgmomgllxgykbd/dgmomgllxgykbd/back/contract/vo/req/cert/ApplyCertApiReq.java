package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.cert;


import lombok.Getter;
import lombok.Setter;

/**
 * @author pjw
 */
@Setter
@Getter
public class ApplyCertApiReq  {

    /**
     * 用户唯一标识
     */
    private String userId;

    /**
     * 企业唯一标识
     */
    private String enterpriseId;

    /**
     * 证书类型
     */
    private Integer certType;

    /**
     * 协议流水号 --法定代表人跟个人都使用个人协议流水号
     */
    private String orderNumber;

}
