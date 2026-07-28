package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/6/20$
 * @see
 */
@Data
public class CompBatData { 
    private String MOMJOBNUMBER;
    private String MOMCOMPONENTDRAWINGNO;
    private String ID;
    private String BATCHNO;
    private String MATERIAL;
    private String SPECIFICATION;
    private BigDecimal LENGTHNUM;
    private String LEFTCHAMFER;
    private String LEFTINSIDEBORING;
    private String LEFTPOLISH;
    private String RIGHTCHAMFER;
    private String RIGHTLNSIDEBORING;
    private String RIGHTPOLISH;
    private BigDecimal QTY;
    private String FACTORYAREA;
}
