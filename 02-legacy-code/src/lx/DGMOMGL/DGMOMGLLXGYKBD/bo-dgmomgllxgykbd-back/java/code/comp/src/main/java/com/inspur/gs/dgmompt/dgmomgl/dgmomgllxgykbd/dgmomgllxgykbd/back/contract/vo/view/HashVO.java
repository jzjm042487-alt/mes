package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.view;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.serializer.ToStringSerializer;
import lombok.Data;

/**
 * @author pjw
 */
@Data
public class HashVO {

    private String hash;

    private String intermediateData;

    private String signedHash;

    /**
     * 签署人ID（添加签署人接口返回）（使用String避免大数字精度丢失）
     */
    private String signerId;

    /**
     * 文档ID（使用String避免大数字精度丢失）
     */
    private String docId;

    /**
     * 合同id（使用String避免大数字精度丢失）
     */
    private String contractId;

}
