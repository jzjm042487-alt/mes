package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.rollWeldReport106.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2025/5/13$
 * @see
 */
@Data
public class ComponentReportData {
    private String id;
    private String componentDrawingNumber;//零件图号
    private String seqNo;//零件序号
    private String componentDrawingName;//零件名称
    private String mrl;//材质
    private String plmguige;//规格
    private String momMaterialType;//材质类型
    private String len;//长
    private String width;//宽
    private String wallThick;//厚
    private BigDecimal qty;//计划量
    private BigDecimal teamPlanFinishQty;//已下发量
    //本次下发量
    private BigDecimal currentDispatchNumber;
    //计划时间
    private String planDate;
    private BigDecimal reportQty;//完成量
    //项目名称
    private String momProjectName;
    private String momJobNumber;//工号
    private String momPartsDrawingNumber;//部件号
    private String momProjectPlan;//项目时间
    //部件名称
    private String momPartsDrawingName;
    //是否下发
    private String isDispatch;
    //状态
    private String reportStatus;
    private String pid;
}
