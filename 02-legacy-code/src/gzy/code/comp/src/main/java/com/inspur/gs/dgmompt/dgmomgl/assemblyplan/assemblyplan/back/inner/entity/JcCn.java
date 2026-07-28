package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: AssemblyPlan
 * @projectName code
 * @Description 部件工序负荷
 * @date 2023年11月13日 19:27
 */
@Data
public class JcCn {
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    @TypeConversion(dataPropertyName = "MomLineType")
    private String lineType;
    /**
     * 0:机焊,1:手氩
     */
    @TypeConversion(dataPropertyName = "MomProcessingType")
    private String processingType;
    /**
     * 单头焊接时间(秒)
     */
    @TypeConversion(dataPropertyName = "MomSingleHeadWeldTime", source = Integer.class, target = BigDecimal.class)
    private BigDecimal singleHeadWeldTime;
    /**
     * 壁厚上限值
     */
    @TypeConversion(dataPropertyName = "MomUpperLimitWallThickness")
    private BigDecimal upperLimitWallThickness;
    /**
     * 壁厚上限值
     */
    @TypeConversion(dataPropertyName = "MomLowerLimitWallThickness")
    private BigDecimal lowerLimitWallThickness;
}
