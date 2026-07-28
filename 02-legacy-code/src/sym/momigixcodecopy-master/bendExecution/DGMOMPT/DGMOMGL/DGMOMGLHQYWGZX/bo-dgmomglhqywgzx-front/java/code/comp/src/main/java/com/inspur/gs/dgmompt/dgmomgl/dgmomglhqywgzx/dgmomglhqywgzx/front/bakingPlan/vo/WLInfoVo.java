package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bakingPlan.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class WLInfoVo {
    //物料id
    private String ID;
    //库存明细ID
    private String KCMXID;
    //物料编码
    private String MOMMATERIALCODE;
    //物料名称
    private String MOMMATERIALNAME;
    //规格
    private String MOMSPECIFICATIONS;
    //牌号
    private String MOMMARK;
    //单位
    private String MOMUNIT;
    //总库存数
    private BigDecimal MOMTOTALNUMBER;
}
