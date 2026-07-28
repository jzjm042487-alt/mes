package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.entity;

import lombok.Data;

/**
 * @author LJ
 * @date 2025/1/7$
 * @see
 */
@Data
public class InspectionReport {
    private String taskId;//任务ID
    private String jobNumber;//工号
    private String partsDrawingNumber;//部件图号
    private String taskName;//任务名称
    private String taskTime;//任务生成时间
    private String reporter;// 报工人
    private String reportTime;//报工时间
    private String taskStatus;//巡检状态
    private String qualified;//结论
    private String itemGrouping;//项次分组
    private String inspectionContent;//巡检内容
    private String inspectionFrequency;//巡检频次
    private String templateName;// 模板名称
    private String electronicSignature;//电子签名
    private String isInspectionItems;//有无检查项次
    private String handlingSituation;//跟踪处理情况
}
