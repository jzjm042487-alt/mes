package com.yuejun.springboot.lj.flawDetectionPlan102.vo;

import com.yuejun.springboot.lj.flawDetectionPlan102.entity.FlawDetectionPlanDetail;
import lombok.Data;

import java.util.List;

/**
 * @author LJ
 * @DESC
 * @date 2026/4/13$
 * @see
 */
@Data
public class FlawDetectionPlanVo {
    private List<FlawDetectionPlanDetail> details;
}
