package com.yuejun.springboot.fgmjk.PartScheduling;

import java.util.List;

public class DgMomPartPlanPlus {

    //请求体
    private String REQUESTPARAMETERBODY;

    private String UID;

    private String ID;

    private String MOMBY2;
    List<DgMomPartPlanInfo> dgMomPartPlanInfoList;

    List<DgMomLineManagement> dgMomLineManagementList;

    public List<DgMomPartPlanInfo> getDgMomPartPlanInfoList() {
        return dgMomPartPlanInfoList;
    }

    public void setDgMomPartPlanInfoList(List<DgMomPartPlanInfo> dgMomPartPlanInfoList) {
        this.dgMomPartPlanInfoList = dgMomPartPlanInfoList;
    }

    public List<DgMomLineManagement> getDgMomLineManagementList() {
        return dgMomLineManagementList;
    }

    public void setDgMomLineManagementList(List<DgMomLineManagement> dgMomLineManagementList) {
        this.dgMomLineManagementList = dgMomLineManagementList;
    }

    public String getUID() {
        return UID;
    }

    public void setUID(String UID) {
        this.UID = UID;
    }

    public String getREQUESTPARAMETERBODY() {
        return REQUESTPARAMETERBODY;
    }

    public void setREQUESTPARAMETERBODY(String REQUESTPARAMETERBODY) {
        this.REQUESTPARAMETERBODY = REQUESTPARAMETERBODY;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getMOMBY2() {
        return MOMBY2;
    }

    public void setMOMBY2(String MOMBY2) {
        this.MOMBY2 = MOMBY2;
    }
}
