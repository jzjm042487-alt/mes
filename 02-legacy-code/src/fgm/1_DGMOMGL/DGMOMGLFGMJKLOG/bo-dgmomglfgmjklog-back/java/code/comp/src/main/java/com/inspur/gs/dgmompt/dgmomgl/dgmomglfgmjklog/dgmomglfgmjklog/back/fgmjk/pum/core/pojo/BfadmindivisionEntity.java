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
@Table(name = "bfadmindivision")
public class BfadmindivisionEntity {
    @Id
    private String ID;

    private String NAME_CHS;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getNAME_CHS() {
        return NAME_CHS;
    }

    public void setNAME_CHS(String NAME_CHS) {
        this.NAME_CHS = NAME_CHS;
    }

    @Override
    public String toString() {
        return "BfadmindivisionEntity{" +
                "ID='" + ID + '\'' +
                ", NAME_CHS='" + NAME_CHS + '\'' +
                '}';
    }
}
