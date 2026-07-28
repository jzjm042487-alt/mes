package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.FileMaintenance.bean;

import lombok.Data;

import java.util.Date;

@Data
public class FileMaintenance {
    /**
     * 唯一主键
     */
    private String id;
    /**
     * 部件计划id
     */
    private String mompartorderplanid;
    /**
     * 文件id
     */
    private String momfileid;
    /**
     * 文件名称
     */
    private String momfilename;
    /**
     * 文件类型
     */
    private String momfiletype;
    /**
     * 序号
     */
    private String momserialnumber;
    /**
     * 上传人
     */
    private String momuploader;
    /**
     * 上传时间
     */
    private String momuploadtime;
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
