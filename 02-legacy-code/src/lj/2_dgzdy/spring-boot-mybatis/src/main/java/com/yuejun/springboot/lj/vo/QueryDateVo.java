package com.yuejun.springboot.lj.vo;

import com.yuejun.springboot.lj.entity.TubePanelsMainData;

/**
 * @author LJ
 * @date 2023/10/12$
 * @see
 */
public class QueryDateVo {
    private String status;
    private TubePanelsMainData tubePanelsMainData;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public TubePanelsMainData getTubePanelsMainData() {
        return tubePanelsMainData;
    }

    public void setTubePanelsMainData(TubePanelsMainData tubePanelsMainData) {
        this.tubePanelsMainData = tubePanelsMainData;
    }
}
