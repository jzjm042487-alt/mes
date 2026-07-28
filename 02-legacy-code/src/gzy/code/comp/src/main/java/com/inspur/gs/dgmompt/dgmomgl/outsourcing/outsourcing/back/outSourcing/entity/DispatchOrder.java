package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.entity;

import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.Query;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: OutSourcingData
 * @projectName code
 * @Description TODO
 * @date 2025年04月26日 11:35
 */
@Data
public class DispatchOrder {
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
    private String partsDrawingNumber;
    /**
     * 部件名称
     */
    private String partsDrawingName;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 零件名称
     */
    private String componentDrawingName;
    /**
     * 主键
     */
    private String id;
    /**
     * 所属车间
     */
    private String MomWorkshopld;
    /**
     * 部件订单ID
     */
    private String partOrderPlanId;

    /**
     * 零件订单分批ID
     */
    private String batchComponentOrderId;
    /**
     * 零件清单ID
     */
    private String componentGid;
    /**
     * 工艺路线明细ID
     */
    private String routingDetailId;
    /**
     * 质检表单ID
     */
    private String qcFormId;
    /**
     * 检验标准ID
     */
    private String inspectionStandardsId;
    /**
     * 批次号
     */
    private String batchNo;
    private String qcPointType;

    /**
     * 计划数量
     */
    @TypeConversion(query = @Query(source = BigDecimal.class, target = Integer.class))
    private Integer qty;
    /**
     * 派工单生产类型 (1手动派工（工艺工序）,2:排料(备料工序)，3:外协，4：外委,5:焊接)
     */
    private String dispatchType;
    /**
     * 派工单生产状态 (0:未开工,1:已开工,2:已完工,11:已暂停)
     */
    private String productionStatus = "0";
    /**
     * 工序名称
     */
    private String processName;
    /**
     * 工序内容
     */
    private String processContent;
    /**
     * 工序编码
     */
    private String processNo;
    /**
     * 工序序号
     */
    private String processSerialNumber;
    private String outsourcingDetailId;
    private BigDecimal baseTotalManHour;
    private BigDecimal singleManHour;
    private BigDecimal quasiManHour;
}
