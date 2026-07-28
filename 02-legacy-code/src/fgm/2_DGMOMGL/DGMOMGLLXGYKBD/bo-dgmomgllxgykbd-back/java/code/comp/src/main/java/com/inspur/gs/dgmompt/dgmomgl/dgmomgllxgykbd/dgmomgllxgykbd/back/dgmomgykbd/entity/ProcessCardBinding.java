package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.dgmomgykbd.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class ProcessCardBinding {
    /**
     * 唯一主键
     */
    private String id;
    /**
     * 版本
     */
    private Date version;
    /**
     * 所属部件id
     */
    private String ssbjid;
    /**
     * 部件图号
     */
    private String mompartdrawingno;
    /**
     * 管屏id
     */
    private String momcomponentid;
    /**
     * 零件图号
     */
    private String momcomponentdrawingno;
    /**
     * 文件号
     */
    private String momfilennmber;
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
     * 最后修改人
     */
    private String momcreateedit_lastchangedby;

    /**
     * 最后修改时间
     */
    private Date momcreateedit_lastchangedon;
    /**
     * 管屏数
     */
    private BigDecimal gpCount;
    /**
     * 已维护数
     */
    private BigDecimal maintainedCount;
    /**
     * 创建时间
     */
    private String createdon;
    /**
     * 最后修改时间
     */
    private String lastchangedon;
    /**
     * 部件版本
     */
    private String ssbjbb;
    /**
     * 车间
     */
    private String farm;
    /**
     * 零件名称
     */
    private String compname;
}
