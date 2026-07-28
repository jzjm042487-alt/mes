package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.layout;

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

    private String jh;//机焊
    private String kzj;//孔组件
    private String sy;//手氩
    private String wg;//弯管
    private String zdh;//自动焊
    private String cpw;//成排弯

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
     * 工号
     */
    private String projectName;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 部件图号
     */
    private String partsDrawingName;
    private String componentDrawingNumber;
    private String componentDrawingName;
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
    /**
     * 工厂车间ID
     */
    private String workShopId;
    private String serialNumber;
}
