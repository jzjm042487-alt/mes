package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.entity;

import lombok.Data;

/**
 * @author LJ
 * @date 2025/2/6$
 * @see
 */
@Data
public class MaterialPreparationDetail {
    private String id;
    private String momComponentDrawNo;//零件图号
    private String momComponentName;//零件名称
    private String momComponentNo;//零件序号
    private String momCuttingSize;//下料尺寸
    private String momDesignQuantity;//设计数量
    private String momInventory;//库存量
    private String momMaterial;//材质
    private String momMatter;//物料
    private String momNetDemand;//净需求
    private String momOutsideDiameter;//外径
    private String momPlannedQuantity;//已计划量
    private String momProcessRoute;//工艺路线
    private String momWallThickness;//壁厚
    private String momWeight;//单重
    private String parentId;
    private String momPlanQuantity;//计划数
    private String momProcedureName;//下料方式
    private String momComponentId;//零件清单id
    private String momBatchOrderId;//分批订单id
    private String momComponentOrderId;//零件订单id
    private String momPlanTime;//计划时间
    private String momPartOrderId;//部件订单id
    private String momNotes;//备注
}
