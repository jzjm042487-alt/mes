package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ProcessingPeriod.bean;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class ProcessingPeriod {
    /**
     * 唯一主键
     */
    private String id;
    /**
     * 版本
     */
    private Date version;
    /**
     * 部件类型id
     */
    private String mompartid;
    /**
     * 部件名称
     */
    private String mompartname;
    /**
     * 工序名称
     */
    private String momprocessname;
    /**
     * 生产所需时间
     */
    private BigDecimal momproductiontime;
    /**
     * 开始工序编号id
     */
    private String momstartprocessid;
    /**
     * 结束工序编号id
     */
    private String momendprocessid;
    /**
     * 开始工序编号
     */
    private String momstartprocesscode;
    /**
     * 结束工序编号
     */
    private String momendprocesscode;
    /**
     * 序号
     */
    private String momserialnumber;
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
     * 物料齐套提醒天数
     */
    private BigDecimal momkittingreminder;
}
