package com.yuejun.springboot.lj.thirdPartyApi.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2025/5/21$
 * @see
 */
@Data
public class MaterialData {
    private String weldingConsumableNumber;
    private String specification;
    private BigDecimal weight;
}
