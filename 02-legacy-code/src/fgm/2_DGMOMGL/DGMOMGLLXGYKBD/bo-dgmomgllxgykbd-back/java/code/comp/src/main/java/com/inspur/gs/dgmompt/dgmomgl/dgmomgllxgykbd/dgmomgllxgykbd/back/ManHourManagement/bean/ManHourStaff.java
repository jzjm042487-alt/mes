package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ManHourManagement.bean;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 人员工时
 */
@Data
public class ManHourStaff {
    private String id;
    private String parentid;
    /**
     * 人员名称
     */
    private String momusername;
    /**
     * 人员id
     */
    private String momuserid;
    /**
     * 比例
     */
    private BigDecimal momproportion;
    /**
     * 分配工时
     */
    private BigDecimal momallocatedmanhour;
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
     * 分配月份
     */
    private String momallocationmonth;
}
