package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.capacitycalculationprocesscomparison.vo;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.capacitycalculationprocesscomparison.entity.dto.ComparisonDto;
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
