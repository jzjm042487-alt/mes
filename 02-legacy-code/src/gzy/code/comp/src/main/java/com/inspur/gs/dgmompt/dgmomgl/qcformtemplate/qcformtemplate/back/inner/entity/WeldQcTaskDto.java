package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity;

import lombok.Data;

/**
 * 通球直径
 *
 * @author guozy
 */
@Data
public class WeldQcTaskDto {
    /**
     * 派工单ID
     */
    private String dispatchOrderId;
    /**
     * "2":"普通质检",  "3":"自检",  "4":"首检", "5": "抽检",  "6": "互检"
     */
    private String qcTaskType = "2";
    /**
     * 质检表单ID
     */
    private String qcFormTemplateId;
    /**
     * 检验标准ID
     */
    private String qcStandardId;
    /**
     * 实际检验标准ID
     */
    private String actualStandardName;
    /**
     * 实际检验标准ID
     */
    private String actualStandardId;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 是否普通生成(104普通常规任务生成:true)
     */
    private Boolean normal = false;
    private String workShopName = "104";

}
