package com.inspur.gs.dgmompt.dgmomgl.dgmomglljpdsym.dgmomglljpdsym.back.dgmomglsymljpd.common;
import com.inspur.edp.cef.entity.entity.AssoInfoBase;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IEntityDataCollection;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import java.util.Date;

public final class DGMOMGLSYMLJPDUtils{
    public static String getID(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"ID");
    }
    public static void setID(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"ID",propertyValue);
    }
    public static Date getVersion(IEntityData data){
        return (Date)EntityDataUtils.getValue(data,"Version");
    }
    public static void setVersion(IEntityData data,Date propertyValue){
        EntityDataUtils.setValue(data,"Version",propertyValue);
    }
    public static String getMomCode(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomCode");
    }
    public static void setMomCode(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomCode",propertyValue);
    }
    public static AssoInfoBase getMomWarehouseId(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomWarehouseId");
    }
    public static void setMomWarehouseId(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomWarehouseId",propertyValue);
    }
    public static AssoInfoBase getMomReservoirArea(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomReservoirArea");
    }
    public static void setMomReservoirArea(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomReservoirArea",propertyValue);
    }
    public static AssoInfoBase getMomGoodsAllocation(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomGoodsAllocation");
    }
    public static void setMomGoodsAllocation(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomGoodsAllocation",propertyValue);
    }
    public static Boolean getMomDataState(IEntityData data){
        return (Boolean)EntityDataUtils.getValue(data,"MomDataState");
    }
    public static void setMomDataState(IEntityData data,Boolean propertyValue){
        EntityDataUtils.setValue(data,"MomDataState",propertyValue);
    }
    public static IAdministrativeInfo getMomCreateEdit(IEntityData data){
        return (IAdministrativeInfo)EntityDataUtils.getValue(data,"MomCreateEdit");
    }
    public static void setMomCreateEdit(IEntityData data,IAdministrativeInfo propertyValue){
        EntityDataUtils.setValue(data,"MomCreateEdit",propertyValue);
    }
    public static String getInventoryProgress(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"InventoryProgress");
    }
    public static void setInventoryProgress(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"InventoryProgress",propertyValue);
    }
    public static AssoInfoBase getMomEmployee(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomEmployee");
    }
    public static void setMomEmployee(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomEmployee",propertyValue);
    }
    public static String getMomInventoryState(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomInventoryState");
    }
    public static void setMomInventoryState(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomInventoryState",propertyValue);
    }
    public static IEntityDataCollection getDGMOMGLSYMLJPDMXs(IEntityData data){
        return EntityDataUtils.getChildDatas(data,"DGMOMGLSYMLJPDMX");
    }
}