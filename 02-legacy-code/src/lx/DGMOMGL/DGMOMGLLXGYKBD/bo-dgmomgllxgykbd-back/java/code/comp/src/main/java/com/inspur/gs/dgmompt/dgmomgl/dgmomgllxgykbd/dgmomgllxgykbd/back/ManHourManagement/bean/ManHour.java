package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ManHourManagement.bean;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 工时主表
 */
@Data
public class ManHour {

    private String id;
    /**
     * 分配人
     */
    private String momallocator;
    /**
     * 分配人id
     */
    private String momallocatorid;
    /**
     * 分配总数量
     */
    private BigDecimal momtotalallocation;
    /**
     * 班组名称
     */
    private String momteamname;
    /**
     * 班组id
     */
    private String momteamid;
    /**
     * 分配工序
     */
    private String momallocateprocess;
    /**
     * 分配工序id
     */
    private String momallocateprocessid;
    /**
     * 分配总工时
     */
    private BigDecimal momtotalallocatedmanhour;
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
    private List<ManHourDetail> detailList;
    private List<ManHourStaff> staffList;
    /**
     * 分配月份
     */
    private String momallocationmonth;
}
