package com.yuejun.springboot.wjjk.weldsamplingproportion.dao;

public class UpdateWeldSamplingDao {
    private String ID;
    private String MOMORDERNUMBER;
    private String MOMWELDINGCODE;
    private String MOMWELDPROCESSES;
    private String MOMREPEATINGRANGE;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getMOMORDERNUMBER() {
        return MOMORDERNUMBER;
    }

    public void setMOMORDERNUMBER(String MOMORDERNUMBER) {
        this.MOMORDERNUMBER = MOMORDERNUMBER;
    }

    public String getMOMWELDINGCODE() {
        return MOMWELDINGCODE;
    }

    public void setMOMWELDINGCODE(String MOMWELDINGCODE) {
        this.MOMWELDINGCODE = MOMWELDINGCODE;
    }

    public String getMOMWELDPROCESSES() {
        return MOMWELDPROCESSES;
    }

    public void setMOMWELDPROCESSES(String MOMWELDPROCESSES) {
        this.MOMWELDPROCESSES = MOMWELDPROCESSES;
    }

    public String getMOMREPEATINGRANGE() {
        return MOMREPEATINGRANGE;
    }

    public void setMOMREPEATINGRANGE(String MOMREPEATINGRANGE) {
        this.MOMREPEATINGRANGE = MOMREPEATINGRANGE;
    }
}
