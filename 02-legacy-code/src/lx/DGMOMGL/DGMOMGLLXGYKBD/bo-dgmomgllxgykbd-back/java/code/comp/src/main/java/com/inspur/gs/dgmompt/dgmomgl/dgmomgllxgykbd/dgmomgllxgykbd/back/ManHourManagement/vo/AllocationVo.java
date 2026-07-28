package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ManHourManagement.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class AllocationVo {
    /**
     * 所属部件id
     */
    private String ssbjid;
    /**
     * 本次分配数量
     */
    private BigDecimal momallocationnumber;
    /**
     * 部件计划id
     */
    private String mompartorderplanid;
    /**
     * 当前部件分配工时
     */
    private BigDecimal allocatedmanhour;
    /**
     * 总分配数量
     */
    private BigDecimal momtotalallocationnumber;
}
