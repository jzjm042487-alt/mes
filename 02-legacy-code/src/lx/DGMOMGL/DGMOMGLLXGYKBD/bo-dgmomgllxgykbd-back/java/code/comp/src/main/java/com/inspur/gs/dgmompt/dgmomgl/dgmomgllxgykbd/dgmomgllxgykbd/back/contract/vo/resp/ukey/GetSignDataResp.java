package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.resp.ukey;



import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.contract.vo.view.DocumentHashVO;

import java.util.List;

public class GetSignDataResp {

    private List<DocumentHashVO> ukeyHashList;

    public List<DocumentHashVO> getUkeyHashList() {
        return ukeyHashList;
    }

    public void setUkeyHashList(List<DocumentHashVO> ukeyHashList) {
        this.ukeyHashList = ukeyHashList;
    }
}
