package com.yuejun.springboot.wjjk.weldsamplingproportion.dao;

public class UpdateWeldSamplingStatusDao {
    private String ID;
    private String MOMSTATE;
    private String MOMDATASTATE;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getMOMSTATE() {
        return MOMSTATE;
    }

    public void setMOMSTATE(String MOMSTATE) {
        this.MOMSTATE = MOMSTATE;
    }

    public String getMOMDATASTATE() {
        return MOMDATASTATE;
    }

    public void setMOMDATASTATE(String MOMDATASTATE) {
        this.MOMDATASTATE = MOMDATASTATE;
    }
}
