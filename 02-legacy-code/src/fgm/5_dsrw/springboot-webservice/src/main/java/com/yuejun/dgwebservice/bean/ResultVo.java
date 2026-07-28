package com.yuejun.dgwebservice.bean;

import java.util.List;

/**
 * @author LJ
 * @date 2023/7/19$
 * @see
 */
public class ResultVo {
    public List<DischargeServiceResult> getResult() {
        return result;
    }

    public void setResult(List<DischargeServiceResult> result) {
        this.result = result;
    }

    private  List<DischargeServiceResult> result;
}
