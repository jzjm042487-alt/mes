package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.inner.component.entity;

import lombok.Data;

import java.math.BigDecimal;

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
    /**
     * 拼法ID
     */
    private String pfId;
    /**
     * 工厂车间ID
     */
    private String workShopId;
    private String serialNumber;
    /**
     * 部件订单ID(多个逗号隔开)
     */
    private String partOrderIds;
    private String componentDrawingNumber;
    private String componentDrawingName;
    /**
     * 0：否,1：是
     */
    private String momStockDemand;
    private String key;
    private BigDecimal length;
    /**
     * 导入类型(0:整体导入，1: 单材质规格导入)
     */
    private String importType;
}
