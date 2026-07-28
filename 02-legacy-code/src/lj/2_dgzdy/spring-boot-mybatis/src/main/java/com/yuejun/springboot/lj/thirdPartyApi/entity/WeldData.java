package com.yuejun.springboot.lj.thirdPartyApi.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2025/9/11$
 * @see
 */
@Data
public class WeldData {
    //焊缝数量
    private BigDecimal weldCount;
    //合格焊缝数量
    private BigDecimal weldCountQualified;
    //不合格焊缝数量
    private BigDecimal weldCountUnqualified;
    //未检查焊缝数量
    private BigDecimal weldCountUnInspected;
}
