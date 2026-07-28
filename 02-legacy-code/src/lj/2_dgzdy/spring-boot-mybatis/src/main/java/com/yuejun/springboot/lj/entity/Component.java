package com.yuejun.springboot.lj.entity;

/**
 * @author LJ
 * @date 2023/10/1$
 * @see
 */
public class Component {
    private String ID;
    private String LABEL;
    private String COMPONENTORDERPID;

    public String getCOMPONENTORDERPID() {
        return COMPONENTORDERPID;
    }

    public void setCOMPONENTORDERPID(String COMPONENTORDERPID) {
        this.COMPONENTORDERPID = COMPONENTORDERPID;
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
}
