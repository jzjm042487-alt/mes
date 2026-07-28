package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.contract;

import lombok.Data;

/**
 * 下载合同请求参数
 * @author pjw
 */
@Data
public class DownloadContractReq {

    /**
     * 结算审批主表ID
     */
    private String approveId;

    /**
     * 下载类型 1-单个 2-批量
     */
    private Integer type;

}
