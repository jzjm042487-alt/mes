package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.entity;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2023/11/10$
 * @see
 */
public class Chamfer {
    private String leftChamfer;//左倒角
    private String rightChamfer;//右倒角
    private BigDecimal planNumber;
    private BigDecimal completeNumber;
    private String type;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getLeftChamfer() {
        return leftChamfer;
    }

    public void setLeftChamfer(String leftChamfer) {
        this.leftChamfer = leftChamfer;
    }

    public String getRightChamfer() {
        return rightChamfer;
    }

    public void setRightChamfer(String rightChamfer) {
        this.rightChamfer = rightChamfer;
    }

    public BigDecimal getPlanNumber() {
        return planNumber;
    }

    public void setPlanNumber(BigDecimal planNumber) {
        this.planNumber = planNumber;
    }

    public BigDecimal getCompleteNumber() {
        return completeNumber;
    }

    public void setCompleteNumber(BigDecimal completeNumber) {
        this.completeNumber = completeNumber;
    }
}
