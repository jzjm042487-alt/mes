package com.yuejun.springboot.lj.entity;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2023/10/12$
 * @see
 */
public class ExtensionForm {
    private String	MOMISSTANDARDEND ;
    private BigDecimal MOMBLANKINGLENGTH ;
    private String	MOMORIENTATION;

    public String getMOMISSTANDARDEND() {
        return MOMISSTANDARDEND;
    }

    public void setMOMISSTANDARDEND(String MOMISSTANDARDEND) {
        this.MOMISSTANDARDEND = MOMISSTANDARDEND;
    }

    public BigDecimal getMOMBLANKINGLENGTH() {
        return MOMBLANKINGLENGTH;
    }

    public void setMOMBLANKINGLENGTH(BigDecimal MOMBLANKINGLENGTH) {
        this.MOMBLANKINGLENGTH = MOMBLANKINGLENGTH;
    }

    public String getMOMORIENTATION() {
        return MOMORIENTATION;
    }

    public void setMOMORIENTATION(String MOMORIENTATION) {
        this.MOMORIENTATION = MOMORIENTATION;
    }
}
