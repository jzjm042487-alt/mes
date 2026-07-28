package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.back.dgmomljcrksym.vo;


/**
 * @Author sym
 * @Date 2023:10:09 09:37:26
 **/
public class PartsWareHousingMX {
    //id
    private String ID;
    //父id
    private String ParentID;
    //零件清单id
    private String MomPartList;
    //当前库存
    private String MomCurrentInventory;
    //入库货位
    private String MomGoodsAllocation;
    //入库库区
    private String MomReservoirArea;
    //入库数量
    private Integer MomNumber;
    //箱号
    private String MomBoxNo;
    //备注
    private String MomNotes;
    //是否红冲
    private String MomRedRush;
    //出入库时间
    private String MomlnOrOutBoundTime;

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getParentID() {
        return ParentID;
    }

    public void setParentID(String parentID) {
        ParentID = parentID;
    }

    public String getMomPartList() {
        return MomPartList;
    }

    public void setMomPartList(String momPartList) {
        MomPartList = momPartList;
    }

    public String getMomCurrentInventory() {
        return MomCurrentInventory;
    }

    public void setMomCurrentInventory(String momCurrentInventory) {
        MomCurrentInventory = momCurrentInventory;
    }

    public String getMomGoodsAllocation() {
        return MomGoodsAllocation;
    }

    public void setMomGoodsAllocation(String momGoodsAllocation) {
        MomGoodsAllocation = momGoodsAllocation;
    }

    public String getMomReservoirArea() {
        return MomReservoirArea;
    }

    public void setMomReservoirArea(String momReservoirArea) {
        MomReservoirArea = momReservoirArea;
    }

    public Integer getMomNumber() {
        return MomNumber;
    }

    public void setMomNumber(Integer momNumber) {
        MomNumber = momNumber;
    }

    public String getMomBoxNo() {
        return MomBoxNo;
    }

    public void setMomBoxNo(String momBoxNo) {
        MomBoxNo = momBoxNo;
    }

    public String getMomNotes() {
        return MomNotes;
    }

    public void setMomNotes(String momNotes) {
        MomNotes = momNotes;
    }

    public String getMomRedRush() {
        return MomRedRush;
    }

    public void setMomRedRush(String momRedRush) {
        MomRedRush = momRedRush;
    }

    public String getMomlnOrOutBoundTime() {
        return MomlnOrOutBoundTime;
    }

    public void setMomlnOrOutBoundTime(String momlnOrOutBoundTime) {
        MomlnOrOutBoundTime = momlnOrOutBoundTime;
    }
}
