package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo;

import lombok.Data;

import javax.persistence.*;
import java.sql.Timestamp;
import java.util.Date;

/**
 * @author: liuzhengjian
 * @date: 2020/10/14 4:13 下午
 * @description: 错误信息数据表
 */
@Data
@Entity
@Table(name = "jtgkmdmtoclouderror")
public class ErrorInfoEntity {
    @Id
    @Column(name = "id")
    private String id;

    @Lob
    @Basic(fetch = FetchType.LAZY)
    @Column(name = "mdmdatastr")
    private String mdmDataStr;

    @Lob
    @Basic(fetch = FetchType.LAZY)
    @Column(name = "clouddatastr")
    private String cloudDataStr;

    @Column(name = "errorinfo")
    private String errorInfo;

    @Column(name = "receivetime")
    private Timestamp receiveTime;

    public ErrorInfoEntity(String id, String mdmDataStr, String cloudDataStr, String errorInfo,Timestamp receiveTime) {
        this.id = id;
        this.mdmDataStr = mdmDataStr;
        this.cloudDataStr = cloudDataStr;
        this.errorInfo = errorInfo;
        this.receiveTime = receiveTime;
    }

    public ErrorInfoEntity() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMdmDataStr() {
        return mdmDataStr;
    }

    public void setMdmDataStr(String mdmDataStr) {
        this.mdmDataStr = mdmDataStr;
    }

    public String getCloudDataStr() {
        return cloudDataStr;
    }

    public void setCloudDataStr(String cloudDataStr) {
        this.cloudDataStr = cloudDataStr;
    }

    public String getErrorInfo() {
        return errorInfo;
    }

    public void setErrorInfo(String errorInfo) {
        this.errorInfo = errorInfo;
    }

    public Date getReceiveTime() {
        return receiveTime;
    }

    public void setReceiveTime(Timestamp receiveTime) {
        this.receiveTime = receiveTime;
    }

    @Override
    public String toString() {
        return "ErrorInfoEntity{" +
                "id='" + id + '\'' +
                ", mdmDataStr='" + mdmDataStr + '\'' +
                ", cloudDataStr='" + cloudDataStr + '\'' +
                ", errorInfo='" + errorInfo + '\'' +
                ", receiveTime='" + receiveTime.toString() + '\'' +
                '}';
    }
}
