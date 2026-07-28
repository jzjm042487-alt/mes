package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialLoading.entity;

import lombok.Data;

/**
 * @author LJ
 * @date 2025/9/10$
 * @see
 */
@Data
public class MaterialLoading {
    private String momMaterialId;//物料id
    private String momMaterialName;//物料名称
    private String momMaterialGrade;//物料牌号
    private String momSpecification;// 规格
    private String momInspectionNumber;// 检验编码
    private String momInOrOutBoundTime;// 发放时间
    private String momApplicant;//申请人
    private String momSlmxId;//申领出入库明细id
    private String momDeviceName;//设备名称
    private String momGunCode;//枪号
    private String momLoadingTime;//上料时间
    private String momLoadingWorker;//上料人
}
