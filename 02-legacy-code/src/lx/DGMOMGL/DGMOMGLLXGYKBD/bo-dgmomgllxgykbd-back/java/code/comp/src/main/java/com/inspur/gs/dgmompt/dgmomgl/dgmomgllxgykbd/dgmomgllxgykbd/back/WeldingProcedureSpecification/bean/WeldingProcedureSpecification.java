package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.WeldingProcedureSpecification.bean;

import lombok.Data;

@Data
public class WeldingProcedureSpecification {
    private String id;
    /**
     * WPS号
     */
    private String wpsnumber;
    /**
     * 版本号
     */
    private String versionnumber;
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
     * 更新人
     */
    private String momcreateedit_lastchangedby;
    /**
     * 更新时间
     */
    private String momcreateedit_lastchangedon;
    /**
     * 文件id
     */
    private String fileid;
}
