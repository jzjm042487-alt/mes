package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 分配详情
 */
@Data
public class AllocateRecodeDetail {
    private String id;
    /**
     * 分配工时
     */
    private BigDecimal momallocatemanhour;
    /**
     * 分配占比
     */
    private BigDecimal momallocatopercentage;
    /**
     * 人员名称
     */
    private String momusername;
    private String fpgs;
}
