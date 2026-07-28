package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.flawDetectionPlan102.entity;

import lombok.Data;

/**
 * @author LJ
 * @DESC
 * @date 2026/4/28$
 * @see
 */
@Data
public class WithdrawalDetailData {
    // 对应 MomTaskId（探伤id）
    private String momTaskId;

    // 对应 BaseMetal（母材材质）
    private String baseMetal;

    // 对应 BaseMetalDiameter（母材外径）
    private String baseMetalDiameter;

    // 对应 BaseMetalThickness（母材壁厚）
    private String baseMetalThickness;

    // 对应 SonMetal（子材材质）
    private String sonMetal;

    // 对应 SonMetalDiameter（子材外径）
    private String sonMetalDiameter;

    // 对应 SonMetalThickness（子材壁厚）
    private String sonMetalThickness;
}
