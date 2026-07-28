package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "decusertypetopost")
public class DecUserTypeToPostEntity {

    @Id
    private String id;

    private String PositionId;

    private String PositionCode;

    private String PositionName;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPositionId() {
        return PositionId;
    }

    public void setPositionId(String positionId) {
        PositionId = positionId;
    }

    public String getPositionCode() {
        return PositionCode;
    }

    public void setPositionCode(String positionCode) {
        PositionCode = positionCode;
    }

    public String getPositionName() {
        return PositionName;
    }

    public void setPositionName(String positionName) {
        PositionName = positionName;
    }

    @Override
    public String toString() {
        return "DecUserTypeToPostEntity{" +
                "id='" + id + '\'' +
                ", PositionId='" + PositionId + '\'' +
                ", PositionCode='" + PositionCode + '\'' +
                ", PositionName='" + PositionName + '\'' +
                '}';
    }
}
