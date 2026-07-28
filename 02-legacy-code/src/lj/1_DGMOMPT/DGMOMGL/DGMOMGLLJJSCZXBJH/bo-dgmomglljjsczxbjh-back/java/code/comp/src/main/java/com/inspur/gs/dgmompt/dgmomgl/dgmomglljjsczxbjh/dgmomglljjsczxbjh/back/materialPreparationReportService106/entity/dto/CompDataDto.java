package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationReportService106.entity.dto;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationReportService106.entity.CompData;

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
    private String stocckComment;//备料备注
    private String machiningComment;//机加备注
    private String momComponentOrderId;//零件订单id
}
