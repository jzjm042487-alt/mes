package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

/**
 * @author guozy
 * @title: DispatchOrder
 * @date 2023年11月10日 10:43
 */
@Data
public class DispatchOrderEdit  {
    /**
     * id
     */
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    /**
     * 派工单生产状态(0:未开工,1:已开工,2:已完工,11:已暂停)
     */
    private String productionStatus;
    /**
     * 质检点类型
     *
     */
    private String qcPointType;
    /**
     * 工序名称
     */
    private String processName;
    /**
     * 工序编码
     */
    private String processNo;
    /**
     * 工序内容
     */
    private String processContent;
    /**
     * 工序序号
     */
    private String processSerialNumber;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 零件名称
     */
    private String componentDrawingName;
    /**
     * 普通质检表单ID
     */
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
    /**
     * 104质检报工状态(0:未检查,1:检查中,2:检查完成)
     */
    private String qcTaskStatus;
    /**
     * 104质检当前报工人(多个userId逗号隔开)
     */
    private String qcCurrentUsers;
    /**
     * 材质
     */
    private String mrl;
    /**
     * 壁厚
     */
    private String wallthick;
    /**
     * 直径
     */
    private String diameter;
    /**
     * qty
     */
    private Integer qty;
    /**
     * 已报工数量
     */
    private BigDecimal finishedNum;
    /**
     * 单件工时
     */
    private BigDecimal singleManHour;
    /**
     * 准结工时
     */
    private BigDecimal quasiManHour;
    /**
     * 合计工时
     */
    private BigDecimal baseTotalManHour;
    /**
     * 计划开始时间
     */
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date beginDate;
    /**
     * 计划结束时间
     */
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date endDate;
}
