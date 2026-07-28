package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.MaterialType.entity;

import lombok.Data;

import java.util.Date;

@Data
public class MaterialType {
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
     * 零件类型名称
     */
    private String momMaterialTypeName;
    /**
     * 最后修改人
     */
    private String momcreateedit_lastchangedby;

    /**
     * 最后修改时间
     */
    private Date momcreateedit_lastchangedon;
    /**
     * 创建时间
     */
    private String createdon;
    /**
     * 最后修改时间
     */
    private String lastchangedon;
}
