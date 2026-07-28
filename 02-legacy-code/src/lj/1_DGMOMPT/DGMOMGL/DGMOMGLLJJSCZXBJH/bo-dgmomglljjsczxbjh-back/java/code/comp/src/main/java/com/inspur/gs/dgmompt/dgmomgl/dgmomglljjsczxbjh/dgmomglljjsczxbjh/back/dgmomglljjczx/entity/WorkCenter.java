package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.entity;

import java.util.List;

/**
 * @author LJ
 * @date 2023/9/28$
 * @see
 */
public class WorkCenter {
    private String ID;
    private String LABEL;//工作中心
    private String PARENT;
    private List<ProductionLine> CHILDREN;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getLABEL() {
        return LABEL;
    }

    public void setLABEL(String LABEL) {
        this.LABEL = LABEL;
    }

    public String getPARENT() {
        return PARENT;
    }

    public void setPARENT(String PARENT) {
        this.PARENT = PARENT;
    }

    public List<ProductionLine> getCHILDREN() {
        return CHILDREN;
    }

    public void setCHILDREN(List<ProductionLine> CHILDREN) {
        this.CHILDREN = CHILDREN;
    }
}
