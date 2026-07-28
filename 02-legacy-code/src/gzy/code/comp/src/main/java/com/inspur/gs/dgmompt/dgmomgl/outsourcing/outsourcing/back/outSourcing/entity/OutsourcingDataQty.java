package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.entity;

import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.Query;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: OutsourcingDataQty
 * @projectName code
 * @Description TODO
 * @date 2025年04月26日 11:35
 */
@Data
public class OutsourcingDataQty {
    /**
     * 计划数量
     */
    @TypeConversion(query = @Query(source = BigDecimal.class, target = Integer.class))
    private Integer qty;
    private String processName;
    private String id;
    private String processNo;
}
