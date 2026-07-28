package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyReport106.entity.dto;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyReport106.entity.AssemblyReportData;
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
    private List<AssemblyReportData> assemblyReportData;
    private List<String> userIds;
    /**
     * 本次报工量
     */
    private BigDecimal reportQuantity;
}
