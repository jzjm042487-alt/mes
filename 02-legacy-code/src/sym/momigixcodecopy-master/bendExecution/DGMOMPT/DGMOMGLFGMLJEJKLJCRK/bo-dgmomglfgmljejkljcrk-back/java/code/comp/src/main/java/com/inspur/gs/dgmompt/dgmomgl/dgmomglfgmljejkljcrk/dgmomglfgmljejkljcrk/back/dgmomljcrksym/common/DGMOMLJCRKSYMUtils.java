package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.back.dgmomljcrksym.common;
import com.inspur.edp.cef.entity.entity.AssoInfoBase;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IEntityDataCollection;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import java.util.Date;

public final class DGMOMLJCRKSYMUtils{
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
    public static String getMomManufacturers(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomManufacturers");
    }
    public static void setMomManufacturers(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomManufacturers",propertyValue);
    }
    public static AssoInfoBase getMomWarehouseId(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomWarehouseId");
    }
    public static void setMomWarehouseId(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomWarehouseId",propertyValue);
    }
    public static String getMomDocumentType(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomDocumentType");
    }
    public static void setMomDocumentType(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomDocumentType",propertyValue);
    }
    public static Date getMomDocumentTime(IEntityData data){
        return (Date)EntityDataUtils.getValue(data,"MomDocumentTime");
    }
    public static void setMomDocumentTime(IEntityData data,Date propertyValue){
        EntityDataUtils.setValue(data,"MomDocumentTime",propertyValue);
    }
    public static AssoInfoBase getMomHandledBy(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomHandledBy");
    }
    public static void setMomHandledBy(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomHandledBy",propertyValue);
    }
    public static AssoInfoBase getMomProductionPlan(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomProductionPlan");
    }
    public static void setMomProductionPlan(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomProductionPlan",propertyValue);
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
    public static String getMomNotes(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomNotes");
    }
    public static void setMomNotes(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomNotes",propertyValue);
    }
    public static String getMomDocumentState(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomDocumentState");
    }
    public static void setMomDocumentState(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomDocumentState",propertyValue);
    }
    public static Integer getMomTotalNumber(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"MomTotalNumber");
    }
    public static void setMomTotalNumber(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"MomTotalNumber",propertyValue);
    }
    public static String getMomOutCode(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomOutCode");
    }
    public static void setMomOutCode(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomOutCode",propertyValue);
    }
    public static String getMomReturnNumber(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomReturnNumber");
    }
    public static void setMomReturnNumber(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomReturnNumber",propertyValue);
    }
    public static IEntityDataCollection getDGMOMLJCRKMXSYMs(IEntityData data){
        return EntityDataUtils.getChildDatas(data,"DGMOMLJCRKMXSYM");
    }
}