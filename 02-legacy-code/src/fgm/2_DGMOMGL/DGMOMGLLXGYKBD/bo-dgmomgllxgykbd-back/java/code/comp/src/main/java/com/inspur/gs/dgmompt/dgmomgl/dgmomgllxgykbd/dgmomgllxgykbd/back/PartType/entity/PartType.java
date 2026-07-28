package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.PartType.entity;

import lombok.Data;

import java.util.List;

@Data
public class PartType {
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
     * 部件类型名称
     */
    private String momPartTypeName;
    /**
     * 层级码
     */
    private String momLevelCode;
    /**
     * 上级部件类型id
     */
    private String momPPartTypeId;
    /**
     * 上级层级码
     */
    private String momPLevelCode;
    private List<PartType> children;
    private String label;
}
