package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationPlan106New.entity;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @date 2025/2/6$
 * @see
 */
@Data
public class MaterialPreparationDetail implements Serializable {
    private String id;
    private String momJobNumber;
    /**
     * 部件号
     */
    private String momPartsDrawingNumber;
    private String momComponentDrawNo;//零件图号
    private String momComponentNo;//零件序号
    private String momComponentName;//零件名称
    private String momCompCode;//零件编号
    private String momCuttingSize;//下料尺寸
    private BigDecimal momDesignQuantity;//设计数量
    private String momInventory;//库存量
    private String momMaterial;//材质
    private String momMatter;//物料
    private String momNetDemand;//净需求
    private String momOutsideDiameter;//外径
    private BigDecimal momPlannedQuantity;//已计划量
    private String momProcessRoute;//工艺路线
    private String momWallThickness;//壁厚
    private BigDecimal momPlanQuantity;//计划数
    private String momProcedureName;//下料方式
    private String momComponentId;//零件清单id
    private String momBatchOrderId;//分批订单id
    private String momPlanTime;//计划时间
    private String momNotes;//备注
    private String momMaterialId;//物料id
    private List<Process> processList;//工序
    //工序短名
    private String momShortName;
    private String momLength;
    private String momWidth;
    private String momWeight;
    private String momThickness;
    private String momMaterialType;
    private String momXFStatus;//下发状态
    private String momSpecification;//规格
    private BigDecimal momCompletedQty;//完成数量
    private String momPartOrderIds;//部件订单ids
    private String momComponentType;//零件类别
    private String momType;
}
