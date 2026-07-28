package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.PartChangeInfo.entity;

import lombok.Data;

import java.util.Date;

@Data
public class PartChangeInfo {

    private String id;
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
    private String momcreateedit_createdon;
    /**
     * 工号
     */
    private String momjobnumber;
    /**
     * 部件图号
     */
    private String mompartdrawingno;
    /**
     * 临改号
     */
    private String tempmodno;
    /**
     * 影响工序
     */
    private String affectedprocess;
    /**
     * 月份
     */
    private String MomPlanMonth;
}
