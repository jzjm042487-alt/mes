package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.contract;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

/**
 * 通过文件创建合同请求
 */
@Data
public class CreateByFileReq {

    /**
     * pdf文件（最大不超过5MB）
     */
    private MultipartFile file;

    /**
     * 合同文档名称
     */
    private String docName;

    /**
     * 合同名称
     */
    private String name;

    /**
     * 创建人用户ID
     */
    private String userId;

    /**
     * 发起方企业ID
     */
    private String enterpriseId;

    /**
     * 结算审批主表ID
     */
    private String approveId;

    /**
     * 签署人数
     */
    private Integer signCount;
}
