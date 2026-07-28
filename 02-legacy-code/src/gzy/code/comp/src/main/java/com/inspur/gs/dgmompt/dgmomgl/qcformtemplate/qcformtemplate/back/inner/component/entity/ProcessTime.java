package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.component.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.Association;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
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
    private BigDecimal momod;
    //壁厚
    private BigDecimal momsch;
    private String momtakttime;
    private String momzjtime;
    @TypeConversion(dataPropertyName = "MomMaterialQuality",association = @Association(propertyName = "MomMaterialQuality_MomMaterialQuality"))
    private String mommaterialquality;
}
