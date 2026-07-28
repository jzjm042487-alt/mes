package com.yuejun.springboot.lj.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2025/9/4$
 * @see
 */
@Data
public class LLDData {
    private String id;
    private BigDecimal momRequiredNumber;
    private BigDecimal completeQty;
}
