package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.entity;



import java.util.List;

/**
 * @author LJ
 * @date 2023/9/28$
 * @see
 */
public class Date {
    private String LABEL;//年
    private List<Month> CHILDREN;//月

    public String getLABEL() {
        return LABEL;
    }

    public void setLABEL(String LABEL) {
        this.LABEL = LABEL;
    }

    public List<Month> getCHILDREN() {
        return CHILDREN;
    }

    public void setCHILDREN(List<Month> CHILDREN) {
        this.CHILDREN = CHILDREN;
    }
}
