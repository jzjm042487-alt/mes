package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.noneNormalFlawDetect;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: FlawDetectModelVo
 * @projectName code
 * @Description TODO
 * @date 2024年06月25日 13:04
 */
@Data
public class FlawDetectModelVo {
    /**
     * 部件订单ID
     */
    private String partsOrderPlanId;
    /**
     * 探伤任务ID
     */
    private String weldQcTaskId;
    /**
     * 焊缝类型名称
     */
    private String weldTypeName;
    /**
     * 焊缝类型id
     */
    private String weldTypeId;
    /**
     * 母材图号
     */
    private String baseComponentDrawingNumber;
    /**
     * 子材图号
     */
    private String subComponentDrawingNumber;
    /**
     * 母材材质
     */
    private String baseMaterial;
    /**
     * 子材材质
     */
    private String subMaterial;
    /**
     * 母材外径
     */
    private String baseExternalDiameter;
    /**
     * 子材外径
     */
    private String subExternalDiameter;
    /**
     * 母材壁厚
     */
    private String baseWallThickness;
    /**
     * 子材壁厚
     */
    private String subWallThickness;
    /**
     * 焊缝条数
     */
    @TypeConversion(target = Integer.class,source = BigDecimal.class)
    private Integer weldNum;
    /**
     * 探伤节点名称
     */
    private String flawDetectNodeName;
    /**
     * 探伤方式名称
     */
    private String flawDetectModeName;
    /**
     * 探伤节点ID
     */
    private String flawDetectNodeId;
    /**
     * 探伤方式ID
     */
    private String flawDetectModeId;
    /**
     * 探伤工序编码
     */
    private String flawDetectProcessCode;
    /**
     * 探伤工序ID
     */
    private String flawDetectProcessId;
    /**
     * 检验标准ID
     */
    private String qcStandardsId;
    /**
     * 检验标准名称
     */
    private String qcStandardsName;
    /**
     * 探伤比例
     */
    @TypeConversion(target = Integer.class,source = BigDecimal.class)
    private Integer samplingRatio;


    /**
     * 是否能修改(0:是,1:否)
     */
    private Integer modifiable = 0;
    private String taskStatus;
    /**
     * 匹配规则 (1:全匹配,2:本级匹配,3:子级匹配)
     */
    private String matchingRules;
    private String partsTypeId;
    private String levelCode;
    /**
     * 坡口简图ID
     */
    private String groovePicId;
    /**
     * 焊缝简图ID
     */
    private String weldPicId;
    private String remark;
    @TypeConversion(target = Integer.class,source = String.class)
    private Integer qty;
}
