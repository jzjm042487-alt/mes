package com.yuejun.springboot.fgmjk.AutomaticWelding;

public class KcDate {


    private String WorkCenterID;
    private String WarehouseID;
    private Integer Material_Number;
    private Integer RackFreeNum;

    public String getWorkCenterID() {
        return WorkCenterID;
    }

    public void setWorkCenterID(String workCenterID) {
        WorkCenterID = workCenterID;
    }

    public String getWarehouseID() {
        return WarehouseID;
    }

    public void setWarehouseID(String warehouseID) {
        WarehouseID = warehouseID;
    }

    public Integer getMaterial_Number() {
        return Material_Number;
    }

    public void setMaterial_Number(Integer material_Number) {
        Material_Number = material_Number;
    }

    public Integer getRackFreeNum() {
        return RackFreeNum;
    }

    public void setRackFreeNum(Integer rackFreeNum) {
        RackFreeNum = rackFreeNum;
    }
}
