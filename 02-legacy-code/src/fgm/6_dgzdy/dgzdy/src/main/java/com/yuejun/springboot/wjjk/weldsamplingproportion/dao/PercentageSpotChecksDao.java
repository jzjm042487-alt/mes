package com.yuejun.springboot.wjjk.weldsamplingproportion.dao;

public class PercentageSpotChecksDao {
    private String ID;
    private String NOWATERPRESSURE;
    private String MOMTSNODE;
    private String MOMTSMETHOD;
    private String MOMFLAWDETECTIONRATIO;
    private String MOMPROCESSNAME;
    private String MOMPARTANDWELD;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getNOWATERPRESSURE() {
        return NOWATERPRESSURE;
    }

    public void setNOWATERPRESSURE(String NOWATERPRESSURE) {
        this.NOWATERPRESSURE = NOWATERPRESSURE;
    }

    public String getMOMTSNODE() {
        return MOMTSNODE;
    }

    public void setMOMTSNODE(String MOMTSNODE) {
        this.MOMTSNODE = MOMTSNODE;
    }

    public String getMOMTSMETHOD() {
        return MOMTSMETHOD;
    }

    public void setMOMTSMETHOD(String MOMTSMETHOD) {
        this.MOMTSMETHOD = MOMTSMETHOD;
    }

    public String getMOMFLAWDETECTIONRATIO() {
        return MOMFLAWDETECTIONRATIO;
    }

    public void setMOMFLAWDETECTIONRATIO(String MOMFLAWDETECTIONRATIO) {
        this.MOMFLAWDETECTIONRATIO = MOMFLAWDETECTIONRATIO;
    }

    public String getMOMPROCESSNAME() {
        return MOMPROCESSNAME;
    }

    public void setMOMPROCESSNAME(String MOMPROCESSNAME) {
        this.MOMPROCESSNAME = MOMPROCESSNAME;
    }

    public String getMOMPARTANDWELD() {
        return MOMPARTANDWELD;
    }

    public void setMOMPARTANDWELD(String MOMPARTANDWELD) {
        this.MOMPARTANDWELD = MOMPARTANDWELD;
    }
}
