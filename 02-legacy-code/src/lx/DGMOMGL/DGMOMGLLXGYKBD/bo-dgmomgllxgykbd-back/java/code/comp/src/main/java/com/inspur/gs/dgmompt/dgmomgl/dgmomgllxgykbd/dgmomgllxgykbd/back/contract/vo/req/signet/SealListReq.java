package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.signet;

import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.PageReq;
import lombok.Getter;
import lombok.Setter;

/**
 * @author pjw
 * @date 2023/8/17/0017
 */
@Setter
@Getter
public class SealListReq extends PageReq {

    private String enterpriseId;
    private String userId;
    private Long id;
    private String name;
    private Boolean requiredBase64;
    private Boolean requiredAuthorizer;

    /**
     * 是否需要返回pngBase64:false否、true是
     * @default false
     */
    private Boolean requiredPngBase64 = false;

}
