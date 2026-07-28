package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.vo;

import lombok.Data;

/**
 * @author guozy
 * @title: ComponentOrder
 * @projectName code
 * @Description 零件订单BE
 * @date 2023年06月16日 16:24
 */
@Data
public class BatchComponentOrderBe  {
    /**
     * 主键
     */
    private String id;
    /**
     * 零件订单ID
     */
    private String componentOrderId;
    /**
     * 分批合批
     */
    private String batchOrCombined;
    /**
     * 部件计划ID
     */
    private String partOrderPlanId;
    /**
     * 零件订单ID
     */
    private String componentOrderIds;

}
