package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxcjbl.dgmomgllxcjbl.back.dgmomcjbl.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class SamplingRatio {
    /**
     * 唯一主键
     */
    private String id;
    /**
     * 版本
     */
    private Date version;
    /**
     * 工序id
     */
    private String momprocessid;
    /**
     * 工序编码
     */
    private String momprocesscode;
    /**
     * 工序内容
     */
    private String momprocesscontent;
    /**
     * 工序名称
     */
    private String momprocessname;
    /**
     * 工厂id
     */
    private String momfactoryid;
    /**
     * 工厂短名
     */
    private String momfactoryshortname;
    /**
     * 抽检比例
     */
    private BigDecimal momsamplingratio;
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
}
