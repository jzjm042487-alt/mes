package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.entity;

import java.util.List;

/**
 * @author LJ
 * @date 2023/10/1$
 * @see
 */
public class JobAndPart {
    private String ID;
    private String LABEL;
    private List<Component> CHILDREN;
    private String JOBNUMBER;
    private String PARTSDRAWINGNUMBER;//部件号
    private String PARTTYPE;//部件类型
    private String COMPONENTTYPE;//零件类型
    private String COMPONENTID;
    private String COMPONENTDRAWINGNUMBER;//零件图号

    public String getCOMPONENTDRAWINGNUMBER() {
        return COMPONENTDRAWINGNUMBER;
    }

    public void setCOMPONENTDRAWINGNUMBER(String COMPONENTDRAWINGNUMBER) {
        this.COMPONENTDRAWINGNUMBER = COMPONENTDRAWINGNUMBER;
    }

    public String getCOMPONENTTYPE() {
        return COMPONENTTYPE;
    }

    public void setCOMPONENTTYPE(String COMPONENTTYPE) {
        this.COMPONENTTYPE = COMPONENTTYPE;
    }

    public String getPARTTYPE() {
        return PARTTYPE;
    }

    public void setPARTTYPE(String PARTTYPE) {
        this.PARTTYPE = PARTTYPE;
    }

    public String getPARTSDRAWINGNUMBER() {
        return PARTSDRAWINGNUMBER;
    }

    public void setPARTSDRAWINGNUMBER(String PARTSDRAWINGNUMBER) {
        this.PARTSDRAWINGNUMBER = PARTSDRAWINGNUMBER;
    }

    public String getJOBNUMBER() {
        return JOBNUMBER;
    }

    public void setJOBNUMBER(String JOBNUMBER) {
        this.JOBNUMBER = JOBNUMBER;
    }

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

    public List<Component> getCHILDREN() {
        return CHILDREN;
    }

    public void setCHILDREN(List<Component> CHILDREN) {
        this.CHILDREN = CHILDREN;
    }
}
