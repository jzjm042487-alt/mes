package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import lombok.Data;

/**
 * 原材料数据VO
 */
@Data
public class MaterialsDischargerVo {
    /**
     * id
     */
    private String id;
    /**
     * 材质
     */
    private String momMaterialQuality;
    /**
     * 外径
     */
    private String momOutsideDiameter;
    /**
     * 壁厚
     */
    private String momWallThickness;
    /**
     * 长度
     */
    private String momLength;
    /**
     * 根数
     */
    private String momRootNumber;
    /**
     * 是否必用
     */
    private String momIsUse;
    /**
     * 是否新增标识
     */
    private Boolean isNew;
}

