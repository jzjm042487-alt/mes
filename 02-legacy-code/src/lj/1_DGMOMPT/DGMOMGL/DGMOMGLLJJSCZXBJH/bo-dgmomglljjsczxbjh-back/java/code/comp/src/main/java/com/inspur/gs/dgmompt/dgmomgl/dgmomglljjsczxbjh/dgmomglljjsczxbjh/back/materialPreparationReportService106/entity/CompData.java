package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationReportService106.entity;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationPlan106New.entity.Process;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @date 2025/3/19$
 * @see
 */
@Data
public class CompData {
    private String id;//备料计划id
    private String momComponentNo;//零件序号
    private String momComponentDrawNo;//零件图号
    private String momComponentName;//零件名称
    private String momMaterialId;//物料id
    /**
     * 尺寸
     */
    private String momComponentSize;
    private BigDecimal momPlannedQuantity;//计划数量
    private BigDecimal momCompleteQuantity;//完成数量
    private String momPlanTime;//计划时间
    private List<Process> process;
    private String momJobNumber;//工号
    private String momPartsDrawingNumber;//部件图号
    private String momMaterial;//材质
    private String momSpecification;//规格
    private String momNotes;//备注
    /**
     * 本次报工量
     */
    private BigDecimal reportQuantity;
    /**
     * 是否完成
     */
    private String momIsCompleted;
    private String momPartOrderIds;//部件订单ids
}
