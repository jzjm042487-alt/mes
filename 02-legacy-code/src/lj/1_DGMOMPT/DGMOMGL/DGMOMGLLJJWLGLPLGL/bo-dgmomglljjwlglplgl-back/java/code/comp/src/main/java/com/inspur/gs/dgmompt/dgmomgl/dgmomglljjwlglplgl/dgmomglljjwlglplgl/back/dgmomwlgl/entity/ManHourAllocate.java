package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 工时分配
 */
@Data
public class ManHourAllocate {
    private String id;
    /**
     * 年份
     */
    private String momyear;
    /**
     * 月份
     */
    private String mommonth;
    /**
     * 班组id
     */
    private String momteamid;
    /**
     * 参与总工时
     */
    private BigDecimal momtotalmanhour;
    /**
     * 参与总工时
     */
    private String cyzgs;
    /**
     * 最新版本
     */
    private String momlatestversion;
    /**
     * 派工单工时
     */
    private BigDecimal momordermanhour;
    /**
     * 最新参与工时
     */
    private BigDecimal momlatestworkedhour;
    /**
     * 补加工时
     */
    private BigDecimal momadditionalmanhour;
    /**
     * 派工单工时
     */
    private String pgdgs;
    /**
     * 最新参与工时
     */
    private String zxcygs;
    /**
     * 补加工时
     */
    private String bjgs;
    /**
     * 版本
     */
    private Date version;
    /**
     * 是否弃用
     */
    private String momlsabandon;
    /**
     * 数据状态
     */
    private String momdatastate;
    /**
     * 创建人
     */
    private String momcreateedit_createdby;
    /**
     * 创建时间
     */
    private Date momcreateedit_createdon;
    /**
     * 数据所属车间
     */
    private String workshopid;
    /**
     * 是否分配(0:否，1: 是)-0: 否,1: 是,
     */
    private String momisdistribute;
    /**
     * 班组名称
     */
    private String momteamname;
    /**
     * 开始日期
     */
    private String momstartdate;
    /**
     * 结束日期
     */
    private String momenddate;
    private Integer searchtype;
    /**
     * 工时更新时间
     */
    private String mommanhourupdatetime;
}
