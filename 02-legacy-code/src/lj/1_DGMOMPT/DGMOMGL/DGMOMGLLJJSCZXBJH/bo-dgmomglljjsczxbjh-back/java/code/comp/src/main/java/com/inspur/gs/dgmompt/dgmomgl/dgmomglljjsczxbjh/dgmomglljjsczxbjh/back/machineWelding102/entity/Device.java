package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.machineWelding102.entity;

/**
 * @author LJ
 * @date 2024/3/12$
 * @see
 */
public class Device {
    private String ID;
    private String MOMEQUIPMENTNAME;//设备名称
    private String WORKCENTERNAME;
    private String UID;

    public String getUID() {
        return UID;
    }

    public void setUID(String UID) {
        this.UID = UID;
    }

    public String getWORKCENTERNAME() {
        return WORKCENTERNAME;
    }

    public void setWORKCENTERNAME(String WORKCENTERNAME) {
        this.WORKCENTERNAME = WORKCENTERNAME;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getMOMEQUIPMENTNAME() {
        return MOMEQUIPMENTNAME;
    }

    public void setMOMEQUIPMENTNAME(String MOMEQUIPMENTNAME) {
        this.MOMEQUIPMENTNAME = MOMEQUIPMENTNAME;
    }
}
