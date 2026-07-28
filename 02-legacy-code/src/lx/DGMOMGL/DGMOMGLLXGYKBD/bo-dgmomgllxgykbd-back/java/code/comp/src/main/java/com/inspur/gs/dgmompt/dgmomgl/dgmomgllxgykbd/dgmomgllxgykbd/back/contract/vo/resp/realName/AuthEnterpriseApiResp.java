package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.resp.realName;

/**
 * 企业实名认证响应
 */
public class AuthEnterpriseApiResp {

    /**
     * 意愿编号
     */
    private String intentionId;

    /**
     * 认证状态
     */
    private String authStatus;

    public String getIntentionId() {
        return intentionId;
    }

    public void setIntentionId(String intentionId) {
        this.intentionId = intentionId;
    }

    public String getAuthStatus() {
        return authStatus;
    }

    public void setAuthStatus(String authStatus) {
        this.authStatus = authStatus;
    }
}
