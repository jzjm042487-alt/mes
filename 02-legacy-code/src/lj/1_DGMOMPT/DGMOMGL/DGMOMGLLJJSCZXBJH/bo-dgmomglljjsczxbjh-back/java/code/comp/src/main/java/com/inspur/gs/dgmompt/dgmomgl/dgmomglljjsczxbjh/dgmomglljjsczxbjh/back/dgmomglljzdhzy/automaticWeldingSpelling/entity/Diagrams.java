package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingSpelling.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/3/21$
 * @see
 */
@Data
public class Diagrams {
    private String MOMSKETCHNO;
    private BigDecimal SLOPE;//斜率
    private BigDecimal MOMSECTIONDISTANCE;//左节距
    private BigDecimal MOMRIGHTSECTIONDISTANCE;//右节距
    private BigDecimal MOMFLATSTEELPOSITION1;//扁钢位置1
    private BigDecimal MOMFLATSTEELPOSITION2;//扁钢位置2
    private BigDecimal MOMFLATSTEELLENGTH;//扁钢长度
    private String MOMDATUMTERMINAL;//基准端
    private String generalImageId;//总图id
}
