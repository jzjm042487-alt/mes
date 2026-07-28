package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.component.entity;

import lombok.Data;

/**
 * @author guozy
 * @title: ComponentOrderParam
 * @projectName code
 * @Description TODO
 * @date 2023年10月10日 14:32
 */
@Data
public class ComponentOrderParam {
    private String mommaterial;
    private String momspecification;

    private String momleftpolish;
    private String momleftchamfer;
    private String momleftinsideboring;
    private String momleftweld;
    private String momleftnecking;
    private String momrightpolish;
    private String momrightchamfer;
    private String momrightinsideboring;
    private String momrightweld;
    private String momrightnecking;

    private Double momlength;
    /**
     * 数量
     */
    private Integer qty;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 部件类别ID
     */
    private String partsTypeId;
    /**
     * 零件类别（中文）
     */
    private String componentType;
    /**
     * 排料动作主表ID
     */
    private String mompljlbid;
}
