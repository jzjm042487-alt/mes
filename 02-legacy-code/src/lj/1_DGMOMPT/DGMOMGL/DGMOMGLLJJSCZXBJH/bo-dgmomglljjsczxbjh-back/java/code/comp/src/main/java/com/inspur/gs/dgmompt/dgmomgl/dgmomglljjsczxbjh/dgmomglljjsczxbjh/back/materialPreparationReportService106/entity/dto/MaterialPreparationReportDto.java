package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationReportService106.entity.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author LJ
 * @date 2025/3/19$
 * @see
 */
@Data
public class MaterialPreparationReportDto {
    private String jId;//计划id
    private String momJobNumber;//工号
    private String momComponentDrawNo;//零件图号
    private String momComponentName;//零件名称
    private String momShortName;//工序短名
    private Date momPlanDate;// 计划时间
    private String momPartsDrawingNumber;//部件图号
    private BigDecimal momPlannedQuantity;//计划数量
    private BigDecimal momCompleteQuantity;//完成数量
    private String status;//状态
}
