package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.entity;



import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2023/9/8$
 * @see
 */

public class CuttingTaskDetail {
    private String mompipesection;
    private BigDecimal momplannedquantity;//计划数量
    private BigDecimal momcompletedquantity;//完成数量

    public String getMompipesection() {
        return mompipesection;
    }

    public void setMompipesection(String mompipesection) {
        this.mompipesection = mompipesection;
    }

    public BigDecimal getMomplannedquantity() {
        return momplannedquantity;
    }

    public void setMomplannedquantity(BigDecimal momplannedquantity) {
        this.momplannedquantity = momplannedquantity;
    }

    public BigDecimal getMomcompletedquantity() {
        return momcompletedquantity;
    }

    public void setMomcompletedquantity(BigDecimal momcompletedquantity) {
        this.momcompletedquantity = momcompletedquantity;
    }
}
