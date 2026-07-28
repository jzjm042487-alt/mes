package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.contract;

import lombok.Data;

/**
 * @author hjx
 * @version 1.0
 * @date 2025/12/1
 * @description
 */
@Data
public class ApiGetContractListByBatchNoReq {
    /**
     * 合同批次号
     */
    private String batchNo;

    /**
     * 同步地址
     */
    private String syncUrl;
}
