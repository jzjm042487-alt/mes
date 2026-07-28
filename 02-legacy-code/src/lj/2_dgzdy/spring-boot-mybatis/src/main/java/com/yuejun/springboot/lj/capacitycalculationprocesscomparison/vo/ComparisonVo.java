package com.yuejun.springboot.lj.capacitycalculationprocesscomparison.vo;

import com.yuejun.springboot.lj.capacitycalculationprocesscomparison.entity.dto.ComparisonDto;
import lombok.Data;

import java.util.List;

/**
 * @author LJ
 * @DESC
 * @date 2026/4/8$
 * @see
 */
@Data
public class ComparisonVo {
    private List<ComparisonDto> dtoList;
    private String type;
}
