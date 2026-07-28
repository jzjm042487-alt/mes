package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.req.signet;

import lombok.Getter;
import lombok.Setter;

/**
 * @author pjw
 * @date 2023/8/17/0017
 */
@Setter
@Getter
public class AuthSealUpdateReq {

    private String enterpriseId;
    private String operationUserId;
    private Long authSealId;

    private String effectiveTime;

    private String expireTime;

}
