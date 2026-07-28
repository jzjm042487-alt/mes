package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

/**
 * @author LJ
 * @date 2023/7/10$
 * @see
 */
public class RawMaterialsImport {
    private String errormsg;

    public String getMommaterial() {
        return mommaterial;
    }

    public void setMommaterial(String mommaterial) {
        this.mommaterial = mommaterial;
    }

    public String getMomwallthickness() {
        return momwallthickness;
    }

    public void setMomwallthickness(String momwallthickness) {
        this.momwallthickness = momwallthickness;
    }

    public String getMomdiameter() {
        return momdiameter;
    }

    public void setMomdiameter(String momdiameter) {
        this.momdiameter = momdiameter;
    }

    public String getQty() {
        return qty;
    }

    public void setQty(String qty) {
        this.qty = qty;
    }

    public String getMomcomponentlength() {
        return momcomponentlength;
    }

    public void setMomcomponentlength(String momcomponentlength) {
        this.momcomponentlength = momcomponentlength;
    }

    public String getIsmandatory() {
        return ismandatory;
    }

    public void setIsmandatory(String ismandatory) {
        this.ismandatory = ismandatory;
    }

    private String mommaterial;
    private String momwallthickness;
    private String momdiameter;
    private String qty;
    private String momcomponentlength;
    private String ismandatory;

    public String getErrormsg() {
        return errormsg;
    }

    public void setErrormsg(String errormsg) {
        this.errormsg = errormsg;
    }
}
