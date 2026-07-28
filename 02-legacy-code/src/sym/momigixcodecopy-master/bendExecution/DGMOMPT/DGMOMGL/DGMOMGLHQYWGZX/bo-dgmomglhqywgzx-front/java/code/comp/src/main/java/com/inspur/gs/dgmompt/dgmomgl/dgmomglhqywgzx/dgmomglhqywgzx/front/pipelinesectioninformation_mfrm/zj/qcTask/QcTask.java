package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.zj.qcTask;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.zj.conver.Association;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.zj.conver.TypeConversion;
import lombok.Data;

import java.sql.Timestamp;
import java.util.Date;

/**
 * @author guozy
 * @title: QcTask
 * @date 2023年10月28日 10:55
 */
@Data
public class QcTask {
    /**
     * id
     */
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    /**
     * 项目名称
     */
    private String projectName;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partDrawingNumber;
    /**
     * 部件名称
     */
    private String partDrawingName;
    /**
     * 检验标准ID
     */
    private String qcStandardId;
    /**
     * 检验标准名称
     */
    private String qcStandardName;
    /**
     * 质检表单ID
     */
    private String qcFormTemplateId;
    /**
     * 质检表单名称
     */
    private String qcFormTemplateName;
    /**
     * 派工单报工时间
     */
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date reportTime;
    /**
     * 派工单ID
     */
//    @TypeConversion(association = @Association(associationBe = false,propertyName = "dispatchOrderId"))
    @TypeConversion(association = @Association(propertyName = "dispatchOrderId"))
    @Association
    private String dispatchOrderId;
    /**
     * 母材零件图号
     */
    private String pDrawingNumber;
    /**
     * 子材零件图号
     */
    private String sDrawinglNumber;
    /**
     * 母材零件名称
     */
    private String pDrawingName;
    /**
     * 子材零件名称
     */
    private String sDrawingName;
    /**
     * 普通质检点类型
     */
    private String qcPointTypeName;
    /**
     * 任务状态(任务状态-0:待报检,1:已报检,2:已派工,3:录入已完工,4:评片已完工)
     */
    private String taskStatus;
    /**
     * 质检任务类型(1:焊缝质检任务;2:普通质检任务)
     */
    private String qcTaskType;
}
