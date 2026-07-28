package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/1/30$
 * @see
 */
@Data
public class MaterialPlan {
    private String   ID;
    private String   MOMPLANSTARTTIME;
    private String   MOMPRODUCTIONLINESID;
    private String   MOMLINENAME;
    private String   MOMBLANKINGID;
    private String   SPELLING;
    private BigDecimal MOMPLANQUANTITY;
    private String   MOMJOBNUMBER;
    private String   MOMPARTSDRAWINGNUMBER;
    private String   MOMCOMPONENTDRAWINGNO;
    private String   MOMCLASS;
    private String   MOMSPELLINGID;
    private String[] ids;
}
