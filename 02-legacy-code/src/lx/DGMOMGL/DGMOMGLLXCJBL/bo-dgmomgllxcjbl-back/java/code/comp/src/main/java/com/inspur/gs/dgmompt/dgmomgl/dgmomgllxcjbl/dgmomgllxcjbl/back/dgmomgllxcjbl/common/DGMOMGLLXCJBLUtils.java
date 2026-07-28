package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxcjbl.dgmomgllxcjbl.back.dgmomgllxcjbl.common;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import java.util.Date;

public final class DGMOMGLLXCJBLUtils{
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
    public static String getMomProcessId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomProcessId");
    }
    public static void setMomProcessId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomProcessId",propertyValue);
    }
    public static String getMomFactoryId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomFactoryId");
    }
    public static void setMomFactoryId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomFactoryId",propertyValue);
    }
    public static Integer getMomSamplingRatio(IEntityData data){
        return (Integer)EntityDataUtils.getValue(data,"MomSamplingRatio");
    }
    public static void setMomSamplingRatio(IEntityData data,Integer propertyValue){
        EntityDataUtils.setValue(data,"MomSamplingRatio",propertyValue);
    }
    public static String getMomProcessCode(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomProcessCode");
    }
    public static void setMomProcessCode(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomProcessCode",propertyValue);
    }
    public static String getMomProcessName(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomProcessName");
    }
    public static void setMomProcessName(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomProcessName",propertyValue);
    }
    public static IAdministrativeInfo getMomCreateEdit(IEntityData data){
        return (IAdministrativeInfo)EntityDataUtils.getValue(data,"MomCreateEdit");
    }
    public static void setMomCreateEdit(IEntityData data,IAdministrativeInfo propertyValue){
        EntityDataUtils.setValue(data,"MomCreateEdit",propertyValue);
    }
    public static String getMomlsAbandon(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomlsAbandon");
    }
    public static void setMomlsAbandon(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomlsAbandon",propertyValue);
    }
    public static String getMomDataState(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomDataState");
    }
    public static void setMomDataState(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomDataState",propertyValue);
    }
    public static String getWorkshopId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"WorkshopId");
    }
    public static void setWorkshopId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"WorkshopId",propertyValue);
    }
}