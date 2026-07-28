package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.noneNormalFlawDetect;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.Association;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: FlawDetectConfig
 * @projectName code
 * @Description 非探伤配置
 * @date 2024年06月25日 12:18
 */
@Data
public class FlawDetectConfig {
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    /**
     * 所属车间 关联
     */
    @Association
    @TypeConversion(association = @Association(associationBe = false,propertyName = "workshopId"))
    private String workshopId;
    /**
     * 部件类型 关联
     */
    @Association
    @TypeConversion(association = @Association(associationBe = false,propertyName = "partsType"))
    private String partsType;
    /**
     * 焊缝类型 关联
     */
    @Association
    @TypeConversion(association = @Association(associationBe = false,propertyName = "weldType"))
    private String weldType;
    /**
     * 制造标准 关联
     */
    @Association
    @TypeConversion(association = @Association(associationBe = false,propertyName = "facStandards"))
    private String facStandards;
    /**
     * 母材 关联
     */
    @Association
    @TypeConversion(association = @Association(associationBe = false,propertyName = "baseMaterial"))
    private String baseMaterial;
    /**
     * 子材 关联
     */
    @Association
    @TypeConversion(association = @Association(associationBe = false,propertyName = "submaterial"))
    private String submaterial;
    /**
     * 匹配规则 (1:全匹配,2:本级匹配,3:子级匹配)
     */
    private String matchingRules;
    /**
     * 工序编码 关联
     */
    @Association
    @TypeConversion(association = @Association(associationBe = false,propertyName = "processCode"))
    private String processCode;
    /**
     * 抽检比例 无
     */
    @TypeConversion(target = BigDecimal.class,source = Integer.class)
    private Integer samplingRatio;
    /**
     * 探伤节点 关联
     */
    @Association
    @TypeConversion(association = @Association(associationBe = false,propertyName = "flawDetectNode"))
    private String flawDetectNode;
    /**
     * 探伤方式 关联
     */
    @Association
    @TypeConversion(association = @Association(associationBe = false,propertyName = "flawDetectMode"))
    private String flawDetectMode;

}
