package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.thirdPartyApi.entity;

import lombok.Data;

/**
 * @author LJ
 * @DESC
 * @date 2026/5/6$
 * @see
 */
@Data
public class WeldQcTask {
    /**
     * 工号
     */
    private String jobNumber;

    /**
     * 部件图号
     */
    private String partDrawingNumber;

    /**
     * 母材
     */
    private String baseMetal;

    /**
     * 母材直径
     */
    private String baseMetalDiameter;

    /**
     * 母材厚度
     */
    private String baseMetalThickness;

    /**
     * 子材
     */
    private String sonMetal;

    /**
     * 子材直径
     */
    private String sonMetalDiameter;

    /**
     * 子材厚度
     */
    private String sonMetalThickness;
}
