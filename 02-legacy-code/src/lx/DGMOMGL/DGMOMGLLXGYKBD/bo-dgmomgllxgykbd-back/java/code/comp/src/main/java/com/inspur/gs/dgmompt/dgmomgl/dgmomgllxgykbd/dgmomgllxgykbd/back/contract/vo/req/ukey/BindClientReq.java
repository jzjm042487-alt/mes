package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.ukey;

import lombok.Getter;
import lombok.Setter;

/**
 * 绑定客户端请求
 * @author pjw
 */
@Setter
@Getter
public class BindClientReq {

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 企业ID
     */
    private String enterpriseId;

    /**
     * 证书类型
     */
    private Integer certType;

    /**
     * 公钥
     */
    private String publicKey;

    /**
     * 结算审批主表ID
     */
    private String approveId;

    /**
     * 签署人ID
     */
    private String signerId;

    /**
     * 签章ID
     */
    private String autographId;

    /**
     * 操作(0:绑定；1:解绑)
     */
    private Integer operation;

    /**
     * 工厂编码
     */
    private String factoryCode;

}
