package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.ukey;

import lombok.Getter;
import lombok.Setter;

/**
 * 获取待签名原文请求
 * @author pjw
 */
@Setter
@Getter
public class GetSignDataReq {

    /**
     * 结算审批主表ID
     */
    private String approveId;

    /**
     * 公钥
     */
    private String publicKey;

    /**
     * 签署人ID
     */
    private String signerId;

    /**
     * 签章ID
     */
    private String autographId;

    /**
     * 控件ID
     */
    private Long controlsId;

    /**
     * 工厂编码
     */
    private String factoryCode;

}
