package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.entity;

import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.Query;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 派工单列表
 *
 * @author guozy
 * @title: DispatchOrder
 * @date 2023年07月04日 11:56
 */
@Data
public class BaseDispatchOrderBe {
    /**
     * 所属车间
     */
    private String MomWorkshopld;

    /**
     * 零件订单分批ID
     */
    private String batchComponentOrderId;
    /**
     * 零件清单ID
     */
    private String componentGid;
    /**
     * 批次号
     */
    private String batchNo;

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
     * 部件订单ID
     */
    private String partOrderPlanId;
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
     * qty
     */
    @TypeConversion(query = @Query(target = Integer.class,source = BigDecimal.class))
    private Integer qty;
    /**
     * 工艺明细ID
     */
    private String routingDetailId;

}
