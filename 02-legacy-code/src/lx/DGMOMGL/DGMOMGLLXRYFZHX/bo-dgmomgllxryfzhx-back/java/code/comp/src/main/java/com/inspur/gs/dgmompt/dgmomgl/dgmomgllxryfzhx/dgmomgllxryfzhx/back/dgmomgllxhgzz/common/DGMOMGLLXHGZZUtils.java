package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxryfzhx.dgmomgllxryfzhx.back.dgmomgllxhgzz.common;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import java.util.Date;

public final class DGMOMGLLXHGZZUtils{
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
    public static String getMomSteelSealNumber(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomSteelSealNumber");
    }
    public static void setMomSteelSealNumber(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomSteelSealNumber",propertyValue);
    }
    public static String getMomQualificationType(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomQualificationType");
    }
    public static void setMomQualificationType(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomQualificationType",propertyValue);
    }
    public static String getMomQualificationProject(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomQualificationProject");
    }
    public static void setMomQualificationProject(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomQualificationProject",propertyValue);
    }
    public static Date getMomExpirationTime(IEntityData data){
        return (Date)EntityDataUtils.getValue(data,"MomExpirationTime");
    }
    public static void setMomExpirationTime(IEntityData data,Date propertyValue){
        EntityDataUtils.setValue(data,"MomExpirationTime",propertyValue);
    }
    public static String getMomUserId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomUserId");
    }
    public static void setMomUserId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomUserId",propertyValue);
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