package com.inspur.gs.dgmompt.dgmomgl.migrationtasksym.migrationtasksym.back.dgmomglykrw.common;
import com.inspur.edp.cef.entity.entity.AssoInfoBase;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IEntityDataCollection;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import java.util.Date;

public final class DGMOMGLYKRWUtils{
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
    public static String getMomTaskNumber(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomTaskNumber");
    }
    public static void setMomTaskNumber(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomTaskNumber",propertyValue);
    }
    public static String getMomGenerationMethod(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomGenerationMethod");
    }
    public static void setMomGenerationMethod(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomGenerationMethod",propertyValue);
    }
    public static AssoInfoBase getMomWarehouseId(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomWarehouseId");
    }
    public static void setMomWarehouseId(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomWarehouseId",propertyValue);
    }
    public static AssoInfoBase getMomEmployeeld(IEntityData data){
        return (AssoInfoBase)EntityDataUtils.getValue(data,"MomEmployeeld");
    }
    public static void setMomEmployeeld(IEntityData data,AssoInfoBase propertyValue){
        EntityDataUtils.setValue(data,"MomEmployeeld",propertyValue);
    }
    public static Date getMomTaskTime(IEntityData data){
        return (Date)EntityDataUtils.getValue(data,"MomTaskTime");
    }
    public static void setMomTaskTime(IEntityData data,Date propertyValue){
        EntityDataUtils.setValue(data,"MomTaskTime",propertyValue);
    }
    public static String getMomExecutionStatus(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomExecutionStatus");
    }
    public static void setMomExecutionStatus(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomExecutionStatus",propertyValue);
    }
    public static String getMomTansferTime(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomTansferTime");
    }
    public static void setMomTansferTime(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomTansferTime",propertyValue);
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
    public static String getMomNote(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomNote");
    }
    public static void setMomNote(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomNote",propertyValue);
    }
    public static IEntityDataCollection getDGMOMGLYKRWMXs(IEntityData data){
        return EntityDataUtils.getChildDatas(data,"DGMOMGLYKRWMX");
    }
}