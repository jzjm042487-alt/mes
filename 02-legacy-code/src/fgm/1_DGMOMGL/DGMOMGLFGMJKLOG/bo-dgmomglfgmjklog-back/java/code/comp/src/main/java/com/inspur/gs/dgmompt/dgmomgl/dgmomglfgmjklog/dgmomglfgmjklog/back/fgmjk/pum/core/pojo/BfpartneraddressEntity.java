package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo;

import lombok.Data;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * @author liuyong
 */
@Data
@Entity
@Table(name = "bfpartneraddress")
public class BfpartneraddressEntity {

    @Id
    private String ID;

    private String ADDRSTRUCT;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getADDRSTRUCT() {
        return ADDRSTRUCT;
    }

    public void setADDRSTRUCT(String ADDRSTRUCT) {
        this.ADDRSTRUCT = ADDRSTRUCT;
    }

    @Override
    public String toString() {
        return "BfpartneraddressEntity{" +
                "ID='" + ID + '\'' +
                ", ADDRSTRUCT='" + ADDRSTRUCT + '\'' +
                '}';
    }
}
