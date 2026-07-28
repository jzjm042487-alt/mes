package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.resp.signet;

import lombok.Getter;
import lombok.Setter;

/**
 * @author hjj
 * @since 2021-11-26 16:56
 */
@Getter
@Setter
public class SealAuthDetailResp {

    private String sealId;

    private String authSealId;

    private Integer status;

    private String userId;

    private String enterpriseId;

    private String effectiveTime;

    private String expireTime;

}
