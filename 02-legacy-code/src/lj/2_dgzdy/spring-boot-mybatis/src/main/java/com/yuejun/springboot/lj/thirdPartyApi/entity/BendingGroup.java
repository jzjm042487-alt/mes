package com.yuejun.springboot.lj.thirdPartyApi.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2025/4/28$
 * @see
 */
@Data
public class BendingGroup {
    private String bendingRadius;
    private BigDecimal bentPipesNumber;
    private BigDecimal elbowsNumber;
}
