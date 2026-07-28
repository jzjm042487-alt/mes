package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.layout;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: ZdhData
 * @projectName code
 * @Description 备料
 * @date 2023年09月05日 14:10
 */
@Data
public class BlData extends LayOutData {
    @TypeConversion(source = BigDecimal.class,target = String.class)
    private String length;
    private String material;
    @TypeConversion(source = BigDecimal.class,target = String.class)
    private String mergeLength;
    private String specification;
    private BigDecimal leftMargin;
    private BigDecimal rightMargin;
    private BigDecimal lowerMargin;
    private BigDecimal upperMargin;
}
