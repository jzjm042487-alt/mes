package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.ukey;

import lombok.Data;

/**
 * 签名值合成请求参数
 * @author pjw
 */
@Data
public class SignByKeyReq {

    /**
     * 结算审批主表ID
     */
    private String approveId;

    /**
     * hash值
     */
    private String hash;

    /**
     * 中间数据
     */
    private String intermediateData;

    /**
     * 签名后的hash值
     */
    private String signedHash;
    /**
     * 签署人ID
     */
    private String signerId;

    /**
     * 工厂编码
     */
    private String factoryCode;

    private String docId;

    /**
     * 合同id
     */
    private String contractId;

}
