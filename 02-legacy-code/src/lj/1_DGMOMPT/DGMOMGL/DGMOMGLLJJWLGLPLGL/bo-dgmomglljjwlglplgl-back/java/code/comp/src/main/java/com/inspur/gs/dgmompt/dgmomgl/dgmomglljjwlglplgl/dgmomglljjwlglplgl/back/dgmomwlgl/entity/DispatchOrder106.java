package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class DispatchOrder106 {
    private String id;
    /**
     * 完成数量
     */
    private BigDecimal momCompletedqty;
    /**
     * 计划数量
     */
    private BigDecimal momPlanQty;
    /**
     * 生产状态
     */
    private String momProductionStatus;
    private String momBlid;
    /**
     * PLJL表ID（用于关联更新PLJL表）
     */
    private String momBy1;
}
