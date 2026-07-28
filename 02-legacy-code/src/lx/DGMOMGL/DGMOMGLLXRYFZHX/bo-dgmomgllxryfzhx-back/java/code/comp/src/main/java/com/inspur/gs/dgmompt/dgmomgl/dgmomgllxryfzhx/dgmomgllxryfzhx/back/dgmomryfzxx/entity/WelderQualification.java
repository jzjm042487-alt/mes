package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxryfzhx.dgmomgllxryfzhx.back.dgmomryfzxx.entity;

import lombok.Data;

import java.util.Date;

@Data
public class WelderQualification {
    /**
     *  ID
     */
    private String id;
    /**
     * 钢印号
     */
    private String momsteelsealnumber;
    /**
     * 资质类型
     */
    private String momqualificationtype;
    /**
     * 资质项目
     */
    private String momqualificationproject;
    /**
     * 到期时间
     */
    private String momexpirationtime;
    /**
     * 人员id
     */
    private String momuserid;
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
}
