package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util;

public class FactoryBean {

    /**
     * 工厂ID
     */
    private String ID;
    /**
     * 工厂名称
     */
    private String MOMFACTORYNAME_CHS;
    /**
     * 组织机构ID
     */
    private String MOMSYSID;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getMOMFACTORYNAME_CHS() {
        return MOMFACTORYNAME_CHS;
    }

    public void setMOMFACTORYNAME_CHS(String MOMFACTORYNAME_CHS) {
        this.MOMFACTORYNAME_CHS = MOMFACTORYNAME_CHS;
    }

    public String getMOMSYSID() {
        return MOMSYSID;
    }

    public void setMOMSYSID(String MOMSYSID) {
        this.MOMSYSID = MOMSYSID;
    }
}
