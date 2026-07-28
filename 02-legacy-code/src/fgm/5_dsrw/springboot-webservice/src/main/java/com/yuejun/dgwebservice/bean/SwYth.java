package com.yuejun.dgwebservice.bean;

/**
 * 三维一体化
 */
public class SwYth {

    private String oid;

    private String dataStr;

    private String masteredOid;

    private String branchId;

    private String version;

    private String partCode;


    public String getOid() {
        return oid;
    }

    public void setOid(String oid) {
        this.oid = oid;
    }

    public String getDataStr() {
        return dataStr;
    }

    public void setDataStr(String dataStr) {
        this.dataStr = dataStr;
    }

    public String getMasteredOid() {
        return masteredOid;
    }

    public void setMasteredOid(String masteredOid) {
        this.masteredOid = masteredOid;
    }

    public String getBranchId() {
        return branchId;
    }

    public void setBranchId(String branchId) {
        this.branchId = branchId;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getPartCode() {
        return partCode;
    }

    public void setPartCode(String partCode) {
        this.partCode = partCode;
    }

    @Override
    public String toString() {
        return "SwYth{" +
                "oid='" + oid + '\'' +
                ", dataStr='" + dataStr + '\'' +
                ", masteredOid='" + masteredOid + '\'' +
                ", branchId='" + branchId + '\'' +
                ", version='" + version + '\'' +
                ", partCode='" + partCode + '\'' +
                '}';
    }
}
