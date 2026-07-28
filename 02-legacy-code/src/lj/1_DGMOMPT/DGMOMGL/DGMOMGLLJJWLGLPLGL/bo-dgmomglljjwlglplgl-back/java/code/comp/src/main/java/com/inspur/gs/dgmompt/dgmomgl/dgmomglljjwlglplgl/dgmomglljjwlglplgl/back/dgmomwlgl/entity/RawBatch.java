package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/6/26$
 * @see
 */
@Data
public class RawBatch {
    //长度
   private BigDecimal MOMLENGTH;
   //原料材质
   private String MOMMATERIALY;
   //原料规格
   private String MOMSPECIFICATIONY;
   //原料数量
   private BigDecimal MOMNUMBERY;
    //排料材质
    private String MOMMATERIALP;
    //排料规格
    private String MOMSPECIFICATIONP;
    //排料数量
    private BigDecimal MOMNUMBERP;
    //校验
    private String check;
}
