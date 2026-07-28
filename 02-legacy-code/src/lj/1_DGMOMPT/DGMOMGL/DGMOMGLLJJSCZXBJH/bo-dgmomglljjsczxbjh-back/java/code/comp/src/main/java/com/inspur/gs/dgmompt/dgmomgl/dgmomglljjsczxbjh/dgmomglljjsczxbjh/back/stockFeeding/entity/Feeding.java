package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.stockFeeding.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/1/29$
 * @see
 */
@Data
public class Feeding {
    private String ID;
    private String MOMJOBNUMBER;//工号
    private String MOMPARTDRAWNO;//部件图号
    private BigDecimal MOMQTY;//数量
    private String status;//状态
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量
    private BigDecimal R;
    private String MOMMATERIALQUALITY;//材质
    private String MOMSPECIFICATIONS;//规格
    private BigDecimal MOMLENGTH;//长度
    private String MOMBUNDLENO;//捆件号
    private String MOMPRODUCTIONLINE;//产线id
    private String MOMPRODUCTIONLINENAME;//产线名
    private BigDecimal MOMFEEDINGQTY;//上料数
    private String WORKCENTER;
}
