package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.resp.signet;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;

/**
 * description: 法定代表人章 <br>
 * date: 2023/2/21  <br>
 * author: zss <br>
 * version: 1.0.0 <br>
 */
public class AuthSealVO {

    /**
     * 合同id
     */
    @JsonSerialize(using = ToStringSerializer.class)
    private Long sealId;

    private String toAuthUserId;

    private String toAuthManagerId;
    /**
     * 授权记录id
     */
    @JsonSerialize(using = ToStringSerializer.class)
    private Long authSealId;

    public Long getSealId() {
        return sealId;
    }

    public void setSealId(Long sealId) {
        this.sealId = sealId;
    }

    public String getToAuthUserId() {
        return toAuthUserId;
    }

    public void setToAuthUserId(String toAuthUserId) {
        this.toAuthUserId = toAuthUserId;
    }

    public String getToAuthManagerId() {
        return toAuthManagerId;
    }

    public void setToAuthManagerId(String toAuthManagerId) {
        this.toAuthManagerId = toAuthManagerId;
    }

    public Long getAuthSealId() {
        return authSealId;
    }

    public void setAuthSealId(Long authSealId) {
        this.authSealId = authSealId;
    }

}
