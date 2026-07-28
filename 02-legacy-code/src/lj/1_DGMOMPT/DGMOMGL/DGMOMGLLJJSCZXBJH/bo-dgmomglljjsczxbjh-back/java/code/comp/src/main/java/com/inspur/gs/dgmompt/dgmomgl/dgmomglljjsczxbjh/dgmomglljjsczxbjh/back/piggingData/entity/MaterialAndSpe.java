package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.piggingData.entity;

import lombok.Data;

/**
 * @author LJ
 * @DESC
 * @date 2025/11/18$
 * @see
 */
@Data
public class MaterialAndSpe {
    /**
     * 工号
     */
    private String momJobNumber;
    /**
     * 部件号
     */
    private String momPartNumber;
    /**
     * 零件号
     */
    private String momComponentNumber;
    /**
     * 材质
     */
    private String momMaterial;
    /**
     * 规格
     */
    private String momSpecification;
    /**
     * 弯管半径
     */
    private String momBendingRadius;
}
