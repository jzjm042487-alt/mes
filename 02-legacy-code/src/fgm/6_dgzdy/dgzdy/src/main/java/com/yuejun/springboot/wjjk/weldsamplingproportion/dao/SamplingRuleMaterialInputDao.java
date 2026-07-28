package com.yuejun.springboot.wjjk.weldsamplingproportion.dao;

public class SamplingRuleMaterialInputDao {
    private String ID;
    private String MOMMATERIALTYPE;
    private String MOMMATERIALQUALITY;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getMOMMATERIALTYPE() {
        return MOMMATERIALTYPE;
    }

    public void setMOMMATERIALTYPE(String MOMMATERIALTYPE) {
        this.MOMMATERIALTYPE = MOMMATERIALTYPE;
    }

    public String getMOMMATERIALQUALITY() {
        return MOMMATERIALQUALITY;
    }

    public void setMOMMATERIALQUALITY(String MOMMATERIALQUALITY) {
        this.MOMMATERIALQUALITY = MOMMATERIALQUALITY;
    }
}
