package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.vo;

import lombok.Data;

@Data
public class PartCompDataVo {

    /** 工号 */
    private String momJobNumber;
    /** 零件id */
    private String compId;

    /** 项目名称 */
    private String projectName;

    /** 部件名称 */
    private String momPartsDrawingName;

    /** 部件图号 */
    private String momPartsDrawingNumber;

    /** 零件图号 */
    private String momPartDrawingNumber;

    /** 零件名称 */
    private String momPartName;

    /** 零件序号 */
    private String momPartNumber;

    /** 零件code */
    private String componentDrawingCode;

    /** 工艺路线 */
    private String momProcessRoute;

    /** BOMID */
    private String bomID;

    /** 层级码 */
    private String levelCode;

    /** 生产类型 */
    private String orderType;

    /** 所属车间 */
    private String momWorkshopId;

    /** 材质 */
    private String momMaterialQuality;

    /** 规格 */
    private String momSpecifications;

    /** 计划数量 */
    private String momQty;

    /** 单重 */
    private String momWeight;

    /** 零件类型 */
    private String bomPartType;

    /** 总重量 */
    private String collectWeight;

    /** 设计备注 */
    private String designRemark;

    /** 设计规格 */
    private String designSize;

    /** 材料备注 */
    private String materialRemark;

    /** 材料 */
    private String materielMark;

    /** 材料名称 */
    private String materielName;

    /** 材料规格 */
    private String materielSize;

    /** 工艺序号（对应 BOM 层级） */
    private String processNumber;

    /** 工艺清单ID */
    private String processPartDetailoid;

    /** 工艺备注 */
    private String processRemark;

    /** 工艺路线 */
    private String processRoute;

    /** 下料数量 */
    private String useMaterialNum;

    /** 组件ID（BOM） */
    private String momComponentId;

    /** 组件GID（BOM） */
    private String momComponentGid;

}