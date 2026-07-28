package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.signet;

import lombok.Data;

/**
 * 通过文件创建印章请求（MultipartBody格式）
 */
@Data
public class CreateSealMultipartReq {

    /**
     * 注册用户ID
     */
    private String userId;

    /**
     * 企业ID
     */
    private String enterpriseId;

    /**
     * 印章名称
     */
    private String sealName;
}
