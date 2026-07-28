package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.InspectionDocument.bean;

import lombok.Data;

import java.util.Date;

/**
 * 检验文件
 */
@Data
public class InspectionDocument {
    private String id;
    /**
     * 检验编号
     */
    private String mominspectionnumber;
    /**
     *  文件名称
     */
    private String momfilename;
    /**
     * 文件类型
     */
    private String momtype;
    /**
     * 文件id
     */
    private String momfileid;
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
