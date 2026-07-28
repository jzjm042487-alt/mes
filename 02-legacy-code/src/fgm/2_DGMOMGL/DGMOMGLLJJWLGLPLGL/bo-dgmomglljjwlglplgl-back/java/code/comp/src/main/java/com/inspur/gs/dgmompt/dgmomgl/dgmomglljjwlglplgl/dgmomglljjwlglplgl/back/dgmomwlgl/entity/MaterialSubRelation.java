package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.util.Date;

/**
 * 材料代用关系
 */
@Data
public class MaterialSubRelation {
    /**
     * id
     */
    private String id;
    /**
     * 排料主表id
     */
    private String mompljlbid;
    /**
     * 材质
     */
    private String momMaterialQuality;
    /**
     * 规格
     */
    private String momSpecifications;
    /**
     * 真实材质
     */
    private String momRealMaterialQuality;
    /**
     * 真实规格
     */
    private String momRealSpecifications;
    /**
     * 是否代用(0:否，1: 是)
     */
    private String momIsSubstitute;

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
     * 版本
     */
    private Date version;
}
