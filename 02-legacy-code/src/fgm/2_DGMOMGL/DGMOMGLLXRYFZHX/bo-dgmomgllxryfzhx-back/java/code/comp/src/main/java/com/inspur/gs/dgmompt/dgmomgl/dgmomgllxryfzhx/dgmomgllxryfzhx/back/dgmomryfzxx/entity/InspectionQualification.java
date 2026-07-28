package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxryfzhx.dgmomgllxryfzhx.back.dgmomryfzxx.entity;

import lombok.Data;

import java.util.Date;

@Data
public class InspectionQualification {
    /**
     *  ID
     */
    private String id;
    /**
     * 质检类型
     */
    private String mominspectiontype;
    /**
     * 类型等级
     */
    private String momtyperank;
    /**
     * 有效期
     */
    private String momexpirationtime;
    /**
     * 人员id
     */
    private String momuserid;
    /**
     * 证书编号
     */
    private String momcertificatenumber;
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
