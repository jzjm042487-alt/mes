package com.yuejun.springboot.lj.vo;

import com.yuejun.springboot.lj.entity.ElbowPlanDetail;
import com.yuejun.springboot.lj.turnOverOutboundTask.entity.MaterialsData;

import java.util.List;

/**
 * @author LJ
 * @date 2023/10/17$
 * @see
 */
public class SaveElbowPlanVo {
    private List<ElbowPlanDetail> elbowPlanDetails;

    public List<ElbowPlanDetail> getElbowPlanDetails() {
        return elbowPlanDetails;
    }

    public void setElbowPlanDetails(List<ElbowPlanDetail> elbowPlanDetails) {
        this.elbowPlanDetails = elbowPlanDetails;
    }
}
