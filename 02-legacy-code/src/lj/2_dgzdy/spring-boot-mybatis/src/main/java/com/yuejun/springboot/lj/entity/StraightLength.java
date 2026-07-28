package com.yuejun.springboot.lj.entity;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2023/11/15$
 * @see
 */
public class StraightLength {
    private BigDecimal MOMLEFTSTRAIGHTLENGTH;
    private BigDecimal MOMRIGHTSTRAIGHTLENGTH;
    private BigDecimal MOMUPPERSTRAIGHTLENGTH;
    private BigDecimal MOMLOWERSTRAIGHTLENGTH;

    public BigDecimal getMOMLEFTSTRAIGHTLENGTH() {
        return MOMLEFTSTRAIGHTLENGTH;
    }

    public void setMOMLEFTSTRAIGHTLENGTH(BigDecimal MOMLEFTSTRAIGHTLENGTH) {
        this.MOMLEFTSTRAIGHTLENGTH = MOMLEFTSTRAIGHTLENGTH;
    }

    public BigDecimal getMOMRIGHTSTRAIGHTLENGTH() {
        return MOMRIGHTSTRAIGHTLENGTH;
    }

    public void setMOMRIGHTSTRAIGHTLENGTH(BigDecimal MOMRIGHTSTRAIGHTLENGTH) {
        this.MOMRIGHTSTRAIGHTLENGTH = MOMRIGHTSTRAIGHTLENGTH;
    }

    public BigDecimal getMOMUPPERSTRAIGHTLENGTH() {
        return MOMUPPERSTRAIGHTLENGTH;
    }

    public void setMOMUPPERSTRAIGHTLENGTH(BigDecimal MOMUPPERSTRAIGHTLENGTH) {
        this.MOMUPPERSTRAIGHTLENGTH = MOMUPPERSTRAIGHTLENGTH;
    }

    public BigDecimal getMOMLOWERSTRAIGHTLENGTH() {
        return MOMLOWERSTRAIGHTLENGTH;
    }

    public void setMOMLOWERSTRAIGHTLENGTH(BigDecimal MOMLOWERSTRAIGHTLENGTH) {
        this.MOMLOWERSTRAIGHTLENGTH = MOMLOWERSTRAIGHTLENGTH;
    }
}
