package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.resp.signet;

import java.util.List;

/**
 * @author pjw
 * @date 2023/8/17/0017
 */
public class AuthSealResp {

    private List<AuthSealVO> authSealVOList;


    public List<AuthSealVO> getAuthSealVOList() {
        return authSealVOList;
    }

    public void setAuthSealVOList(List<AuthSealVO> authSealVOList) {
        this.authSealVOList = authSealVOList;
    }
}
