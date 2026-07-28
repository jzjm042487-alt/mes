package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.inner.component.entity;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.conver.Association;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: ProcessTime
 * @projectName code
 * @Description TODO
 * @date 2023年10月10日 19:36
 */
@Data
public class ProcessTime {
    //外径
    @TypeConversion(dataPropertyName = "MomOD")
    private BigDecimal momod;//MomOD
    //壁厚
    @TypeConversion(dataPropertyName = "MomSCH")
    private BigDecimal momsch;//MomSCH
    @TypeConversion(dataPropertyName = "MomTaktTime")
    private String momtakttime;//MomTaktTime
    @TypeConversion(dataPropertyName = "MomZJTime")
    private String momzjtime;//MomZJTime
    @TypeConversion(dataPropertyName = "MomMaterialQuality",association = @Association(propertyName = "MomMaterialQuality_MomMaterialQuality"))
    private String mommaterialquality;//MomMaterialQuality
}
