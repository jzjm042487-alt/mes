package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.resp.contract;

import lombok.Data;

@Data
public class ApproveInfoVO {

    /**
     * 合同ID
     */
    private String contractId;

    /**
     * 创建合同响应
     */
    private String createResponse;

    /**
     * 签署人参数
     */
    private String signersParam;

    /**
     * 签署人
     */
    private String signers;
}
