package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name CompletionRateWiringVo
 * @title null.java
 * @Date 2025:04:09 09:27:09
 **/
@Data
public class CompletionRateWiringVo {
    private String MOMJOBNUMBER;
    private String MOMPARTSDRAWINGNUMBER;
    private BigDecimal PLANNUM;
    private BigDecimal REPORTEDNUM;
    private BigDecimal completionRate;
}
