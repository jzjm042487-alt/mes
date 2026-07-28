package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.BaseCommonEntity;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

/**
 * @author guozy
 * @title: DispatchOrder
 * @date 2023年11月10日 10:43
 */
@Data
public class DispatchOrder extends BaseCommonEntity {
    /**
     * id
     */
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    /**
     * 派工单生产状态(0:未开工,1:已开工,2:已完工,11:已暂停)
     */
    private String productionStatus;
    private String batchNo;
    /**
     * 质检点类型
     *
     */
    private String qcPointType;
    private String processName;
    private String processNo;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 零件名称
     */
    private String componentDrawingName;
    /**
     * 部件订单ID
     */
    private String partOrderPlanId;
    /**
     * 数据所属车间ID
     */
    private String momWorkshopld;
    /**
     * 104质检报工状态(0:未检查,1:检查中,2:检查完成)
     */
    private String qcTaskStatus;

    private String qcFormId;
    /**
     * 检验标准ID
     */
    private String inspectionStandardsId;
    /**
     * 抽检质检表单id
     */
    private String spotQcTemplateId;
    /**
     * 专检质检表单id
     */
    private String specialQcTemplateId;
    /**
     * 自检质检表单id
     */
    private String selfQcTemplateId;
    /**
     * 首检质检表单id
     */
    private String firstQcTemplateId;
    /**
     * 互检质检表单id
     */
    private String mutualQcTemplateId;

}
