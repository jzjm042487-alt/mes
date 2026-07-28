package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ProcessingPeriod.bean;

import lombok.Data;

/**
 * 加工期量表关联物料齐套
 */
@Data
public class MaterialTypeKitting {
    /**
     * 唯一主键
     */
    private String id;

    /**
     * 上级id
     */
    private String parentid;
    /**
     * 是否弃用
     */
    private String momlsabandon;
    /**
     * 数据状态
     */
    private String momdatastate;
    /**
     * 物料类型id
     */
    private String momMaterialTypeId;
    /**
     * 齐套状态
     */
    private String kittingStatus;
}
