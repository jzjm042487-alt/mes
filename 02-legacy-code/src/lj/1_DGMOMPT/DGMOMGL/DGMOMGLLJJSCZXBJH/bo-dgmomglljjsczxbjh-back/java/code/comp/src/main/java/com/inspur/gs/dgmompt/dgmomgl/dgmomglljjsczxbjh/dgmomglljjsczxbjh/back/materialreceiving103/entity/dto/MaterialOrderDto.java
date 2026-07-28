package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialreceiving103.entity.dto;

import lombok.Data;

/**
 * @author LJ
 * @date 2025/10/11$
 * @see
 */
@Data
public class MaterialOrderDto {
    /**
     * 工单号
     */
    private String momJobNumber;
    /**
     * 部件图号
     */
    private String momPartDrawNo;
    /**
     * 零件图号
     */
    private String momCompDrawNo;
    /**
     * 状态(0:查工号（或材质） 1:查部件图号（或规格）)
     */
    private String status;
    /**
     * 材质
     */
    private String momMaterial;
    /**
     * 规格
     */
    private String momSpecifications;
}
