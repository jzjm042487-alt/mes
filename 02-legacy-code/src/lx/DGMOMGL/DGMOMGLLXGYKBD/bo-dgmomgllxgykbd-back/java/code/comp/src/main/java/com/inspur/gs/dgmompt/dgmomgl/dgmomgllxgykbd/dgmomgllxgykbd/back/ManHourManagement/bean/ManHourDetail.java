package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ManHourManagement.bean;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 工时明细表
 */
@Data
public class ManHourDetail {
    private String id;
    private String parentid;
    /**
     * 部件计划id
     */
    private String mompartorderplanid;
    /**
     * 工号
     */
    private String momjobnumber;
    /**
     * 部件图号
     */
    private String mompartdrawingno;
    /**
     * 本次分配数量
     */
    private BigDecimal momallocationnumber;
    /**
     * 已分配数量
     */
    private BigDecimal momallocatednumber;
    /**
     * 未分配数量
     */
    private BigDecimal momunallocatednumber;
    /**
     * 是否弃用
     */
    private String momlsabandon;
    /**
     * 数据状态
     */
    private String momdatastate;
    /**
     * 数据所属车间
     */
    private String workshopid;
    /**
     * 创建人
     */
    private String momcreateedit_createdby;

    /**
     * 创建时间
     */
    private Date momcreateedit_createdon;
    /**
     * 所属部件id
     */
    private String ssbjid;
    /**
     * 当前部件本次分配工时
     */
    private BigDecimal momallocationmanhour;
    /**
     * 总分配数量
     */
    private BigDecimal momtotalallocationnumber;
    /**
     * 比例
     */
    private BigDecimal momproportion;
}
