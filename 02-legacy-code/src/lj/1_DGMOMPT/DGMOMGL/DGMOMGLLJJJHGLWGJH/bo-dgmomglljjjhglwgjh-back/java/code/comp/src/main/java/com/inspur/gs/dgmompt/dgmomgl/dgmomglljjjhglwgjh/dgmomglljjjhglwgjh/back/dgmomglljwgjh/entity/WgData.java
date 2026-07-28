package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglwgjh.dgmomglljjjhglwgjh.back.dgmomglljwgjh.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/7/15$
 * @see
 */
@Data
public class WgData {
    private BigDecimal MOMCOMPLETEQTY;
    private String momby1;

    public WgData(BigDecimal MOMCOMPLETEQTY, String momby1) {
        this.MOMCOMPLETEQTY = MOMCOMPLETEQTY;
        this.momby1 = momby1;
    }
}
