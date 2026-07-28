package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dryingMachineManagement.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name BakingTime
 * @title null.java
 * @Date 2024:05:09 14:51:27
 **/
@Data
public class BakingTime {
    //    库存明细ID
    private String ID;
    //    烘焙时间
    private String BAKINGTIME;
    //    保温上限时间  ----分钟
    private String MOMHOLDINGTIMEUPPER;
    //    单位
    private String MOMUNIT;
    //  常规/核电标准烘焙时间
    private BigDecimal STANDARDBAKINGTIME;
}
