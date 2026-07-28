package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.back.dgmomljcrksym.vo;

import java.util.List;

/**
 * @Author sym
 * @Date 2023:10:09 09:24:01
 **/
public class PartsWareHousing {
    //id
    private String ID;
    //单据编号
    private String MomCode;
    //厂商
    private String MomManufacturers;
    //入库仓库id
    private String MomWarehouseId;
    //单据类型
    private String MomDocumentType;
    //单据时间
    private String MomDocumentTime;
    //经手人
    private String MomHandledBy;
    //生产计划id
    private String MomProductionPlan;
    //备注
    private String MomNotes;
    //单据状态
    private String MomDocumentState;
    //库存总数
    private Integer MomTotalNumber;
    //零件出入库明细
    private List<PartsWareHousingMX> mxList;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getMomCode() {
        return MomCode;
    }

    public void setMomCode(String momCode) {
        MomCode = momCode;
    }

    public String getMomManufacturers() {
        return MomManufacturers;
    }

    public void setMomManufacturers(String momManufacturers) {
        MomManufacturers = momManufacturers;
    }

    public String getMomWarehouseId() {
        return MomWarehouseId;
    }

    public void setMomWarehouseId(String momWarehouseId) {
        MomWarehouseId = momWarehouseId;
    }

    public String getMomDocumentType() {
        return MomDocumentType;
    }

    public void setMomDocumentType(String momDocumentType) {
        MomDocumentType = momDocumentType;
    }

    public String getMomDocumentTime() {
        return MomDocumentTime;
    }

    public void setMomDocumentTime(String momDocumentTime) {
        MomDocumentTime = momDocumentTime;
    }

    public String getMomHandledBy() {
        return MomHandledBy;
    }

    public void setMomHandledBy(String momHandledBy) {
        MomHandledBy = momHandledBy;
    }

    public String getMomProductionPlan() {
        return MomProductionPlan;
    }

    public void setMomProductionPlan(String momProductionPlan) {
        MomProductionPlan = momProductionPlan;
    }

    public String getMomNotes() {
        return MomNotes;
    }

    public void setMomNotes(String momNotes) {
        MomNotes = momNotes;
    }

    public String getMomDocumentState() {
        return MomDocumentState;
    }

    public void setMomDocumentState(String momDocumentState) {
        MomDocumentState = momDocumentState;
    }

    public Integer getMomTotalNumber() {
        return MomTotalNumber;
    }

    public void setMomTotalNumber(Integer momTotalNumber) {
        MomTotalNumber = momTotalNumber;
    }

    public List<PartsWareHousingMX> getMxList() {
        return mxList;
    }

    public void setMxList(List<PartsWareHousingMX> mxList) {
        this.mxList = mxList;
    }
}
