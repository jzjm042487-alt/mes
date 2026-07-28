package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.dgmomgllxgykbd.common;
import com.inspur.edp.cef.entity.entity.EntityDataUtils;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.common.commonudt.administrativeinfo.entity.IAdministrativeInfo;
import java.util.Date;

public final class DGMOMGLLXGYKBDUtils{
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
    public static String getSsbjid(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"Ssbjid");
    }
    public static void setSsbjid(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"Ssbjid",propertyValue);
    }
    public static String getMomPartdrawingNo(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomPartdrawingNo");
    }
    public static void setMomPartdrawingNo(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomPartdrawingNo",propertyValue);
    }
    public static String getMomComponentId(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomComponentId");
    }
    public static void setMomComponentId(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomComponentId",propertyValue);
    }
    public static String getMomComponentDrawingNo(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomComponentDrawingNo");
    }
    public static void setMomComponentDrawingNo(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomComponentDrawingNo",propertyValue);
    }
    public static String getMomFilenNmber(IEntityData data){
        return (String)EntityDataUtils.getValue(data,"MomFilenNmber");
    }
    public static void setMomFilenNmber(IEntityData data,String propertyValue){
        EntityDataUtils.setValue(data,"MomFilenNmber",propertyValue);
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