package com.yuejun.springboot.lj.entity;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2023/10/12$
 * @see
 */
public class SpellScreenForm {
    private String SPELLSCREENFORM;
    private BigDecimal MOMNUMBER;
    public String getSPELLSCREENFORM() {
        return SPELLSCREENFORM;
    }

    public void setSPELLSCREENFORM(String SPELLSCREENFORM) {
        this.SPELLSCREENFORM = SPELLSCREENFORM;
    }

    public BigDecimal getMOMNUMBER() {
        return MOMNUMBER;
    }

    public void setMOMNUMBER(BigDecimal MOMNUMBER) {
        this.MOMNUMBER = MOMNUMBER;
    }
}
