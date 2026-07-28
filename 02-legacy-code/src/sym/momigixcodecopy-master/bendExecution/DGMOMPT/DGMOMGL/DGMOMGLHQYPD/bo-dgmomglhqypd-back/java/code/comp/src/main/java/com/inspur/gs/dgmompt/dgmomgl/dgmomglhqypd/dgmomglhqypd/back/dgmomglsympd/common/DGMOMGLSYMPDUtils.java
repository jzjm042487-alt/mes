package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqypd.dgmomglhqypd.back.dgmomglsympd.common;
import com.inspur.edp.cef.entity.entity.AssoInfoBase;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IEntityDataCollection;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import java.util.Date;

public final class DGMOMGLSYMPDUtils{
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
    public static String getMomTaskCode(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomTaskCode");
    }
    public static void setMomTaskCode(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomTaskCode",propertyValue);
    }
    public static AssoInfoBase getMomWareHouseId(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomWareHouseId");
    }
    public static void setMomWareHouseId(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomWareHouseId",propertyValue);
    }
    public static AssoInfoBase getMomReservoirArea(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomReservoirArea");
    }
    public static void setMomReservoirArea(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomReservoirArea",propertyValue);
    }
    public static AssoInfoBase getMomInventoryDetailsId(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomInventoryDetailsId");
    }
    public static void setMomInventoryDetailsId(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomInventoryDetailsId",propertyValue);
    }
    public static String getMomDesignatedPeopleId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomDesignatedPeopleId");
    }
    public static void setMomDesignatedPeopleId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomDesignatedPeopleId",propertyValue);
    }
    public static String getMomInventoryState(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomInventoryState");
    }
    public static void setMomInventoryState(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomInventoryState",propertyValue);
    }
    public static IAdministrativeInfo getMomCreateEdit(IEntityData data){
        return (IAdministrativeInfo)EntityDataUtils.getValue(data,"MomCreateEdit");
    }
    public static void setMomCreateEdit(IEntityData data,IAdministrativeInfo propertyValue){
        EntityDataUtils.setValue(data,"MomCreateEdit",propertyValue);
    }
    public static Boolean getMomDataState(IEntityData data){
        return (Boolean)EntityDataUtils.getValue(data,"MomDataState");
    }
    public static void setMomDataState(IEntityData data,Boolean propertyValue){
        EntityDataUtils.setValue(data,"MomDataState",propertyValue);
    }
    public static String getMomDesignatedPeopleName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomDesignatedPeopleName");
    }
    public static void setMomDesignatedPeopleName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomDesignatedPeopleName",propertyValue);
    }
    public static IEntityDataCollection getDGMOMGLSYMPDMXs(IEntityData data){
        return EntityDataUtils.getChildDatas(data,"DGMOMGLSYMPDMX");
    }
}