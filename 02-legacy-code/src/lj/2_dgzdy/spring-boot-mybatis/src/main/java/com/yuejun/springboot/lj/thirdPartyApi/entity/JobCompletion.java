package com.yuejun.springboot.lj.thirdPartyApi.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @DESC
 * @date 2026/4/14$
 * @see
 */
@Data
public class JobCompletion {
    private String momJobNumber;
    private String momProjectName;
    private String momProjectPlan;
    private BigDecimal finishedRatio;
    private BigDecimal completedRatio;
}
