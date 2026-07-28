package com.yuejun.springboot.lj.materialPreparationReportService106.entity.dto;

import com.yuejun.springboot.lj.materialPreparationReportService106.entity.CompData;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @date 2025/3/19$
 * @see
 */
@Data
public class CompDataDto {
    private List<CompData> compDataList;
    private List<String> userIds;
    /**
     * 本次报工量
     */
    private BigDecimal reportQuantity;
}
