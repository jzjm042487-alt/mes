package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

/**
 * @author LJ
 * @date 2023/7/14$
 * @see
 */

//排料主表
@Data
public class MaterialDischargeRecord {
    private  String id;
    private String momJobNumber;//工号
    private String momComponentDrawingNo;//部件图号
    private String momComponentOrderId;//部件订单id(多个)
    private String momDischarger;//排料人id
    private String momMaterialRate;//原材料利用率
    private String momDischargerId;
    private String workshopld;
    /**
     * 材质
     */
    private String momMaterialQuality;
    /**
     * 规格
     */
    private String momSpecifications;
    /**
     * 导入类型(0:整体导入，1: 单材质规格导入)
     */
    private String importType;

}
